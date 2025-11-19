/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.managedbeans.component;

import com.origami.common.util.JsfUtil;
import com.origami.common.util.PhoneUtils;
import com.origami.common.util.Utils;
import com.origami.sgm.entities.CatEnte;
import com.origami.sgm.entities.CtlgItem;
import com.origami.sgm.entities.EnteCorreo;
import com.origami.sgm.entities.EnteTelefono;
import com.origami.sgm.lazymodels.CatEnteLazy;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.primefaces.event.SelectEvent;

/**
 *
 * @author Angel Navarro
 */
@Named
@ViewScoped
public class EntesBean implements Serializable {

    private static final Logger LOG = Logger.getLogger(EntesBean.class.getName());

// variables de validaciones
    private Integer tipoEnte = 1;
    private Boolean tipoSelect;
    private Long idEnte;
    private Boolean nuevo = false;
    private String verTemp;
    private Boolean ver;
    private String esPersona;
    private String ciRuc;

// variables general
    private CatEnte ente;
    private CatEnte entidadTemp;
    private CatEnte representanteLegal;
    private CatEnte conyuge;

// Inject
    @Inject
    private CatastroServices serv;

    // LAZY
    private CatEnteLazy entes;

    /**
     *
     */
    public void load() {
        if (!JsfUtil.isAjaxRequest()) {
            if (idEnte == null) { // nuevo
                System.out.println("Es persona " + esPersona);
                Boolean persona = null;
                persona = Boolean.valueOf(esPersona == null ? Boolean.TRUE.toString() : esPersona);
                ente = new CatEnte(null, persona, "A");
                if (persona) {
                    tipoEnte = 1;
                } else {
                    tipoEnte = 2;
                }
                ente.setCiRuc(ciRuc);
                ente.setExcepcionales(false);
            } else {
//                ente = phServ.getFichaServices().getCatEnteById(idEnte);
            }
            if (ente.getEsPersona()) {
                conyuge = new CatEnte();
            } else {
                representanteLegal = new CatEnte();
            }
            this.cargarDefault();
        }
    }

    private void cargarDefault() {
        if (ente.getTipoDocumento() == null) {
            ente.setTipoDocumento(serv.getDefaultItem("ente.tipo_documento"));
        }
        if (ente.getEstadoCivil() == null) {
            ente.setEstadoCivil(serv.getDefaultItem("ente.estado_civil"));
        }
        if (ente.getDiscapacidad() == null) {
            ente.setDiscapacidad(serv.getDefaultItem("ente.discapacidad"));
        }
    }

