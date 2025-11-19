/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.services.impl;

import com.origami.catastro.extras.geotx.ActualizacionAreasLinderos;
import com.origami.catastro.extras.geotx.GeoProcesosException;
import com.origami.catastro.extras.geotx.GeoProcesosService;
import com.origami.catastro.extras.geotx.entity.GeoPrediosDivididos;
import com.origami.catastro.extras.geotx.model.BloquePredio;
import com.origami.catastro.extras.geotx.model.Bloques;
import com.origami.catastro.extras.geotx.model.PredioAllService;
import com.origami.catastro.extras.geotx.model.PrediosTx;
import com.origami.catastro.extras.services.ProcesoServices;
import com.origami.catastro.extras.util.CatPredioS6Uso;
import com.origami.catastro.extras.util.DefineQuerys;
import com.origami.common.util.JsfUtil;
import com.origami.common.util.Utils;
import com.origami.entitymanager.Entitymanager;
import com.origami.session.UserSession;
import com.origami.sgm.database.Querys;
import com.origami.sgm.entities.*;
import com.origami.sgm.entities.models.EstadosPredio;
import com.origami.sgm.events.FusionPrediosPost;
import com.origami.sgm.services.ejbs.censocat.UploadFotoBean;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import jakarta.ejb.Stateless;
import jakarta.enterprise.event.Event;
import jakarta.inject.Inject;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Implementa los metodos de la interfaz {@link ProcesoServices} que provee los
 * metodos para las tareas e integracion con la basegráfica.
 *
 * @author dfcalderio
 */
@Stateless(name = "ProcesoEJB")
public class ProcesoEJB implements ProcesoServices {

    @Inject
    private Entitymanager manager;

    @Inject
    private CatastroServices catas;
    @Inject
    private UploadFotoBean fotoBean;
    @Inject
    protected ServiceDataBaseIb dataBaseIb;
    /**
     *
     */
    @Inject
    protected Event<FusionPrediosPost> event;

    @Inject
    private UserSession user;
    @Inject
    private ActualizacionAreasLinderos linderos;
    @Inject
    private GeoProcesosService procesosService;
    private static final Logger LOG = Logger.getLogger(ProcesoEJB.class.getName());

    /**
     * @param px
     * @return
     */
    @Override
    public CatPredio registrarPredio(CatPredio px) {
        CatPredio pred = null;
        try {
            if (px != null) {
                try {
                    px.setClaveCat(claveCatastral(px));
                    if (px.getPredialant() == null) {
                        px.setPredialant(claveCatastralAnt(px));
                    }
                } catch (Exception e) {
                }
                px.setCatEscrituraCollection(null);
                px.setPredioCollection(null);
                px.setCatPredioLinderosCollection(null);
                pred = (CatPredio) manager.persist(px);
                if (px.getCatPredioS6() != null) {
                    px.getCatPredioS6().setPredio(pred);
                    px.getCatPredioS6().setId(null);
                    pred.setCatPredioS6((CatPredioS6) manager.persist(px.getCatPredioS6()));
                }

                if (px.getCatPredioS4() != null) {
                    px.getCatPredioS4().setPredio(pred);
                    px.getCatPredioS4().setId(null);
                    pred.setCatPredioS4((CatPredioS4) manager.persist(px.getCatPredioS4()));
                }
                if (px.getCatPredioPropietarioCollection() != null) {
                    List<CatPredioPropietario> lp = new ArrayList<>();
                    for (CatPredioPropietario ccp : px.getCatPredioPropietarioCollection()) {
                        ccp.setPredio(pred);
                        ccp.setId(null);
                        lp.add((CatPredioPropietario) manager.persist(ccp));
                    }
                    pred.setCatPredioPropietarioCollection(lp);
                }
                if (px.getCatPredioCultivoCollection() != null) {
                    List<CatPredioCultivo> lp = new ArrayList<>();
                    for (CatPredioCultivo ccp : px.getCatPredioCultivoCollection()) {
                        ccp.setPredio(pred);
                        ccp.setId(null);
                        lp.add(manager.persist(ccp));
                    }
                    pred.setCatPredioCultivoCollection(lp);
                }
                if (px.getCatPredioObraInternaCollection() != null) {
                    List<CatPredioObraInterna> lp = new ArrayList<>();
                    for (CatPredioObraInterna ccp : px.getCatPredioObraInternaCollection()) {
                        ccp.setPredio(pred);
                        ccp.setId(null);
                        lp.add(manager.persist(ccp));
                    }
                    pred.setCatPredioObraInternaCollection(lp);
                }

                if (Utils.isNotEmpty(px.getCatEscrituraCollection())) {
                    for (CatEscritura escritura : px.getCatEscrituraCollection()) {
                        clonarEscrituras(escritura, pred, null, null);
                    }
                }
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "registrarPredio", e);
        }
        return pred;
    }

    /**
     * @param edificacion
     * @return
     */
    @Override
    public CatPredioEdificacion registrarEdificacion(CatPredioEdificacion edificacion) {
        CatPredioEdificacion edf = null;
        try {
            if (edificacion != null) {
                edf = (CatPredioEdificacion) manager.persist(edificacion);
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "registrarPredio", e);
        }
        return edf;
    }

    /**
     * @param edificacion
     * @param predio
     * @param nroEdificacion
     * @param save
     * @return
     */
    @Override
    public CatPredioEdificacion clonarEdificacion(CatPredioEdificacion edificacion, CatPredio predio, Short nroEdificacion, boolean save) {
        CatPredioEdificacion clon = new CatPredioEdificacion();
        BeanUtils.copyProperties(edificacion, clon);
        clon.setCatEdificacionPisosDetCollection(null);
        clon.setId(null);
        clon.setPredio(predio);
        clon.setNoEdificacion(nroEdificacion);
        clon.setUsuario(user.getNameUser());
        clon.getExtras().setFecha(new Date());
        if (save) {
            clon.setCatPredioEdificacionPropCollection(new ArrayList<>());
            for (CatPredioEdificacionProp ep : edificacion.getCatPredioEdificacionPropCollection()) {
                CatPredioEdificacionProp epClon = new CatPredioEdificacionProp();
                epClon.setEdificacion(clon);
                epClon.setFecha(new Date());
                epClon.setUsuario(user.getNameUser());
                epClon.setEstado(ep.getEstado());
                epClon.setProp(ep.getProp());
                epClon.setPorcentaje(ep.getPorcentaje());
                epClon.setIdCategoria(ep.getIdCategoria());
                clon.getCatPredioEdificacionPropCollection().add(epClon);
            }

            clon = registrarEdificacion(clon);
            if (Utils.isEmpty(clon.getCatPredioEdificacionPropCollection())) {
                for (CatPredioEdificacionProp ep : edificacion.getCatPredioEdificacionPropCollection()) {
                    CatPredioEdificacionProp epClon = new CatPredioEdificacionProp();
                    epClon.setEdificacion(clon);
                    epClon.setFecha(new Date());
                    epClon.setUsuario(user.getNameUser());
                    epClon.setEstado(ep.getEstado());
                    epClon.setProp(ep.getProp());
                    epClon.setPorcentaje(ep.getPorcentaje());
                    epClon.setIdCategoria(ep.getIdCategoria());
                    clon.getCatPredioEdificacionPropCollection().add(manager.persist(epClon));
                }
            } else {
                for (CatPredioEdificacionProp ep : clon.getCatPredioEdificacionPropCollection()) {
                    System.out.println("ep.getId() " + ep.getId());
                    if (ep.getId() == null) {
                        ep.setEdificacion(clon);
                        ep = this.manager.persist(ep);
                    }
                }
            }
        }
        return clon;
    }

