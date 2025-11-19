/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.services.ejbs.catastro;

import com.google.gson.annotations.Expose;
import com.origami.app.AppConfig;
import com.origami.app.config.SisVars;
import com.origami.catastro.extras.entities.CatPredioEdificacionExtras;
import com.origami.censocat.restful.JsonUtils;
import com.origami.common.util.EntityBeanCopy;
import com.origami.common.util.Utils;
import com.origami.common.util.managedbeans.AppSimpleList;
import com.origami.entitymanager.Entitymanager;
import com.origami.sgm.database.Querys;
import com.origami.sgm.database.SchemasConfig;
import com.origami.sgm.entities.*;
import com.origami.sgm.entities.avaluos.SectorValorizacion;
import com.origami.sgm.entities.historic.Predio;
import com.origami.sgm.entities.models.EstadosPredio;
import com.origami.sgm.entities.models.ListCollectionsReff;
import com.origami.sgm.entities.models.ModelDepuracionEntes;
import com.origami.sgm.entities.models.ModelUsuarios;
import com.origami.sgm.services.ejbs.ServiceLists;
import com.origami.sgm.services.ejbs.censocat.OmegaUploader;
import com.origami.sgm.services.ejbs.censocat.UploadFotoBean;
import com.origami.sgm.services.interfaces.SeqGenMan;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.persistence.Embedded;

import java.io.ByteArrayInputStream;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Implementacion de {@link CatastroServices}, Services con los metodos
 * transaccionales de la ficha
 *
 * @author AngelNavarro
 */
@Stateless(name = "catastro")
@jakarta.enterprise.context.Dependent
public class CatastroEjb implements CatastroServices {

    private static final Logger LOG = Logger.getLogger(CatastroEjb.class.getName());

    @Inject
    private Entitymanager manager;

    @Inject
    private SeqGenMan secuencias;

    @Inject
    private ServiceLists catalogoList;
    @Inject
    private AppConfig appconfig;

    /**
     *
     */
    @Inject
    protected OmegaUploader fserv;

    /**
     *
     */
    @Inject
    protected UploadFotoBean fotoBean;
    @Inject
    private AppSimpleList catalogos;

