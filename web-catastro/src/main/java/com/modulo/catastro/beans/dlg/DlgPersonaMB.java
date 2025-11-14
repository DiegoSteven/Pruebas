package com.modulo.catastro.beans.dlg;


import com.modulo.catastro.models.Provincia;
import com.modulo.catastro.models.configuracion.CatalogoItem;
import com.modulo.catastro.models.session.Canton;
import com.modulo.catastro.models.session.Persona;
import com.modulo.catastro.models.session.PersonaContacto;
import com.modulo.catastro.services.interfaces.ConfiguracionService;
import com.modulo.catastro.session.ServletSession;
import com.modulo.catastro.session.UserSession;
import com.modulo.catastro.utils.JsfUtil;
import com.modulo.catastro.utils.Messages;
import com.modulo.catastro.utils.Utils;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.primefaces.PrimeFaces;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author origamiec
 */
@Named
@ViewScoped
public class DlgPersonaMB implements Serializable {

    private static final Logger LOG = Logger.getLogger(DlgPersonaMB.class.getName());
    public static final long serialVersionUID = 1l;

    @Inject
    private UserSession us;
    @Inject
    private ConfiguracionService appServices;
    @Inject
    private ServletSession ss;

    private Persona ente;
    private Persona enteDinardap;
    private PersonaContacto personaContacto;
    private String correo;
    private int size;
    private Provincia provincia;

    private List<Provincia> provincias;
    private List<Canton> cantones;
    private List<CatalogoItem> tipoDocumentos;
    private List<CatalogoItem> clasificacions;
    private final String tipoDocumentoPersona = "PERSONA_TIPO_DOC";
    private final String clasificacionPersona = "PERSONA_CLASIFICACION";

