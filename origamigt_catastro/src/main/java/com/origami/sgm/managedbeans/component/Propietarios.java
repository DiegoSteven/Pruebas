/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.managedbeans.component;

import com.origami.app.config.MainConfig;
import com.origami.app.config.SisVars;
import com.origami.catastro.extras.entities.ibarra.CiuCiudadano;
import com.origami.catastro.extras.procesos.ventanilla.models.Persona;
import com.origami.catastro.services.impl.ServiceDataBaseIb;
import com.origami.common.service.PersonaService;
import com.origami.common.util.JsfUtil;
import com.origami.common.util.Messages;
import com.origami.common.util.PhoneUtils;
import com.origami.common.util.Utils;
import com.origami.entitymanager.Entitymanager;
import com.origami.session.ServletSession;
import com.origami.session.UserSession;
import com.origami.sgm.bpm.managedbeans.catastro.FichaPredial;
import com.origami.sgm.database.Querys;
import com.origami.sgm.entities.*;
import com.origami.sgm.entities.models.EstadosPredio;
import com.origami.sgm.lazymodels.CatEnteLazy;
import com.origami.sgm.services.ejbs.censocat.OmegaUploader;
import com.origami.sgm.services.ejbs.censocat.UploadDocumento;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import org.primefaces.event.FileUploadEvent;

import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.*;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author Angel Navarro, AngelNavarro
 * @date 03/11/2016
 */
@Named
@ViewScoped
public class Propietarios implements Serializable {

    /**
     *
     */
    protected static final Logger LOG = Logger.getLogger(Propietarios.class.getName());

    /**
     *
     */
    protected String correo;

    /**
     *
     */
    protected String telefono;

    /**
     *
     */
    protected Boolean nuevo;

    /**
     *
     */
    protected Boolean esAnterior = Boolean.FALSE;

    /**
     *
     */
    protected Boolean edicion;

    /**
     *
     */
    protected Boolean tipoSelect;

    /**
     *
     */
    protected Boolean closeDialog = false;

    /**
     *
     */
    protected Boolean closeDialog1 = false;
    private Boolean datosTemp = false;
    private Boolean esTitular = false;
    private Boolean existeTitular = false;
    private Boolean persistir = true;

    /**
     *
     */
    protected GeDocumentos saveDocumento;

    /**
     *
     */
    protected Integer tipo;

    /**
     *
     */
    protected CatPredioPropietario pro;
    // Parametros

    /**
     *
     */
    protected String idCatPredioPro;

    /**
     *
     */
    protected String idPredio;

    /**
     *
     */
    protected String esNuevo;

    /**
     *
     */
    protected String editar;

    /**
     *
     */
    protected String anterior;

    /**
     *
     */
    protected List<CatPredioPropietario> propietariosPredio;

    /**
     *
     */
    protected CatEnte representanteLegal;

    /**
     *
     */
    protected CatEnte conyuge;

    /**
     *
     */
    protected CatEnteLazy entes;

    /**
     *
     */
    protected String mensajeDoc;

    /**
     *
     */
    protected MainConfig config;
    private String ciuCedRuc;
    private BigDecimal porcenjPart = BigDecimal.ZERO;
    private BigDecimal porcenjEdicionInicial;

    /**
     *
     */
    @jakarta.inject.Inject
    protected CatastroServices ejb;

    /**
     *
     */
    @Inject
    protected UserSession us;

    /**
     *
     */
    @jakarta.inject.Inject
    protected Entitymanager manager;

    /**
     *
     */
    @Inject
    protected UploadDocumento documentoBean;

    /**
     *
     */
    @Inject
    protected OmegaUploader fserv;

    /**
     *
     */
    @Inject
    protected ServletSession ss;

    /**
     *
     */
    @Inject
    protected ServiceDataBaseIb dataBaseIb;
    @Inject
    private PersonaService personaService;

//    @PostConstruct