    /**
     * @param detalle
     * @return
     */
    @Override
    public CatPredioEdificacionProp registrarEdificacionProp(CatPredioEdificacionProp detalle) {
        CatPredioEdificacionProp det = null;
        try {
            if (detalle != null) {
                det = (CatPredioEdificacionProp) manager.persist(detalle);
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "registrarPredio", e);
        }
        return det;
    }

    /**
     * @param detalle
     * @param edificacion
     * @param prop
     * @param save
     * @return
     */
    @Override
    public CatPredioEdificacionProp clonarEdificacionProp(CatPredioEdificacionProp detalle, CatPredioEdificacion edificacion, CatEdfProp prop, boolean save) {
        try {
            CatPredioEdificacionProp clon = new CatPredioEdificacionProp();
            BeanUtils.copyProperties(detalle, clon, new String[]{"extras"});
            clon.setId(null);
            clon.setEdificacion(edificacion);
            clon.setProp(prop);
            if (detalle.getEdificacion().getExtras() != null) {
                clon.getEdificacion().setExtras(detalle.getEdificacion().getExtras());
            }
            if (save) {
                clon = registrarEdificacionProp(clon);
            }
            return clon;
        } catch (BeansException be) {
            LOG.log(Level.SEVERE, "Error al clonar edificacion", be);
        }
        return null;
    }

