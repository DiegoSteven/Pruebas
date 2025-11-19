/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.cdi;

import com.origami.catastro.extras.entities.ibarra.*;
import com.origami.catastro.services.impl.ServiceDataBaseIb;
import com.origami.common.util.JsfUtil;
import com.origami.common.util.Utils;
import com.origami.entitymanager.Entitymanager;
import com.origami.session.UserSession;
import com.origami.sgm.entities.CatCanton;
import com.origami.sgm.entities.CatProvincia;
import com.origami.sgm.entities.models.DatoSeguro;
import com.origami.sgm.services.ejbs.ServiceLists;
import org.primefaces.event.SelectEvent;

import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Controlador para el mantenimiento de los ciudadanos.
 *
 * @author Angel Navarro
 */
@Named
@ViewScoped
public class MantCiudadano implements Serializable {

    private static final Logger LOG = Logger.getLogger(MantCiudadano.class.getName());

    @Inject
    private Entitymanager manager;
    @Inject
    private ServiceLists servicelist;
    @Inject
    private UserSession usersession;
    @Inject
    private ServiceDataBaseIb servicedata;

    private CiuCiudadano ciudadano;
    private CiuRelaciones relacion;
    private CiuTelefono telefono;
    private CiuReferenciasPersonal referencia;
    private CiuDireccion direccion;
    private CatProvincia provincia;
    private CatCanton ciudad;
    private List<CiuReferenciasPersonal> refFiltered;
    private String ver;
    private String idCiudadano;
    private String noPersist;
    private String rlCiuCed;
    private String refCiuCed;
    private Boolean showtab;
    private int index = -1;

//    @PostConstruct
    public void initView() {
        try {
            if (!JsfUtil.isAjaxRequest()) {
                if (idCiudadano != null) {
                    ciudadano = manager.find(CiuCiudadano.class, idCiudadano);
                    this.refFiltered = ciudadano.getCiuReferenciasPersonalList();
                    showtab = true;

                } else {
                    ciudadano = new CiuCiudadano();
                    this.refFiltered = new ArrayList<>();
                    showtab = false;
                }
                relacion = new CiuRelaciones();
                referencia = new CiuReferenciasPersonal();
                telefono = new CiuTelefono();
                direccion = new CiuDireccion();
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Init View", e);
        }
    }

    public void nuevo(Boolean esNuevo) {
        if (!esNuevo) {

        } else {

        }
    }

    public void procesarCiudadano(SelectEvent event) {
        try {

        } catch (Exception e) {
            LOG.log(Level.SEVERE, "procesar ciudadano", e);
        }
    }

    public void onItemSelect(CiuCiudadano ciudadano) {
        JsfUtil.closeDialog(ciudadano);
    }

    public void cerrar() {
        JsfUtil.closeDialog(null);
    }

    public CiuCiudadano getCiudadano() {
        return ciudadano;
    }

    public void setCiudadano(CiuCiudadano ciudadano) {
        this.ciudadano = ciudadano;
    }

    public String getVer() {
        return ver;
    }

    public void setVer(String ver) {
        this.ver = ver;
    }

    public CiuRelaciones getRelacion() {
        return relacion;
    }

    public void setRelacion(CiuRelaciones relacion) {
        this.relacion = relacion;
    }

    public String getIdCiudadano() {
        return idCiudadano;
    }

    public void setIdCiudadano(String idCiudadano) {
        this.idCiudadano = idCiudadano;
    }

    public String getNoPersist() {
        return noPersist;
    }

    public void setNoPersist(String noPersist) {
        this.noPersist = noPersist;
    }

    public String getRlCiuCed() {
        return rlCiuCed;
    }

    public void setRlCiuCed(String rlCiuCed) {
        this.rlCiuCed = rlCiuCed;
    }

    public CiuTelefono getTelefono() {
        return telefono;
    }

    public void setTelefono(CiuTelefono telefono) {
        this.telefono = telefono;
    }

    public CatProvincia getProvincia() {
        return provincia;
    }

    public void setProvincia(CatProvincia provincia) {
        this.provincia = provincia;
    }

    public CiuReferenciasPersonal getReferencia() {
        return referencia;
    }

    public CatCanton getCiudad() {
        return ciudad;
    }

    public void setCiudad(CatCanton ciudad) {
        this.ciudad = ciudad;
    }

    public void setReferencia(CiuReferenciasPersonal referencia) {
        this.referencia = referencia;
    }

    public String getRefCiuCed() {
        return refCiuCed;
    }

    public void setRefCiuCed(String refCiuCed) {
        this.refCiuCed = refCiuCed;
    }

    public CiuDireccion getDireccion() {
        return direccion;
    }

    public Boolean getShowtab() {
        return showtab;
    }

    public void setShowtab(Boolean showtab) {
        this.showtab = showtab;
    }

    public List<CiuReferenciasPersonal> getRefFiltered() {
        return refFiltered;
    }

    public void setRefFiltered(List<CiuReferenciasPersonal> refFiltered) {
        this.refFiltered = refFiltered;
    }

    public void verificarCiudadano() {
        DatoSeguro data;
        Boolean empresa = false;
        if (ciudadano.getCiuTipoIdentificacion() == null) {
            JsfUtil.addInformationMessage("Advertencia", "El tipo de identificación no puede estar vacio");
            return;
        }
        if (ciudadano.getCiuCedRuc() == null) {
            JsfUtil.addInformationMessage("Advertencia", "El número de identificación no puede estar vacio");
            return;
        }
        if (ciudadano.getCiuCedRuc() != null) {
            if (ciudadano.getCiuTipoIdentificacion() == 'C' || ciudadano.getCiuTipoIdentificacion() == 'R') {
                if (ciudadano.getCiuTipoIdentificacion() == 'R') {
                    empresa = true;
                }
//                data = datoservice.getDatos(ciudadano.getCiuCedRuc(), empresa, 0);
//                if (data != null) {
//                    ciudadano = llenarCiudadano(data, ciudadano);
//                } else {
//                    if (!Utils.validateCCRuc(ciudadano.getCiuCedRuc())) {
//                        JsfUtil.addInformationMessage("Advertencia", "El número de identificación es incorrecto");
//                        return;
//                    }
//                }

            }
        }
        showtab = true;
        JsfUtil.update("frmCiudadano:tvCiudadano:panadicionales");
        JsfUtil.update("frmCiudadano:tvCiudadano:pandireccion");
        JsfUtil.update("frmCiudadano:tvCiudadano:panrelaciones");
        JsfUtil.update("frmCiudadano:tvCiudadano:pantelefonos");

    }

    public CiuCiudadano llenarCiudadano(DatoSeguro data, CiuCiudadano ciudadano) {
        String fields[];
        Integer num;
        String nombre = "";

        try {
            if (data != null) {
                data.setDescripcion(verificarContenido(data.getDescripcion()));
                fields = data.getDescripcion().split(" ");
                num = fields.length;

                switch (num) {
                    case 3:
                        ciudadano.setCiuPrimerNombre(fields[2]);
                        ciudadano.setCiuApellidoPat(fields[0]);
                        ciudadano.setCiuApellidoMat(fields[1]);
                        break;
                    case 4:
                        ciudadano.setCiuPrimerNombre(fields[2]);
                        ciudadano.setCiuSegundoNombre(fields[3]);
                        ciudadano.setCiuApellidoPat(fields[0]);
                        ciudadano.setCiuApellidoMat(fields[1]);
                        break;
                    case 5:
                        ciudadano.setCiuPrimerNombre(fields[2]);
                        ciudadano.setCiuSegundoNombre(fields[3] + " " + fields[4]);
                        ciudadano.setCiuApellidoPat(fields[0]);
                        ciudadano.setCiuApellidoMat(fields[1]);
                        break;
                    default:
                        ciudadano.setCiuApellidoPat(fields[0]);
                        ciudadano.setCiuApellidoMat(fields[1]);
                        for (int i = 2; i < num; i++) {
                            nombre = nombre + fields[i];
                            if (i != num - 1) {
                                nombre = nombre + " ";
                            }
                        }

                        ciudadano.setCiuPrimerNombre(nombre);
                        break;
                }

                ciudadano.setCiuCedRuc(data.getIdentificacion());
                ciudadano.setCiuTipo(ciudadano.getCiuTipo());
                ciudadano.setCiuFechaNacimiento(data.getFecNacto());
            }
        } catch (Exception e) {
            ciudadano = null;
            LOG.log(Level.SEVERE, ver, e);
        }
        return ciudadano;
    }

    public void setDireccion(CiuDireccion direccion) {
        this.direccion = direccion;
    }

    public void nuevaRelacion() {
        try {
            rlCiuCed = "";
            relacion = new CiuRelaciones();
            index = -1;
        } catch (Exception e) {
            LOG.log(Level.SEVERE, ver, e);
        }
    }

    public void nuevaReferencia() {
        try {
            refCiuCed = "";
            referencia = new CiuReferenciasPersonal();
            index = -1;
        } catch (Exception e) {
            LOG.log(Level.SEVERE, ver, e);
        }
    }

    public void nuevoTelefono() {
        try {
            telefono = new CiuTelefono();
            index = -1;
        } catch (Exception e) {
            LOG.log(Level.SEVERE, ver, e);
        }
    }

    public void nuevaDireccion() {
        try {
            direccion = new CiuDireccion();
            index = -1;

        } catch (Exception e) {
            LOG.log(Level.SEVERE, ver, e);
        }
    }

    public void editarRelacion(CiuRelaciones editar, int index) {
        try {
            rlCiuCed = editar.getCiuRelacionesPK().getRlfCedRuc();
            relacion = editar;
            this.index = index;
            JsfUtil.executeJS("PF('dlgRelaciones').show()");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, ver, e);
        }
    }

