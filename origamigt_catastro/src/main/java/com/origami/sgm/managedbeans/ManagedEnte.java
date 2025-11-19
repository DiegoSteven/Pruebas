/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.managedbeans;

import com.origami.app.config.SisVars;
import com.origami.catastro.extras.procesos.ventanilla.models.Persona;
import com.origami.common.service.PersonaService;
import com.origami.common.util.*;
import com.origami.entitymanager.Entitymanager;
import com.origami.session.UserSession;
import com.origami.sgm.database.Querys;
import com.origami.sgm.entities.CatEnte;
import com.origami.sgm.entities.CtlgItem;
import com.origami.sgm.entities.EnteCorreo;
import com.origami.sgm.entities.EnteTelefono;
import com.origami.sgm.entities.models.DatoSeguro;
import com.origami.sgm.lazymodels.CatEnteLazy;
import com.origami.sgm.services.interfaces.SeqGenMan;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import org.primefaces.event.SelectEvent;

import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.servlet.http.HttpServletRequest;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Bean que permite administrar la tabla CatEnte, que para esta version solo es
 * para el registro de usuario.
 *
 * @author Administrador
 */
@Named
@ViewScoped
public class ManagedEnte implements Serializable {

    /**
     *
     */
    public static final Long serialVersionUID = 1L;

    private static final Logger LOG = Logger.getLogger(ManagedEnte.class.getName());

    @jakarta.inject.Inject
    private Entitymanager acl;

    @jakarta.inject.Inject
    private SeqGenMan seqServices;

    @jakarta.inject.Inject
    private CatastroServices services;

    //    @javax.inject.Inject
//    private DatoSeguroServices datoSeguroSeguro;
    @Inject
    private UserSession session;

    private String emailNew;
    private String tlfnNew;
    private VerCedulaUtils vcu;
    private CatEnte enteNew;
    private CatEnte enteEdit;
    private List<EnteCorreo> listCorreos;
    private List<EnteTelefono> listTlfs;
    private Boolean esPersona = true;
    private Boolean esNatural = true;
    private Boolean autorizado = false;
    private Boolean tieneDiscapacidad = false;
    private EnteCorreo email;
    private EnteTelefono telefono;
    private Long id;

    private Integer tipoEnte;
    private CatEnteLazy entesLazy;
    @Inject
    private PersonaService personaService;

    /**
     *
     */
    public void doPreRenderView() {
        if (!JsfUtil.isAjaxRequest()) {
            iniView();
        }
    }

    /**
     *
     */
    protected void iniView() {
        HttpServletRequest request = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext()
                .getRequest();
        if (request.getParameter("param") != null) {
            id = Long.valueOf(request.getParameter("param"));
        } else {
            this.inicializarVariables();
        }
        if (id != null) {
            enteEdit = (CatEnte) acl.find(CatEnte.class, id);
            listCorreos = enteEdit.getEnteCorreoCollection();
            listTlfs = enteEdit.getEnteTelefonoCollection();
        } else {
            enteEdit = new CatEnte();
            this.inicializarVariables();
        }
        entesLazy = new CatEnteLazy(esPersona);
        if (session.esLogueado()) {
            autorizado = session.getIsAdmin();
        }
        tipoEnte = 1;
        enteNew = new CatEnte();
    }

