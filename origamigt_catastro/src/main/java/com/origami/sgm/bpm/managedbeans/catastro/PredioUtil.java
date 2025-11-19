/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.bpm.managedbeans.catastro;

import com.origami.app.AppConfig;
import com.origami.censocat.restful.JsonUtils;
import com.origami.common.util.JsfUtil;
import com.origami.common.util.Utils;
import com.origami.app.config.MainConfig;
import com.origami.session.UserSession;
import com.origami.sgm.entities.*;
import com.origami.sgm.events.ValorarPredioPost;
import com.origami.sgm.services.ejbs.DisabledPersistenceBloques;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import com.origami.entitymanager.Entitymanager;
import org.primefaces.event.SelectEvent;
import org.primefaces.model.TreeNode;

import jakarta.enterprise.event.Event;
import jakarta.faces.event.ActionEvent;
import jakarta.inject.Inject;
import java.math.BigDecimal;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author AngelNavarro
 */
//@Named
//@ViewScoped
//NO BORRAR EL ESPACIO AL FINAL DE LOS OBS
@DisabledPersistenceBloques
public abstract class PredioUtil {

    protected CatPredioEdificacion edif = new CatPredioEdificacion();
    protected List<CtlgItem> usosA = new ArrayList<>(), prototipos, vias, instalacionesEspeciales;
    protected int maxEdif = 1;
    protected String usr, obs, predioAnt, fichaEdifAnt, fichaEdifAct, fichaModelAnt, fichaModelAct;
    @Inject
    protected Entitymanager em;
    @Inject
    protected CatastroServices catas;
    protected Boolean avCalle = false;
    protected FotoPredio foto;
    protected Collection<CatEdificacionPisosDet> pisos;
    protected GeDocumentos documento;

    protected static final long serialVersionUID = 1L;
    protected static final Logger log = Logger.getLogger(PredioUtil.class.getName());
    protected String idActionListenner;
    protected String remotteCommand;
    protected CatPredio predio;
    protected CatPredioS4 caracteristicas;
    protected CatPredioS6 servicios;
    protected CatEnte informante;
    protected CatPredio predioColind;
    protected CtlgItem orientacion;
    protected String nombreLindero;

    protected MainConfig mainConfig;
    @Inject
    protected AppConfig appconfig;
    protected Boolean ver = false;
    protected TreeNode nodoEdificaciones;
    protected List<CatPredioEdificacion> bloques;

    @Inject
    protected Event<ValorarPredioPost> eventValoracion;
    @Inject
    protected UserSession sess;

    protected void init() {
        predioAnt = "";
        fichaEdifAnt = "";
        fichaEdifAct = "";
        fichaModelAct = "";
        fichaModelAnt = "";
        this.mainConfig = new MainConfig();
    }

    public void openDialog(ActionEvent event) {
        JsfUtil.update(":frmSubirDocumentosDialog");
        JsfUtil.executeJS("PF('dlgSubirDocumento').show()");
        this.idActionListenner = event.getComponent().getId();
    }