    /**
     *
     */
    public void buscarEnte() {
        try {
            if (ente.getCiRuc() == null) {
                return;
            }
            if (ente.getCiRuc().length() == 0) {
                return;
            }
            CatEnte temp = null;
//            CatEnte temp = phServ.getPermiso().getCatEnteByCiRuc(ente.getCiRuc());
            if (temp == null) {
                JsfUtil.addErrorMessage("Error!", "Numero de identificacion invalido.");
            } else {
                ente = temp;
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    /**
     *
     */
    public void guardarEnte() {
        if (ente.getEsPersona() && !ente.getExcepcionales()) {
            if (ente.getCiRuc() == null || ente.getCiRuc().length() == 0) {
                JsfUtil.addErrorMessage("Error!", "Debe ingresar el numero de Identificacion.");
                return;
            }
            if (ente.getNombres() == null || ente.getNombres().length() == 0) {
                JsfUtil.addErrorMessage("Error!", "Debe ingresar los Nombres.");
                return;
            }
            if (ente.getApellidos() == null || ente.getApellidos().length() == 0) {
                JsfUtil.addErrorMessage("Error!", "Debe ingresar los Apellidos.");
                return;
            }
        } else if (!ente.getEsPersona() && !ente.getExcepcionales()) {
            if (ente.getCiRuc() == null || ente.getCiRuc().length() == 0) {
                JsfUtil.addErrorMessage("Error!", "Debe ingresar el numero de Identificacion.");
                return;
            }
            if (ente.getRazonSocial() == null || ente.getRazonSocial().length() == 0) {
                JsfUtil.addErrorMessage("Error!", "Debe ingresar los Nombres.");
                return;
            }
        }
        if (!ente.getEsPersona()) {

        }
        Long ide = serv.existeEnteByCiRuc(new String[]{"ciRuc"}, new Object[]{ente.getCiRuc()});
        if (ide != null) {
            if (ente.getId() != null) {
                if (ide.compareTo(ente.getId()) == 0) {
                } else {
                    JsfUtil.addErrorMessage("Advertencia", "Ya existe un cliente con el mismo número de documento.");
                }
            } else {
                JsfUtil.addErrorMessage("Advertencia", "Ya existe un cliente con el mismo número de documento.");
            }
        }
//        ente = phServ.guardarOActualizarEnteCorreosTlfns(ente);
        JsfUtil.closeDialog(ente);
    }

    /**
     *
     */
    public void cerrar() {
        JsfUtil.closeDialog(null);
    }

    /**
     *
     */
    public void agregarCorreo() {
        if (ente.getCorreo() == null) {
            JsfUtil.addErrorMessage( "Debe Ingresar Correo.", "");
            return;
        }
        if (!Utils.validarEmailConExpresion(ente.getCorreo())) {
            JsfUtil.addErrorMessage( "Correo Ingresado es invalido.", "");
            return;
        }
        try {
            EnteCorreo correo = new EnteCorreo();
            correo.setEnte(ente);
            ente.getEnteCorreoCollection().add(correo);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    /**
     *
     */
    public void agregarCorreoProvicional() {
        try {
            EnteCorreo correoProvicional = new EnteCorreo();
            correoProvicional.setEmail("no_ingreso_correo@hotmail.com");
            correoProvicional.setEnte(ente);
            ente.getEnteCorreoCollection().add(correoProvicional);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }

    }

    /**
     *
     * @param corr
     */
    public void eliminarCorreo(EnteCorreo corr) {
        int index = 0;
        if (corr.getId() != null) {
            index = ente.getEnteCorreoCollection().indexOf(corr);
        } else {
            for (EnteCorreo ec : ente.getEnteCorreoCollection()) {
                if (ec.getEmail().equals(corr.getEmail())) {
                    break;
                }
                index++;
            }
        }
        ente.getEnteCorreoCollection().remove(index);
    }

    /**
     *
     */
    public void agregarTelefono() {
        if (ente.getTelefono() == null) {
            JsfUtil.addErrorMessage( "Debe Ingresar Número de Telefonico.", "");
            return;
        }
        if (!Utils.validateNumberPattern(ente.getTelefono())) {
            JsfUtil.addErrorMessage( "solo debe Ingresar Números", "");
            return;
        }

        if (!PhoneUtils.getValidNumber(ente.getTelefono(), "EC")) {
            JsfUtil.addErrorMessage( "Número Telefonico invalido", "");
            return;
        }
        try {
            EnteTelefono telefono = new EnteTelefono();
            telefono.setEnte(ente);
            ente.getEnteTelefonoCollection().add(telefono);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
        JsfUtil.update("formEditEnt:dtTel");
    }

    /**
     *
     * @param tel
     */
    public void eliminarTelefono(EnteTelefono tel) {
        int index = 0;
        if (tel.getId() != null) {
            index = ente.getEnteTelefonoCollection().indexOf(tel);
        } else {
            for (EnteTelefono ec : ente.getEnteTelefonoCollection()) {
                if (ec.getTelefono().equals(tel.getTelefono())) {
                    break;
                }
                index++;
            }
        }
        ente.getEnteTelefonoCollection().remove(index);
    }

    /**
     *
     */
    public void setPersona() {
        switch (tipoEnte) {
            case 3:
                ente.setExcepcionales(true);
                break;
            case 2:
                ente.setEsPersona(false);
                break;
            default:
                ente.setEsPersona(true);
                break;
        }
    }

    /**
     *
     * @return
     */
    public String getTipoIdentificacionPersona() {
        switch (tipoEnte) {
            case 3:
                return "(*)Identificación:";
            case 2:
                return "(*)R.U.C.:";
            default:
                return "(*)Cédula:";
        }
    }

    /**
     *
     * @param tipoSelect
     */
    public void buscarRes(Boolean tipoSelect) {
        this.tipoSelect = tipoSelect;
        entes = new CatEnteLazy(true);
        JsfUtil.executeJS("PF('dlgEntes').show()");
    }

    /**
     *
     * @param ente
     */
    public void seleccionarComprador(CatEnte ente) {
        if (tipoSelect) {
            ente.setConyuge(BigInteger.valueOf(ente.getId()));
            conyuge = ente;
        } else {
            ente.setRepresentanteLegal(BigInteger.valueOf(ente.getId()));
            representanteLegal = ente;
        }
    }

    /**
     *
     * @param event
     */
    public void onItemSelect(SelectEvent event) {
        ente = entidadTemp;
        JsfUtil.closeDialog(ente);
    }

    /**
     *
     * @param query
     * @return
     */
    public List<CatEnte> completarEntidades(String query) {
        if (query != null) {
            ente.setRazonSocial(query);
//            List<CatEnte> tempEntes = service.getEntesByRazonSocial(query);
//            if (!tempEntes.isEmpty()) {
//                return tempEntes;
//            }
        }
        return null;
    }

    /**
     *
     * @param catalogo
     * @return
     */
    public List<CtlgItem> getListado(String catalogo) {
        return serv.getItemsByCatalogo(catalogo);
    }

    /**
     *
     * @return
     */
    public Integer getTipoEnte() {
        return tipoEnte;
    }

    /**
     *
     * @param tipoEnte
     */
    public void setTipoEnte(Integer tipoEnte) {
        this.tipoEnte = tipoEnte;
    }

    /**
     *
     * @return
     */
    public Long getIdEnte() {
        return idEnte;
    }

    /**
     *
     * @param idEnte
     */
    public void setIdEnte(Long idEnte) {
        this.idEnte = idEnte;
    }

    /**
     *
     * @return
     */
    public Boolean getVer() {
        return ver;
    }

    /**
     *
     * @param ver
     */
    public void setVer(Boolean ver) {
        this.ver = ver;
    }

    /**
     *
     * @return
     */
    public CatEnte getEnte() {
        return ente;
    }

    /**
     *
     * @param ente
     */
    public void setEnte(CatEnte ente) {
        this.ente = ente;
    }

    /**
     *
     * @return
     */
    public CatEnte getRepresentanteLegal() {
        return representanteLegal;
    }

    /**
     *
     * @param representanteLegal
     */
    public void setRepresentanteLegal(CatEnte representanteLegal) {
        this.representanteLegal = representanteLegal;
    }

    /**
     *
     * @return
     */
    public CatEnte getConyuge() {
        return conyuge;
    }

    /**
     *
     * @param conyuge
     */
    public void setConyuge(CatEnte conyuge) {
        this.conyuge = conyuge;
    }

    /**
     *
     * @return
     */
    public CatEnteLazy getEntes() {
        return entes;
    }

    /**
     *
     * @param entes
     */
    public void setEntes(CatEnteLazy entes) {
        this.entes = entes;
    }

    /**
     *
     * @return
     */
    public String getEsPersona() {
        return esPersona;
    }

    /**
     *
     * @param esPersona
     */
    public void setEsPersona(String esPersona) {
        this.esPersona = esPersona;
    }

    /**
     *
     * @return
     */
    public String getCiRuc() {
        return ciRuc;
    }

    /**
     *
     * @param ciRuc
     */
    public void setCiRuc(String ciRuc) {
        this.ciRuc = ciRuc;
    }

    /**
     *
     * @return
     */
    public String getVerTemp() {
        return verTemp;
    }

    /**
     *
     * @param verTemp
     */
    public void setVerTemp(String verTemp) {
        this.verTemp = verTemp;
    }

    /**
     *
     * @return
     */
    public CatEnte getEntidadTemp() {
        return entidadTemp;
    }

    /**
     *
     * @param entidadTemp
     */
    public void setEntidadTemp(CatEnte entidadTemp) {
        this.entidadTemp = entidadTemp;
    }

}