    @Override
    public CatPredio getPredioId(Long id) {
        CatPredio p = null;
        if (id == null) {
            return null;
        }
        try {
            p = manager.find(CatPredio.class, id);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
        return p;
    }

    @Override
    public CatPredio getPredioNumPredio(Long numPredio) {
        CatPredio p = null;
        try {
            p = this.getPredio(Querys.getPredioByNumPredio, new String[]{"numPredio"}, new Object[]{BigInteger.valueOf(numPredio)});
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
        return p;
    }

    @Override
    public CatPredio getPredio(String query, String[] params, Object[] vals) {
        CatPredio p = null;
        try {
            p = (CatPredio) manager.find(query, params, vals);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
        return p;
    }

    @Override
    public List<CatPredio> getPredios() {
        List<CatPredio> p = null;
        try {
            p = manager.findAll(Querys.getPrediosActivos);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
        return p;
    }

    @Override
    public List<CatPredio> getPredios(String query, String[] params, Object[] vals) {
        List<CatPredio> p = null;
        try {
            p = manager.findAll(query, params, vals);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
        return p;
    }

    @Override
    public CatEscritura getEscritura(String query, String[] params, Object[] vals) {
        CatEscritura ct = null;
        try {
            ct = (CatEscritura) manager.find(query, params, vals);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
        return ct;
    }

    @Override
    public CatPredio generarNumPredio(CatPredio predio) {
        try {
            return secuencias.generarNumPredioAndGuardarCatPredio(predio);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
        return null;
    }

    @Override
    public CatPredioS4 guardarPredioS4(CatPredioS4 s4) {
        CatPredioS4 sss4 = null;
        try {
            if (s4.getId() != null) {
                manager.persist(s4);
                sss4 = s4;
            } else {
                sss4 = manager.persist(s4);
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
        return sss4;
    }

    @Override
    public CatPredio guardarPredio(CatPredio s1) {
        s1.setAreaConsBienComunal(s1.getAreaConsBienComunal() == null ? BigDecimal.ZERO : s1.getAreaConsBienComunal());
        if (s1.getProvincia() > 0 && s1.getCanton() > 0 && s1.getParroquia() > 0 && s1.getZona() != null && s1.getSector() != null && s1.getMz() != null && s1.getSolar() != null && s1.getZona() != null && s1.getSector() != null && s1.getZona() > 0 && s1.getSector() >= 0 && s1.getMz() >= 0 && s1.getSolar() > 0) {
            s1.setCatPredioEdificacionCollection(null);
            if (s1.getInstCreacion() == null) {
                s1.setInstCreacion(new Date());
            }
            if (!existePredio(s1)) {
                List<CatPredioPropietario> p = (List<CatPredioPropietario>) s1.getCatPredioPropietarioCollection();
                s1 = secuencias.generarNumPredioAndGuardarCatPredio(s1);
                if (s1 != null) {
                    if (Utils.isNotEmpty(p)) {
                        for (CatPredioPropietario p1 : p) {
                            p1 = manager.persist(p1);
                        }
                        s1.setCatPredioPropietarioCollection(p);
                    }
                }
                return s1;
            } else {
                if (Utils.isNotEmpty(s1.getCatPredioPropietarioCollection())) {
                    for (CatPredioPropietario p1 : s1.getCatPredioPropietarioCollection()) {
                        manager.persist(p1);
                    }
                }
                manager.persist(s1);
                if (s1.getCatPredioS6() != null) {
                    s1.setCatPredioS6(this.guardarPredioS6(s1.getCatPredioS6()));
                }
                return s1;
            }
        }
        return null;
    }

    /**
     * @param s1
     * @return
     */
    @Override
    public Boolean existePredio(CatPredio s1) {
        try {
            CatPredio predio = (CatPredio) manager.find(Querys.getPredioByCodCat, new String[]{"zonap", "sectorp", "mzp", "solarp", "bloquep", "pisop", "unidadp", "provincia", "canton", "parroquia"}, new Object[]{s1.getZona(), s1.getSector(), s1.getMz(), s1.getSolar(), s1.getBloque(), s1.getPiso(), s1.getUnidad(), s1.getProvincia(), s1.getCanton(), s1.getParroquia()});
            return predio != null;

        } catch (Exception e) {
            LOG.log(Level.SEVERE, "existePredio", e);
            return null;
        }
    }

    @Override
    public CatPredioS6 guardarPredioS6(CatPredioS6 s6, List<CtlgItem> vias, List<CtlgItem> instalacionesEspeciales) {

        CatPredioS6 ss6 = null;
        try {
            if (s6 == null) {
                return null;
            }
            if (vias != null && !vias.isEmpty()) {
                s6.setCtlgItemCollection(vias);
            }
            if (instalacionesEspeciales != null && !instalacionesEspeciales.isEmpty()) {
                s6.setCtlgItemCollectionInstalacionEspecial(instalacionesEspeciales);
            }
            ss6 = (CatPredioS6) manager.find(Querys.getPredioS6ByPredio, new String[]{"idPredio"}, new Object[]{s6.getPredio().getId()});
            if (ss6 != null && ss6.getId() != null) {
                s6.setId(ss6.getId());
            }
            if (s6.getId() != null) {
                manager.persist(s6);
                
            } else {
                s6 = manager.persist(s6);
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "guardarPredioS6", e);
        }
        return s6;

    }

    @Override
    public CatPredioS4 getCatPredioS4(Long idPredio) {
        return manager.find(CatPredioS4.class, idPredio);
    }

    @Override
    public CatPredioS6 getCatPredioS6(Long idPredio) {
        return manager.find(CatPredioS6.class, idPredio);
    }


    private ModelDepuracionEntes AgregarModelDepuracionEntes(CatEnte e, List list1) {
        if (Utils.isNotEmpty(list1)) {
            if (list1.size() > 0) {
                return new ModelDepuracionEntes(e, list1);
            }
        }
        return null;
    }

    @Override
    public Boolean actualizarEnteAndCollection(List<CatEnte> sel, List<ModelDepuracionEntes> modificarLista, String user) {
        try {
            for (ModelDepuracionEntes list : modificarLista) {
                for (ListCollectionsReff elemento : list.getElementosAsociados()) {
                    for (Object object : elemento.getElementos()) {
                        manager.persist(object);
                    }

                }
            }

            for (CatEnte e : sel) {
                e.setUserMod(user);
                e.setFechaMod(new Date());
                e.setEstado("I");
                e.setEstadoCorrecion("C");
                manager.persist(e);
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
            return false;
        }
        return true;
    }

    /**
     * @param x
     * @return
     */
    protected Boolean existe(Boolean x) {
        if (x != null) {
            return x;
        } else {
            return false;
        }
    }

    @Override
    public List<CatEnte> getCatEnteByNombresApellidos(String entry, Boolean esPersona) {
        List<CatEnte> list = new ArrayList<>();
        Object[] parametros = new Object[]{("%".concat(entry).concat("%")), esPersona};
        try {
            List<CatEnte> listAp = manager.findAll(Querys.CatEnteByApellidoslList, new String[]{"apellidos", "esPersona"}, parametros);
            List<CatEnte> listNo = manager.findAll(Querys.CatEnteByNombresList, new String[]{"nombres", "esPersona"}, parametros);

            if (Utils.isNotEmpty(listAp)) {
                list.addAll(listAp);
            }
            if (Utils.isNotEmpty(listNo)) {
                List<CatEnte> entes = new ArrayList<>();
                if (Utils.isNotEmpty(list)) {
                    for (CatEnte ente : listNo) {
                        for (CatEnte l : list) {
                            if (l.getId().compareTo(ente.getId()) == 1) {
                                entes.add(ente);
                            }
                        }
                    }
                } else {
                    entes.addAll(listNo);
                }
                list.addAll(entes);
            }

        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
        return list;
    }

    @Override
    public List<CatEnte> getEntesByRazonSocial(String razonSocial) {
        try {
            return manager.findAll(Querys.CatEnteByRazonSocialListAct, new String[]{"razonSocial"}, new Object[]{"%" + razonSocial + "%"});
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
        return null;
    }

    @Override
    public Boolean actualizarEnte(CatEnte valido) {
        return manager.update(valido);
    }

    /**
     * @param param
     * @param values
     * @return
     */
    @Override
    public Long existeEnteByCiRuc(String[] param, Object[] values) {
        return (Long) manager.findNoProxy(Querys.getIdEnte, param, values);
    }


    /**
     * @param ident
     * @param nombres
     * @param apellidos
     * @param rsocial
     * @return
     */
    @Override
    public List getPropietarios(String ident, String nombres, String apellidos, String rsocial) {
        try {
            int x = 0;
            String sql = "select e.id from CatPredioPropietario e where ";
            String rest = "";
            if (ident != null) {
                if (x == 0) {
                    rest += "e.ente.ciRuc ilike '%".concat(ident).concat("%'");
                    x++;
                } else {
                    rest += " and e.ente.ciRuc ilike '%".concat(ident).concat("%'");
                }
            }
            if (nombres != null) {
                if (x == 0) {
                    rest += "e.ente.nombres ilike '%".concat(nombres).concat("%'");
                    x++;
                } else {
                    rest += " and e.ente.nombres ilike '%".concat(nombres).concat("%'");
                }
            }
            if (apellidos != null) {
                if (x == 0) {
                    rest += "e.ente.apellidos ilike '%".concat(apellidos).concat("%'");
                    x++;
                } else {
                    rest += " and e.ente.apellidos ilike '%".concat(apellidos).concat("%'");
                }
            }
            if (rsocial != null) {
                if (x == 0) {
                    rest += "e.ente.razonSocial ilike '%".concat(rsocial).concat("%'");
                    x++;
                } else {
                    rest += " and e.ente.razonSocial ilike '%".concat(rsocial).concat("%'");
                }
            }
            return manager.findAll(sql.concat(rest));
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
        return null;
    }

    /**
     * @param numPredio
     * @param jsPredioAnt
     * @param jsPredioAct
     * @param usurario
     * @param obs
     * @param documento
     * @return
     */
    @Override
    public Boolean guardarHistoricoPredio(Long numPredio, String jsPredioAnt, String jsPredioAct, String usurario, String obs, GeDocumentos documento) {
        try {
            com.origami.sgm.entities.historic.Predio p = new com.origami.sgm.entities.historic.Predio();
            p.setPredio(numPredio);
//            p.setCatPredio(catPredio);
            p.setFecAct(new Date());
            p.setFichaAnt(jsPredioAnt);
            p.setFichaAct(jsPredioAct);
            p.setUsuario(usurario);
            p.setObservacion(obs.toUpperCase());
            p.setFecCre(new Date());
            p.setMigrado(Boolean.FALSE);
            if (documento != null) {
                if (documento.getId() != null) {
                    p.setGeDocumento(documento);
                }
            }
            JsonUtils js = new JsonUtils();
            String cambios = null;
            try {
                cambios = obtenerCambios(js.jsonToObject(jsPredioAnt, CatPredio.class), js.jsonToObject(jsPredioAct, CatPredio.class));
            } catch (Exception exception) {
                LOG.log(Level.SEVERE, null, exception);
            }
            p.setCambios(cambios);
            return manager.persist(p) != null;
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
        return false;
    }

//    @Override

    /**
     * @param anterior
     * @param actual
     * @return
     * @throws Exception
     */
    public String obtenerCambios(Object anterior, Object actual) throws Exception {
        String cambios = "";
        if (anterior != null && actual != null) {
            if (anterior.getClass() != null && actual.getClass() != null) {
                List<Field> camposAnt = Utils.getList(Arrays.asList(anterior.getClass().getDeclaredFields()));
                List<Field> camposActual = Utils.getList(Arrays.asList(actual.getClass().getDeclaredFields()));
                List<Field> tempList = null;
                if (camposAnt.size() < 0 && camposActual.size() > 0) {
                    tempList = camposActual;
                } else {
                    tempList = camposAnt;
                }
                for (Field campoAnt : tempList) {
                    try {
                        campoAnt.setAccessible(true);
                        Field campoAct;
                        String nombre = campoAnt.getName();
                        if (campoAnt.isAnnotationPresent(Expose.class)) {
                            int indexOf = camposActual.indexOf(campoAnt);
                            campoAct = camposActual.get(indexOf);
                            campoAct.setAccessible(true);
                            Object valorAnterior = campoAnt.get(anterior);
                            Object valorActual = campoAct.get(actual);
                            nombre = appconfig.retornarNombreCampo(nombre);
                            if (indexOf > -1) {
                                if (campoAnt.isAnnotationPresent(Embedded.class)) {
                                    if (valorAnterior == null) {
                                        valorAnterior = campoAnt.getType().newInstance();
                                    }
                                    if (valorActual == null) {
                                        valorActual = campoAct.getType().newInstance();
                                    }
                                    cambios += obtenerCambios(valorAnterior, valorActual);
                                } else if (valorAnterior instanceof CtlgItem) {
                                    CtlgItem item = (CtlgItem) valorAnterior;
                                    CtlgItem itemAct = (CtlgItem) valorActual;
                                    if (!item.equals(itemAct)) {
                                        cambios += "Se cambió " + nombre + " de " + Utils.retornarVacio((item == null) ? null : item.getValor()) + " a " + Utils.retornarVacio((itemAct == null) ? null : itemAct.getValor()) + "\n";
                                    }
                                } else if (valorAnterior instanceof CatProvincia) {
                                    CatProvincia item = (CatProvincia) valorAnterior;
                                    CatProvincia itemAct = (CatProvincia) valorActual;
                                    if (!item.equals(itemAct)) {
                                        cambios += "Se cambió " + nombre + " de " + Utils.retornarVacio((item == null) ? null : item.getDescripcion()) + " a " + Utils.retornarVacio((itemAct == null) ? null : itemAct.getDescripcion()) + "\n";
                                    }
                                } else if (valorAnterior instanceof CatTipoConjunto) {
                                    CatTipoConjunto item = (CatTipoConjunto) valorAnterior;
                                    CatTipoConjunto itemAct = (CatTipoConjunto) valorActual;
                                    if (!item.equals(itemAct)) {
                                        cambios += "Se cambió " + nombre + " de " + Utils.retornarVacio((item == null) ? null : item.getNombre()) + " a " + Utils.retornarVacio((itemAct == null) ? null : itemAct.getNombre()) + "\n";
                                    }
                                } else if (valorAnterior instanceof CatCiudadela) {
                                    CatCiudadela item = (CatCiudadela) valorAnterior;
                                    CatCiudadela itemAct = (CatCiudadela) valorActual;
                                    if (!item.equals(itemAct)) {
                                        cambios += "Se cambió " + nombre + " de " + Utils.retornarVacio((item == null) ? null : item.getNombre()) + " a " + Utils.retornarVacio((itemAct == null) ? null : itemAct.getNombre()) + "\n";
                                    }
                                } else if (valorAnterior instanceof SectorValorizacion) {
                                    SectorValorizacion item = (SectorValorizacion) valorAnterior;
                                    SectorValorizacion itemAct = (SectorValorizacion) valorActual;
                                    if (!item.equals(itemAct)) {
                                        cambios += "Se cambió " + nombre + " de " + Utils.retornarVacio((item == null) ? null : item.getDetalle()) + " a " + Utils.retornarVacio((itemAct == null) ? null : itemAct.getDetalle()) + "\n";
                                    }
                                } else if (valorAnterior instanceof CatPropiedadItem) {
                                    CatPropiedadItem item = (CatPropiedadItem) valorAnterior;
                                    CatPropiedadItem itemAct = (CatPropiedadItem) valorActual;
                                    if (!item.equals(itemAct)) {
                                        cambios += "Se cambió " + nombre + " de " + Utils.retornarVacio((item == null) ? null : item.getNombre()) + " a " + Utils.retornarVacio((itemAct == null) ? null : itemAct.getNombre()) + "\n";
                                    }
                                } else if (valorAnterior instanceof Collection) {
                                    List collAnt = (List) valorAnterior;
                                    List collActual = (List) valorActual;

                                    if (collAnt != null && collActual != null) {
                                        if (collAnt.size() < collActual.size()) {
                                            cambios += "Se agrego " + (collActual.size() - collAnt.size()) + " nuevo item a " + nombre + "\n";
                                        } else if (collAnt.size() > collActual.size()) {
                                            cambios += "Se elimino " + (collAnt.size() - collActual.size()) + " item de " + nombre + "\n";
                                        } else {
                                            String temp = "";
                                            for (Object object1 : collAnt) {
                                                int indexActual = collActual.indexOf(object1);
                                                if (indexActual > -1) {
                                                    Object dato = collActual.get(indexActual);
                                                    temp += obtenerCambios(object1, dato);
                                                } else {
                                                    Object faltante = new Object();
                                                    for (Object object : collActual) {
                                                        int indx = collAnt.indexOf(object);
                                                        if (indx <= -1) {
                                                            faltante = object;
                                                            break;
                                                        }
                                                    }
                                                    cambios += "Se reemplazo en " + nombre + " al item " + object1 + " por " + faltante + "\n";
                                                }
                                            }
                                            if (!temp.equals("")) {
                                                cambios += temp + " en " + appconfig.retornarNombreCampo(campoAnt.getName());
                                            }
                                        }
                                    }
                                } else if (campoAnt.isAnnotationPresent(jakarta.persistence.ManyToOne.class) || campoAnt.isAnnotationPresent(jakarta.persistence.OneToOne.class)) {
                                    if (valorAnterior == null) {
                                        valorAnterior = campoAnt.getType().newInstance();
                                    }
                                    if (valorActual == null) {
                                        valorActual = campoAct.getType().newInstance();
                                    }
                                    cambios += obtenerCambios(valorAnterior, valorActual);
                                } else if (!Objects.equals(valorAnterior, valorActual)) {
                                    if (valorAnterior instanceof Date) {
                                        SimpleDateFormat f = new SimpleDateFormat("dd/MM/yyyy");
                                        cambios += "Se cambió " + nombre + " de " + valorAnterior + " a " + valorActual + "\n";
                                    } else if (valorAnterior instanceof Number) {
                                        if (valorAnterior == null && valorActual != null) {
                                            cambios += "Se cambió " + nombre + " de vacio a " + valorActual + "\n";
                                        } else if (valorAnterior != null && valorActual == null) {
                                            cambios += "Se cambió " + nombre + " de " + valorAnterior + " a vacio\n";
                                        } else if ((new BigDecimal(valorAnterior.toString()).compareTo(new BigDecimal(valorActual.toString())) != 0)) {
                                            cambios += "Se cambió " + nombre + " de " + valorAnterior + " a " + valorActual + "\n";
                                        }
                                    } else {
                                        cambios += "Se cambió " + nombre + " de " + Utils.retornarVacio(valorAnterior) + " a " + Utils.retornarVacio(valorActual) + "\n";
                                    }
                                }
                            } else {
                                cambios += "Se elimino en " + "\n";
                            }
                        }
                    } catch (IllegalArgumentException | IllegalAccessException | SecurityException ex) {
                        LOG.log(Level.SEVERE, null, ex);
                    }

                }
            }
        }
        return cambios;
    }

    /**
     * @param numPredio
     * @param pant
     * @param pact
     * @param usurario
     * @param obs
     * @return
     */
    @Override
    public Boolean guardarHistoricoPredio(Long numPredio, String pant, String pact, String sac1, String usurario, String obs) {
        try {
            com.origami.sgm.entities.historic.Predio p = new com.origami.sgm.entities.historic.Predio();
            p.setPredio(numPredio);
            p.setFecAct(new Date());
            p.setFichaAnt(pant);
            p.setFichaAct(pact);
            p.setUsuario(usurario);
            p.setObservacion(obs.toUpperCase());
            p.setMigrado(Boolean.FALSE);
            String cambios = null;
            try {
                JsonUtils js = new JsonUtils();
                cambios = obtenerCambios(js.jsonToObject(pant, CatPredio.class), js.jsonToObject(pact, CatPredio.class));
            } catch (Exception exception) {
                LOG.log(Level.SEVERE, null, exception);
            }
            p.setCambios(cambios);
            return manager.persist(p) != null;
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
        return false;
    }

    /**
     * @param valueOf
     * @return
     */
    @Override
    public CatPredioPropietario getPredioPropietarioById(Long valueOf) {
        return manager.find(CatPredioPropietario.class, valueOf);
    }

    /**
     * @param predio
     * @param idEnte
     * @return
     */
    @Override
    public boolean existePropietarioPredio(CatPredio predio, Long idEnte) {

        String[] param = {"idPredio", "idEnte", "estado"};
        Object[] values = {predio.getId(), idEnte, "A"};
        List<CatPredioPropietario> result = manager.findAllEntCopy(Querys.existePropietario, param, values);

        if (result != null) {
            if (!result.isEmpty()) {
                System.out.println("Id del Catprediopropietario: " + result.get(0).getId());
                return true;
            }
        }
        return false;
//        Map paramt = new HashMap<>();
//        paramt.put("predio", predio);
//        paramt.put("estado", "A");
//        List<CatPredioPropietario> l = manager.findObjectByParameterList(CatPredioPropietario.class, paramt);
//        for (CatPredioPropietario p : l) {
//            if (p.getEnte().getId().compareTo(idEnte) == 0) {
//                return true;
//            }
//        }
//        return false;
    }

    /**
     * @param edif
     * @param usuario
     * @return
     */
    @Override
    public CatPredioEdificacion guardarEdificacion(CatPredioEdificacion edif, String usuario) {
        try {
            if (edif != null) {

                CatPredioEdificacion edf = null;
                if (edif.getId() == null) {
                    edf = manager.persist(edif);
                } else {
                    manager.persist(edif);
                    edf = edif;
                }
                if (edf != null) {
                    Object dep = null;
                    switch (SchemasConfig.DB_ENGINE) {
                        case ORACLE:
                            if (edf.getVidautil() != null && edf.getAnioCons() != null && edf.getEstadoConservacion().getId() != null) {
                                dep = manager.getNativeQuery(Querys.getDepreciacion(edf.getVidautil(), edf.getAnioCons(), edf.getEstadoConservacion().getId()));
                            }
                            break;
                        case POSTGRESQL:
                            if (edf.getVidautil() != null) {
                                dep = manager.getNativeQuery("select  " + SchemasConfig.APP1 + ".depreciar(?,?,?)", new Object[]{edf.getVidautil(), edf.getAnioCons(), edf.getEstadoConservacion().getId()});
                            }
                            break;
                        default:
                            break;
                    }
                    if (dep == null) {
                        if (edif.getEstadoConservacion() != null) {
                            System.out.println("factor depreciacion es null, estado conservacion: " + edif.getEstadoConservacion().getId());
                        } else {
                            System.out.println("factor depreciacion es null");
                        }

                    } else {
                        edf.setFactorDepreciacion(new BigDecimal(dep.toString()));
                    }
                    return edf;
                }
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
        return null;
    }

    /**
     * @param p
     * @param usuario
     * @return
     */
    @Override
    public CatPredioPropietario guardarPropietario(CatPredioPropietario p, String usuario) {
        try {
            if (p != null) {
                if (p.getId() != null) {
                    if (p.getEnte() != null) {
                        manager.persist(p.getEnte());
                    }
                    p.setModificado(usuario);
                    p = (CatPredioPropietario) manager.persist(p);
                    return p;
                } else {
                    if (p.getEnte() != null) {
                        CatEnte e = p.getEnte();
                        if (e.getId() == null) {
                            e.setFechaCre(new Date());
                            e.setUserCre(usuario);
                            p.setEnte((CatEnte) manager.persist(e));
                        } else {
                            manager.persist(p.getEnte());
                        }
                    }
                    CatPredioPropietario titular = this.existePropietarioPredioTitular(p.getPredio());
                    if (titular != null && p.getTipo().getOrden() != 1) {
                        BigDecimal subtract = BigDecimal.ZERO;
                        if (p.getEstado().equalsIgnoreCase("A")) {
                            subtract = titular.getPorcentajePosecion().subtract(p.getPorcentajePosecion());
                        } else {
                            subtract = titular.getPorcentajePosecion().add(p.getPorcentajePosecion());
                        }
                        titular.setPorcentajePosecion(subtract);
                        titular = manager.persist(titular);
                    }
                    p = (CatPredioPropietario) manager.saveAll(p);
                    return p;
                }
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }

        return null;
    }


    /**
     * @param predio Predio del cual se quiere obtener las edificaiones
     * @return
     */
    @Override
    public Collection<CatPredioEdificacion> getEdificaciones(CatPredio predio) {
        return manager.findAll(Querys.getCatEdificacionesByPredio, new String[]{"predioId"}, new Object[]{predio.getId()});
    }

    @Override
    public Collection<CatPredioEdificacion> getEdificacionesPhs(CatPredio predio, Short numBloque) {
        return manager.findAll(Querys.edificacionesPredioNumEdificacion, new String[]{"predioId", "noEdificacion"}, new Object[]{predio.getId(), numBloque});
    }

    /**
     * @param f
     * @return
     */
    @Override
    public Boolean quitarFoto(FotoPredio f) {
        try {
            if (f != null) {
                f = manager.persist(f);
                return manager.delete(f);

            }
        } catch (Exception e) {
            Logger.getLogger(CatastroEjb.class.getName()).log(Level.SEVERE, null, e);
        }
        return false;
    }

    /**
     * @param pisos
     * @return
     */
    @Override
    public Boolean guardarDetallePisos(List<CatEdificacionPisosDet> pisos) {
        try {
            for (CatEdificacionPisosDet p : pisos) {
                manager.persist(p);
            }
            return Boolean.TRUE;

        } catch (Exception e) {
            Logger.getLogger(CatastroEjb.class.getName()).log(Level.SEVERE, null, e);
        }
        return false;
    }

    /**
     * @return
     */
    @Override
    public List<CatNacionalidad> getNacionalidades() {
        return manager.findAllEntCopy(CatNacionalidad.class);
    }

    /**
     * @return
     */
    @Override
    public List<CatPais> getPaises() {
        return manager.findAllEntCopy(CatPais.class);
    }

    /**
     * @param catalogo
     * @return
     */
    @Override
    public List<CtlgItem> getItemsByCatalogo(String catalogo) {
        return manager.findAllEntCopy(Querys.getCtlgItemaASC, new String[]{"catalogo"}, new Object[]{catalogo});
    }

    /**
     * @param v
     * @param h
     * @return
     */
    @Override
    public List<CatPredio> registrarPHs(List<CatPredio> v, List<CatPredio> h) {
        List<CatPredio> lpreds = new ArrayList<>();
        try {
            for (CatPredio pv : v) {
                if (!pv.getCrear()) {
                    Collection<CatPredioEdificacion> edifi = pv.getCatPredioEdificacionCollection();
                    pv.setCatPredioEdificacionCollection(null);
                    CatPredio pxv = this.guardarPredio(pv);
                    pv.setCatPredioEdificacionCollection(null);
                    if (pxv != null) {
                        if (pv.getCatPredioS6() != null) {
                            pv.getCatPredioS6().setPredio(pxv);
                            pv.getCatPredioS6().setId(null);
                            pxv.setCatPredioS6(this.guardarPredioS6(pv.getCatPredioS6()));
                            this.guardarPredio(pxv);
                        }
                        if (pv.getCatPredioS4() != null) {
                            pv.getCatPredioS4().setPredio(pxv);
                            pv.getCatPredioS4().setId(null);
                            pxv.setCatPredioS4(this.guardarPredioS4(pv.getCatPredioS4()));
                            this.guardarPredio(pxv);
                        }
                        if (pv.getCatPredioPropietarioCollection() != null) {
                            for (CatPredioPropietario pp : pv.getCatPredioPropietarioCollection()) {
                                if (pp.getEstado().equalsIgnoreCase("A")) {
                                    CatPredioPropietario px = new CatPredioPropietario();
                                    px.setPredio(pxv);
                                    px.setTipo(pp.getTipo());
                                    px.setFecha(new Date());
                                    px.setEnte(pp.getEnte());
                                    px.setUsuario(pxv.getUsuarioCreador().getUsuario());
                                    px.setEstado("A");
                                    px.setEsResidente(pp.getEsResidente());
                                    manager.persist(px);
                                }
                            }
                        }
                        if (Utils.isNotEmpty((List<?>) pv.getCatEscrituraCollection())) {
                            for (CatEscritura ce : pv.getCatEscrituraCollection()) {
                                if (ce.getEstado().equalsIgnoreCase("A")) {
                                    ce.setPredio(pxv);
                                    ce.setIdEscritura(null);
                                    manager.persist(ce);
                                }
                            }
                        }
                        if (Utils.isNotEmpty((List<?>) edifi)) {
                            for (CatPredioEdificacion ed : edifi) {
                                ed.setPredio(pxv);
                                ed.setId(null);
                                List<CatPredioEdificacionProp> edp = ed.getCatPredioEdificacionPropCollection();
                                ed.setCatPredioEdificacionPropCollection(null);
                                ed = manager.persist(ed);
                                if (ed != null) {
                                    if (Utils.isNotEmpty((List<?>) edp)) {
                                        for (CatPredioEdificacionProp p : edp) {
                                            p.setId(null);
                                            p.setEdificacion(ed);
                                            manager.persist(p);
                                        }
                                    }
                                }
                            }
                        }
                        lpreds.add(pxv);

                    }
                }
            }
        } catch (Exception e) {
            Logger.getLogger(CatastroEjb.class.getName()).log(Level.SEVERE, null, e);
        }
        return lpreds;
    }

    /**
     * @param catPredioS6
     * @return
     */
    @Override
    public CatPredioS6 guardarPredioS6(CatPredioS6 catPredioS6) {
        try {
            if (catPredioS6.getId() == null) {
                return manager.persist(catPredioS6);
            } else {
                manager.persist(catPredioS6);
                return catPredioS6;

            }
        } catch (Exception e) {
            Logger.getLogger(CatastroEjb.class.getName()).log(Level.SEVERE, null, e);
            return null;
        }
    }

    /**
     * @param predio
     * @return
     */
    @Override
    public CatPredio saveUpdatePredio(CatPredio predio) {
        try {
            return manager.persist(predio);

        } catch (Exception e) {
            Logger.getLogger(CatastroEjb.class.getName()).log(Level.SEVERE, null, e);
            return null;
        }

    }

    /**
     * @param s1
     * @return
     */
    @Override
    public Integer getSolarMaxPredio(CatPredio s1) {
        try {

            Integer numMaxSolar = Integer.valueOf((String.valueOf(manager.find(Querys.getMaxSolar, new String[]{"zonap", "sectorp", "mzp", "parroquia", "provincia", "canton"}, new Object[]{s1.getZona(), s1.getSector(), s1.getMz(), s1.getParroquia(), s1.getProvincia(), s1.getCanton()}))));
            if (numMaxSolar != null) {
                return numMaxSolar;
            } else {
                return 0;
            }
        } catch (Exception e) {
            Logger.getLogger(CatastroEjb.class.getName()).log(Level.SEVERE, "getSolarMaxPredio", e);
            return null;
        }
    }

    /**
     * @param s1
     * @return
     */
    @Override
    public Integer getUnidadMaxPredio(CatPredio s1) {
        try {
            Integer numMaxUnidad = Integer.valueOf((String.valueOf(manager.find(Querys.getMaxUnidad, new String[]{"zonap", "sectorp", "mzp", "parroquia", "provincia", "canton", "bloquep", "pisop"}, new Object[]{s1.getZona(), s1.getSector(), s1.getMz(), s1.getParroquia(), s1.getProvincia(), s1.getCanton(), s1.getBloque(), s1.getPiso()}))));

            if (numMaxUnidad != null) {
                return numMaxUnidad;
            } else {
                return null;

            }
        } catch (NumberFormatException e) {
            Logger.getLogger(CatastroEjb.class.getName()).log(Level.SEVERE, "getUnidadMaxPredio", e);
            return null;
        }
    }

    /**
     * @param predio
     * @return
     */
    @Override
    public CatPredioS4 getPredioS4ByPredio(CatPredio predio) {
        CatPredioS4 s4 = null;
        String[] param = {"idPredio"};
        Object[] values = {predio.getId()};
        try {
            List<CatPredioS4> result = manager.findAll(Querys.getPredioS4ByPredio, param, values);
            if (result != null) {
                if (result.size() > 0) {
                    s4 = result.get(0);
                }
            }
            return s4;

        } catch (Exception e) {
            Logger.getLogger(CatastroEjb.class.getName()).log(Level.SEVERE, "existePredio", e);
            return null;
        }
    }

    /**
     * @param predio
     * @return
     */
    @Override
    public CatPredioS6 getPredioS6ByPredio(CatPredio predio) {
        CatPredioS6 s6 = null;
        String[] param = {"idPredio"};
        Object[] values = {predio.getId()};
        try {
            List<CatPredioS6> result = manager.findAll(Querys.getPredioS6ByPredio, param, values);
            if (result != null) {
                if (result.size() > 0) {
                    s6 = result.get(0);
                }
            }
            return s6;

        } catch (Exception e) {
            Logger.getLogger(CatastroEjb.class.getName()).log(Level.SEVERE, "existePredio", e);
            return null;
        }
    }

    /**
     * @return
     */
    @Override
    public List<CatEdfCategProp> getCategoriasConst() {
        List<CatEdfCategProp> p = manager.findAllObjectOrder(CatEdfCategProp.class, new String[]{"guiOrden"}, true);
        List<CatEdfCategProp> result = new ArrayList<>();
        p.stream().map((catEdfCategProp) -> {
            catEdfCategProp.getCatEdfPropCollection().size();
            return catEdfCategProp;
        }).map((catEdfCategProp) -> {
            List<CatEdfProp> propTemp = (List<CatEdfProp>) EntityBeanCopy.clone(catEdfCategProp.getCatEdfPropCollection());
            CatEdfCategProp temp = (CatEdfCategProp) EntityBeanCopy.clone(catEdfCategProp);
            temp.setCatEdfPropCollection(propTemp);
            return temp;
        }).forEachOrdered((temp) -> {
            result.add(temp);
        });
        return result;
    }

    /**
     * @return
     */
    @Override
    public List<CatEdfCategProp> getCategoriasConstByEstado() {
        List<CatEdfCategProp> p = manager.findAll(Querys.getCatEdfCategPropByEstado, new String[]{"estado"}, new Object[]{'A'});
        List<CatEdfCategProp> result = new ArrayList<>();
        p.stream().map((catEdfCategProp) -> {
            catEdfCategProp.getCatEdfPropCollection().size();
            return catEdfCategProp;
        }).map((catEdfCategProp) -> {
            List<CatEdfProp> propTemp = (List<CatEdfProp>) EntityBeanCopy.clone(manager.findAll(Querys.getCatEdfPropByEstadoAndCategoria, new String[]{"estado", "idCategoria"}, new Object[]{'A', catEdfCategProp.getId()}));
            CatEdfCategProp temp = (CatEdfCategProp) EntityBeanCopy.clone(catEdfCategProp);
            temp.setCatEdfPropCollection(propTemp);
            return temp;
        }).forEachOrdered((temp) -> {
            result.add(temp);
        });
        return result;
    }

    /**
     * @param linderos
     * @return
     */
    @Override
    public List<CatPredioLinderos> guardarLinderos(List<CatPredioLinderos> linderos) {
        List<CatPredioLinderos> ld = new ArrayList<>();
        try {
            for (CatPredioLinderos lindero : linderos) {
                lindero = (CatPredioLinderos) manager.persist(lindero);
                if (lindero != null) {
                    ld.add(lindero);
                }
            }
            return ld;

        } catch (Exception e) {
            Logger.getLogger(CatastroEjb.class.getName()).log(Level.SEVERE, null, e);
        }
        return null;
    }

    /**
     * @param valueOf
     * @return
     */
    @Override
    public CatPredioClasificRural getPredioClasificRuralById(Long valueOf) {
        return manager.find(CatPredioClasificRural.class, valueOf);
    }

    /**
     * @param p
     * @param usuario
     * @return
     */
    @Override
    public CatPredioClasificRural guardarClasificacionSueloRural(CatPredioClasificRural p, String usuario) {
        try {
            if (p.getId() != null) {
                return (CatPredioClasificRural) manager.persist(p);
            } else {
                manager.persist(p);
                return p;

            }
        } catch (Exception e) {
            Logger.getLogger(CatastroEjb.class.getName()).log(Level.SEVERE, null, e);
        }
        return null;
    }

    /**
     * @param valueOf
     * @return
     */
    @Override
    public CatPredioEdificacion getPredioBloqueById(Long valueOf) {
        return manager.find(CatPredioEdificacion.class, valueOf);
    }

    /**
     * @param b
     * @param usuario
     * @return
     */
    @Override
    public CatPredioEdificacion guardarBloque(CatPredioEdificacion b, String usuario) {
        try {
            if (b.getId() != null) {
                b.setModificado(usuario);
                if (b.getCatEdificacionPisosDetCollection() != null) {
                    for (CatEdificacionPisosDet piso : b.getCatEdificacionPisosDetCollection()) {
                        if (piso.getId() == null) {
                            piso = manager.persist(piso);
                        }
                    }
                    b.setCatEdificacionPisosDetCollection(null);
                }
                if (b.getCatPredioEdificacionPropCollection() != null) {
                    for (CatPredioEdificacionProp prop : b.getCatPredioEdificacionPropCollection()) {
                        if (prop.getId() == null) {
                            prop.setEdificacion(b);
                            prop = manager.persist(prop);
                        }
                    }
                    b.setCatPredioEdificacionPropCollection(null);
                }

                manager.update(b);
                return b;
            } else {
                Collection<CatEdificacionPisosDet> pisos = b.getCatEdificacionPisosDetCollection();
                List<CatPredioEdificacionProp> props = b.getCatPredioEdificacionPropCollection();
                b.setCatPredioEdificacionPropCollection(null);
                b.setCatEdificacionPisosDetCollection(null);
                b = (CatPredioEdificacion) manager.persist(b);
                if (pisos != null) {
                    for (CatEdificacionPisosDet piso : pisos) {
                        piso.setEdificacion(b);
                        if (b.getCatEdificacionPisosDetCollection() == null) {
                            b.setCatEdificacionPisosDetCollection(new ArrayList<>());
                        }
                        b.getCatEdificacionPisosDetCollection().add(manager.persist(piso));
                    }
                }
                if (props != null) {
                    for (CatPredioEdificacionProp prop : props) {
                        prop.setEdificacion(b);
                        if (b.getCatPredioEdificacionPropCollection() == null) {
                            b.setCatPredioEdificacionPropCollection(new ArrayList<>());
                        }
                        b.getCatPredioEdificacionPropCollection().add(manager.persist(prop));
                    }
                    System.out.println(">>>> " + b.getCatPredioEdificacionPropCollection());
                }
                return manager.find(CatPredioEdificacion.class, b.getId());
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
        return null;
    }

    /**
     * @param valueOf
     * @return
     */
    @Override
    public CtlgItem getCtlgitemById(Long valueOf) {
        return manager.find(CtlgItem.class, valueOf);
    }

    /**
     * @param p
     * @param usuario
     * @return
     */
    @Override
    public CatPredioCultivo guardarCultivo(CatPredioCultivo p, String usuario) {
        try {
            if (p.getId() == null) {
                return (CatPredioCultivo) manager.persist(p);
            } else {
                manager.persist(p);
                return p;

            }
        } catch (Exception e) {
            Logger.getLogger(CatastroEjb.class.getName()).log(Level.SEVERE, null, e);
        }
        return null;
    }

    /**
     * @param valueOf
     * @return
     */
    @Override
    public CatPredioCultivo getPredioCultivoById(Long valueOf) {
        return manager.find(CatPredioCultivo.class, valueOf);
    }

    /**
     * @param valueOf
     * @return
     */
    @Override
    public CatBloqueObraEspecial getBloqueObraEspecialById(Long valueOf) {
        return manager.find(CatBloqueObraEspecial.class, valueOf);
    }

    /**
     * @param p
     * @param usuario
     * @return
     */
    @Override
    public CatBloqueObraEspecial guardarObraEspecial(CatBloqueObraEspecial p, String usuario) {
        try {
            if (p.getId() == null) {
                return (CatBloqueObraEspecial) manager.persist(p);
            } else {
                manager.persist(p);
                return p;

            }
        } catch (Exception e) {
            Logger.getLogger(CatastroEjb.class.getName()).log(Level.SEVERE, null, e);
        }
        return null;
    }

    /**
     * @param edificacion
     */
    @Override
    public void guardarEdificacion(CatPredioEdificacion edificacion) {
        try {
            manager.persist(edificacion);

        } catch (Exception e) {
            Logger.getLogger(CatastroEjb.class.getName()).log(Level.SEVERE, null, e);
        }
    }

//    @Override
//    public List<CatEdfCategProp> getCategoriasConst() {
//        return manager.findAllObjectOrder(CatEdfCategProp.class,
//                new String[]{"guiOrden"}, true);
//    }

    /**
     * @param categoriaConst
     * @return
     */
    @Override
    public List<CatEdfProp> getPropiedadesConst(CatEdfCategProp categoriaConst) {

        Map<String, Object> paramts = new HashMap<>();
        paramts.put("categoria", categoriaConst);
        switch (SchemasConfig.DB_ENGINE) {
            case ORACLE:
                paramts.put("extras.estado", "A");
                break;
            default:
                break;

        }

        return manager.findObjectByParameterOrderList(CatEdfProp.class, paramts, new String[]{"orden"}, true);
    }

    /**
     * @param caract
     */
    @Override
    public void guardarCaracteristica(CatEdificacionPisosDet caract) {
        try {
            manager.persist(caract);

        } catch (Exception e) {
            Logger.getLogger(CatastroEjb.class.getName()).log(Level.SEVERE, null, e);
        }
    }

    /**
     * @param fotoPredio
     * @return
     */
    @Override
    public Boolean actualizarFotos(FotoPredio fotoPredio) {
        try {
            return manager.update(fotoPredio);

        } catch (Exception e) {
            Logger.getLogger(CatastroEjb.class.getName()).log(Level.SEVERE, null, e);
        }
        return false;
    }

    /**
     * @param c
     * @return
     */
    @Override
    public Boolean actualizarLindero(CatPredioLinderos c) {
        try {
            return manager.update(c);

        } catch (Exception e) {
            Logger.getLogger(CatastroEjb.class.getName()).log(Level.SEVERE, null, e);
        }
        return false;
    }


    /**
     * @param p
     * @param usuario
     * @return
     */
    @Override
    public CatPredioPropietario guardarPropietarioCiudadano(CatPredioPropietario p, String usuario) {
        try {
            if (p != null) {
                CatPredioPropietario titular = this.existePropietarioPredioTitular(p.getPredio());
                if (titular != null && p.getTipo().getOrden() != 1) {
                    BigDecimal subtract = BigDecimal.ZERO;
                    if (p.getEstado().equalsIgnoreCase("A")) {
                        subtract = titular.getPorcentajePosecion().subtract(p.getPorcentajePosecion());
                    } else {
                        subtract = titular.getPorcentajePosecion().add(p.getPorcentajePosecion());
                    }
                    titular.setPorcentajePosecion(subtract);
                    manager.persist(titular);
                }
                if (p.getId() != null) {
                    manager.persist(p);
                    
                    return p;
                } else {
                    p = (CatPredioPropietario) manager.persist(p);
                    return p;

                }
            }
        } catch (Exception e) {
            Logger.getLogger(CatastroEjb.class.getName()).log(Level.SEVERE, null, e);
        }
        return null;
    }

    /**
     * @param prediobloquerevestpiso
     * @param orden
     * @return
     */
    @Override
    public CtlgItem getItemByCatalagoOrder(String prediobloquerevestpiso, BigInteger orden) {
        try {
            Map<String, Object> paramt = new HashMap<>();
            paramt.put("orden", orden.intValue());
            paramt.put("catalogo", getCatalogoNombre(prediobloquerevestpiso));

            return manager.findObjectByParameter(CtlgItem.class, paramt);

        } catch (Exception e) {
            Logger.getLogger(CatastroEjb.class.getName()).log(Level.SEVERE, null, e);
        }
        return null;
    }

    /**
     * @param catalogo
     * @return
     */
    @Override
    public CtlgItem getDefaultItem(String catalogo) {
        try {
            Map<String, Object> paramt = new HashMap<>();
            CtlgCatalogo cc = getCatalogoNombre(catalogo);
            if (cc == null) {
                return null;
            }
            paramt.put("catalogo", cc);
            paramt.put("isDefault", Boolean.TRUE);

            return (CtlgItem) EntityBeanCopy.clone(manager.findObjectByParameter(CtlgItem.class, paramt));

        } catch (Exception e) {
            Logger.getLogger(CatastroEjb.class.getName()).log(Level.SEVERE, null, e);
        }
        return null;
    }

    /**
     * @param argumento
     * @return
     */
    @Override
    public CtlgCatalogo getCatalogoNombre(String argumento) {

        Map<String, Object> paramt = new HashMap<>();
        paramt.put("nombre", argumento);

        return manager.findObjectByParameter(CtlgCatalogo.class, paramt);
    }

    /**
     * @param geDepartamento
     * @return
     */
    @Override
    public List<AclUser> getUser(GeDepartamento geDepartamento) {
        List<AclUser> users = null;
        try {
            Map<String, Object> paramt = new HashMap<>();
            paramt.put("departamento", geDepartamento);
            paramt.put("estado", SchemasConfig.SEARCH_ESTADO);
            List<AclRol> findObjectByParameterList = manager.findObjectByParameterList(AclRol.class, paramt);
            if (Utils.isNotEmpty(findObjectByParameterList)) {
                users = new ArrayList<>();
                for (AclRol ar : findObjectByParameterList) {
                    if (Utils.isNotEmpty((List<?>) ar.getAclUserCollection())) {
                        users.addAll(ar.getAclUserCollection());
                    }
                }
                for (AclUser aclUser : users) {
                    if (aclUser.getEnte() != null) {
                        Map<String, Object> pm = new HashMap<>();
                        pm.put("ente", aclUser.getEnte());
                        aclUser.getEnte().setEnteCorreoCollection(manager.findObjectByParameterList(EnteCorreo.class, pm));

                    }
                }
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
        return users;
    }

    /**
     * @param valueOf
     * @return
     */
    @Override
    public CatPredioObraInterna getPredioObraInternaById(Long valueOf) {
        return manager.find(CatPredioObraInterna.class, valueOf);
    }

    /**
     * @param p
     * @param usuario
     * @return
     */
    @Override
    public CatPredioObraInterna guardarObraInterna(CatPredioObraInterna p, String usuario) {
        try {
            if (p.getId() == null) {
                return (CatPredioObraInterna) manager.persist(p);
            } else {
                manager.persist(p);
                return p;

            }
        } catch (Exception e) {
            Logger.getLogger(CatastroEjb.class.getName()).log(Level.SEVERE, null, e);
        }
        return null;
    }


    /**
     * @param predio
     * @return
     */
    @Override
    public Short obtenerNumEdificacion(CatPredio predio) {
        Short num_temp = null;
        try {
            Short num_edif_temp = Short.valueOf((String.valueOf(manager.find(Querys.getNumeroEdificacionesByPredio, new String[]{"predioId"}, new Object[]{predio.getId()}))));
            if (num_edif_temp != null) {
                num_temp = (short) (num_edif_temp + 1);
            } else {
                num_temp = Short.valueOf("1");

            }
        } catch (Exception e) {
            Logger.getLogger(CatastroEjb.class.getName()).log(Level.SEVERE, null, e);
        }
        return num_temp;
    }

    /**
     * @param edf
     * @return
     */
    @Override
    public List<CatPredioEdificacionProp> getCaracteristicasEdificacion(CatPredioEdificacion edf) {
        try {
            Map paramt = new HashMap<>();
            paramt.put("edificacion", edf);
            paramt.put("estado", SchemasConfig.SEARCH_ESTADO);

            return manager.findObjectByParameterList(CatPredioEdificacionProp.class, paramt);

        } catch (Exception e) {
            Logger.getLogger(CatastroEjb.class.getName()).log(Level.SEVERE, null, e);
        }
        return null;
    }

    /**
     * @param idCanton
     * @return
     */
    @Override
    public List<CatParroquia> getProrroquias(Long idCanton) {
        if (idCanton == null) {
            Map<String, Object> paramt = new HashMap<>();
            paramt.put("idCanton", getCantonDefault());
            paramt.put("estado", Boolean.TRUE);

            return (List<CatParroquia>) EntityBeanCopy.clone(manager.findObjectByParameterOrderList(CatParroquia.class, paramt, new String[]{"idCanton"}, true));
        } else {
//            return (List<CatParroquia>) EntityBeanCopy.clone(propHoriz.getFichaServices().getCatPerroquiasListByCanton(idCanton));
            return null;
        }
    }

    /**
     * @return
     */
    @Override
    public CatCanton getCantonDefault() {
        return (CatCanton) manager.find(Querys.getParroquiasByCanton, new String[]{"codigoNacional", "codNac"}, new Object[]{BigInteger.valueOf(SisVars.CANTON.longValue()), SisVars.PROVINCIA});
    }

    /**
     * @param tipoConjunto
     * @return
     */
    @Override
    public List<CatCiudadela> getCiudadelasByTipoConjunto(CatTipoConjunto tipoConjunto) {
        try {
            if (tipoConjunto != null) {
                Map<String, Object> paramt = new HashMap<>();
                paramt.put("codTipoConjunto", tipoConjunto);

                return (List<CatCiudadela>) EntityBeanCopy.clone(manager.findObjectByParameterOrderList(CatCiudadela.class, paramt, new String[]{"nombre"}, true));

            } else {
                return (List<CatCiudadela>) manager.findAllEntCopy(CatCiudadela.class);

            }
        } catch (Exception e) {
            Logger.getLogger(CatastroEjb.class.getName()).log(Level.SEVERE, null, e);
        }
        return null;
    }

    /**
     * @param p
     * @return
     */
    @Override
    public CatPredio savePredio(CatPredio p) {
        try {

            if (p != null) {
                if (p.getId() == null) {
                    return (CatPredio) manager.persist(p);
                } else {
                    manager.update(p);
                    return p;

                }
            }
        } catch (Exception e) {
            Logger.getLogger(CatastroEjb.class.getName()).log(Level.SEVERE, null, e);
        }
        return null;
    }

    /**
     * @param claveCat
     * @return
     */
    @Override
    public CatPredio getPredioByClaveCat(String claveCat) {
        try {
            Map<String, Object> paramt = new HashMap<>();
            paramt.put("claveCat", claveCat);
            return manager.findObjectByParameter(CatPredio.class, paramt);
        } catch (Exception e) {
            Logger.getLogger(CatastroEjb.class.getName()).log(Level.SEVERE, null, e);
        }
        return null;
    }

    /**
     * @param claveCat
     * @param estado
     * @return
     */
    public CatPredio getPredioByClaveCat(String claveCat, String estado) {
        try {
            Map<String, Object> paramt = new HashMap<>();
            paramt.put("claveCat", claveCat);
            paramt.put("estado", estado);
            return manager.findObjectByParameter(CatPredio.class, paramt);
        } catch (Exception e) {
            Logger.getLogger(CatastroEjb.class.getName()).log(Level.SEVERE, null, e);
        }
        return null;
    }

    /**
     * @param claveCatAnt
     * @return
     */
    @Override
    public CatPredio getPredioByClaveCatAnt(String claveCatAnt) {
        try {
            Map<String, Object> paramt = new HashMap<>();
            paramt.put("predialant", claveCatAnt);

            return manager.findObjectByParameter(CatPredio.class, paramt);

        } catch (Exception e) {
            Logger.getLogger(CatastroEjb.class.getName()).log(Level.SEVERE, null, e);
        }
        return null;
    }

    /**
     * @param claveCatAnt
     * @param estado
     * @return
     */
    public CatPredio getPredioByClaveCatAnt(String claveCatAnt, String estado) {
        try {
            Map<String, Object> paramt = new HashMap<>();
            paramt.put("predialant", claveCatAnt);
            paramt.put("estado", estado);

            return manager.findObjectByParameter(CatPredio.class, paramt);

        } catch (Exception e) {
            Logger.getLogger(CatastroEjb.class.getName()).log(Level.SEVERE, null, e);
        }
        return null;
    }

    /**
     * @param padreItem
     * @return
     */
    @Override
    public List<CtlgItem> getListadoCultivos(Integer padreItem) {
        if (padreItem != null && padreItem > 0) {
            return manager.findAllEntCopy(Querys.getCtlgItemaByCultivos, new String[]{"padre"}, new Object[]{padreItem});
        }
        return null;
    }

    /**
     * @param hijoItem
     * @return
     */
    @Override
    public List<CtlgItem> getListadoItemsCultivos(Integer hijoItem) {
        if (hijoItem != null && hijoItem > 0) {
            return manager.findAllEntCopy(Querys.getCtlgItemaByCultivosHijos, new String[]{"hijo"}, new Object[]{hijoItem});
        }
        return null;
    }

    /**
     * @param bloq
     * @return
     */
    @Override
    public List<FotoPredio> getFotosBloque(CatPredioEdificacion bloq) {
        try {
            return manager.findAll(Querys.getFotosIdPredioBloque, new String[]{"bloque"}, new Object[]{bloq.getId()});

        } catch (Exception e) {
            Logger.getLogger(CatastroEjb.class.getName()).log(Level.SEVERE, null, e);
        }
        return null;
    }

    @Override
    public List<CatPredioPropietario> getPropietarios(String cuiCiRuc) {
        try {
            Map<String, Object> param = new HashMap<>();
            param.put("ciuCedRuc", cuiCiRuc);
            param.put("estado", "A");

            return manager.findObjectByParameterList(CatPredioPropietario.class, param);

        } catch (Exception e) {
            Logger.getLogger(CatastroEjb.class.getName()).log(Level.SEVERE, null, e);
        }
        return null;
    }

    /**
     * @param parroquia
     * @return
     */
    @Override
    public CatParroquia getCatParroquia(Short parroquia) {
        try {
            Map<String, Object> pm = new HashMap<>();
            pm.put("idCanton", this.getCantonDefault());
            pm.put("codNac", parroquia);

            return manager.findObjectByParameter(CatParroquia.class, pm);

        } catch (Exception e) {
            Logger.getLogger(CatastroEjb.class.getName()).log(Level.SEVERE, null, e);
        }
        return null;
    }

    /**
     * @param nombre
     * @return
     */
    @Override
    public GeDepartamento getDptoByName(String nombre) {

        List<GeDepartamento> result = manager.findAll(Querys.getDptoByName, new String[]{"nombre"}, new Object[]{nombre});

        if (!result.isEmpty()) {
            return result.get(0);
        }
        return null;
    }

    @Override
    public List<CatPredio> getPrediosByPropietarios(String cuiCiRuc) {
        try {
            List<CatPredio> temp = new ArrayList<>();
            List<CatPredioPropietario> propietarios = this.getPropietarios(cuiCiRuc);
            if (Utils.isNotEmpty(propietarios)) {
                for (CatPredioPropietario propietario : propietarios) {
                    CatPredio predio = propietario.getPredio();
                    if (!temp.contains(predio)) {
                        temp.add(predio);
                    }
                }
                return temp;
            } else {
                return null;

            }
        } catch (Exception e) {
            Logger.getLogger(CatastroEjb.class.getName()).log(Level.SEVERE, null, e);
        }
        return null;
    }

    @Override
    public List<CatPredio> getPrediosSinMatrices(String cuiCiRuc, List<CatPredioPropietario> propietarios) {
        try {
            List<CatPredio> temp = new ArrayList<>();
            if (Utils.isEmpty(propietarios)) {
                propietarios = this.getPropietarios(cuiCiRuc);
            } else {
                if (cuiCiRuc != null && !cuiCiRuc.isEmpty()) {
                    if (!cuiCiRuc.startsWith("10600002600")) {
                        propietarios = this.getPropietarios(cuiCiRuc);

                    }
                }
            }
            if (Utils.isNotEmpty(propietarios)) {
//                System.out.println("buscando predios sin matrices " + propietarios.size());
                for (CatPredioPropietario propietario : propietarios) {
                    CatPredio predio = propietario.getPredio();
                    if (!predio.getFichaMadre()) {
                        if (!temp.contains(predio)) {
                            if (predio.getEstado().equalsIgnoreCase(EstadosPredio.ACTIVO)) {
                                temp.add(predio);
                            }
                        }
                    }
                }
                return temp;
            } else {
                return null;

            }
        } catch (Exception e) {
            Logger.getLogger(CatastroEjb.class.getName()).log(Level.SEVERE, null, e);
        }
        return null;
    }

    /**
     * @param byteArrayInputStream
     * @param nombreFoto
     * @param contentType
     * @param predio
     * @return
     */
    @Override
    public Boolean subirFotoPredio(ByteArrayInputStream byteArrayInputStream, String nombreFoto, String contentType, CatPredio predio) {
        try {
            Long fileId = fserv.uploadFile(byteArrayInputStream, nombreFoto, contentType);
            fotoBean.setNombre(nombreFoto);
            fotoBean.setPredioId(predio.getNumPredio().longValue());
            fotoBean.setIdPredio(predio.getId());
            fotoBean.setContentType(contentType);
            fotoBean.setFileId(fileId);
            fotoBean.saveFoto();
            return true;

        } catch (Exception e) {
            Logger.getLogger(CatastroEjb.class.getName()).log(Level.SEVERE, null, e);
            return false;
        }
    }

    /**
     * @param byteArrayInputStream
     * @param nombreFoto
     * @param contentType
     * @param bloque
     * @return
     */
    @Override
    public Boolean subirFotoBloque(ByteArrayInputStream byteArrayInputStream, String nombreFoto, String contentType, CatPredioEdificacion bloque) {
        try {
            Long fileId = fserv.uploadFile(byteArrayInputStream, nombreFoto, contentType);
            fotoBean.setNombre(nombreFoto);
            fotoBean.setPredioId(bloque.getPredio().getNumPredio().longValue());
            fotoBean.setBloque(bloque.getId());
            fotoBean.setContentType(contentType);
            fotoBean.setFileId(fileId);
            fotoBean.saveFotoBloque();
            return true;

        } catch (Exception e) {
            Logger.getLogger(CatastroEjb.class.getName()).log(Level.SEVERE, null, e);
            return false;
        }
    }

    /**
     * @param estado
     * @return
     */
    @Override
    public List<FormatoReporte> getFormatosInformes(Boolean estado) {
        try {
            Map<String, Object> pm = new HashMap<>();
            pm.put("estado", estado);
            return manager.findObjectByParameterList(FormatoReporte.class, pm);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
            return null;
        }
    }

    /**
     * @return
     */
    @Override
    public List<AclUser> getUserActivos() {
        try {
            Map<String, Object> pm = new HashMap<>();
            pm.put("sisEnabled", SchemasConfig.SEARCH_ESTADO);
            return manager.findObjectByParameterList(AclUser.class, pm);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
            return null;
        }
    }

    @Override
    public boolean existePropietarioPredioCiudadano(CatPredio predio, String ciuCedRuc, CtlgItem tipoPropietario) {
        Map<String, Object> pm = new HashMap<>();
        pm.put("predio", predio);
        pm.put("estado", "A");
        pm.put("tipo", tipoPropietario);
        pm.put("ciuCedRuc", ciuCedRuc);
        CatPredioPropietario result = manager.findObjectByParameter(CatPredioPropietario.class, pm);

        return result != null;
    }

    @Override
    public CatPredioPropietario existePropietarioPredioTitular(CatPredio predio) {
        List<CtlgItem> tipoPropietarios = catalogos.findCatalogoItem("predio.propietario.tipo");
//        List<CtlgItem> tipoPropietarios = propHoriz.getCtlgItem("predio.propietario.tipo");
        if (Utils.isEmpty(tipoPropietarios)) {
            LOG.log(Level.WARNING, "No ha ingresado el catalogo 'predio.propietario.tipo' debe poner en el sigiente orden:" + " 1 >> Titular y 2 >> Accionista");
        }
        CtlgItem tipoPropietario = null;
        for (CtlgItem tp : tipoPropietarios) {
            if (tp.getOrden() == 1) { // Order 1 es para el titular.
                tipoPropietario = tp;
                break;
            }
        }
        Map<String, Object> pm = new HashMap<>();
        pm.put("predio", predio);
        pm.put("estado", "A");
        pm.put("tipo", tipoPropietario);
//        CatPredioPropietario result = manager.findObjectByParameter(CatPredioPropietario.class, pm);
        List<CatPredioPropietario> result = manager.findObjectByParameterOrderList(CatPredioPropietario.class, pm, new String[]{"id"}, true);
//        return (CatPredioPropietario) EntityBeanCopy.clone(result);
        if (Utils.isNotEmpty(result)) {
            return result.get(0);
        } else {
            return null;
        }
    }

    @Override
    public CatPredio valorarPredio(CatPredio predio, Integer tipoProcedimiento) {
        String claveCat = predio.getClaveCat();
        try {
            List<Object> list = new ArrayList<>();
            list.add("'" + claveCat + "'");
            Object valor = null;
            if (tipoProcedimiento == 1 || tipoProcedimiento == 3) {
                try {
                    if (predio.getTipoPredio().startsWith("U")) {
                        valor = this.manager.executeFunction("sgm_app.sp_valor_terreno_urbano", list, Boolean.FALSE);
                    } else {
                        valor = this.manager.executeFunction("sgm_app.sp_coef_terreno_rural", list, Boolean.FALSE);
                        BigDecimal aval = BigDecimal.ZERO;
                        for (CatPredioClasificRural cpcr : predio.getCatPredioClasificRuralCollection()) {
                            if (cpcr.getEstado().equalsIgnoreCase("A")) {
                                aval = aval.add(cpcr.getValorTerreno() == null ? BigDecimal.ZERO : cpcr.getValorTerreno());
                            }
                        }
                        if (valor != null) {
                            valor = new BigDecimal(valor.toString()).multiply(aval).setScale(2, RoundingMode.HALF_UP);
                        }
                    }
                } catch (Exception e) {
                    LOG.log(Level.SEVERE, "Error al ejecutar terreno con clave " + claveCat, e);
                }
                if (valor != null) {
                    predio.setAvaluoSolar(new BigDecimal(valor.toString()).setScale(2, RoundingMode.HALF_UP));
                }
            } else {
                try {
                    valor = this.manager.executeFunction("sgm_app.sp_valor_edificacion", list, Boolean.FALSE);
                } catch (Exception e) {
                    LOG.log(Level.SEVERE, "Error al ejecutar >> sgm_app.sp_valor_edificacion con clave " + claveCat, e);
                }
                if (valor != null) {
                    predio.setAvaluoConstruccion(new BigDecimal(valor.toString()).setScale(2, RoundingMode.HALF_UP));
                }
            }
            if (tipoProcedimiento == 3) {
                try {
                    valor = this.manager.executeFunction("sgm_app.sp_valor_edificacion", list, Boolean.FALSE);
                } catch (Exception e) {
                    LOG.log(Level.SEVERE, "Error al ejecutar >> sgm_app.sp_valor_edificacion con clave " + claveCat, e);
                }
                if (valor != null) {
                    predio.setAvaluoConstruccion(new BigDecimal(valor.toString()).setScale(2, RoundingMode.HALF_UP));
                }
            }
            System.out.println(predio.getTipoPredio() + " Valorando " + (tipoProcedimiento == 3 ? "Todo" : (tipoProcedimiento == 1 ? "Terreno" : "Edificacion")) + " Clave Catastral: " + claveCat + ", Valor: " + valor + " Aval Solar " + predio.getAvaluoSolar());
            if (valor != null) {
                predio.setAvaluoMunicipal(BigDecimal.ZERO);
                predio.setAvaluoMunicipal((predio.getAvaluoSolar() == null ? BigDecimal.ZERO : predio.getAvaluoSolar()).add(predio.getAvaluoObraComplement() == null ? BigDecimal.ZERO : predio.getAvaluoObraComplement()).add(predio.getAvaluoConstruccion() == null ? BigDecimal.ZERO : predio.getAvaluoConstruccion()));
                predio.setBaseImponible(predio.getAvaluoMunicipal());
                if (predio.getFichaMadre()) {
                    Map<String, Object> p = new HashMap<String, Object>();
                    p.put("estado", "A");
                    p.put("propiedadHorizontal", true);
                    p.put("predioRaiz", BigInteger.valueOf(predio.getId()));
                    List<CatPredio> hijas = this.manager.findObjectByParameterList(CatPredio.class, p);
                    if (Utils.isNotEmpty(hijas)) {
                        for (CatPredio h : hijas) {
                            h.setAreaSolar(predio.getAreaSolar().multiply(h.getAlicuotaConst()).divide(BigDecimal.valueOf(100L), MathContext.DECIMAL32).setScale(6, RoundingMode.HALF_UP));
                            h.setAreaDeclaradaConst(predio.getAreaDeclaradaConst().multiply(h.getAlicuotaConst()).divide(BigDecimal.valueOf(100L), MathContext.DECIMAL32).setScale(6, RoundingMode.HALF_UP));
                            h.setAvaluoSolar(predio.getAvaluoSolar().multiply(h.getAlicuotaConst(), MathContext.DECIMAL32).divide(BigDecimal.valueOf(100L), MathContext.DECIMAL32).setScale(2, RoundingMode.HALF_UP));
                            h.setAvaluoObraComplement(predio.getAvaluoObraComplement().multiply(h.getAlicuotaConst()).divide(BigDecimal.valueOf(100L), MathContext.DECIMAL32).setScale(2, RoundingMode.HALF_UP));
                            h.setAvaluoMunicipal(predio.getAvaluoMunicipal().multiply(h.getAlicuotaConst()).divide(BigDecimal.valueOf(100L), MathContext.DECIMAL32).setScale(2, RoundingMode.HALF_UP));
                            h.setBaseImponible(predio.getBaseImponible().multiply(h.getAlicuotaConst()).divide(BigDecimal.valueOf(100L), MathContext.DECIMAL32).setScale(2, RoundingMode.HALF_UP));
                        }
                        this.manager.saveList(hijas);
                    }
                }
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Error al Valoracion clave: " + claveCat, e);
        }
        manager.persist(predio);
        return predio;
    }

    @Override
    public BigInteger getNumCertificado() {
        try {
            Object obj = manager.getNativeQuery("SELECT nextval('" + SchemasConfig.APP1 + ".num_certificado')");
            if (obj != null) {
                return new BigInteger(obj.toString());
            } else {
                return null;
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Error al generar numero de certificado", e);
        }
        return null;
    }

    /**
     * @param tempFechaInicio
     * @param time
     * @return
     */
    @Override
    public List<ModelUsuarios> getCertificadosPorUsuario(String tempFechaInicio, String time) {
        try {
            List<ModelUsuarios> sd = this.manager.nativeQuery1(Querys.getCertificadosVendidoUsuario, new Object[]{tempFechaInicio, time}, "CertificadosVendidoUsuario");
            if (Utils.isNotEmpty(sd)) {
                return sd;
            } else {
                return null;
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Error al obtener certificados por usuario", e);
        }
        return null;
    }

    /**
     * @param dateFormatPattern
     * @param dateFormatPattern0
     * @param usuario
     * @return
     */
    @Override
    public List<ModelUsuarios> getCertificadosPorUsuario(String dateFormatPattern, String dateFormatPattern0, String usuario) {
        try {
            List<ModelUsuarios> sd = this.manager.nativeQuery(Querys.getCertificadosVendidoUsuarioPorUsuario, new Object[]{usuario, dateFormatPattern, dateFormatPattern0}, ModelUsuarios.class);
            if (Utils.isNotEmpty(sd)) {
                return sd;
            } else {
                return null;
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Error al generar numero de certificado.", e);
        }
        return null;
    }

    @Override
    public List<HistoricoTramites> getTramitesPredio(CatPredio predio) {
        if (Objects.nonNull(predio)) {
            java.util.Map<String, Object> pm = new HashMap<>();
            pm.put("numPredio", predio.getNumPredio());
            pm.put("estado", "Pendiente");
            List<HistoricoTramites> hts = manager.findObjectByParameterList(HistoricoTramites.class, pm);
            pm = new HashMap<>();
            pm.put("predio", predio);
            List<HistoricoTramiteDet> dets = manager.findObjectByParameterList(HistoricoTramiteDet.class, pm);
            if (Utils.isEmpty(hts)) {
                hts = new ArrayList<>();
            }
            if (Utils.isNotEmpty(dets)) {
                for (HistoricoTramiteDet det : dets) {
                    if (!hts.contains(det.getTramite())) {
                        hts.add(det.getTramite());
                    }
                }
            }
            return hts;
        } else {
            return null;
        }
    }

    /**
     * @param predio
     * @return
     */
    @Override
    public boolean existePropietariosPredio(CatPredio predio) {
        String[] param = {"idPredio", "estado"};
        Object[] values = {predio.getId(), "A"};
        List<CatPredioPropietario> result = manager.findAllEntCopy(Querys.existenPropietarios, param, values);
        return Utils.isNotEmpty(result);
    }

    @Override
    public List<ModelDepuracionEntes> getObjectosAsociados(List<CatEnte> listEntesSel) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    /**
     * @return
     */
    @Override
    public ServiceLists propiedadHorizontal() {
        return catalogoList;
    }

    /**
     * @param modificarLista
     * @param enteValido
     * @return
     */
    @Override
    public Boolean actualizarEntesDepurado(List<ModelDepuracionEntes> modificarLista, CatEnte enteValido) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public String nombreUsuarioByRol(String rol) {
        String nombre = null;
        try {
            nombre = (String) this.manager.getNativeQuery(Querys.NOMBRE_USUARIO_ROL, new Object[]{rol});
        } catch (Exception e) {
            e.printStackTrace();
            return "***ROL NO ASIGNADO***";
        }
        return nombre;
    }

    @Override
    public Predio buscarHistoricoTarea(HistoricoTramiteDet tramite) {
        Predio p = null;
        try {
            Map<String, Object> paramt = new HashMap<>();
            String obs = (tramite.getTramite().getTipoTramite().getDescripcion() + " No. Seguimiento: " + tramite.getTramite().getId());
            paramt.put("observacion", obs.toUpperCase());
            paramt.put("predio", tramite.getPredio().getNumPredio().longValue());
            System.out.println("Busqueda historico: " + paramt);
            p = (Predio) this.manager.findObjectByParameter(Predio.class, paramt);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
        return p;
    }

    @Override
    public Predio buscarHistoricoTarea(String tramite, CatPredio predio) {
        Predio p = null;
        try {
            Map<String, Object> paramt = new HashMap<>();
            String obs = tramite;
            paramt.put("observacion", obs.toUpperCase());
            paramt.put("predio", predio.getNumPredio().longValue());
            System.out.println("Busqueda " + paramt);
            //manager.findObjectByParameterOrderList()
            p = (Predio) this.manager.findObjectByParameter(Predio.class, paramt);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
        return p;
    }

    @Override
    public boolean updateHistoricoTramiteDet(HistoricoTramiteDet tramite) {
        try {
            return this.manager.update(tramite);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public Long getSecuencia(Integer anio, String tipo, GeTipoTramite tipoTramite) {
        try {
            Map<String, Object> paramt = new HashMap<>();
            paramt.put("anio", anio);
            paramt.put("tipo", tipo);
            SecuenciaTramite sec = (SecuenciaTramite) this.manager.findObjectByParameter(SecuenciaTramite.class, paramt);
            if (sec == null) {
                sec = new SecuenciaTramite();
                sec.setAnio(anio);
                sec.setSecuencia(1L);
                sec.setTipo(tipo);
                sec.setFechaActualizacion(new Date());
                sec.setTramiteDepartamento(tipoTramite);
                this.manager.persist(sec);
            } else {
                sec.setSecuencia(sec.getSecuencia() + 1L);
                this.manager.update(sec);
            }
            return sec.getSecuencia();
        } catch (Exception e) {
            e.printStackTrace(System.out);
        }
        return 0L;
    }

    @Override
    public CatPredio sumarAreasAvaluos(CatPredio predioMatriz, Collection<CatPredioEdificacion> edificaciones) {
        if (Utils.isEmpty(edificaciones)) {
            edificaciones = this.getEdificaciones(predioMatriz);
        }
        BigDecimal areaEdificaciones = BigDecimal.ZERO;
        BigDecimal avaluoEdificaciones = BigDecimal.ZERO;
        if (Utils.isNotEmpty(edificaciones)) {
            for (CatPredioEdificacion edificacion : edificaciones) {
                if (edificacion.getEstado().equalsIgnoreCase("A")) {
                    if (edificacion.getExtras() == null) {
                        edificacion.setExtras(new CatPredioEdificacionExtras());
                    }
                    areaEdificaciones = areaEdificaciones.add(edificacion.getAreaBloque());
                    edificacion.getExtras().setAvaluo(Utils.verificarBigDecimalNull(edificacion.getExtras().getAvaluo()));
                    avaluoEdificaciones = avaluoEdificaciones.add(edificacion.getExtras().getAvaluo() == null ? BigDecimal.ZERO : edificacion.getExtras().getAvaluo());
                }
            }
        }
        predioMatriz.setAreaDeclaradaConst(areaEdificaciones);
        predioMatriz.setAvaluoConstruccion(avaluoEdificaciones);

        predioMatriz.setAvaluoObraComplement(Utils.verificarBigDecimalNull(predioMatriz.getAvaluoObraComplement()));
        predioMatriz.setAvaluoCultivos(Utils.verificarBigDecimalNull(predioMatriz.getAvaluoCultivos()));

        BigDecimal avaluoSolar = predioMatriz.getAvaluoSolar().add(predioMatriz.getAvaluoObraComplement()).add(predioMatriz.getAvaluoConstruccion()).add(predioMatriz.getAvaluoCultivos());

        predioMatriz.setBaseImponible(avaluoSolar);
        predioMatriz.setAvaluoMunicipal(avaluoSolar);

        return predioMatriz;
    }
}