    public Boolean validarServicios(CatPredioS6 s6) {
        if (s6 != null) {
            if (s6.getTieneAguaPotable() == null || s6.getTieneAguaPotable() != true) {
                if (s6.getAbastAgua() != null || s6.getAbastAguaRecibe() != null) {
                    com.origami.common.util.JsfUtil.addWarningMessage("Para seleccionar un medio de Abastecimiento de Agua se debe habilitar la Opcion: 'Conexion"
                            + "Domiciliaria' en INFRAESTRUCTURA, INSTALACIONES Y SERVICIOS", "");
                    return false;
                }
            }
            if (s6.getTieneElectricidad() == null || s6.getTieneElectricidad() != true) {
                if (s6.getAbasteElectrico() != null) {
                    com.origami.common.util.JsfUtil.addWarningMessage("Para seleccionar un medio de Abastecimiento Electrico se debe habilitar la Opcion: 'Electricidad"
                            + "' en INFRAESTRUCTURA, INSTALACIONES Y SERVICIOS", "");
                    return false;
                }
            }
            if (s6.getRecoleccionbasura() == null || s6.getRecoleccionbasura() != true) {
                if (s6.getRecolBasura() != null) {
                    com.origami.common.util.JsfUtil.addWarningMessage("Para seleccionar un medio de Eliminacion de Basura se debe habilitar la Opcion: 'Recoleccion. Basura"
                            + "' en INFRAESTRUCTURA, INSTALACIONES Y SERVICIOS", "");
                    return false;
                }
            }
            if (s6.getTieneAguaPotable() != null && s6.getTieneAguaPotable()) {
                if (s6.getAbastAgua() != null && s6.getAbastAgua().getValor().equals("No tiene")) {
                    if (s6.getAbastAguaRecibe() != null && !s6.getAbastAguaRecibe().getValor().equals("No tiene")) {
                        com.origami.common.util.JsfUtil.addWarningMessage("El medio de abastecimiento del Agua debe estar en: 'No tiene'", "");
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public Boolean saveHistoric(CatPredio pred, String observacion, String fedifAnt, String fedifAct, String fmAnt, String fmAct) {
        try {
            if (observacion.startsWith("TAREA")) {
                eventValoracion.fire(new ValorarPredioPost(this.predio.getClaveCat(), this.predio.getPredialant(), 3, predio.getTipoPredio(), predio.getEstado()));
            } else {
                if (observacion.equalsIgnoreCase("ACTUALIZACION CARACTERIZACION Y ELEMENTOS CONSTRUCTIVOS DE LA EDIFICACION")
                        || observacion.contains("ACTUALIZACION CARACTERIZACION Y ELEMENTOS CONSTRUCTIVOS DE LA EDIFICACION")) {
                    predio.setCatPredioPropietarioCollection(null);
                    this.predio = catas.valorarPredio(predio, 2);
                } else {
                    if (!this.predio.getPropiedadHorizontal()) {
                        predio.setCatPredioPropietarioCollection(null);
                        this.predio = catas.valorarPredio(predio, 1);
                    }
                }
            }
//

            pred = catas.getPredioId(pred.getId());
            this.predio = pred;
            this.bloques = (List<CatPredioEdificacion>) pred.getCatPredioEdificacionCollection();
            this.predio = this.catas.guardarPredio(predio);
            if (Utils.isEmpty(bloques) && !this.predio.getPropiedadHorizontal()
                    && !this.predio.getFichaMadre()) {
                pred.setAvaluoConstruccion(BigDecimal.ZERO);
                pred.setAvaluoMunicipal(pred.getAvaluoSolar()
                        .add(pred.getAvaluoCultivos())
                        .add(pred.getAvaluoObraComplement()));
                this.predio.setAvaluoConstruccion(BigDecimal.ZERO);
                this.predio.setAvaluoMunicipal(pred.getAvaluoSolar()
                        .add(pred.getAvaluoCultivos())
                        .add(pred.getAvaluoObraComplement()));
                this.predio.setBaseImponible(this.predio.getAvaluoMunicipal());
            }

            String js = generarJson(this.predio);
            catas.guardarHistoricoPredio(pred.getNumPredio().longValue(), getPredioAnt(), js, usr, observacion, this.getDocumento());
            this.setPredioAnt(js);
            JsfUtil.update(Arrays.asList("frmDatosPredio:tvUbicacion:fdsAreas", "frmDatosPredio:tvUbicacion:fdsAvaluos"));
            return true;
        } catch (Exception e) {
            log.log(Level.SEVERE, null, e);
            com.origami.common.util.JsfUtil.addWarningMessage("Advertencia!", "Ha ocurrido un error al actualizar el Historico de: " + observacion);
            return false;
        }
    }


    public void eliminarFoto() {
        if (catas.quitarFoto(foto)) {
            com.origami.common.util.JsfUtil.addInformationMessage("Nota!", "Foto eliminada satisfactoriamente, actualice la pagina para continuar");
        } else {
            com.origami.common.util.JsfUtil.addWarningMessage("Advertencia!", "No se pudo eliminar la foto seleccionada");
        }
    }

    public void finalizar() {
        predio.setFecMod(new Date());
        predio.setUsrMod(usr);
        catas.guardarPredio(predio);
        obs = "PREDIO FINALIZADO";
        this.fichaEdifAnt = this.fichaEdifAct;
        this.fichaModelAnt = this.fichaModelAct;
        if (saveHistoric(predio, obs, this.fichaEdifAnt, this.fichaEdifAct, this.fichaModelAnt, this.fichaModelAct)) {
            com.origami.common.util.JsfUtil.addInformationMessage("Nota!", "Predio finalizado satisfactoriamente");
        } else {
            com.origami.common.util.JsfUtil.addWarningMessage("Advertencia!", "Ha ocurrido un error al actualizar el Historico del predio");
        }

    }

    public Boolean seccion1() {
        if (appconfig.isLocked(sess.getIpClient() + ":" + usr, predio.getId())) {
            com.origami.common.util.JsfUtil.addWarningMessage("Advertencia!", "El predio esta siendo editado por otro usuario no se puede realizar el guardado!");
            return false;
        }
        if (Utils.isEmpty(usosA)) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe seleccionar por lo menos un uso del predio.");
            return false;
        }
        if (Objects.isNull(predio.getTipoConjunto())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe seleccionar el Espacio Urbano / Rural.");
            return false;
        }
        if (Objects.isNull(predio.getCiudadela())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe seleccionar el Nombre del espacio urbano / rural.");
            return false;
        }
        return true;
    }

    public Boolean seccion2() {
        if (Objects.isNull(predio.getPropiedad())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe seleccionar la Tenencia.");
            return false;
        }
        if (Objects.isNull(predio.getFormaAdquisicion())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe seleccionar la Forma de Adquisición o Tenencia.");
            return false;
        }
        return true;
    }

    public Boolean seccion3() {
        if (Objects.isNull(caracteristicas.getLocManzana())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe seleccionar la Localizacion en Mz.");
            return false;
        }
        if (!this.estaEdificado() && Utils.isNotEmpty((List<?>) predio.getCatPredioEdificacionCollection())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe eliminar los bloques para continuar.");
            return false;
        }
        if (Objects.isNull(caracteristicas.getEstadoSolar())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe seleccionar la Ocupacion.");
            return false;
        }
        if (Objects.isNull(predio.getTipoSuelo())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe seleccionar la Caract. Suelo.");
            return false;
        }
        if (Objects.isNull(predio.getTopografiaSolar())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe seleccionar la Topografia.");
            return false;
        }
        if (Objects.isNull(predio.getFormaSolar())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe seleccionar la Forma del predio.");
            return false;
        }
        if (Objects.isNull(predio.getConstructividad())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe seleccionar la Constructividad.");
            return false;
        }
        return true;
    }

    public Boolean seccion5() {
        if (Objects.isNull(predio.getClasificacionVivienda())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe seleccionar la  Clasificacion Vivienda.");
            return false;
        }
        if (Objects.isNull(predio.getTipoVivienda())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe seleccionar la Tipo Vivienda.");
            return false;
        }
        if (Objects.isNull(predio.getCondicionVivienda())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe seleccionar la Condicion Vivienda.");
            return false;
        }
        if (Objects.isNull(servicios.getAbastAgua())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe seleccionar Agua Proviene.");
            return false;
        }
        if (Objects.isNull(servicios.getAbastAguaRecibe())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe seleccionar Agua Recibe.");
            return false;
        }
        if (Objects.isNull(servicios.getEvacAguasServ())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe seleccionar Eliminacion Excretas.");
            return false;
        }
        if (Objects.isNull(predio.getTenenciaVivienda())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe seleccionar la Tenencia de Vivienda.");
            return false;
        }
        if (Objects.isNull(predio.getNumHabitaciones())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe ingresar el Numero de Habitaciones.");
            return false;
        }
        if (Objects.isNull(predio.getNumDormitorios())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe ingresar el Numero de Dormitorios.");
            return false;
        }
        if (Objects.isNull(predio.getNumEspaciosBanios())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe ingressar los Espacios Para Bañarse o Duchas.");
            return false;
        }
        if (Objects.isNull(predio.getHabitantes())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe ingresar el Numero de Habitantes.");
            return false;
        }
        if (Objects.isNull(predio.getNumHogares())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe ingresar el Numero de Hogares.");
            return false;
        }
        if (Objects.isNull(predio.getNumCelulares())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe ingresar el Numero de Telefonos Celulares .");
            return false;
        }
        if (Objects.isNull(predio.getVivCencalPoseeTelfConvencional())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe ingressar si Posee Telefono Convencional.");
            return false;
        }
        if (Objects.isNull(predio.getVivCencalServInternet())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe ingresar si tiene Servicio de Internet.");
            return false;
        }
        return true;
    }

    public Boolean estaEdificado() {
        try {
            if (predio == null) {
                return false;
            }
            if (!predio.getPropiedadHorizontal()) {
                if (predio != null && caracteristicas != null) {
                    if (caracteristicas.getEstadoSolar() != null) {
                        return caracteristicas.getEstadoSolar().getId() == 58
                                || caracteristicas.getEstadoSolar().getValor().equalsIgnoreCase("EDIFICADO");
                    }
                }
            } else {
                return true;
            }
        } catch (Exception e) {
            log.log(Level.SEVERE, "", e);
        }
        return false;
    }

    public Boolean validaciones() {
        switch (this.idActionListenner) {
            case "btnS1": // IDENTIFICACION Y UBICACION DEL PREDIO
                if (!seccion1()) {
                    return false;
                }
                break;
            case "btnS2": // IDENTIFICACION LEGAL
                if (!seccion1()) {
                    return false;
                }
                if (!seccion2()) {
                    return false;
                }
                break;
            case "btnS3": // CARACTERIZACION DEL LOTE
                if (!seccion1()) {
                    return false;
                }
                if (!seccion2()) {
                    return false;
                }
                if (!seccion3()) {
                    return false;
                }
                break;
            case "btnS7": //  LINDEROS
                if (!seccion1()) {
                    return false;
                }
                if (!seccion2()) {
                    return false;
                }
                if (!seccion3()) {
                    return false;
                }
                break;
            case "btnS10": // VIVIENDA CENSAL
                if (!seccion1()) {
                    return false;
                }
                if (!seccion2()) {
                    return false;
                }
                if (!seccion3()) {
                    return false;
                }
                if (!seccion5()) {
                    return false;
                }
                break;
            case "btnS8": // responsables
                if (!seccion1()) {
                    return false;
                }
                if (!seccion2()) {
                    return false;
                }
                if (!seccion3()) {
                    return false;
                }
                break;

            default:
                break;
        }
        return true;
    }

    public List<CatParroquia> getParroquias() {
        return catas.getProrroquias(null);
    }

    public List<CatPropiedadItem> getTiposPropiedad() {
        return em.findAllEntCopy(CatPropiedadItem.class);
    }

    public List<CatCiudadela> getCiudadelas() {
        try {
            if (predio != null) {
                return catas.getCiudadelasByTipoConjunto(this.predio.getTipoConjunto());
            } else {
                return catas.getCiudadelasByTipoConjunto(null);
            }
        } catch (Exception e) {
            log.log(Level.SEVERE, "getCiudadelas", e);
        }
        return null;
    }

    public void bloque(CatPredioEdificacion bloque) {

        Map<String, List<String>> params = new HashMap<>();
        List<String> p = new ArrayList<>();
        p.add(predio.getId().toString());
        params.put("idPredio", p);
        p = new ArrayList<>();
        if (bloque != null && bloque.getId() != null) {
            p.add(bloque.getId().toString());
            params.put("idCatPredioBloq", p);
        }

        p = new ArrayList<>();
        p.add(Boolean.toString((bloque == null)));
        params.put("nuevo", p);
        p = new ArrayList<>();
        p.add(ver.toString());
        params.put("ver", p);
        ver = false;
//        sess.
        Utils.openDialog("/resources/dialog/edificacionesPredio", params, "500");
    }

    public void procesarBloque(SelectEvent event) {
        CatPredioEdificacion bloque = (CatPredioEdificacion) event.getObject();
        if (bloques == null) {
            bloques = new ArrayList<>();
        }
        if (bloque != null) {
            if (!bloques.contains(bloque)) {
                bloques.add(bloque);
            } else {
                bloques.set(bloques.indexOf(bloque), bloque);
            }
            if (predio.getAreaDeclaradaConst() == null) {
                predio.setAreaDeclaradaConst(BigDecimal.ZERO);
            }
            BigDecimal areaConst = BigDecimal.ZERO;
            for (CatPredioEdificacion b : bloques) {
                if (b.getAreaConsCenso() == null) {
                    b.setAreaConsCenso(BigDecimal.ZERO);
                }
                areaConst = areaConst.add(b.getAreaConsCenso());
            }
            predio.setAreaDeclaradaConst(areaConst);
            predio.setCatPredioEdificacionCollection(bloques);
            predio = catas.savePredio(predio);
            String js = generarJson(predio);
            if (this.saveHistoric(predio, "Actualizacion de Edificaciones", null, null, this.getPredioAnt(), js)) {
                com.origami.common.util.JsfUtil.addInformationMessage("Nota!", "Bloques actualizados satisfactoriamente");
            }
        }
    }

    public void eliminarBloque(CatPredioEdificacion edificacion) {
        try {
            edificacion.setEstado("I");
            edificacion.setModificado(usr);
            //reemplaza el numero de bloque de los bloques superiores al eliminado
            short num_bloque = edificacion.getNoEdificacion();
            int diferencia = 0;

            for (CatPredioEdificacion bloq : bloques) {
                if (bloq.getNoEdificacion() > num_bloque) {
                    diferencia = (bloq.getNoEdificacion() - 1);
                    bloq.setNoEdificacion((short) diferencia);
                    catas.guardarEdificacion(bloq, usr);
                }
            }
            catas.guardarEdificacion(edificacion, usr);
            if (predio.getAreaDeclaradaConst() == null) {
                predio.setAreaDeclaradaConst(BigDecimal.ZERO);
            }
            if (edificacion.getAreaBloque() == null) {
                edificacion.setAreaBloque(BigDecimal.ZERO);
            }
            if (predio.getAreaDeclaradaConst().doubleValue() > 0) {
                predio.setAreaDeclaradaConst(predio.getAreaDeclaradaConst().subtract(edificacion.getAreaBloque()));
            }
            predio.setAvaluoMunicipal(predio.getAvaluoObraComplement().add(predio.getAvaluoSolar()).add(predio.getAvaluoConstruccion()).add(predio.getAvaluoCultivos()));
            predio.setBaseImponible(predio.getAvaluoMunicipal());

            bloques.remove(edificacion);
            predio.setCatPredioEdificacionCollection(bloques);
            predio = catas.savePredio(predio);
            String js = generarJson(predio);
            if (this.saveHistoric(predio, "Actualizacion de Edificaciones", null, null, this.getPredioAnt(), js)) {
                JsfUtil.addInformationMessage("Edificacion", "Edificacion eliminada.");
            }
        } catch (Exception e) {
            log.log(Level.SEVERE, usr, e);
        }
    }

    public CatPredioEdificacion getEdif() {
        return edif;
    }

    public void setEdif(CatPredioEdificacion edif) {
        this.edif = edif;
    }

    public int getMaxEdif() {
        return maxEdif;
    }

    public void setMaxEdif(int maxEdif) {
        this.maxEdif = maxEdif;
    }

    public String getUsr() {
        return usr;
    }

    public void setUsr(String usr) {
        this.usr = usr;
    }

    public List<CatCategoriasConstruccion> getCategroriasConst() {
        return em.findAllEntCopy(CatCategoriasConstruccion.class);
    }

    public CatastroServices getCatas() {
        return catas;
    }

    public void setCatas(CatastroServices catas) {
        this.catas = catas;
    }

    public String getPredioAnt() {
        return predioAnt;
    }

    public void setPredioAnt(String predioAnt) {
        this.predioAnt = predioAnt;
    }

    public Boolean getAvCalle() {
        return avCalle;
    }

    public void setAvCalle(Boolean avCalle) {
        this.avCalle = avCalle;
    }

    public FotoPredio getFoto() {
        return foto;
    }

    public void setFoto(FotoPredio foto) {
        this.foto = foto;
    }

    public Collection<CatEdificacionPisosDet> getPisos() {
        return pisos;
    }

    public void setPisos(Collection<CatEdificacionPisosDet> pisos) {
        this.pisos = pisos;
    }

    public String claveCatastral(CatPredio px) {

        String clave = Utils.claveCatastral(px);
        return clave;

    }

    public String claveCroquis(CatPredio px) {
        String clave = Utils.claveCatastral(px);
        return clave;
    }

    public String getPredialant() {
        String clave = this.predio.getClaveCat();
//        String clave =  Utils.getPredialant(this.predio);
        return clave;
    }

    public Boolean poseeDeudas(CatPredio cp) {
        Object liq = null;
        if (liq != null) {
            return Boolean.TRUE;
        } else {
            return Boolean.FALSE;
        }
    }

    public String getFichaEdifAnt() {
        return fichaEdifAnt;
    }

    public void setFichaEdifAnt(String fichaEdifAnt) {
        this.fichaEdifAnt = fichaEdifAnt;
    }

    public String getFichaEdifAct() {
        return fichaEdifAct;
    }

    public void setFichaEdifAct(String fichaEdifAct) {
        this.fichaEdifAct = fichaEdifAct;
    }

    public String getFichaModelAnt() {
        return fichaModelAnt;
    }

    public void setFichaModelAnt(String fichaModelAnt) {
        this.fichaModelAnt = fichaModelAnt;
    }

    public String getFichaModelAct() {
        return fichaModelAct;
    }

    public void setFichaModelAct(String fichaModelAct) {
        this.fichaModelAct = fichaModelAct;
    }

    public GeDocumentos getDocumento() {
        return documento;
    }

    public void setDocumento(GeDocumentos documento) {
        this.documento = documento;
    }

    public String getIdActionListenner() {
        return idActionListenner;
    }

    public void setIdActionListenner(String idActionListenner) {
        this.idActionListenner = idActionListenner;
    }

    public String getRemotteCommand() {
        return remotteCommand;
    }

    public void setRemotteCommand(String remotteCommand) {
        this.remotteCommand = remotteCommand;
    }

    public CatPredio getPredio() {
        return predio;
    }

    public void setPredio(CatPredio predio) {
        this.predio = predio;
    }

    public CatEnte getInformante() {
        return informante;
    }

    public void setInformante(CatEnte informante) {
        this.informante = informante;
    }

    public CatPredio getPredioColind() {
        return predioColind;
    }

    public void setPredioColind(CatPredio predioColind) {
        this.predioColind = predioColind;
    }

    public CtlgItem getOrientacion() {
        return orientacion;
    }

    public void setOrientacion(CtlgItem orientacion) {
        this.orientacion = orientacion;
    }

    public String getNombreLindero() {
        return nombreLindero;
    }

    public void setNombreLindero(String nombreLindero) {
        this.nombreLindero = nombreLindero;
    }

    public MainConfig getMainConfig() {
        if (mainConfig == null) {
            mainConfig = new MainConfig();
        }
        return mainConfig;
    }

    public void setMainConfig(MainConfig mainConfig) {
        this.mainConfig = mainConfig;
    }

    public CatPredioS4 getCaracteristicas() {
        return caracteristicas;
    }

    public void setCaracteristicas(CatPredioS4 caracteristicas) {
        this.caracteristicas = caracteristicas;
    }

    public CatPredioS6 getServicios() {
        return servicios;
    }

    public void setServicios(CatPredioS6 servicios) {
        this.servicios = servicios;
    }

    public String completarCeros(Number n, Integer numCaracteres) {
        try {
            if (n != null) {
                return Utils.completarCadenaConCeros(n.toString(), numCaracteres);
            }
        } catch (Exception e) {
            log.log(Level.SEVERE, "Completar con ceros", e);
        }
        return "";
    }

    public TreeNode getNodoEdificaciones() {
        return nodoEdificaciones;
    }

    public void setNodoEdificaciones(TreeNode nodoEdificaciones) {
        this.nodoEdificaciones = nodoEdificaciones;
    }

    public Boolean getVer() {
        return ver;
    }

    public void setVer(Boolean ver) {
        this.ver = ver;
    }

    public List<CatPredioEdificacion> getBloques() {
        return bloques;
    }

    public void setBloques(List<CatPredioEdificacion> bloques) {
        this.bloques = bloques;
    }

    public String generarJson(CatPredio p) {

        if (p.getCatEscrituraCollection() != null) {
            for (CatEscritura catEscritura : p.getCatEscrituraCollection()) {

            }
        }
        JsonUtils jsonUtils = new JsonUtils();
        return jsonUtils.generarJson(p);
    }

}