    /**
     * @param predioS4
     * @return
     */
    @Override
    public CatPredioS4 registrarPredioS4(CatPredioS4 predioS4) {
        CatPredioS4 s4 = null;
        try {
            if (predioS4.getPredio() != null) {
                if (predioS4.getPredio().getId() != null) {
                    s4 = manager.persist(predioS4); // RETORNA EL OBJETO PERSISTIDO
                }
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
        return s4;
    }

    /**
     * @param predioS4
     * @param predio
     * @param save
     * @param id
     * @param ignore
     * @return
     */
    @Override
    public CatPredioS4 clonarPredioS4(CatPredioS4 predioS4, CatPredio predio, boolean save, Long id, String... ignore) {
        CatPredioS4 clon = new CatPredioS4();

        BeanUtils.copyProperties(predioS4, clon, ignore);
        clon.setId(id);
        clon.setPredio(predio);
        predio.setCatPredioS4(clon);
        if (save) {
            clon = registrarPredioS4(clon);
        }

        return clon;
    }

    /**
     * @param predioS4
     * @param predio
     * @param accesibilidad
     * @param save
     * @param id
     * @param ignore
     * @return
     */
    @Override
    public CatPredioS4 clonarPredioS4(CatPredioS4 predioS4, CatPredio predio, Collection<CtlgItem> accesibilidad, boolean save, Long id, String... ignore) {
        CatPredioS4 clon = new CatPredioS4();
        System.out.println("Predio " + predio);
        BeanUtils.copyProperties(predioS4, clon, ignore);
        clon.setId(id);
        clon.setPredio(predio);
        predio.setCatPredioS4(clon);
//        if (accesibilidad != null) {
//            for (CtlgItem item : accesibilidad) {
//                item.getCatPredioS4Collection().add(clon);
//            }
//            clon.setAccesibilidadList(accesibilidad);
//        }
        if (save) {
            clon = registrarPredioS4(clon);
        }

        return clon;
    }

    /**
     * @param predioS6
     * @return
     */
    @Override
    public CatPredioS6 registrarPredioS6(CatPredioS6 predioS6) {
        CatPredioS6 s6 = null;
        try {
            s6 = manager.persist(predioS6);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }

        return s6;
    }

    /**
     * @param predioS6
     * @param vias
     * @param instalaciones
     * @return
     */
    @Override
    public CatPredioS6 registrarPredioS6(CatPredioS6 predioS6, Collection<CtlgItem> vias, Collection<CtlgItem> instalaciones) {
        CatPredioS6 s6 = null;
        try {
            if (predioS6 != null) {

//                for (CtlgItem item : vias) {
//                    item.getCatPredioS6Collection().add(s6);
//                }
                s6 = (CatPredioS6) manager.persist(predioS6);

            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "registrarPredio", e);
        }

        return s6;
    }

    /**
     * @param predioS6
     * @param predio
     * @param vias
     * @param instalaciones
     * @param save
     * @param id
     * @param ignore
     * @return
     */
    @Override
    public CatPredioS6 clonarPredioS6(CatPredioS6 predioS6, CatPredio predio, Collection<CtlgItem> vias, Collection<CtlgItem> instalaciones, boolean save, Long id, String... ignore) {

        CatPredioS6 clon = new CatPredioS6();
        BeanUtils.copyProperties(predioS6, clon, ignore);
        clon.setId(id);

        clon.setPredio(predio);
        predio.setCatPredioS6(predioS6);
//        for (CtlgItem item : vias) {
//            item.getCatPredioS6Collection().add(clon);
//        }
//        for (CtlgItem item : instalaciones) {
//            item.getCatPredioS6CollectionInstalaciones().add(clon);
//        }
        clon.setCtlgItemCollection(vias);
        clon.setCtlgItemCollectionInstalacionEspecial(instalaciones);
        if (save) {
            clon = registrarPredioS6(clon);
        }

        return clon;
    }

    /**
     * @param predioS6
     * @param predio
     * @param vias
     * @param instalaciones
     * @param usos
     * @param save
     * @param id
     * @param ignore
     * @return
     */
    @Override
    public CatPredioS6 clonarPredioS6(CatPredioS6 predioS6, CatPredio predio, Collection<CtlgItem> vias, Collection<CtlgItem> instalaciones, List<CatPredioS6Uso> usos, boolean save, Long id, String... ignore) {
        CatPredioS6 clon = new CatPredioS6();
        BeanUtils.copyProperties(predioS6, clon, ignore);
        clon.setId(null);

        clon.setPredio(predio);
        predio.setCatPredioS6(clon);
        if (predioS6.getUsosList() != null) {
            clon.setUsosList(new ArrayList<>());
            for (CtlgItem item : predioS6.getUsosList()) {
                clon.getUsosList().add(item);
            }
        }

        clon.setCtlgItemCollection(vias);
        clon.setCtlgItemCollectionInstalacionEspecial(instalaciones);
        if (save) {
            clon.setId(null);
            clon = registrarPredioS6(clon);
        }
        return clon;
    }
    // "C:\Users\AngelNavarro-Org\Documents\Proyectos\Ibarra\New folder\ibarra-sgm\origamigt_catastro\src\main\java\com\origami\catastro\services\impl\ProcesoEJB.java"

    /**
     * @param propietario
     * @param predio
     * @return
     */
    @Override
    public CatPredioPropietario clonarPropietario(CatPredioPropietario propietario, CatPredio predio) {
        CatPredioPropietario clon = new CatPredioPropietario();
        BeanUtils.copyProperties(propietario, clon);
        clon.setId(null);
        clon.setPredio(predio);
        try {
            clon = (CatPredioPropietario) manager.persist(clon);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "registrarPredio", e);
        }

        return clon;
    }

    /**
     * @param old
     * @param predio
     * @return
     */
    @Override
    public Collection<FotoPredio> cambiarPredio(CatPredio old, CatPredio predio) {
        String[] param = {"idPredio"};
        Object[] value = {old.getId()};
        Collection<FotoPredio> photos = manager.findAll(Querys.getFotosByPredio, param, value);
        Collection<FotoPredio> fotos = new ArrayList<>();
        for (FotoPredio ft : photos) {
            FotoPredio clon = new FotoPredio();
            clon.setContentType(ft.getContentType());
            clon.setDescripcion(ft.getDescripcion());
            clon.setFileOid(ft.getFileOid());
            clon.setSisEnabled(true);
            clon.setEdificacion(ft.getEdificacion());
            clon.setBloque(ft.getBloque());
            clon.setIdPredio(predio.getId());
            clon.setCodPredio(Long.parseLong(predio.getNumPredio().toString()));
            clon.setNombre(predio.getNumPredio().toString());
            clon = manager.persist(clon);
            fotos.add(clon);
        }
        return fotos;
    }

    /**
     * @param predio
     * @param codProv
     * @param ingnore
     * @return
     */
    @Override
    public CatPredio clonarPredio(CatPredio predio, Short codProv, String[] ingnore) {

        CatPredio nuevo = new CatPredio();
        BeanUtils.copyProperties(predio, nuevo, ingnore);

        nuevo.setId(null);
        nuevo.setProvincia(codProv);
        nuevo.setPredialant(predio.getClaveCat());

        nuevo.setEstado(EstadosPredio.TEMPORAL);
        nuevo.setPredioRaiz(BigInteger.valueOf(predio.getId()));
        nuevo = this.registrarPredio(nuevo);

        for (CatEscritura escritura : predio.getCatEscrituraCollection()) {
            clonarEscrituras(escritura, nuevo, null, null);
        }

        CatPredioS4 predioS4 = catas.getPredioS4ByPredio(predio);
        if (predioS4 != null) {
            this.clonarPredioS4(predioS4, nuevo, null, true, null);
        }
        CatPredioS6 predioS6 = catas.getPredioS6ByPredio(predio);
        if (predioS6 != null) {
            List<CatPredioS6Uso> usos = manager.nativeQuery(DefineQuerys.getUsos, new Object[]{predioS6.getId()}, CatPredioS6Uso.class);
            this.clonarPredioS6(predioS6, nuevo, predio.getCatPredioS6().getCtlgItemCollection(), predio.getCatPredioS6().getCtlgItemCollectionInstalacionEspecial(), usos, true, null);
        }
        String[] param = {"idEdificacion"};
        Object[] values = new Object[2];
        Collection<CatPredioEdificacionProp> detallesEdificacion;
        Collection<CatPredioEdificacion> edificacionesActuales = manager.findAll(Querys.edificacionesByPredio, new String[]{"idPredio"}, new Object[]{predio.getId()});
        CatPredioEdificacion edificacion;
        short numeroEdificacion = (short) 1;
        if (edificacionesActuales != null) {
            for (CatPredioEdificacion cpe : edificacionesActuales) {
                edificacion = this.clonarEdificacion(cpe, nuevo, numeroEdificacion++, true);
                values[0] = cpe.getId();
                detallesEdificacion = manager.findAll(Querys.getDetallesEdificacion, param, values);
                String[] param1 = {"idEdificacion", "idProp"};
                Object[] values1 = new Object[2];
                if (detallesEdificacion != null) {
                    for (CatPredioEdificacionProp det : detallesEdificacion) {
                        values1[0] = cpe.getId();
                        values1[1] = det.getId();
                        CatEdfProp prop = (CatEdfProp) manager.find(Querys.getProps, param1, values1);
                        if (prop != null) {
                            this.clonarEdificacionProp(det, edificacion, prop, true);
                        }

                    }
                }
            }
        }

        Collection<CatPredioPropietario> duenos = predio.getCatPredioPropietarioCollection();
        if (duenos != null) {
            for (CatPredioPropietario cpp : duenos) {
                this.clonarPropietario(cpp, nuevo);
            }
        }

        this.cambiarPredio(predio, nuevo);

        return nuevo;
    }

    /**
     * @param px
     * @return
     */
    @Override
    public String claveCatastral(CatPredio px) {
        return Utils.claveCatastral(px);
    }

    /**
     * @param px
     * @return
     */
    public String claveCatastralAnt(CatPredio px) {
//        return Utils.getPredialant(px);
        return px.getClaveCat();
    }

    /**
     * @return
     */
    @Override
    public BigInteger generarNumPredio() {
        try {

            Object sequence = manager.find(Querys.getMaxCatPredio);
            BigInteger l;
            if (sequence == null) {
                return new BigInteger("1");
            } else {
                l = (BigInteger) sequence;
                l = l.add(new BigInteger("1"));
                return l;
            }

        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
        return null;
    }

    /**
     * @param predioRaiz
     * @param predioResultante
     */
    @Override
    public void saveEdificacionesPredio(CatPredio predioRaiz, CatPredio predioResultante) {
        try {
            String[] param1 = {"idEdificacion", "idProp"};
            String[] param = {"idEdificacion"};
            Collection<CatPredioEdificacion> edificacionesActuales = catas.getEdificaciones(predioRaiz);
            Collection<CatPredioEdificacionProp> detallesEdificacion;
            CatPredioEdificacion edificacion;
            Object[] values = new Object[2];
            Object[] values1 = new Object[2];
            short numeroEdificacion = (short) 1;

            for (CatPredioEdificacion cpe : edificacionesActuales) {
                edificacion = this.clonarEdificacion(cpe, predioResultante, numeroEdificacion++, true);
                //values[0] = predioRaiz.getId();
                values[0] = cpe.getId();
                values1[0] = cpe.getId();
                detallesEdificacion = manager.findAllEntCopy(Querys.getDetallesEdificacion, param, values);
                if (detallesEdificacion != null && !detallesEdificacion.isEmpty()) {
                    for (CatPredioEdificacionProp det : detallesEdificacion) {
                        values1[1] = det.getId();
                        CatEdfProp prop = (CatEdfProp) manager.find(Querys.getProps, param1, values1);
                        this.clonarEdificacionProp(det, edificacion, prop, true);
                        // this.clonarEdificacionProp(det, edificacion, true);
                    }
                }
            }

        } catch (Exception e) {
            LOG.log(Level.SEVERE, "saveEdificacionesPredio", e);
        }

    }

    /**
     * @param predioRaiz
     * @param predioResultante
     */
    @Override
    public void saveFotosPredio(CatPredio predioRaiz, CatPredio predioResultante) {
        try {
            List<FotoPredio> fotos;
            fotos = manager.findAll(Querys.getFotosIdPredio, new String[]{"predio"}, new Object[]{predioRaiz.getId()});
            if (fotos != null) {
                for (FotoPredio fp : fotos) {
                    fotoBean.setNombre(fp.getNombre());
                    fotoBean.setPredioId(predioResultante.getNumPredio().longValue());
                    fotoBean.setIdPredio(predioResultante.getId());
                    fotoBean.setContentType(fp.getContentType());
                    fotoBean.setFileId(fp.getFileOid());
                    fotoBean.saveFoto();
                }
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "saveFotosPredio", e);
        }

    }

    /**
     * @param actualizado
     * @param propertyIgnores
     * @return
     */
    @Override
    public CatPredio asentarCambiosData(CatPredio actualizado, String[] propertyIgnores) {
        if (actualizado == null) {
            return null;
        }
        CatPredio old = null;
        try {
            // SOLO INGRESA CUANDO ESTA CREADA LA COPIA TEMPORAL.
            System.out.println("actualizado.getClaveCat() " + actualizado.getClaveCat());
            if (actualizado.getClaveCat().startsWith("99")) {
                old = catas.getPredioId(actualizado.getPredioRaiz().longValue());
                if (old == null) {
                    return null;
                }
                System.out.println("old " + old);
                String claveOld = old.getClaveCat();
                // ELIMINAMOS LOS PROPIETARIOS ANTERIORES
                if (Utils.isNotEmpty(old.getCatPredioPropietarioCollection())) {
                    manager.deleteList(old.getCatPredioPropietarioCollection());
                }
                // ELIMINAMOS LAS EDIFICACIONES ANTERIORES
                if (Utils.isNotEmpty(old.getCatPredioEdificacionCollection())) {
                    manager.deleteList(old.getCatPredioEdificacionCollection());
                }
                if (propertyIgnores == null) {
                    BeanUtils.copyProperties(actualizado, old);
                } else {
                    BeanUtils.copyProperties(actualizado, old, propertyIgnores);
                }
                actualizado.setCatPredioEdificacionCollection(null);
                actualizado.setCatPredioPropietarioCollection(null);

                old.setId(actualizado.getPredioRaiz().longValue());
                old.setClaveCat(claveOld);
                old.setEstado(EstadosPredio.ACTIVO);
                old.setCatPredioS4(null);
                old.setCatPredioS6(null);
                if (Utils.isNotEmpty(old.getCatPredioEdificacionCollection())) {
                    for (CatPredioEdificacion cpe : old.getCatPredioEdificacionCollection()) {
                        cpe.setPredio(old);
                    }
                }
                if (Utils.isNotEmpty(old.getCatPredioPropietarioCollection())) {
                    for (CatPredioPropietario cpp : old.getCatPredioPropietarioCollection()) {
                        cpp.setPredio(old);
                    }
                }
                manager.update(old);

                CatPredioS4 predioS4Update = catas.getPredioS4ByPredio(actualizado);
                CatPredioS4 predioS4Old = catas.getPredioS4ByPredio(old);
                Collection<CtlgItem> accesibilidadListOld = null;
                if (predioS4Old != null) {
//                    accesibilidadListOld = predioS4Old.getAccesibilidadList();
                }

                if (predioS4Update != null) {
                    String[] propertiesIgnoresS4 = new String[]{"accesibilidadList"};
                    if (predioS4Old != null) {
                        Long id = predioS4Old.getId();
                        BeanUtils.copyProperties(predioS4Update, predioS4Old, propertiesIgnoresS4);
                        predioS4Old.setId(id);
                        predioS4Old.setPredio(old);
                        old.setCatPredioS4(predioS4Old);
//                        Collection<CtlgItem> accesibilidadList = predioS4Update.getAccesibilidadList();

                        if (accesibilidadListOld != null) {
                            manager.executeNativeQuery(DefineQuerys.deleteAccesibilidad, new Object[]{id});
                        }
//                        if (accesibilidadList != null) {
//                            manager.executeNativeQuery(DefineQuerys.updateAccesibilidad, new Object[]{id, predioS4Update.getId()});
//                        }
                        manager.persist(predioS4Old);
                    }
                }

                CatPredioS6 predioS6Update = catas.getPredioS6ByPredio(actualizado);
                CatPredioS6 predioS6Old = catas.getPredioS6ByPredio(old);
                if (predioS6Update != null) {
                    String[] propertiesIgnoresS6 = new String[]{"ctlgItemCollection", "ctlgItemCollectionInstalacionEspecial", "extras"};
                    if (predioS6Old != null) {
                        Collection<CtlgItem> viasOld = predioS6Old.getCtlgItemCollection();
                        Collection<CtlgItem> installOld = predioS6Old.getCtlgItemCollectionInstalacionEspecial();
                        Long id = predioS6Old.getId();
                        predioS6Update = catas.getPredioS6ByPredio(actualizado);
                        BeanUtils.copyProperties(predioS6Update, predioS6Old, propertiesIgnoresS6);
                        predioS6Old.setId(id);
                        predioS6Old.setPredio(old);
                        old.setCatPredioS6(predioS6Old);
                        predioS6Old.setAbastEnergia(predioS6Update.getAbastEnergia());
                        predioS6Old.setCercaniaPoblado(predioS6Update.getCercaniaPoblado());
                        predioS6Old.setDisponiblidadRiego(predioS6Update.getDisponiblidadRiego());
                        predioS6Old.setMetodoRiego(predioS6Update.getMetodoRiego());
                        Collection<CtlgItem> vias = predioS6Update.getCtlgItemCollection();
                        if (viasOld != null) {
                            manager.executeNativeQuery(DefineQuerys.deleteVias, new Object[]{id});
                        }
                        if (vias != null) {
                            manager.executeNativeQuery(DefineQuerys.updateVias, new Object[]{id, predioS6Update.getId()});
                        }
                        Collection<CtlgItem> instalaciones = predioS6Update.getCtlgItemCollectionInstalacionEspecial();
                        if (installOld != null) {
                            manager.executeNativeQuery(DefineQuerys.deleteInstalaciones, new Object[]{id});
                        }
                        if (instalaciones != null) {
                            manager.executeNativeQuery(DefineQuerys.updateInstalaciones, new Object[]{id, predioS6Update.getId()});
                        }
                        manager.persist(predioS6Old);
                    }
                }

                for (CatEscritura esc : actualizado.getCatEscrituraCollection()) {
                    esc.setPredio(old);
                    manager.persist(esc);
                }
            } else {
                return null;
            }
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage(), e);
//            return null;
        }
        return old;
    }

    /**
     * @param actualizado
     */
    @Override
    public void prepararUsosPredio(CatPredio actualizado) {

        CatPredio old = catas.getPredioId(actualizado.getPredioRaiz().longValue());

        CatPredioS6 predioS6Update = catas.getPredioS6ByPredio(actualizado);
        CatPredioS6 predioS6Old = catas.getPredioS6ByPredio(old);
        if (predioS6Old != null) {
            List<CatPredioS6Uso> usosOld = manager.nativeQuery(DefineQuerys.getUsos, new Object[]{predioS6Old.getId()}, CatPredioS6Uso.class);
            if (usosOld != null) {
                manager.executeNativeQuery(DefineQuerys.deleteUsos, new Object[]{predioS6Old.getId()});
            }
        }
        if (predioS6Update != null) {
            List<CatPredioS6Uso> usosUpdate = manager.nativeQuery(DefineQuerys.getUsos, new Object[]{predioS6Update.getId()}, CatPredioS6Uso.class);
            if (usosUpdate != null) {
                for (CatPredioS6Uso u : usosUpdate) {
                    if (predioS6Old != null) {
                        manager.executeNativeQuery(DefineQuerys.insertUso, new Object[]{predioS6Old.getId(), u.getCtlg()});
                    }
                }
                manager.executeNativeQuery(DefineQuerys.deleteUsos, new Object[]{predioS6Update.getId()});
            }
        }
        if (old.getCatEscrituraCollection() != null) {
            manager.executeNativeQuery(DefineQuerys.deleteEscritura, new Object[]{old.getId()});
        }

    }

    /**
     * @param predio
     * @param actualizado
     * @return
     */
    @Override
    public CatPredio asentarCambiosConstruccion(CatPredio predio, CatPredio actualizado) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    /**
     * @param alicuota
     * @param predio
     * @param save
     * @param id
     * @param ignore
     * @return
     */
    @Override
    public CatPredioAlicuotaComponente clonarAlicuotaComponente(CatPredioAlicuotaComponente alicuota, CatPredio predio, boolean save, Long id, String... ignore) {
        return null;
    }

    /**
     * @param alicuota
     * @return
     */
    @Override
    public CatPredioAlicuotaComponente registrarAlicuotaComponente(CatPredioAlicuotaComponente alicuota) {
        CatPredioAlicuotaComponente comp = null;
        try {
            comp = (CatPredioAlicuotaComponente) manager.persist(alicuota); // RETORNA EL OBJETO PERSISTIDO
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }

        return comp;
    }

    /**
     * @param predio
     * @return
     */
    @Override
    public String generarClaveCatastral(CatPredio predio) {
        String clave = predio.getClaveCat();
        String a = clave.substring(2, clave.length());
        a = String.format("%02d", predio.getProvincia()) + a;
        return a;
    }

    /**
     * @param predio
     * @return
     */
    @Override
    public boolean eliminarPredioCompleto(CatPredio predio) {

        return true;
    }

    /**
     * Realiza la Creqcion de los nuevos predios en el alfanumerico
     *
     * @param predio     Predio matriz en proceso de division
     * @param geoPredios Predios Divididos
     * @return Lista de nuevas claves Creadas.
     */
    @Override
    public List<CatPredio> dividirPredios(CatPredio predio, List<GeoPrediosDivididos> geoPredios, boolean ordenarNumeracion) {
        try {
            predio.setCatPredioS6(null);
            predio.setCatPredioS4(null);
            predio.setCatPredioPropietarioCollection(null);
            predio.setCatPredioEdificacionCollection(null);
            predio.setAlicuotaComponentes(null);
            predio = this.inicializeForeingkey(predio);
            List<CatPredio> predios = new ArrayList<>();
            BigInteger numPredio = generarNumPredio();
            Integer ultimo = catas.getSolarMaxPredio(predio);
            ultimo++;
            if (ordenarNumeracion) {
                Collections.sort(geoPredios, Comparator.comparing(GeoPrediosDivididos::getNumeracion));
            } else {
                Collections.sort(geoPredios);
            }
            System.out.println("geoPredios " + geoPredios);
            String[] ignoresProperties = new String[]{"catPredioS4", "catPredioS6", "catPredioPropietarioCollection", "ordenDetEspecialCollection", "catPredioEdificacionCollection"};

            for (GeoPrediosDivididos geoPredio : geoPredios) {
                try {
                    CatPredio nuevo = clonarPredioDiv(predio, geoPredio, ultimo.shortValue(), numPredio, ignoresProperties);
                    predios.add(nuevo);
                    ultimo++;
                    numPredio = numPredio.add(BigInteger.ONE);
                    geoPredio.setCodigoNuevo(nuevo.getClaveCat());
                    geoPredio.setPredio(nuevo.getId());
                    System.out.println("//// >>> GID PREDIO " + geoPredio.getGid() + " PROCESADO " + geoPredio.getCodigoNuevo() + " " + geoPredio.getNumeracion() + " id Predio " + nuevo.getId());
                    this.manager.update(geoPredio);
                } catch (BeansException be) {
                    LOG.log(Level.SEVERE, "Generar divissiones", be);
                    throw new RuntimeException(be);
                }

            }
            return predios;
        } catch (GeoProcesosException e) {
            LOG.log(Level.SEVERE, null, e);
            throw new GeoProcesosException("dividirPredios " + e);
        }
    }

    /**
     * Clona los datos de la ficha de la cual se divide
     *
     * @param predio    Predio Matriz
     * @param geoPredio
     * @param codigo    Numeracion de solar nueva
     * @param numPredio numero de predio
     * @param ingnore   Atributos que no seran clonados
     * @return CatPredio nuevo
     */
    private CatPredio clonarPredioDiv(CatPredio predio, GeoPrediosDivididos geoPredio, Short codigo, BigInteger numPredio, String[] ingnore) {

        CatPredio nuevo = null;
        try {
            PredioAllService geo = geoPredio.getPoly();
            if (geoPredio.getPoly() == null) {
                geo = dataBaseIb.getDatosGraficosPredio(geoPredio.getGid(), Arrays.asList("*"));
            }
            nuevo = new CatPredio();
            Short numer = null;
            if (geoPredio.getCodigoNuevo() != null) {
                numer = Short.valueOf(geoPredio.getCodigoNuevo());
                if (numer == 0) {
                    numer = null;
                }
            }
            Integer ultimo = null;
            if (geoPredio.getCodigoNuevo() != null) {
                System.out.println(nuevo.getProvincia() + ":" + nuevo.getCanton() + ":"
                        + nuevo.getParroquia() + ":" + nuevo.getZona() + ":" + nuevo.getSector() + ":" + nuevo.getMz());
                ultimo = catas.getSolarMaxPredio(nuevo);
                ultimo++;

                if (ultimo >= geoPredio.getNumeracion()) {

                } else {
                    ultimo = geoPredio.getNumeracion().intValue();
                }
                nuevo.setSolar(ultimo.shortValue());
                nuevo.setLote(ultimo.shortValue());
            } else {
                ultimo = codigo.intValue();
            }
            BigDecimal areaLote = BigDecimal.ZERO;
            if (predio.getTipoPredio().equalsIgnoreCase("R")) {
                nuevo.setAreaSolar(geoPredio.getArea().divide(BigDecimal.valueOf(10000.00)));
                areaLote = geoPredio.getArea().divide(BigDecimal.valueOf(10000.00));

            } else {
                nuevo.setAreaSolar(geoPredio.getArea());
                areaLote = geoPredio.getArea();
            }
            BigInteger idPredio = null;
            try {
                idPredio = (BigInteger) manager.getNativeQuery("SELECT sgm_app.clonar_datos_predio(?, ?, ?, ?, ?, ?, ?);",
                        new Object[]{geoPredio.getArea(), areaLote, ((numer != null) ? numer : predio.getMz()), ultimo.shortValue(), numPredio.longValue(), user.getUserId(), predio.getId()});
            } catch (Exception e) {
                throw new GeoProcesosException(e.getMessage());
            }
            nuevo = this.manager.find(CatPredio.class, idPredio.longValue());
            nuevo.setClaveCat(nuevo.getCodigoPredial());
            nuevo.setPredialant(nuevo.getClaveCat());
            if (nuevo.getCatPredioS4() != null) {
                nuevo.getCatPredioS4().setFrente1(geo.getFrente());
                calcularFondoRelativo(nuevo, nuevo.getCatPredioS4());
            }
            this.manager.persist(nuevo);
            System.out.println("Modificar todo esto.... clonarPredioDiv");
            if (nuevo.getTipoPredio().contains("U")) {
                try {
                    this.procesosService.verificarEjeValorGidPredioTx(predio, nuevo, geoPredio.getGid(), geo);
                } catch (GeoProcesosException gpe) {
                    com.origami.common.util.JsfUtil.addErrorMessage("Error.", gpe.getMessage());
                    return null;
                }
            } else {
                // VERIFICACION DE CALIDAD DEL SUELO RURAL
                // REGISTRA LAS CALIDADES SUELO ENCONTRADAS EN EL PREDIO
                if (procesosService.getActivarCalidadSueloRural()) {
                    CtlgItem get = null;
                    if (Utils.isNotEmpty(predio.getCatPredioClasificRuralCollection())) {
                        get = predio.getCatPredioClasificRuralCollection().get(0).getUsoPredio();
                    }
//                    this.procesosService.verificarClasificacionsuelo1(nuevo, geoPredio.getGid(), get);
                    this.procesosService.verificarClasificacionsuelo1(nuevo, geo, get);
                }
            }
            List<BloquePredio> bloques = geo.getBloques();
            if (Utils.isNotEmpty(bloques)) {
                Collection<CatPredioEdificacion> edificacionesActuales = manager.findAll(Querys.edificacionesByPredio, new String[]{"idPredio"}, new Object[]{predio.getId()});
                CatPredioEdificacion edificacion;
                Short numeroEdfOrg = Short.valueOf("1");
                System.out.println("Geo Bloque: " + bloques);
                for (BloquePredio b : bloques) {
                    if (edificacionesActuales != null) {
                        for (CatPredioEdificacion cpe : edificacionesActuales) {
                            // Verificamos que la edificacion se igual a la de tempBloque
                            if (Objects.equals(cpe.getNoEdificacion(), b.getNumBloq())) {
                                cpe.setCatEdificacionPisosDetCollection(null);
                                edificacion = this.clonarEdificacion(cpe, nuevo, numeroEdfOrg, true);
                                if (Utils.isNotEmpty(b.getNiveles())) {
                                    if (Utils.isEmpty(cpe.getCatEdificacionPisosDetCollection())) {
                                        cpe.setCatEdificacionPisosDetCollection(new ArrayList<>());
                                    }
                                    System.out.println("Clonacion de proceso de div Verifivar");
                                    for (Bloques nivel : b.getNiveles()) {
                                        CatEdificacionPisosDet det = new CatEdificacionPisosDet();
                                        det.setEdificacion(edificacion);
                                        det.setArea(nivel.getAreaPiso());
                                        det.setAnio(0);
                                        det.setEstado(EstadosPredio.ACTIVO);
                                        det.setEstructura(Boolean.FALSE);
                                        det.setFecCre(new Date());
                                        det.setPiso(nivel.getOrden());
                                        det.setNivel(this.manager.find(CtlgItem.class, nivel.getId_desc_piso()));
                                        edificacion.getCatEdificacionPisosDetCollection().add(det);
                                    }
                                }
                                // ACTUALIZAMOS EL GEOBLOQUE
                                edificacion.setAreaBloque(b.getAreaBloque());
                                this.manager.persist(edificacion);
                                this.procesosService.getBloqTmpFac().updateClaveYNum(b.getBloCod(), b.getNumBloq(), nuevo.getClaveCat(), numeroEdfOrg);
                            }// fin comparacion bloque iguales.
                        }
                    }
                    numeroEdfOrg++;
                }
            }
            this.cambiarPredio(predio, nuevo);
        } catch (BeansException | NumberFormatException beansException) {
            throw new GeoProcesosException(beansException.getMessage());
        } catch (RuntimeException ex) {
            LOG.log(Level.SEVERE, "", ex);
            throw new GeoProcesosException(ex.getMessage());
        }
        return nuevo;
    }

    public void calcularFondoRelativo(CatPredio nuevo, CatPredioS4 caracteristicas) {
        if ((nuevo.getTipoPredio().equalsIgnoreCase("U") || nuevo.getTipoPredio().contains("U"))
                && !nuevo.getPropiedadHorizontal()) {
            if (caracteristicas == null) {
                return;
            }
            if (caracteristicas.getFrente1() == null) {
                JsfUtil.addInformationMessage("Debe ingresar el frente.", "");
                return;
            }
            if (nuevo.getAreaSolar() == null) {
                return;
            }
            try {
                caracteristicas.setFondo1(nuevo.getAreaSolar().divide(caracteristicas.getFrente1(), RoundingMode.HALF_UP));
            } catch (Exception e) {
                System.out.println("Calcular fondo Relativo " + e.getMessage());
            }
        }
    }

    /**
     * @param predio   Predios seleccionado como principal
     * @param frente   Suma de todos los frentes
     * @param codLote  Ultimo codigo de lote
     * @param poligono Poligono resultante de la fusion
     * @return
     */
    @Override
    public CatPredio clonarPredioFusion(CatPredio predio, BigDecimal frente, Short codLote, PrediosTx poligono, List<CatPredio> predios) {
        try {
            BigDecimal areaTotal = BigDecimal.ZERO;
            PrediosTx polygonData = poligono;
            if (predio.getAreaSolar() != null) {
                areaTotal = predio.getAreaSolar();
            }
            if (poligono.getArea() != null) {
                areaTotal = poligono.getArea();
            }

            CatPredio nuevo = new CatPredio();
            BeanUtils.copyProperties(predio, nuevo, new String[]{"catPredioS4", "catPredioS6", "catPredioPropietarioCollection", "extras",
                    "catPredioEdificacionCollection", "catPredioAvalHistoricos", "catPredioClasificRuralCollection", "catPredioCultivoCollection",
                    "catPredioObraInternaCollection", "alicuotaComponentes"});
            nuevo.setId(null);
            nuevo.setNumPredio(this.generarNumPredio());
            nuevo.setNumeroFicha(nuevo.getNumPredio());
            nuevo.setInstCreacion(new Date());
            if (predio.getTipoPredio().equalsIgnoreCase("R")) {
                nuevo.setAreaSolar(areaTotal.divide(BigDecimal.valueOf(10000)));
            } else {
                nuevo.setAreaSolar(areaTotal);
            }
            nuevo.setSolar(codLote);
            nuevo.setLote(codLote);
            nuevo.setPredialant(predio.getClaveCat());
            nuevo.setPredioRaiz(BigInteger.valueOf(predio.getId()));
            nuevo.setEstado(EstadosPredio.PENDIENTE);

            nuevo = this.registrarPredio(nuevo);

            try {
                this.manager.getNativeQuery("select geodata.\"analizarBloqueEnPredio\"(?1,?2,?3)", new Object[]{polygonData.getGid(), nuevo.getClaveCat(), this.user.getName_user()});
            } catch (Exception e) {
                System.out.println("Error al procesar bloues " + e.getMessage());
            }
            if (nuevo.getTipoPredio().equalsIgnoreCase("U")) {
                try {
                    this.procesosService.verificarEjeValorGidPredioTx(predio, nuevo, polygonData.getGid().intValue(), null);
                } catch (GeoProcesosException gpe) {
                    com.origami.common.util.JsfUtil.addErrorMessage("Error.", gpe.getMessage());
                    return null;
                }
            } else {
                // VERIFICACION DE CALIDAD DEL SUELO RURAL
                // REGISTRA LAS CALIDADES SUELO ENCONTRADAS EN EL PREDIO
                if (procesosService.getActivarCalidadSueloRural()) {
                    try {
                        this.procesosService.verificarClasificacionsuelo(nuevo, polygonData.getGid().intValue(), predio.getCatPredioClasificRuralCollection());
                    } catch (GeoProcesosException gpe) {
                        com.origami.common.util.JsfUtil.addErrorMessage("Error.", gpe.getMessage());
                        return null;
                    }
                }
            }
            CatPredioS4 predioS4 = catas.getPredioS4ByPredio(predio);
            if (predioS4 != null) {
                CatPredioS4 clonarPredioS4 = this.clonarPredioS4(predioS4, nuevo, null, true, null);
                clonarPredioS4.setAreaGraficaLote(polygonData.getArea());
                clonarPredioS4.setFrente1(frente);
                calcularFondoRelativo(nuevo, clonarPredioS4);
                manager.persist(clonarPredioS4);
            }
            CatPredioS6 predioS6 = catas.getPredioS6ByPredio(predio);
            if (predioS6 != null) {
//                List<CatPredioS6Uso> usos = manager.nativeQuery(DefineQuerys.getUsos, new Object[]{predioS6.getId()}, CatPredioS6Uso.class);
                this.clonarPredioS6(predioS6, nuevo, predio.getCatPredioS6().getCtlgItemCollection(), predio.getCatPredioS6().getCtlgItemCollectionInstalacionEspecial(), null, true, null);
            }
            String[] param = {"idEdificacion"};
            Object[] values = new Object[2];
            Collection<CatPredioEdificacionProp> detallesEdificacion;
            Collection<CatPredioEdificacion> edificacionesActuales = manager.findAll(Querys.edificacionesByPredio, new String[]{"idPredio"}, new Object[]{predio.getId()});
            CatPredioEdificacion edificacion;
            short numeroEdificacion = (short) 1;
            if (edificacionesActuales != null) {
                for (CatPredioEdificacion cpe : edificacionesActuales) {
                    edificacion = this.clonarEdificacion(cpe, nuevo, numeroEdificacion++, true);
                    if (cpe.getCatEdificacionPisosDetCollection() != null) {
                        for (CatEdificacionPisosDet nivel : cpe.getCatEdificacionPisosDetCollection()) {
                            CatEdificacionPisosDet det = new CatEdificacionPisosDet();
                            det.setEdificacion(edificacion);
                            det.setArea(nivel.getArea());
                            det.setAnio(0);
                            det.setEstado(EstadosPredio.ACTIVO);
                            det.setEstructura(Boolean.FALSE);
                            det.setFecCre(new Date());
                            det.setPiso(nivel.getPiso());
                            det.setNivel(nivel.getNivel());
                            edificacion.getCatEdificacionPisosDetCollection().add(det);
                            this.manager.persist(edificacion);
                        }
                    }
                }
            }
            values = new Object[2];
            for (CatPredio cp : predios) {
                if (cp.getId() != predio.getId()) {
                    Collection<CatPredioEdificacion> edificacionesNuevas = manager.findAll(Querys.edificacionesByPredio, new String[]{"idPredio"}, new Object[]{cp.getId()});
                    if (edificacionesNuevas != null) {
                        for (CatPredioEdificacion cpe : edificacionesNuevas) {
                            edificacion = this.clonarEdificacion(cpe, nuevo, numeroEdificacion++, true);
                            values[0] = cpe.getId();
                            detallesEdificacion = manager.findAllEntCopy(Querys.getDetallesEdificacion, param, values);
                            String[] param1 = {"idEdificacion", "idProp"};
                            Object[] values1 = new Object[2];
                            for (CatPredioEdificacionProp det : detallesEdificacion) {
                                values1[0] = cpe.getId();
                                values1[1] = det.getId();
                                CatEdfProp prop = manager.find(CatEdfProp.class, det.getProp().getId());
                                if (prop != null) {
                                    this.clonarEdificacionProp(det, edificacion, prop, true);
                                }
                            }
                            if (cpe.getCatEdificacionPisosDetCollection() != null) {
                                for (CatEdificacionPisosDet nivel : cpe.getCatEdificacionPisosDetCollection()) {
                                    CatEdificacionPisosDet det = new CatEdificacionPisosDet();
                                    det.setEdificacion(edificacion);
                                    det.setArea(nivel.getArea());
                                    det.setAnio(0);
                                    det.setEstado(EstadosPredio.ACTIVO);
                                    det.setEstructura(Boolean.FALSE);
                                    det.setFecCre(new Date());
                                    det.setPiso(nivel.getPiso());
                                    det.setNivel(nivel.getNivel());
                                    edificacion.getCatEdificacionPisosDetCollection().add(det);
                                    this.manager.persist(edificacion);
                                }
                            }
                        }
                    }
                }
            }
            Collection<CatPredioPropietario> duenos = predio.getCatPredioPropietarioCollection();
            if (duenos != null) {
                for (CatPredioPropietario cpp : duenos) {
                    cpp.setCatEscrituraPropietarioList(null);
                    this.clonarPropietario(cpp, nuevo);
                }
            }
            predios.add(predio);
            for (CatPredio pp : predios) {
                this.cambiarPredio(pp, nuevo);
                this.savePredioFusionDivision(pp, nuevo, "FUSION");
                pp.setEstado("H");
                pp.setCatPredioClasificRuralCollection(null);
                manager.persist(pp);
            }
            return nuevo;
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "", e);
            throw new GeoProcesosException(e.getMessage());
        }
    }