    /**
     *
     */
    public void initView() {
        try {
            if (!JsfUtil.isAjaxRequest()) {
                nuevo = Boolean.valueOf(esNuevo);
                edicion = Boolean.valueOf(editar);
                if (this.ss.tieneParametro("propietarios")) {
                    propietariosPredio = (List<CatPredioPropietario>) this.ss.getParametro("propietarios");
                }

                if (nuevo) {
                    if (idPredio == null) {
                        return;
                    }
                    pro = new CatPredioPropietario();
                    pro.setPredio(this.ejb.getPredioId(Long.valueOf(idPredio)));
                    pro.setEnte(new CatEnte());
                    pro.setEsResidente(false);
                    pro.getExtras().setCiudadano(new CiuCiudadano());
                    pro.setUsuario(us.getName_user());
                    pro.setPorcentajePosecion(BigDecimal.ZERO);
                    pro.setEstado("A");
                    conyuge = new CatEnte();
                    if (Utils.isNotEmpty(this.propietariosPredio)) {
                        this.pro.setCopropietario(true);
                        getTipoPro().stream().filter(tp1 -> (tp1.getOrden() == 2)).forEachOrdered(tp1 -> {
                            this.pro.setTipo(tp1);
                        });
                        JsfUtil.update("formProp:porcePosession");
                    }
                    representanteLegal = new CatEnte();
                } else {
                    if (idCatPredioPro == null) {
                        return;
                    }
                    pro = ejb.getPredioPropietarioById(Long.valueOf(idCatPredioPro));
                    esTitular = pro.getTipo().getOrden() == 1;
                    CiuCiudadano ciudadanoEnte = (CiuCiudadano) dataBaseIb.getCiudadano(pro.getCiuCedRuc());
                    pro.getExtras().setCiudadano(ciudadanoEnte);
                    ciuCedRuc = ciudadanoEnte.getCiuCedRuc();
                    pro.setPorcentajeAvalDivision(pro.getPorcentajePosecion());
                    porcenjPart = BigDecimal.valueOf(100L);
                    this.porcenjEdicionInicial = this.pro.getPorcentajePosecion();
                    conyuge = new CatEnte();
                }
                config = new MainConfig();
                if (nuevo) {
                    pro.setPorcentajePosecion(BigDecimal.valueOf(100.00));
                }
                this.existeTitular();
                if (ss.getParametros() != null && ss.getParametros().get("DatosTemp") != null) {
                    datosTemp = Boolean.valueOf(ss.getParametros().get("DatosTemp").toString());
                }
            }
        } catch (NumberFormatException ne) {
            LOG.log(Level.SEVERE, null, ne);
        }

    }

    /**
     *
     */
    public void buscarCiudadano() {
        if (ciuCedRuc != null && !ciuCedRuc.trim().isEmpty()) {
            try {
                Persona persona = personaService.personaDinardap(new Persona(ciuCedRuc));
                if (persona != null) {
                    if ("FALLECIDO".equalsIgnoreCase(persona.getCondicionCiudadano())) {
                        JsfUtil.addErrorMessage("La persona se encuentra fallecida", "");
                        return;
                    }
                }
                CiuCiudadano ciudadanoEnte = dataBaseIb.getCiudadano(ciuCedRuc);
                if (ciudadanoEnte != null) {
                    if (persistir) {
                        if (ejb.existePropietarioPredioCiudadano(pro.getPredio(), ciudadanoEnte.getCiuCedRuc(), pro.getTipo())) {
                            JsfUtil.addErrorMessage("Cliente ya fue agregado al predio", "");
                            return;
                        }
                    } else {
                        if (Utils.isNotEmpty(this.propietariosPredio)) {
                            for (CatPredioPropietario p : this.propietariosPredio) {
                                if (p.getCiuCedRuc().compareTo(pro.getCiuCedRuc()) == 0) {
                                    JsfUtil.addErrorMessage("Cliente ya fue agregado al predio", "");
                                    return;
                                }
                            }
                        }
                    }
                    pro.getExtras().setCiudadano(ciudadanoEnte);
                } else {
                    pro.getExtras().setCiudadano(new CiuCiudadano());
                    JsfUtil.addErrorMessage(Messages.cedulaCIinvalida, "");
                }
            } catch (Exception e) {
                LOG.log(Level.SEVERE, null, e);
            }
        }
    }