    @PostConstruct
    public void initView() {
        try {
            if (!JsfUtil.isAjaxRequest()) {
                System.out.println("ss.getData() " + ss.getData());
                this.cargarCatalogos();
                if (ss.getData() != null && (ss.getData() instanceof Persona)) {
                    ente = (Persona) ss.getData();
                    if (ente.getSexo() == null) {
                        ente.setSexo(Boolean.TRUE);
                    }
                    if (ente.getTipoIdentificacion() != null) {
                        ente.setTipoDoc(appServices.getItem(ente.getTipoIdentificacion()));
                    }
                    if (ente.getCanton() != null) {
                        provincia = ente.getCanton().getProvincia();
                        this.canton(provincia);
                    }
                } else {
                    ente = new Persona();
                    ente.setSexo(Boolean.TRUE);
                }
                if (ente.getTipoDoc() == null) {
                    if (tipoDocumentos != null) {
                        ente.setTipoDoc(tipoDocumentos.get(0));
                    } else {
                        ente.setTipoDoc(new CatalogoItem());
                    }
                }
                enteDinardap = new Persona();
                correo = "";
                if (ente.getId() != null) {
                    personaContacto = new PersonaContacto();
                    List<PersonaContacto> contactos = appServices.personaContacto(ente.getId());
                    if (Utils.isNotEmpty(contactos)) {
                        ente.setContactos(new ArrayList<>(contactos));
                    }
                }
                if (provincia == null) {
                    if (Utils.isNotEmpty(provincias)) {
                        provincia = this.provincias.stream().filter((x) -> x.getCodigo().equalsIgnoreCase("01")).findFirst().orElse(null);
                        this.canton(provincia);
                        if (ente != null && ente.getCanton() == null) {
                            if (Utils.isNotEmpty(cantones)) {
                                ente.setCanton(this.cantones.stream().filter((x) -> x.getCodigo().equalsIgnoreCase("0101")).findFirst().orElse(null));
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "", e);
        }
    }

    public void buscarDatoSeguro() {
        String cedula = ente.getNumIdentificacion();
        try {
            if (ente.getNumIdentificacion() != null && !ente.getNumIdentificacion().isEmpty()) {
                enteDinardap = appServices.getPersona(cedula, "DINARDAP");
                if (enteDinardap != null) {
                    ente = enteDinardap;
                    ente.setTipoDoc(findTipoDoc(ente));
                    JsfUtil.messageInfo(null, "Datos encontrados", "");
                } else {
                    cedula = ente.getNumIdentificacion();
                    ente = new Persona();
                    ente.setNumIdentificacion(cedula);
                    ente.setTipoDoc(new CatalogoItem());
                    JsfUtil.messageError(null, "No se encontraron Resultados para: " + cedula, "");
                }
            }
        } catch (Exception e) {
            JsfUtil.messageError(null, "MENSAJE DE ERROR", "ERROR DE APLICACION!!!");
            LOG.log(Level.SEVERE, null, e);
        }
    }

    public void actualizarDatosDinardap() {
        String cedula = ente.getNumIdentificacion();
        try {
            if (ente.getNumIdentificacion() != null && !ente.getNumIdentificacion().isEmpty()) {
                enteDinardap = appServices.getPersonaDinardap(ente);
                if (enteDinardap != null) {
                    CatalogoItem tipoDoc = ente.getTipoDoc();
                    ente = enteDinardap;
                    ente.setTipoDoc(tipoDoc);
                    JsfUtil.messageInfo(null, "Datos encontrados", "");
                } else {
                    cedula = ente.getNumIdentificacion();
                    ente = new Persona();
                    ente.setNumIdentificacion(cedula);
                    ente.setTipoDoc(new CatalogoItem());
                    JsfUtil.messageError(null, "No se encontraron Resultados para: " + cedula, "");
                }
            }
        } catch (Exception e) {
            JsfUtil.messageError(null, "MENSAJE DE ERROR", "ERROR DE APLICACION!!!");
            LOG.log(Level.SEVERE, null, e);
        }
    }

    public void cargarCatalogos() {
        provincias = appServices.provincias();
        tipoDocumentos = appServices.listaItems(tipoDocumentoPersona);
        clasificacions = appServices.listaItems(clasificacionPersona);
    }

    public List<Canton> canton(Provincia provincia) {
        cantones = appServices.cantones(provincia);
        return cantones;
    }

    public void saveEnte() {
        try {
            ente = appServices.guardarPersona(ente);
            if (ente != null) {
                JsfUtil.addInformationMessage("", "Persona guardada con exito");
                PrimeFaces.current().dialog().closeDynamic(ente);
            } else {
                JsfUtil.addErrorMessage("Servicio", "Error en la aplicación");
            }
        } catch (Exception e) {
            JsfUtil.messageError(null, Messages.error, "");
            LOG.log(Level.SEVERE, null, e);
        }
    }

    public void close() {
        PrimeFaces.current().dialog().closeDynamic(ente);
    }

    public CatalogoItem findTipoDoc(Persona p) {
        if (p.getTipoIdentificacion() != null) {
            return appServices.getItem(p.getTipoIdentificacion());
        } else {
            return appServices.getItemCodigo(tipoDocumentoPersona, (p.getNumIdentificacion().length() == 13 ? "R" : "C"));
        }
    }

    //<editor-fold defaultstate="collapsed" desc="GETTER AND SETTER">
    public Persona getEnte() {
        return ente;
    }

    public void setEnte(Persona ente) {
        this.ente = ente;
    }

    public Persona getEnteDinardap() {
        return enteDinardap;
    }

    public void setEnteDinardap(Persona enteDinardap) {
        this.enteDinardap = enteDinardap;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public Provincia getProvincia() {
        return provincia;
    }

    public void setProvincia(Provincia provincia) {
        this.provincia = provincia;
    }

    public List<Provincia> getProvincias() {
        return provincias;
    }

    public void setProvincias(List<Provincia> provincias) {
        this.provincias = provincias;
    }

    public List<Canton> getCantones() {
        return cantones;
    }

    public void setCantones(List<Canton> cantones) {
        this.cantones = cantones;
    }

    public List<CatalogoItem> getTipoDocumentos() {
        return tipoDocumentos;
    }

    public void setTipoDocumentos(List<CatalogoItem> tipoDocumentos) {
        this.tipoDocumentos = tipoDocumentos;
    }

    public List<CatalogoItem> getClasificacions() {
        return clasificacions;
    }

    public void setClasificacions(List<CatalogoItem> clasificacions) {
        this.clasificacions = clasificacions;
    }

    public PersonaContacto getPersonaContacto() {
        return personaContacto;
    }

    public void setPersonaContacto(PersonaContacto personaContacto) {
        this.personaContacto = personaContacto;
    }
//</editor-fold>

}