    public void editarTelefono(CiuTelefono editar, int index) {
        try {
            telefono = editar;
            this.index = index;
            JsfUtil.executeJS("PF('dlgTelefonos').show()");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, ver, e);
        }
    }

    public void editarReferencia(CiuReferenciasPersonal editar, int index) {
        try {
            refCiuCed = editar.getCiuReferenciasPersonalPK().getRpCedRuc();
            referencia = editar;
            this.index = index;
            JsfUtil.executeJS("PF('dlgReferencias').show()");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, ver, e);
        }
    }

    public void editarDireccion(CiuDireccion editar, int index) {
        try {
            direccion = editar;
            provincia = servicelist.obtenerCatProvinciaxCodNac(direccion.getDiProvincia());
            ciudad = obtenerCiudad(direccion.getDiCiudad());
            this.index = index;
            JsfUtil.executeJS("PF('dlgDireccion').show()");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, ver, e);
        }
    }

    public void guardarRelacion() {
        try {
            if (ciudadano.getCiuRelacionesList() == null) {
                ciudadano.setCiuRelacionesList(new ArrayList<>());
            }

            if (rlCiuCed == null || rlCiuCed.trim().isEmpty()) {
                JsfUtil.addInformationMessage("Advertencia", "El número de identificación no puede ser nulo");
                return;
            }
            if (relacion.getRlfApellidoPat() == null || relacion.getRlfApellidoPat().trim().isEmpty()) {
                JsfUtil.addInformationMessage("Advertencia", "El apellido paterno no puede ser nulo");
                return;
            }
            if (relacion.getRlfApellidoMat() == null || relacion.getRlfApellidoMat().trim().isEmpty()) {
                JsfUtil.addInformationMessage("Advertencia", "El apellido materno no puede ser nulo");
                return;
            }
            if (relacion.getRlfRelacion() == null) {
                JsfUtil.addInformationMessage("Advertencia", "La relación no puede estar vacio");
                return;
            }
            if (relacion.getRlfNombre() == null) {
                JsfUtil.addInformationMessage("Advertencia", "El nombre no puede estar vacio");
                return;
            }

            relacion.setRlfNombres(" ");
            relacion.setRlfDocumento(" ");
            relacion.setCiuCiudadano(ciudadano);
            if (relacion.getCiuRelacionesPK() == null) {
                relacion.setRlfUsuario(usersession.getName_user());
                relacion.setRlfFecha(new Date());
                relacion.setCiuRelacionesPK(new CiuRelacionesPK(ciudadano.getCiuCedRuc(), rlCiuCed));
            }
            if (ciudadano.getCiuRelacionesList().contains(relacion)) {
                JsfUtil.addInformationMessage("Advertencia", "La relación ya existe");
                return;
            }
            if (index > -1) {
                ciudadano.getCiuRelacionesList().set(index, relacion);
            } else {
                ciudadano.getCiuRelacionesList().add(relacion);
            }
            rlCiuCed = null;
        } catch (Exception e) {
            LOG.log(Level.SEVERE, ver, e);
        }
    }

    public void guardarTelefono() {
        try {
            if (ciudadano.getCiuTelefonoList() == null) {
                ciudadano.setCiuTelefonoList(new ArrayList<>());
            }
            if (telefono.getTeNumero() == null) {
                JsfUtil.addInformationMessage("Advertencia", "El número de telefono no puede ser vacio");
                return;
            }
            telefono.setTeCiudadano(ciudadano);
            if (ciudadano.getCiuTelefonoList() == null) {
                ciudadano.setCiuTelefonoList(new ArrayList<>());
            }

            if (index > -1) {
                ciudadano.getCiuTelefonoList().set(index, telefono);
            } else {
                ciudadano.getCiuTelefonoList().add(telefono);
            }
            refCiuCed = "";
            referencia = null;
        } catch (Exception e) {
            LOG.log(Level.SEVERE, ver, e);
        }
    }

    public void guardarReferencia() {
        try {
            if (ciudadano.getCiuReferenciasPersonalList() == null) {
                ciudadano.setCiuReferenciasPersonalList(new ArrayList<>());
            }

            if (refCiuCed == null || refCiuCed.trim().isEmpty()) {
                JsfUtil.addInformationMessage("Advertencia", "El número de identificación no puede ser nulo");
                return;
            }
            if (referencia.getRpRelacion() == null) {
                JsfUtil.addInformationMessage("Advertencia", "La relación no puede estar vacia");
                return;
            }
            referencia.setCiuCiudadano(ciudadano);
            referencia.setRpDocumento(" ");
            referencia.setRpFecha(new Date());

            if (referencia.getCiuReferenciasPersonalPK() == null) {
                referencia.setCiuReferenciasPersonalPK(new CiuReferenciasPersonalPK(ciudadano.getCiuCedRuc(), refCiuCed));
                referencia.setRpEstado("V");
            }
            if (refFiltered.contains(referencia)) {
                JsfUtil.addInformationMessage("Advertencia", "La referencia ya existe");
                return;
            }

            if (index > -1) { //ya existe

                refFiltered.set(index, referencia);
                int auxIndex = ciudadano.getCiuReferenciasPersonalList().indexOf(referencia);
                ciudadano.getCiuReferenciasPersonalList().set(auxIndex, referencia);
            } else {

                refFiltered.add(referencia);

            }
            refCiuCed = "";
            JsfUtil.executeJS("PF('dlgReferencias').hide()");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, ver, e);
        }
    }

    public void guardarDireccion() {
        try {
            if (ciudadano.getCiuDireccionList() == null) {
                ciudadano.setCiuDireccionList(new ArrayList<>());
            }
            if (direccion.getDiTipo() == null || direccion.getDiTipo().trim().isEmpty()) {
                JsfUtil.addInformationMessage("Advertencia", "El tipo de dirección no puede estar vacio");
                return;
            }
            if (direccion.getDiCallePrincipal() == null || direccion.getDiCallePrincipal().isEmpty()) {
                JsfUtil.addInformationMessage("Advertencia", "La calle principal no puede estar vacia");
                return;
            }
            if (direccion.getDiCalleSecundaria() == null || direccion.getDiCalleSecundaria().isEmpty()) {
                JsfUtil.addInformationMessage("Advertencia", "La calle secundaria no puede estar vacia");
                return;
            }
            if (provincia == null) {
                JsfUtil.addInformationMessage("Advertencia", "La provincia no puede estar vacia");
                return;
            }
            if (ciudad == null) {
                JsfUtil.addInformationMessage("Advertencia", "La ciudad no puede estar vacia");
                return;
            }
            direccion.setDiCiudadano(ciudadano);
            direccion.setDiProvincia(provincia.getCodNac().intValue());
            direccion.setDiCiudad(devolverCodigoCiudad(ciudad));
            if (index > -1) {
                ciudadano.getCiuDireccionList().set(index, direccion);
            } else {
                ciudadano.getCiuDireccionList().add(direccion);
            }
            JsfUtil.executeJS("PF('dlgDireccion').hide()");
            provincia = null;
            ciudad = null;
        } catch (Exception e) {
            LOG.log(Level.SEVERE, ver, e);
        }
    }

    public void guardarCiudadano() {
        try {
            if (ciudadano.getCiuTipoIdentificacion() == null) {
                JsfUtil.addInformationMessage("Advertencia", "Debe ingresar el tipo de identificación");
                return;
            }
            if (ciudadano.getCiuCedRuc() == null || ciudadano.getCiuCedRuc().trim().isEmpty()) {
                JsfUtil.addInformationMessage("Advertencia", "Debe ingresar el número de identificación");
                return;
            }
            if (ciudadano.getCiuApellidoPat() == null || ciudadano.getCiuApellidoPat().trim().isEmpty()) {
                JsfUtil.addInformationMessage("Advertencia", "Debe ingresar el apellido paterno");
                return;
            }

            if (ciudadano.getCiuPrimerNombre() == null || ciudadano.getCiuPrimerNombre().trim().isEmpty()) {
                JsfUtil.addInformationMessage("Advertencia", "Debe ingresar el primer nombre");
                return;
            }
            if (ciudadano.getCiuTipo() == null) {
                JsfUtil.addInformationMessage("Advertencia", "Debe ingresar el tipo ciudadano");
                return;
            }
            if (ciudadano.getCiuDireccionList() == null || Utils.isEmpty(ciudadano.getCiuDireccionList())) {
                JsfUtil.addInformationMessage("Advertencia", "Debe ingresar una dirección");
                return;
            }

            for (CiuReferenciasPersonal referencia : refFiltered) {
                if (!ciudadano.getCiuReferenciasPersonalList().contains(referencia)) {
                    ciudadano.getCiuReferenciasPersonalList().add(referencia);
                }
            }

            ciudadano = servicedata.saveUpdateCiudadano(ciudadano);
            if (ciudadano != null) {
                for (CiuDireccion direccion : ciudadano.getCiuDireccionList()) {
                    servicedata.saveUpdateCiudireccion(direccion);
                }
                for (CiuTelefono telefono : ciudadano.getCiuTelefonoList()) {
                    servicedata.saveUpdateTelefono(telefono);
                }
            }
            JsfUtil.addInformationMessage("Advertencia", "Ciudadano almacenado correctamente");
            this.cerrar();
        } catch (Exception e) {
            LOG.log(Level.SEVERE, ver, e);
        }

    }

    public void removerTelefono(CiuTelefono remover, int index) {
        try {
            if (ciudadano.getCiuTelefonoList() == null) {
                return;
            }
            if (remover.getTeSecuencial() != null) {
                remover.setTeEstado('I');
                servicedata.saveUpdateTelefono(remover);
            } else {
                this.ciudadano.getCiuTelefonoList().remove(index);
            }
            JsfUtil.update("frmCiudadano:tvCiudadano:dttelefono");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, ver, e);
        }
    }

    public void removerReferencia(CiuReferenciasPersonal remover, int index) {
        try {
            if (refFiltered == null) {
                return;
            }
            if (remover.getCiuReferenciasPersonalPK() != null) {
                remover.setRpEstado("I");
                servicedata.updateReferencia(remover);
            } else {
                this.ciudadano.getCiuReferenciasPersonalList().remove(remover);
            }
            refFiltered.remove(index);
            JsfUtil.update("frmCiudadano:tvCiudadano:dtreferencia");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, ver, e);
        }
    }

    public void removerDireccion(CiuDireccion remover) {
        try {
            if (remover != null) {
                servicedata.removeDireccion(remover);
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, ver, e);
        }
    }

    public CatCanton obtenerCiudad(String codnac) {
        if (codnac == null || codnac.isEmpty()) {
            return null;
        }
        String codigo = codnac.substring(2, codnac.length() - 1);
        return servicelist.obtenerCatCatonxCodNac(codigo);
    }

    public String devolverCodigoCiudad(CatCanton canton) {
        if (canton.getIdProvincia() != null && canton.getCodNac() != null) {
            String retornar = Utils.completarCadenaConCeros(canton.getIdProvincia().getCodNac().toString(), 2)
                    + Utils.completarCadenaConCeros(canton.getCodNac().toString(), 2);

            return retornar;
        } else if (canton.getIdProvincia() != null && canton.getCodNac() == null) {
            return Utils.completarCadenaConCeros(canton.getIdProvincia().getCodNac().toString(), 2) + "00";
        }
        return "0000";
    }

    private String verificarContenido(String descripcion) {
        Charset utf8 = Charset.forName("UTF-8");
        String Buffer = new String(descripcion.getBytes(), utf8);
        return Buffer;
    }
}