    private void savePredioFusionDivision(CatPredio predioRaiz, CatPredio predioResultante, String tipo) {
        try {
            if (predioRaiz != null) {
                CatPredioFusionDivision pdf = new CatPredioFusionDivision();
                pdf.setPredioRaiz(predioRaiz);
                pdf.setPredioResultante(predioResultante);
                pdf.setTipo(getTipoFraccionPredio(tipo));
                pdf.setEstado(Boolean.TRUE);
                manager.persist(pdf);
            }

        } catch (Exception e) {
            LOG.log(Level.SEVERE, "savePredioFusionDivision", e);
        }
    }

    private CtlgItem getTipoFraccionPredio(String tipo) {
        try {
            return (CtlgItem) manager.find(Querys.getCtlgItemByCatalogoValor, new String[]{"catalogo", "valor"}, new Object[]{"predio.fusion_division", tipo});
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "getTipoFraccionPredio", e);
        }
        return null;
    }

    /**
     * @param detalle
     * @return
     */
    @Override
    public HistoricoTramiteDet updateDetalle(HistoricoTramiteDet detalle) {
        try {
            detalle = (HistoricoTramiteDet) manager.persist(detalle); // RETORNA EL OBJETO PERSISTIDO
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
        return detalle;
    }

    /**
     * @param escritura
     * @param predio
     * @param catEscrituraPropietarioList
     * @param id
     * @param ignore
     * @return
     */
    @Override
    public CatEscritura clonarEscrituras(CatEscritura escritura, CatPredio predio, List<CatEscrituraPropietario> catEscrituraPropietarioList, Long id, String... ignore) {
        CatEscritura clon = new CatEscritura();
        if (escritura != null) {
            BeanUtils.copyProperties(escritura, clon, ignore);
            clon.setIdEscritura(id);
            clon.setPredio(predio);

            clon = registrarEscritura(clon);

            return clon;
        }
        return null;
    }

    /**
     * @param escritura
     * @return
     */
    @Override
    public CatEscritura registrarEscritura(CatEscritura escritura) {
        CatEscritura e = null;
        try {
            e = (CatEscritura) manager.persist(escritura); // RETORNA EL OBJETO PERSISTIDO
        } catch (Exception ex) {
            LOG.log(Level.SEVERE, null, ex);
        }
        return e;
    }

    /**
     * @param ep
     * @return
     */
    public CatEscrituraPropietario registrarEscrituraPropietario(CatEscrituraPropietario ep) {
        CatEscrituraPropietario eps = null;
        try {
            eps = (CatEscrituraPropietario) manager.persist(ep); // RETORNA EL OBJETO PERSISTIDO
//            sess.flush();
        } catch (Exception ex) {
            LOG.log(Level.SEVERE, null, ex);
        }
        return eps;
    }

    /**
     * @param idTramite
     * @param nameUser
     * @param observaciones
     * @param taskName
     * @param idPredio
     * @return
     */
    @Override
    public Observaciones guardarObservaciones(Long idTramite, String nameUser, String observaciones, String taskName, Long idPredio) {
        try {
            if (observaciones != null) {
                String temp = observaciones.replaceAll(" ", "");
                if (temp.equals("")) {
                    return null;
                }
            }
            Observaciones obs = new Observaciones();
            obs.setEstado(true);
            obs.setFecCre(new Date());
            obs.setTarea(taskName);
            obs.setIdTramite(new HistoricoTramites(idTramite));
            obs.setUserCre(nameUser);
            obs.setObservacion(observaciones);
            obs = (Observaciones) manager.persist(obs);
            if (idPredio != null) {
                obs.setIdProceso(BigInteger.valueOf(idPredio));
            }
            return obs;
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
            return null;
        }
    }

    private <T> T inicializeForeingkey(T obj) {
       return obj;
    }

}