    /**
     *
     */
    public void buscarEnte() {
        if (pro.getEnte().getCiRuc() != null) {
            try {
                Map paramt = new HashMap<>();
                paramt.put("ciRuc", pro.getEnte().getCiRuc());
                paramt.put("esPersona", pro.getEnte().getEsPersona());
                CatEnte newEnt = ejb.propiedadHorizontal().getCatEnteByParemt(paramt);
                if (newEnt != null) {
                    if (ejb.existePropietarioPredio(pro.getPredio(), newEnt.getId())) {
                        JsfUtil.addErrorMessage("Cliente ya fue agregado al predio", "");
                        return;
                    }
                    pro.setEnte(newEnt);
                } else {
                    JsfUtil.addErrorMessage(Messages.cedulaCIinvalida, "");
                }
            } catch (Exception e) {
                LOG.log(Level.SEVERE, null, e);
            }
        }
    }

    /**
     *
     */
    public void agregarPropietario() {
        try {
            if (pro == null) {
                JsfUtil.addErrorMessage("Error", "Debe buscar un ciudadano para poder continuar.");
                return;
            }
            if (pro.getExtras().getCiudadano().getCiuCedRuc() == null) {
                JsfUtil.addErrorMessage("Error", "Debe buscar un ciudadano para poder continuar.");
                return;
            }
            if (!verificarPorcentajeParticipacion()) {
                return;
            }
            pro.setEnte(null);
            pro.setCiuCedRuc(pro.getExtras().getCiudadano().getCiuCedRuc());
            String nombres = pro.getExtras().getCiudadano().getCiuNombreCompleto()
                    + (pro.getExtras().getOtros() == null ? "" : " " + pro.getExtras().getOtros());
            pro.getExtras().setNombresCompletos(nombres);
            pro.setFecha(new Date());
            System.out.println("datosTemp " + datosTemp);
            if (Boolean.TRUE.equals(datosTemp)) {
                pro.setEstado(EstadosPredio.TEMPORAL);
                if (pro.getId() != null) {
                    pro = ejb.guardarPropietarioCiudadano(pro, us.getName_user());
                }
            } else {
                pro.setEstado(EstadosPredio.ACTIVO);
                // Mantenemos los datos en memoria
//                pro = query.guardarPropietarioCiudadano(pro, us.getName_user());
            }
            JsfUtil.closeDialog(pro);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    /**
     *
     */
    public void modificarPropietario() {
        try {
            if (pro == null) {
                JsfUtil.addErrorMessage("Error", "No se encontro registro a actualizar");
                return;
            }
            if (pro.getCopropietario()) {
                if (!verificarPorcentajeParticipacion()) {
                    return;
                }
            }
            if (pro.getEnte() != null) {
                if (pro.getEnte().getEsTerceraEdad()) {
                    if (config.getFichaPredial().getRenderDialogUploadDocument()) {
                        if (saveDocumento == null) {
                            JsfUtil.executeJS("PF('dlgSubirDocumento').show()");
                            closeDialog = true;
                            return;
                        }
                    }
                }
                if (pro.getEnte().getDiscapacidad() != null) {
                    if (config.getFichaPredial().getRenderDialogUploadDocument()) {
                        if (!pro.getEnte().getDiscapacidad().getValor().equalsIgnoreCase("Ninguna")) {
                            if (saveDocumento == null) {
                                JsfUtil.executeJS("PF('dlgSubirDocumento').show()");
                                closeDialog = true;
                                return;
                            }
                        }
                    }
                }
            }
            String nombres = pro.getExtras().getCiudadano().getCiuNombreCompleto()
                    + (pro.getExtras().getOtros() == null ? "" : " " + pro.getExtras().getOtros());
            pro.getExtras().setNombresCompletos(nombres);
            pro.setModificado(us.getName_user());
            if (datosTemp) {
                pro.setEstado(EstadosPredio.TEMPORAL);
                if (pro.getId() != null) {
                    pro = ejb.guardarPropietario(pro, us.getName_user());
                }
            } else {
                pro.setEstado(EstadosPredio.ACTIVO);
            }

            JsfUtil.closeDialog(pro);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    /**
     *
     */
    public void cerrar() {
        JsfUtil.closeDialog(null);
    }

    /**
     * @return
     */
    public Boolean verificarPorcentajeParticipacion() {
        if (pro.getCopropietario()) {
            if (pro.getPorcentajePosecion().doubleValue() == 0) {
                JsfUtil.addErrorMessage("Nota!", "El porcentaje de posesión no puede ser igual a Cero");
                return false;
            }
        }
        if (pro.getTipo() == null) {
            JsfUtil.addErrorMessage("Nota!", "Debe Ingresar el tipo de propietario...");
            return false;
        }

        if (existeTitular() && pro.getTipo().getOrden() == 1) {
            JsfUtil.addErrorMessage("Error", "Ya existe un Titular agregado.");
            return false;
        }
        if (pro.getTipo().getOrden() != 1 && !existeTitular()) {
            JsfUtil.addErrorMessage("Error", "Debe haber por lo menos un titular.");
            return false;
        }
        if (porcenjPart.doubleValue() > 0 && !esTitular) {
            if (pro.getPorcentajePosecion().doubleValue() > porcenjPart.doubleValue()) {
                JsfUtil.addErrorMessage("Error", "Porcentaje Ingresado en mayor al del Titular.");
                this.pro.setPorcentajePosecion(porcenjPart);
                return false;
            }
        }
        BigDecimal porcentajeTemp = this.sumaProcentajeParticipacion();
        if (porcentajeTemp.doubleValue() > 100) {
            JsfUtil.addErrorMessage("Nota!", "La suma del porcentaje de parcipacion de los coopropietarios no debe exceder el 100%, la suma es: " + porcentajeTemp);
            pro.setPorcentajePosecion(BigDecimal.ZERO);
            return false;
        }
        if (!datosTemp && pro.getId() == null) {
            if (existeTitular() && pro.getTipo().getOrden() == 1) {
                JsfUtil.addErrorMessage("Error", "Ya existe un Titular agregado.");
                return false;
            }
        }
        if (pro.getTipo().getOrden() == 1 && pro.getId() == null
                && pro.getPorcentajePosecion() != null && pro.getPorcentajePosecion().doubleValue() <= 0) {
            pro.setPorcentajePosecion(BigDecimal.valueOf(100L));
        }

        return true;
    }

    /**
     * @return
     */
    public Boolean existeTitular() {
        if (Utils.isNotEmpty(this.propietariosPredio)) {
            for (CatPredioPropietario prop : this.propietariosPredio) {
                if (prop.getEstado().contains(EstadosPredio.ACTIVO)) {
                    if (nuevo) {
                        if (prop.getTipo().getOrden() == 1) {
                            porcenjPart = prop.getPorcentajePosecion();
                            if (!nuevo) {
                                porcenjPart = porcenjPart.add(porcenjEdicionInicial);
                            }
                            return true;
                        }
                    } else {
                        if (!prop.getCiuCedRuc().equalsIgnoreCase(pro.getCiuCedRuc())) {
                            if (prop.getTipo().getOrden() == 1) {
                                porcenjPart = prop.getPorcentajePosecion();
                                if (!nuevo) {
                                    porcenjPart = porcenjPart.add(porcenjEdicionInicial);
                                }
                                return true;
                            }
                        }
                    }
                }
            }
        } else {
            if (pro != null) {
                porcenjPart = pro.getPorcentajePosecion();
            }
            return false;
        }
        return false;
    }

    /**
     * @return
     */
    public BigDecimal sumaProcentajeParticipacion() {
        BigDecimal suma = BigDecimal.ZERO;
        if (Utils.isNotEmpty(this.propietariosPredio)) {
            for (CatPredioPropietario prop : this.propietariosPredio) {
                if (prop.getEstado().contains(EstadosPredio.ACTIVO)) {
                    if (prop.getCiuCedRuc() != pro.getCiuCedRuc()) {
                        suma = suma.add(prop.getPorcentajePosecion());
                    } else {
                        suma = suma.add(pro.getPorcentajePosecion());
                    }
                }
            }
        } else {
            suma = pro.getPorcentajePosecion();
        }
        return suma;
    }

    /**
     * @return
     */
    public String getCiuCedRuc() {
        return ciuCedRuc;
    }

    /**
     * @param ciuCedRuc
     */
    public void setCiuCedRuc(String ciuCedRuc) {
        this.ciuCedRuc = ciuCedRuc;
    }

    /**
     *
     */
    public void selecPropietarios() {
        if (propietariosPredio != null) {
            JsfUtil.closeDialog(propietariosPredio);
        }
    }

    /**
     *
     */
    public void agregarTelefono() {
        try {
            if (telefono == null) {
                JsfUtil.addErrorMessage("Debe Ingresar Número de Telefonico.", "");
                return;
            }
            if (!Utils.validateNumberPattern(telefono)) {
                JsfUtil.addErrorMessage("solo debe Ingresar Números", "");
                return;
            }

            if (!PhoneUtils.getValidNumber(telefono, "EC")) {
                JsfUtil.addErrorMessage("Número Telefonico invalido", "");
                return;
            }
            if (pro.getEnte().getEnteTelefonoCollection() == null) {
                pro.getEnte().setEnteTelefonoCollection(new ArrayList<EnteTelefono>());
            }
            EnteTelefono c = new EnteTelefono();
            c.setTelefono(telefono);
            c.setEnte(pro.getEnte());
            pro.getEnte().getEnteTelefonoCollection().add(c);
            telefono = null;

        } catch (Exception e) {
            Logger.getLogger(Propietarios.class
                    .getName()).log(Level.SEVERE, null, e);
        }
    }

    /**
     *
     */
    public void agregarCorreo() {
        try {
            if (correo == null) {
                JsfUtil.addErrorMessage("Debe Ingresar Correo.", "");
                return;
            }
            if (!Utils.validarEmailConExpresion(correo)) {
                JsfUtil.addErrorMessage("Correo Ingresado es invalido.", "");
                return;
            }
            if (pro.getEnte().getEnteCorreoCollection() == null) {
                pro.getEnte().setEnteCorreoCollection(new ArrayList<EnteCorreo>());
            }
            EnteCorreo c = new EnteCorreo();
            c.setEmail(correo);
            c.setEnte(pro.getEnte());
            pro.getEnte().getEnteCorreoCollection().add(c);
            correo = null;

        } catch (Exception e) {
            Logger.getLogger(Propietarios.class
                    .getName()).log(Level.SEVERE, null, e);
        }
    }

    /**
     * @return
     */
    public List<CtlgItem> getTipoPro() {
        return ejb.propiedadHorizontal().getCtlgItem("predio.propietario.tipo");
    }

    /**
     * Obtiene la lista del catalogo ctlgItem
     *
     * @param argumento
     * @return
     */
    public List<CtlgItem> getListado(String argumento) {
        return manager.findAllEntCopy(Querys.getCtlgItemaASC, new String[]{"catalogo"}, new Object[]{argumento});
    }

    /**
     * @param tipoSelect
     */
    public void buscarRes(Boolean tipoSelect) {
        this.tipoSelect = tipoSelect;
        entes = new CatEnteLazy(true);
        JsfUtil.executeJS("PF('dlgEntes').show()");
    }

    /**
     * @param ente
     */
    public void seleccionarComprador(CatEnte ente) {
        if (tipoSelect) {
            pro.getEnte().setConyuge(BigInteger.valueOf(ente.getId()));
            conyuge = ente;
        } else {
            pro.getEnte().setRepresentanteLegal(BigInteger.valueOf(ente.getId()));
            representanteLegal = ente;
        }
    }

    /**
     * @return
     */
    public List<CatNacionalidad> getNacionalidades() {
        return ejb.getNacionalidades();
    }

    /**
     * @return
     */
    public List<CatPais> getPaises() {
        return ejb.getPaises();
    }

    /**
     * @return
     */
    public List<CtlgItem> getDiscapacidades() {
        return ejb.getItemsByCatalogo("ente.discapacidad");
    }

    /**
     * @return
     */
    public String getCorreo() {
        return correo;
    }

    /**
     * @param correo
     */
    public void setCorreo(String correo) {
        this.correo = correo;
    }

    /**
     * @return
     */
    public String getTelefono() {
        return telefono;
    }

    /**
     * @param telefono
     */
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    /**
     * @return
     */
    public CatPredioPropietario getPro() {
        return pro;
    }

    /**
     * @param pro
     */
    public void setPro(CatPredioPropietario pro) {
        this.pro = pro;
    }

    /**
     * @return
     */
    public String getIdCatPredioPro() {
        return idCatPredioPro;
    }

    /**
     * @param idCatPredioPro
     */
    public void setIdCatPredioPro(String idCatPredioPro) {
        this.idCatPredioPro = idCatPredioPro;
    }

    /**
     * @return
     */
    public String getIdPredio() {
        return idPredio;
    }

    /**
     * @param idPredio
     */
    public void setIdPredio(String idPredio) {
        this.idPredio = idPredio;
    }

    /**
     * @return
     */
    public Boolean getNuevo() {
        return nuevo;
    }

    /**
     * @param nuevo
     */
    public void setNuevo(Boolean nuevo) {
        this.nuevo = nuevo;
    }

    /**
     * @return
     */
    public String getEsNuevo() {
        return esNuevo;
    }

    /**
     * @param esNuevo
     */
    public void setEsNuevo(String esNuevo) {
        this.esNuevo = esNuevo;
    }

    /**
     * @return
     */
    public List<CatPredioPropietario> getPropietariosPredio() {
        return propietariosPredio;
    }

    /**
     * @param propietariosPredio
     */
    public void setPropietariosPredio(List<CatPredioPropietario> propietariosPredio) {
        this.propietariosPredio = propietariosPredio;
    }

    /**
     * @return
     */
    public Boolean getEdicion() {
        return edicion;
    }

    /**
     * @param edicion
     */
    public void setEdicion(Boolean edicion) {
        this.edicion = edicion;
    }

    /**
     * @return
     */
    public String getEditar() {
        return editar;
    }

    /**
     * @param editar
     */
    public void setEditar(String editar) {
        this.editar = editar;
    }

    /**
     * @return
     */
    public CatEnte getRepresentanteLegal() {
        return representanteLegal;
    }

    /**
     * @param representanteLegal
     */
    public void setRepresentanteLegal(CatEnte representanteLegal) {
        this.representanteLegal = representanteLegal;
    }

    /**
     * @return
     */
    public CatEnte getConyuge() {
        return conyuge;
    }

    /**
     * @param conyuge
     */
    public void setConyuge(CatEnte conyuge) {
        this.conyuge = conyuge;
    }

    /**
     * @return
     */
    public CatEnteLazy getEntes() {
        return entes;
    }

    /**
     * @param entes
     */
    public void setEntes(CatEnteLazy entes) {
        this.entes = entes;
    }

    /**
     * @param event
     */
    public void handleFileDocumentBySave(FileUploadEvent event) {
        try {
            Date d = new Date();
            File file = new File(SisVars.rutaRepotiorioArchivo + d.getTime() + event.getFile().getFileName());

            InputStream is;
            is = event.getFile().getInputStream();
            OutputStream out = new FileOutputStream(file);
            byte buf[] = new byte[1024];
            int len;
            while ((len = is.read(buf)) > 0) {
                out.write(buf, 0, len);
            }

            Long documentoId = fserv.uploadFile(event.getFile().getInputStream(), event.getFile().getFileName(), event.getFile().getContentType());
            documentoBean.setFechaCreacion(new Date());
            documentoBean.setNombre(event.getFile().getFileName());
            try {
                if (this.pro.getEnte().getId() == null) {
                    documentoBean.setRaiz(this.pro.getEnte().getId());
                } else {
                    documentoBean.setRaiz(0L);
                }
            } catch (Exception e) {
            }
            documentoBean.setContentType(event.getFile().getContentType());
            documentoBean.setDocumentoId(documentoId);
            switch (tipo) {
                case 1:
                    documentoBean.setIdentificacion("Tercera Edad");
                    break;
                case 2:
                    documentoBean.setIdentificacion("Discapacidad");
                    break;
                case 3:
                    documentoBean.setIdentificacion("Coopropietarios");
                    break;
            }
            saveDocumento = documentoBean.saveDocumento();
            if (closeDialog1) {
                agregarPropietario();
            }
            if (closeDialog) {
                modificarPropietario();
            }
            is.close();
            out.close();
            JsfUtil.addInformationMessage("Nota1", "Archivo cargado Satisfactoriamente");
        } catch (IOException e) {
            Logger.getLogger(FichaPredial.class.getName()).log(Level.SEVERE, null, e);
        }
    }

    /**
     * @return
     */
    public Integer getTipo() {
        return tipo;
    }

    /**
     * @param tipo
     */
    public void setTipo(Integer tipo) {
        this.tipo = tipo;
        switch (tipo) {
            case 1:
                mensajeDoc = "Ingrese pdf del 'DOCUMENTO DE IDENTIDAD'";
                break;
            case 2:
                mensajeDoc = "Ingrese pdf del 'CARNET DE DISCAPACIDAD'";
                break;
            case 3:
                mensajeDoc = "Ingrese pdf de la 'DECLARATORIA DE PROPIEDAD HORINZONTAL'";
                break;
        }
    }

    /**
     * @return
     */
    public String getMensajeDoc() {
        return mensajeDoc;
    }

    /**
     * @param mensajeDoc
     */
    public void setMensajeDoc(String mensajeDoc) {
        this.mensajeDoc = mensajeDoc;
    }

    /**
     * @return
     */
    public MainConfig getConfig() {
        return config;
    }

    /**
     * @param config
     */
    public void setConfig(MainConfig config) {
        this.config = config;
    }

    /**
     * @return
     */
    public Boolean getEsAnterior() {
        return esAnterior;
    }

    /**
     * @param esAnterior
     */
    public void setEsAnterior(Boolean esAnterior) {
        this.esAnterior = esAnterior;
    }

    /**
     * @return
     */
    public String getAnterior() {
        return anterior;
    }

    /**
     * @param anterior
     */
    public void setAnterior(String anterior) {
        this.anterior = anterior;
    }

    /**
     * @return
     */
    public Boolean getPersistir() {
        return persistir;
    }

    /**
     * @param persistir
     */
    public void setPersistir(Boolean persistir) {
        this.persistir = persistir;
    }

    /**
     * @return
     */
    public Boolean getEsTitular() {
        return esTitular;
    }

    /**
     * @return
     */
    public BigDecimal getPorcenjPart() {
        return porcenjPart;
    }

    /**
     * @return
     */
    public boolean existenAccionistas() {
        if (Utils.isNotEmpty(this.propietariosPredio)) {
            return this.propietariosPredio.size() > 1;
        } else {
            return (nuevo && pro.getCopropietario());
        }
    }
}
