/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.services.ejbs.catastro;

import com.origami.catastro.extras.entities.ibarra.RestricionPredio;
import com.origami.catastro.extras.geotx.model.ModelPhs;
import com.origami.catastro.services.impl.ServiceDataBaseIb;
import com.origami.censocat.restful.JsonUtils;
import com.origami.common.util.Utils;
import com.origami.entitymanager.Entitymanager;
import com.origami.session.UserSession;
import com.origami.sgm.database.Querys;
import com.origami.sgm.entities.*;
import com.origami.sgm.entities.models.EstadosPredio;
import com.origami.sgm.enums.TipoProceso;
import com.origami.sgm.events.FusionPrediosPost;
import com.origami.sgm.events.ValorarPredioPost;
import com.origami.sgm.services.ejbs.SeqGenManEjb;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import com.origami.sgm.services.interfaces.catastro.FusionDivisionServices;
import jakarta.ejb.Stateless;
import jakarta.enterprise.event.Event;
import jakarta.inject.Inject;
import org.springframework.beans.BeanUtils;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Implementacion {@link FusionDivisionServices}. Service que permite reaizar la
 * clonacion y guardado de los predio fusioados y divididos
 *
 * @author Xndy Sxnchez :v
 */
@Stateless(name = "fusionDivision")
public class FusionDivisionEjb implements FusionDivisionServices {

    /**
     *
     */
    @Inject
    protected Entitymanager manager;

    /**
     *
     */
    @Inject
    protected CatastroServices catas;

    /**
     *
     */
    @Inject
    protected Event<FusionPrediosPost> event;
    /**
     *
     */
    @Inject
    protected ServiceDataBaseIb dataBaseIb;

    @Inject
    private UserSession user;

    /**
     *
     */
    @Inject
    protected Event<ValorarPredioPost> eventValoracion;
    private static final Logger LOG = Logger.getLogger(FusionDivisionEjb.class.getName());

    /**
     * @param predioRaiz
     * @param predioResultante
     * @param tipo
     */
    @Override
    public void savePredioFusionDivision(CatPredio predioRaiz, CatPredio predioResultante, String tipo) {
        try {
            if (predioRaiz != null) {
                CatPredioFusionDivision pdf = new CatPredioFusionDivision();
                pdf.setPredioRaiz(predioRaiz);
                pdf.setPredioResultante(predioResultante);
                pdf.setTipo(this.getTipoFraccionPredio(tipo));
                pdf.setEstado(Boolean.TRUE);
                this.manager.persist(pdf);
            }

        } catch (Exception e) {
            LOG.log(Level.SEVERE, "savePredioFusionDivision", e);
        }

    }