    /**
     * Verifica si existe el número de documento de que se ha ingresado.
     */
    public void existeCedula() {
        BigInteger RepLegal = null;
        Boolean esPer = enteNew.getEsPersona();
        switch (tipoEnte) {
            case 1:
                esPer = true;
                break;
            case 2:
                esPer = false;
                break;
            default:
                esPer = false;
                break;
        }
        final String identificacion = enteNew.getCiRuc();
        CatEnte enteTemp;
        try {
            DatoSeguro datSeg = null;
            if (enteNew.getCiRuc() == null || identificacion.trim().length() == 0) {
                return;
            }
            if (esPer) {
                datSeg = verificarEnte(enteNew.getCiRuc(), false);
            }

            if (enteNew.getRepresentanteLegal() != null
                    && enteNew.getRepresentanteLegal().compareTo(BigInteger.ZERO) > 0) {
                RepLegal = enteNew.getRepresentanteLegal();
            }
            enteTemp = personaService.buscarPersona(new Persona(identificacion));
//            enteTemp = (CatEnte) acl.find(Querys.getEnteByIdent, new String[]{"ciRuc"},
//                    new Object[]{identificacion});
            // Long temp = services.existeEnteByCiRuc(new String[]{"ciRuc"}, new
            // Object[]{enteNew.getCiRuc()});
            if (enteTemp == null && datSeg != null) {
//                enteNew = datoSeguroSeguro.llenarEnte(datSeg, enteNew, false);
                enteNew.setCiRuc(identificacion);
            } else {
                if (enteTemp != null) {
                    enteNew = enteTemp;
                    listCorreos = enteTemp.getEnteCorreoCollection();
                    listTlfs = enteTemp.getEnteTelefonoCollection();
                } else {
                    enteNew = new CatEnte();
                    enteNew.setCiRuc(identificacion);
                    enteNew.setEsPersona(esPer);
                }
            }
            if (RepLegal != null) {
                enteNew.setRepresentanteLegal(RepLegal);
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
        JsfUtil.update("formNewClient:tabNewEnte");
    }

    /**
     * @return
     */
    public List<CtlgItem> getDiscapacidades() {
        return services.getItemsByCatalogo("ente.discapacidad");
    }

    private DatoSeguro verificarEnte(String CiRuc, Boolean empresa) {
        DatoSeguro data = null;
        try {
//            data = datoSeguroSeguro.getDatos(CiRuc, empresa, 0);
//            if (data == null) {
//                return null;
//            }
            return data;
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Error al validar", e);
        }
        return null;
    }

    /**
     *
     */
    public void cambioTipoPersona() {
        if (tipoEnte == 1) {
            esPersona = true;
        }
        if (tipoEnte == 2) {
            esPersona = false;
        }
        entesLazy = new CatEnteLazy(esPersona);
        JsfUtil.update("formEnte:dtuser");
    }

    /**
     *
     */
    public void inicializarVariables() {
        emailNew = "";
        tlfnNew = "";
        listCorreos = new ArrayList<>();
        listTlfs = new ArrayList<>();
    }

    /**
     * @param e
     */
    public void cargarListas(CatEnte e) {
        if (e.getEnteCorreoCollection() != null) {
            for (EnteCorreo c : e.getEnteCorreoCollection()) {
                listCorreos.add(c);
            }
        }
        if (e.getEnteTelefonoCollection() != null) {
            for (EnteTelefono t : e.getEnteTelefonoCollection()) {
                listTlfs.add(t);
            }
        }
    }

    /**
     *
     */
    public void openDlgNew() {
        enteNew = new CatEnte();
        esNatural = true;
        this.inicializarVariables();
        JsfUtil.update("formNewClient");
        JsfUtil.executeJS("PF('dlgNewClient').show();");
    }

    /**
     * @param e
     */
    public void openDlgEdit(CatEnte e) {
        enteEdit = e;
        if (e.getEsPersona()) {
            tipoEnte = 1;
            enteEdit.setExcepcionales(false);
        }
        if (!e.getEsPersona()) {
            tipoEnte = 2;
            enteEdit.setExcepcionales(false);
        }
        if (e.getCiRuc().length() > 14) {
            tipoEnte = 3;
            enteEdit.setExcepcionales(true);
        }
        this.inicializarVariables();
        this.cargarListas(e);
        JsfUtil.update("formEditUser");
        JsfUtil.executeJS("PF('dlgEditClient').show();");
    }

    /**
     * @param e
     */
    public void openDlgDetalle(CatEnte e) {
        listCorreos = new ArrayList<>();
        listTlfs = new ArrayList<>();
        enteEdit = e;
        this.cargarListas(e);
        JsfUtil.update("formDetalleCliente");
        JsfUtil.executeJS("PF('dlgDetalleClient').show();");
    }

    /**
     *
     */
    public void agregarEmail() {
        if (emailNew != null) {
            emailNew = emailNew.trim();
            Boolean flag = true;
            for (EnteCorreo c : listCorreos) {
                if (c.getEmail().equals(emailNew)) {
                    flag = false;
                }
            }
            if (flag) {
                if (Utils.validarEmailConExpresion(emailNew)) {
                    email = new EnteCorreo();
                    email.setEmail(emailNew);
                    listCorreos.add(email);
                    emailNew = "";
                } else {
                    JsfUtil.addErrorMessage(Messages.correoInvalido, "");
                }
            } else {
                JsfUtil.addErrorMessage(Messages.elementoRepetido, "");
            }
        } else {
            JsfUtil.addErrorMessage(Messages.campoVacio, "");
        }
    }

    /**
     * @param email
     */
    public void eliminarEmail(EnteCorreo email) {
        if (email.getId() != null) {
            listCorreos.remove(email);
            acl.delete(email);
        } else {
            int ind = -1;
            int cont = 0;
            for (EnteCorreo co : listCorreos) {
                if (co.getEmail().equals(email.getEmail())) {
                    ind = cont;
                }
                cont++;
            }
            if (ind >= 0) {
                listCorreos.remove(ind);
            }
        }
    }

    /**
     *
     */
    public void agregarTlfn() {
        if (tlfnNew != null) {
            tlfnNew = tlfnNew.trim();
            Boolean flag = true;
            for (EnteTelefono t : listTlfs) {
                if (t.getTelefono().equals(tlfnNew)) {
                    flag = false;
                }
            }
            if (flag) {
                if (Utils.validateNumberPattern(tlfnNew)) {
                    if (PhoneUtils.getValidNumber(tlfnNew, SisVars.region)) {
                        telefono = new EnteTelefono();
                        telefono.setTelefono(tlfnNew);
                        listTlfs.add(telefono);
                        tlfnNew = "";
                    } else {
                        JsfUtil.addErrorMessage(Messages.tlfnInvalido, "");
                    }
                } else {
                    JsfUtil.addErrorMessage(Messages.tlfnInvalido, "");
                }
            } else {
                JsfUtil.addErrorMessage(Messages.elementoRepetido, "");
            }
        } else {
            JsfUtil.addErrorMessage(Messages.campoVacio, "");
        }
    }

    /**
     * @param tlfn
     */
    public void eliminarTlfn(EnteTelefono tlfn) {
        if (tlfn.getId() != null) {
            listTlfs.remove(tlfn);
            acl.delete(tlfn);
        } else {
            int ind = -1;
            int cont = 0;
            for (EnteTelefono te : listTlfs) {
                if (te.getTelefono().equals(tlfn.getTelefono())) {
                    ind = cont;
                }
                cont++;
            }
            if (ind >= 0) {
                listTlfs.remove(ind);
            }
        }
    }

    /**
     * @param e
     * @return
     */
    public Boolean validarEnte(CatEnte e) {
        if (e.getCiRuc() != null) {
            Long ide = services.existeEnteByCiRuc(new String[]{"ciRuc"}, new Object[]{e.getCiRuc()});
            if (ide != null) {
                if (e.getId() != null) {
                    if (ide.compareTo(e.getId()) == 0) {

                    } else {
                        JsfUtil.addErrorMessage("Advertencia",
                                "Ya existe un cliente con el mismo número de documento.");
                        return false;
                    }
                } else {
                    JsfUtil.addWarningMessage("Advertencia", "Ya existe un cliente con el mismo número de documento.");
                    return false;
                }
            }
            if (e.getEsPersona()) {
                return ((e.getApellidos() != null) && (e.getNombres() != null));
            } else {
                return e.getRazonSocial() != null;
            }

        } else {
            return false;
        }
    }

    /**
     *
     */
    public void editarEnte() {
        CatEnte temp;

        if (tipoEnte == 1) {
            esNatural = true;
            enteEdit.setExcepcionales(false);
        }
        if (tipoEnte == 2) {
            esNatural = false;
            enteEdit.setExcepcionales(false);
        }
        if (tipoEnte == 3) {
            // enteEdit.setEsPersona(true);
            enteEdit.setExcepcionales(true);
            if ((temp = seqServices.guardarOActualizarEnte(enteEdit)) != null) {
                temp.setEnteCorreoCollection(listCorreos);
                temp.setEnteTelefonoCollection(listTlfs);
                acl.editarEnteCorreosTlfns(temp);
                JsfUtil.redirectFaces("/generic/entefaces.xhtml");
            } else {
                JsfUtil.addErrorMessage("Error", "No se pudo guardar el ente");
            }
            return;
        }

        enteEdit.setEsPersona(esNatural);

        if (this.validarEnte(enteEdit)) {
            try {
                enteEdit.setUserMod(session.getName_user());
                enteEdit.setFechaMod(new Date());
                enteEdit.setEnteCorreoCollection(listCorreos);
                enteEdit.setEnteTelefonoCollection(listTlfs);
                Boolean b = acl.editarEnteCorreosTlfns(enteEdit);
                if (b) {
                    JsfUtil.redirectFaces("/generic/entefaces.xhtml");
                } else {
                    JsfUtil.addErrorMessage(Messages.problemaConexion, "");
                }
            } catch (Exception e) {
                Logger.getLogger(ManagedEnte.class.getName()).log(Level.SEVERE, null, e);
            }
        } else {
            JsfUtil.addErrorMessage(Messages.faltanCampos, "");
        }
    }

    /**
     *
     */
    public void guardarEnte() {
        CatEnte temp;
        if (tipoEnte == 1) {
            enteNew.setEsPersona(true);
        } else if (tipoEnte == 2) {
            enteNew.setEsPersona(false);
        }
        if (tipoEnte == 3) {
            enteNew.setExcepcionales(true);
            setearValoresEnteNew();
            if ((temp = seqServices.guardarOActualizarEnte(enteNew)) != null) {
                // temp.setEnteCorreoCollection(listCorreos);
                // temp.setEnteTelefonoCollection(listTlfs);
                // acl.editarEnteCorreosTlfns(temp);
                JsfUtil.redirectFaces("/generic/entefaces.xhtml");
            } else {
                JsfUtil.addErrorMessage("Error", "No se pudo guardar el ente");
            }
            return;
        }

        if (this.validarEnte(enteNew)) {
            try {
                if (this.existeEnte(enteNew.getCiRuc())) {
                    JsfUtil.addErrorMessage(Messages.ciRucExiste, "");
                    enteEdit = enteNew;
                    editarEnte();
                } else {
                    vcu = new VerCedulaUtils();
                    if (vcu.comprobarDocumento(enteNew.getCiRuc())) { // verificar
                        this.setearValoresEnteNew();
                    } else {
                        JsfUtil.addErrorMessage(Messages.cedulaCIinvalida, "");
                    }
                }
            } catch (Exception e) {
                Logger.getLogger(ManagedEnte.class.getName()).log(Level.SEVERE, null, e);
            }
        } else {
            JsfUtil.addErrorMessage(Messages.faltanCampos, "");
        }
    }

    /**
     *
     */
    public void setearValoresEnteNew() {
        enteNew.setUserCre(session.getName_user());
        enteNew.setFechaCre(new Date());
        if (!listCorreos.isEmpty()) {
            enteNew.setEnteCorreoCollection(listCorreos);
        }
        if (!listTlfs.isEmpty()) {
            enteNew.setEnteTelefonoCollection(listTlfs);
        }
        enteNew = acl.guardarEnteCorreosTlfns(enteNew);
        if (enteNew.getId() != null) {
            JsfUtil.redirectFaces("/generic/entefaces.xhtml");
        } else {
            JsfUtil.addErrorMessage(Messages.problemaConexion, "");
        }
    }

    /**
     * @return
     */
    public Boolean getEsPeronalNat() {
        switch (tipoEnte) {
            case 1:
                return true;
            case 2:
                return false;
            default:
                if (enteEdit != null && enteEdit.getId() != null) {
                    return enteEdit.getEsPersona();
                } else {
                    return enteNew.getEsPersona();
                }
        }
    }

    /**
     * @param ciruc
     * @return
     */
    public Boolean existeEnte(String ciruc) {
        CatEnte temp = (CatEnte) acl.find(Querys.getEnteByIdent, new String[]{"ciRuc"}, new Object[]{ciruc});
        return temp != null;
    }

    /**
     *
     */
    public void buscarRes() {
        JsfUtil.openDialog("/resources/dialog/dialogEnte", null, "75%", null);
    }

    /**
     * @param event
     */
    public void representanteLegal(SelectEvent event) {
        enteNew.setRepresentanteLegal(BigInteger.valueOf(((CatEnte) EntityBeanCopy.clone(event.getObject())).getId()));
    }

    /**
     * @param event
     */
    public void representanteLegalEdit(SelectEvent event) {
        enteEdit.setRepresentanteLegal(BigInteger.valueOf(((CatEnte) EntityBeanCopy.clone(event.getObject())).getId()));
    }

    /**
     * @param idRepLagal
     * @return
     */
    public String nombreRepresentante(BigInteger idRepLagal) {
        try {
            if (idRepLagal != null) {
                CatEnte temp = (CatEnte) EntityBeanCopy.clone(acl.find(CatEnte.class, idRepLagal.longValue()));
                if (temp != null) {
                    return temp.getNombreCompleto();
                }
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Nombre Representante", e);
        }
        return null;

    }

    /**
     * @return
     */
    public CatEnteLazy getEntesLazy() {
        return entesLazy;
    }

    /**
     * @param entesLazy
     */
    public void setEntesLazy(CatEnteLazy entesLazy) {
        this.entesLazy = entesLazy;
    }

    /**
     * @return
     */
    public Boolean getEsPersona() {
        return esPersona;
    }

    /**
     * @param esPersona
     */
    public void setEsPersona(Boolean esPersona) {
        this.esPersona = esPersona;
    }

    /**
     * @return
     */
    public CatEnte getEnteEdit() {
        return enteEdit;
    }

    /**
     * @param enteEdit
     */
    public void setEnteEdit(CatEnte enteEdit) {
        this.enteEdit = enteEdit;
    }

    /**
     * @return
     */
    public String getEmailNew() {
        return emailNew;
    }

    /**
     * @param emailNew
     */
    public void setEmailNew(String emailNew) {
        this.emailNew = emailNew;
    }

    /**
     * @return
     */
    public String getTlfnNew() {
        return tlfnNew;
    }

    /**
     * @param tlfnNew
     */
    public void setTlfnNew(String tlfnNew) {
        this.tlfnNew = tlfnNew;
    }

    /**
     * @return
     */
    public Boolean getEsNatural() {
        return esNatural;
    }

    /**
     * @param esNatural
     */
    public void setEsNatural(Boolean esNatural) {
        this.esNatural = esNatural;
    }

    /**
     * @return
     */
    public CatEnte getEnteNew() {
        return enteNew;
    }

    /**
     * @param enteNew
     */
    public void setEnteNew(CatEnte enteNew) {
        this.enteNew = enteNew;
    }

    /**
     * @return
     */
    public Boolean getAutorizado() {
        return autorizado;
    }

    /**
     * @param autorizado
     */
    public void setAutorizado(Boolean autorizado) {
        this.autorizado = autorizado;
    }

    /**
     * @return
     */
    public List<EnteCorreo> getListCorreos() {
        return listCorreos;
    }

    /**
     * @param listCorreos
     */
    public void setListCorreos(List<EnteCorreo> listCorreos) {
        this.listCorreos = listCorreos;
    }

    /**
     * @return
     */
    public List<EnteTelefono> getListTlfs() {
        return listTlfs;
    }

    /**
     * @param listTlfs
     */
    public void setListTlfs(List<EnteTelefono> listTlfs) {
        this.listTlfs = listTlfs;
    }

    /**
     * @return
     */
    public UserSession getSession() {
        return session;
    }

    /**
     * @param session
     */
    public void setSession(UserSession session) {
        this.session = session;
    }

    /**
     * @return
     */
    public Integer getTipoEnte() {
        return tipoEnte;
    }

    /**
     * @param tipoEnte
     */
    public void setTipoEnte(Integer tipoEnte) {
        this.tipoEnte = tipoEnte;
    }

    /**
     * @return
     */
    public Boolean getTieneDiscapacidad() {
        return tieneDiscapacidad;
    }

    /**
     * @param tieneDiscapacidad
     */
    public void setTieneDiscapacidad(Boolean tieneDiscapacidad) {
        this.tieneDiscapacidad = tieneDiscapacidad;
    }

}