    /**
     * @param tipo
     * @return
     */
    @Override
    public CtlgItem getTipoFraccionPredio(String tipo) {
        try {
            return (CtlgItem) this.manager.find(Querys.getCtlgItemByCatalogoValor, new String[]{"catalogo", "valor"},
                    new Object[]{"predio.fusion_division", tipo});
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "getTipoFraccionPredio", e);
        }
        return null;
    }

    /**
     * @param px
     * @return
     */
    @Override
    public CatPredio registrarPredio(CatPredio px) {
        CatPredio pred = null;
        List<CatPredioPropietario> props = null;
        try {
            if (px != null) {
                try {
                    px.setClaveCat(this.claveCatastral(px));
                    if ((px.getPredialant() == null) || px.getPredialant().isEmpty()) {
                        px.setPredialant(this.claveCatastral(px));
                    }
                } catch (Exception e) {
                }
                props = (List<CatPredioPropietario>) px.getCatPredioPropietarioCollection();
                px.setCatPredioPropietarioCollection(null);
                if (px.getId() == null) {
                    px = (CatPredio) this.manager.persist(px);
                    pred = px;
                } else {
                    this.manager.persist(px);
                }
                if (px.getCatPredioS6() != null) {
                    px.getCatPredioS6().setPredio(pred);
                    px.getCatPredioS6().setId(null);
                    px.setCatPredioS6((CatPredioS6) this.manager.persist(px.getCatPredioS6()));
                } else {
                    px.setCatPredioS6(new CatPredioS6());
                    px.getCatPredioS6().setPredio(pred);
                    px.setCatPredioS6((CatPredioS6) this.manager.persist(px.getCatPredioS6()));
                }
                if (px.getCatPredioS4() != null) {
                    px.getCatPredioS4().setPredio(pred);
                    px.getCatPredioS4().setId(null);
                    px.setCatPredioS4((CatPredioS4) this.manager.persist(px.getCatPredioS4()));
                } else {
                    px.setCatPredioS4(new CatPredioS4());
                    px.getCatPredioS4().setPredio(pred);
                    px.setCatPredioS4((CatPredioS4) this.manager.persist(px.getCatPredioS4()));
                }
                if (props != null) {
                    List<CatPredioPropietario> lp = new ArrayList<>();
                    for (CatPredioPropietario ccp : props) {
                        ccp.setPredio(px);
                        ccp.setCatEscrituraPropietarioList(null);
                        ccp.setId(null);
                        lp.add((CatPredioPropietario) this.manager.persist(ccp));
                    }
                    px.setCatPredioPropietarioCollection(lp);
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

                edf = (CatPredioEdificacion) this.manager.persist(edificacion);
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
    public CatPredioEdificacion clonarEdificacion(CatPredioEdificacion edificacion, CatPredio predio,
                                                  Short nroEdificacion, boolean save) {
        CatPredioEdificacion clon = new CatPredioEdificacion();
        BeanUtils.copyProperties(edificacion, clon);
        clon.setId(null);
        clon.setPredio(predio);
        clon.setNoEdificacion(nroEdificacion);
        if (save) {
            clon = this.registrarEdificacion(clon);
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

                det = (CatPredioEdificacionProp) this.manager.persist(detalle);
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
    public CatPredioEdificacionProp clonarEdificacionProp(CatPredioEdificacionProp detalle,
                                                          CatPredioEdificacion edificacion, CatEdfProp prop, boolean save) {
        CatPredioEdificacionProp clon = new CatPredioEdificacionProp();
        BeanUtils.copyProperties(detalle, clon);
        clon.setId(null);
        clon.setEdificacion(edificacion);
        clon.setProp(prop);
        // prop.getCatPredioEdificacionPropCollection().add(clon);

        if (save) {
            clon = this.registrarEdificacionProp(clon);
        }
        return clon;
    }

    /**
     * @param predioS4
     * @return
     */
    @Override
    public CatPredioS4 registrarPredioS4(CatPredioS4 predioS4) {
        CatPredioS4 s4 = null;
        try {
            if (predioS4 != null) {

                s4 = (CatPredioS4) this.manager.persist(predioS4);
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "registrarPredio", e);
        }

        return s4;
    }

    /**
     * @param predioS4
     * @param predio
     * @param save
     * @return
     */
    @Override
    public CatPredioS4 clonarPredioS4(CatPredioS4 predioS4, CatPredio predio, boolean save) {
        CatPredioS4 clon = new CatPredioS4();

        BeanUtils.copyProperties(predioS4, clon);
        clon.setId(null);
        clon.setPredio(predio);
        predio.setCatPredioS4(clon);
        if (save) {
            clon = this.registrarPredioS4(clon);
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
            if (predioS6 != null) {

                s6 = (CatPredioS6) this.manager.persist(predioS6);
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
     * @return
     */
    @Override
    public CatPredioS6 clonarPredioS6(CatPredioS6 predioS6, CatPredio predio, Collection<CtlgItem> vias,
                                      Collection<CtlgItem> instalaciones, boolean save) {
        CatPredioS6 clon = new CatPredioS6();
        BeanUtils.copyProperties(predioS6, clon);
        clon.setId(null);
        clon.setPredio(predio);
        predio.setCatPredioS6(predioS6);
//        if (vias != null) {
//            for (CtlgItem item : vias) {
//                item.getCatPredioS6Collection().add(clon);
//            }
//        }
//        if (instalaciones != null) {
//            for (CtlgItem item : instalaciones) {
//                item.getCatPredioS6CollectionInstalaciones().add(clon);
//            }
//        }
        clon.setCtlgItemCollection(vias);
        clon.setCtlgItemCollectionInstalacionEspecial(instalaciones);
        if (save) {
            clon = this.registrarPredioS6(clon);
        }

        return clon;
    }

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
            clon = (CatPredioPropietario) this.manager.persist(clon);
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
        Collection<FotoPredio> photos = this.manager.findAll(Querys.getFotosByPredio, param, value);
        Collection<FotoPredio> fotos = new ArrayList<>();
        photos.stream().map((fp) -> {
            FotoPredio clon = new FotoPredio();
            BeanUtils.copyProperties(fp, clon);
            return clon;
        }).map((clon) -> {
            clon.setIdPredio(predio.getId());
            return clon;
        }).map((clon) -> {
            clon.setCodPredio(Long.parseLong(predio.getNumPredio().toString()));
            return clon;
        }).map((clon) -> {
            clon.setNombre(predio.getNumPredio().toString());
            return clon;
        }).map((clon) -> (FotoPredio) this.manager.persist(clon)).forEachOrdered((f) -> {
            fotos.add(f);
        });

        return fotos;
    }

    /**
     * @param predio
     * @param predios
     * @param codLote
     * @param withEvent
     * @return
     */
    @Override
    public CatPredio clonarPredioFusion(CatPredio predio, List<CatPredio> predios, Short codLote, boolean withEvent) {

        List<String> codigosFusionados = new LinkedList<>();
        String claveResultante;
        BigDecimal areaTotal = BigDecimal.ZERO;
        codigosFusionados.add(predio.getClaveCat());
        if (predio.getAreaSolar() != null) {
            areaTotal = predio.getAreaSolar();
        }
        for (CatPredio p : predios) {
            if (p.getAreaSolar() != null) {
                areaTotal = areaTotal.add(p.getAreaSolar());
            }
        }
        CatPredio nuevo = new CatPredio();
        BeanUtils.copyProperties(predio, nuevo,
                new String[]{"catPredioS4", "catPredioS6", "catPredioPropietarioCollection"});
        nuevo.setId(null);
        nuevo.setNumPredio(this.generarNumPredio());
        nuevo.setNumeroFicha(nuevo.getNumPredio());
        nuevo.setInstCreacion(new Date());
        nuevo.setAreaSolar(areaTotal);
        nuevo.setSolar(codLote);
        nuevo.setLote(codLote);
        nuevo.setPredialant(predio.getClaveCat());
        if (withEvent) {
            nuevo.setEstado(EstadosPredio.ACTIVO);
        }
        // AQUI
        nuevo = this.registrarPredio(nuevo);
        claveResultante = nuevo.getClaveCat();
        CatPredioS4 predioS4 = this.catas.getPredioS4ByPredio(predio);
        if (predioS4 != null) {
            this.clonarPredioS4(predioS4, nuevo, true);
        }
        CatPredioS6 predioS6 = this.catas.getPredioS6ByPredio(predio);
        if (predioS6 != null) {
            this.clonarPredioS6(predioS6, nuevo, predio.getCatPredioS6().getCtlgItemCollection(),
                    predio.getCatPredioS6().getCtlgItemCollectionInstalacionEspecial(), true);
        }
        String[] param = {"idEdificacion"};
        Object[] values = new Object[2];
        Collection<CatPredioEdificacionProp> detallesEdificacion;
        Collection<CatPredioEdificacion> edificacionesActuales = this.manager.findAll(Querys.edificacionesByPredio,
                new String[]{"idPredio"}, new Object[]{predio.getId()});
        CatPredioEdificacion edificacion;
        short numeroEdificacion = (short) 1;
        for (CatPredioEdificacion cpe : edificacionesActuales) {
            edificacion = this.clonarEdificacion(cpe, nuevo, numeroEdificacion++, true);
            values[0] = cpe.getId();
            detallesEdificacion = this.manager.findAll(Querys.getDetallesEdificacion, param, values);
            String[] param1 = {"idEdificacion", "idProp"};
            Object[] values1 = new Object[2];
            if (detallesEdificacion != null) {
                for (CatPredioEdificacionProp det : detallesEdificacion) {
                    values1[0] = cpe.getId();
                    values1[1] = det.getId();
                    CatEdfProp prop = (CatEdfProp) this.manager.find(Querys.getProps, param1, values1);
                    if (prop != null) {
                        this.clonarEdificacionProp(det, edificacion, prop, true);
                    }

                }
            }
        }
        for (CatPredio cp : predios) {
            codigosFusionados.add(cp.getClaveCat());
            Collection<CatPredioEdificacion> edificacionesNuevas = this.manager.findAll(Querys.edificacionesByPredio,
                    new String[]{"idPredio"}, new Object[]{cp.getId()});
            for (CatPredioEdificacion cpe : edificacionesNuevas) {
                edificacion = this.clonarEdificacion(cpe, nuevo, numeroEdificacion++, true);
                values[0] = cp.getId();
                values[1] = cpe.getId();
                detallesEdificacion = this.manager.findAllEntCopy(Querys.getDetallesEdificacion, param, values);
                String[] param1 = {"idEdificacion", "idProp"};
                Object[] values1 = new Object[2];
                for (CatPredioEdificacionProp det : detallesEdificacion) {
                    values1[0] = cpe.getId();
                    values1[1] = det.getId();

                    CatEdfProp prop = (CatEdfProp) this.manager.find(Querys.getProps, param1, values1);
                    if (prop != null) {
                        this.clonarEdificacionProp(det, edificacion, prop, true);
                    }
                }
            }
        }
        Collection<CatPredioPropietario> duenos = predio.getCatPredioPropietarioCollection();
        for (CatPredioPropietario cpp : duenos) {
            this.clonarPropietario(cpp, nuevo);
        }
        predios.add(predio);
        for (CatPredio pp : predios) {
            this.cambiarPredio(pp, nuevo);
            this.savePredioFusionDivision(pp, nuevo, "FUSION");
            pp.setEstado(EstadosPredio.HISTORICO);
            this.manager.persist(pp);
        }
        if (withEvent) {
            FusionPrediosPost even = new FusionPrediosPost();
            even.setCodPredioFinal(claveResultante);
            even.setCodPrediosFusion(codigosFusionados);
            this.event.fire(even);
        }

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
        return Utils.getPredialant(px);
    }

    /**
     * @return
     */
    @Override
    public BigInteger generarNumPredio() {
        try {

            Object sequence = this.manager.find(Querys.getMaxCatPredio);
            BigInteger l;
            if (sequence == null) {
                return new BigInteger("1");
            } else {
                l = (BigInteger) sequence;
                l = l.add(new BigInteger("1"));
                return l;
            }

        } catch (Exception e) {
            Logger.getLogger(SeqGenManEjb.class.getName()).log(Level.SEVERE, null, e);
        }
        return null;
    }

    /**
     * @param idTramite
     * @param predio
     * @param estado
     * @param numero
     * @param tipo
     * @param esTareaAp
     */
    @Override
    public void actualizarDetalleTramite(Long idTramite, CatPredio predio, boolean estado, BigInteger numero,
                                         TipoProceso tipo, Boolean esTareaAp) {
        try {
            Map<String, Object> pm = new HashMap<>();
            pm.put("tramite", new HistoricoTramites(idTramite));
            pm.put("predio", predio);
            HistoricoTramiteDet det = this.manager.findObjectByParameter(HistoricoTramiteDet.class, pm);

            if (det != null) {
                switch (tipo) {
                    case DIVIDIR_PREDIO: {
                        det.setEstado(estado);
                        break;
                    }
                    default: {
                        det.setEstado(estado);
                    }
                }
                det.setNumTasa(numero);
                if (esTareaAp) {
                    det.setNumPlanos(BigInteger.ONE);
                } else {
                    det.setNumPlanos(BigInteger.ZERO);
                }
                this.manager.persist(det);
            } else {
                System.out.println("Detalle null: ");
            }

        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Generar divissiones", e);
        }
    }

    /**
     * @return
     */
    @Override
    public CatastroServices getCatas() {
        return this.catas;
    }

    /**
     * @param prediosGenerados
     * @param predioMatriz
     */
    @Override
    public void registrarPredios(List<CatPredio> prediosGenerados, CatPredio predioMatriz) {
        try {
            JsonUtils js = new JsonUtils();
            CatPredioS4 ms4 = js.jsonToObject(js.generarJson(predioMatriz.getCatPredioS4()), CatPredioS4.class);
            CatPredioS6 ms6 = js.jsonToObject(js.generarJson(predioMatriz.getCatPredioS6()), CatPredioS6.class);
            CatPredioPropietario[] pps = js.jsonToObject(
                    js.generarJson(predioMatriz.getCatPredioPropietarioCollection()), CatPredioPropietario[].class);
            this.manager.persist(predioMatriz);
            for (CatPredio phGenerada : prediosGenerados) {
                phGenerada.setCatPredioPropietarioCollection(null);
                phGenerada = (CatPredio) this.manager.persist(phGenerada);
                if (ms4 != null) {
                    CatPredioS4 s4Temp = this.catas.getPredioS4ByPredio(phGenerada);
                    if (s4Temp == null) {
                        phGenerada.setCatPredioS4(null);
                        phGenerada.setCatPredioS6(null);
                        CatPredioS4 s4 = Utils.clone(ms4);
                        s4.setId(null);
                        s4.setPredio(phGenerada);
                        s4 = (CatPredioS4) this.manager.persist(s4);
                        phGenerada.setCatPredioS4(s4);
                    }
                }
                if (ms6 != null) {
                    CatPredioS6 s6Temp = this.catas.getPredioS6ByPredio(phGenerada);
                    if (s6Temp == null) {
                        phGenerada.setCatPredioS4(null);
                        phGenerada.setCatPredioS6(null);
                        CatPredioS6 s6 = Utils.clone(ms6);
                        s6.setId(null);
                        s6.setPredio(phGenerada);
                        s6 = (CatPredioS6) this.manager.persist(s6);
                        phGenerada.setCatPredioS6(s6);
                    }
                }

                // Enviamos a guardar la ph
                for (CatPredioPropietario cpp : pps) {
                    if (!this.catas.existePropietariosPredio(phGenerada)) {
                        cpp.setId(null);
                        cpp.setPredio(phGenerada);
                        cpp.setCatEscrituraPropietarioList(null);
                        phGenerada.add(cpp.getCiuCedRuc(), cpp);
                    }
                }
                phGenerada.setCatPredioPropietarioCollection(new ArrayList<>());
                for (Map.Entry<String, Object> entry : phGenerada.getTransients().entrySet()) {
                    System.out.println(" Grabando propietario predio nuevo " + entry.getKey());
                    if (entry.getKey().equalsIgnoreCase("tempBloque")) {
                        this.dataBaseIb.actualizarCodigoTempBloque(phGenerada, (ModelPhs) entry.getValue(), predioMatriz);
                    } else if (entry.getKey().equalsIgnoreCase("comentarioRestriccion")) {
                    } else if (entry.getKey().equalsIgnoreCase("tieneRestriccion")) {
                        Boolean res = Boolean.valueOf(entry.getValue().toString());
                        System.out.println(entry.getKey() + " --> " + entry.getValue());
                        if (Boolean.TRUE.equals(res)) {
                            Integer tipoRestriccion = 27;
                            RestricionPredio findRestricciones = this.dataBaseIb.findRestricciones(phGenerada.getClaveCat(), tipoRestriccion);
                            if (findRestricciones == null) {
                                this.crearRestriccion(phGenerada, tipoRestriccion, phGenerada.getTransients().get("comentarioRestriccion") + "", (res ? "A" : "I"));
                            }
                        }
                    } else {
                        phGenerada.getCatPredioPropietarioCollection().add((CatPredioPropietario) this.manager.persist(entry.getValue()));
                    }
                }
                this.manager.persist(phGenerada);

            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Generar divissiones", e);
        }
    }

    /**
     * @param predio
     * @param tipoRestriccion Ejemplo 5
     * @return
     */
    public RestricionPredio crearRestriccion(CatPredio predio, Integer tipoRestriccion, String comentario, String estado) {
        try {
            if (estado == null) {
                estado = "A";
            }
            RestricionPredio rest = new RestricionPredio();
            //Creamos una nueva instancia de una RestricionPredio
            rest = new RestricionPredio(predio.getClaveCat(), tipoRestriccion);
            // Asginamos el comentario
            rest.setComentario(comentario);
            // Asignamos la fecha de inicio
            rest.setFechaInicio(new Date());
            // Asignamos el id del predio
            rest.setPredio(BigInteger.valueOf(predio.getId()));
            rest.setEstado(estado);
            rest.setUsuarioIngreso(this.user.getNameUser());
            // Asignamos la restriccion
            rest.setRestricciones(new com.origami.catastro.extras.entities.ibarra.Restricciones(tipoRestriccion));
            // Guardamos la nueva restriccion para este predio
            this.dataBaseIb.saveUpdateRestriccionPredio(rest);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Generar divissiones", e);
        }
        return null;
    }

}
