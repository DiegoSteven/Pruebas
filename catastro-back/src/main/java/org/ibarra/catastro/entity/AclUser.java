/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity;

import com.google.gson.annotations.Expose;
import com.origami.annotations.ReportField;
import jakarta.persistence.*;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;


/**
 * @author AngelNavarro
 */
//@Report(description = "Usuarios")
@Entity
@Table(name = "acl_user", schema = EsquemaConfig.APP1)
public class AclUser implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id", nullable = false)
    @Expose
    private Long id;
    @ReportField(description = "Nombre Usuario")
    @Column(name = "usuario")
    @Expose
    private String usuario;
    @Column(name = "usuario_sigm")
    private String usuarioSigm;
    @Column(name = "pass", length = 1000)
    private String pass;
    @Column(name = "sis_enabled", nullable = false)
    private Boolean sisEnabled;
    @Column(name = "user_is_director")
    private Boolean userIsDirector;
    @Column(name = "ruta_imagen", length = 250)
    private String rutaImagen;
    @Column(name = "imagen_perfil", length = 500)
    private String imagenPerfil;
    @JoinColumn(name = "ente", referencedColumnName = "id")
    @ManyToOne
    @Expose
    private CatEnte ente;
    @JoinColumn(name = "firma", referencedColumnName = "id")
    @OneToOne(fetch = FetchType.LAZY)
    private PeFirma firma;
    @Column(name = "es_urbano", nullable = false)
    private Boolean esUrbano = Boolean.TRUE;
    @Column(name = "es_super_user", nullable = false)
    private Boolean esSuperUser = Boolean.FALSE;
    @Column(name = "caduca_clave")
    private Boolean caducarClave = Boolean.TRUE;
    @Column(name = "fecha_caducidad")
    @Temporal(TemporalType.DATE)
    private Date fechaCaducidad;
    @Column(name = "form_princ", length = 250)
    private String formPrinc;
    @Transient
    private Collection<AclRol> aclRolCollection;

    /**
     *
     */
    public AclUser() {
    }

    /**
     * @param id
     */
    public AclUser(Long id) {
        this.id = id;
    }

    /**
     * @param id
     * @param usuario
     * @param sisEnabled
     */
    public AclUser(Long id, String usuario, Boolean sisEnabled) {
        this.id = id;
        this.usuario = usuario;
        this.sisEnabled = sisEnabled;
    }

    /**
     * @return
     */
    public String getRoles() {
        if (aclRolCollection == null) {
            return "";
        }
        String s = "";
        Integer i = 0;

        for (AclRol temp : aclRolCollection) {
            i++;
            if (i != aclRolCollection.size()) {
                s = s + temp.getNombre().toUpperCase() + ", ";
            } else {
                s = s + temp.getNombre().toUpperCase();
            }
        }
        return s;
    }

    /**
     * @return
     */
    public List<Long> getRolesId() {
        if (aclRolCollection == null) {
            return null;
        }
        List<Long> l = new ArrayList<>(aclRolCollection.size());
        for (AclRol temp : aclRolCollection) {
            l.add(temp.getId());
        }
        return l;
    }

    /**
     * @return
     */
    public String getDepartamentos() {
        if (aclRolCollection == null) {
            return "";
        }
        String s = "";
        Integer i = 0;
        List<String> nombres = new ArrayList<String>();

        for (AclRol temp : aclRolCollection) {
            if (!nombres.contains(temp.getDepartamento().getNombre())) {
                s = s + "Dep. " + temp.getDepartamento().getNombre() + " ";
                nombres.add(temp.getDepartamento().getNombre());
            }
        }
        return s;
    }

    /**
     * @return
     */
    public Long getId() {
        return id;
    }

    /**
     * @param id
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * @return
     */
    public String getUsuario() {
        return usuario;
    }

    /**
     * @param usuario
     */
    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    /**
     * @return
     */
    public String getPass() {
        return pass;
    }

    /**
     * @param pass
     */
    public void setPass(String pass) {
        this.pass = pass;
    }

    /**
     * @return
     */
    public Boolean getSisEnabled() {
        return sisEnabled;
    }

    /**
     * @param sisEnabled
     */
    public void setSisEnabled(Boolean sisEnabled) {
        this.sisEnabled = sisEnabled;
    }

    /**
     * @return
     */
    public Boolean getUserIsDirector() {
        return userIsDirector;
    }

    /**
     * @param userIsDirector
     */
    public void setUserIsDirector(Boolean userIsDirector) {
        this.userIsDirector = userIsDirector;
    }

    /**
     * @return
     */
    public String getRutaImagen() {
        return rutaImagen;
    }

    /**
     * @param rutaImagen
     */
    public void setRutaImagen(String rutaImagen) {
        this.rutaImagen = rutaImagen;
    }

    /**
     * @return
     */
    public String getImagenPerfil() {
        return imagenPerfil;
    }

    /**
     * @param imagenPerfil
     */
    public void setImagenPerfil(String imagenPerfil) {
        this.imagenPerfil = imagenPerfil;
    }

    /**
     * @return
     */
    public Collection<AclRol> getAclRolCollection() {
        return aclRolCollection;
    }

    /**
     * @param aclRolCollection
     */
    public void setAclRolCollection(Collection<AclRol> aclRolCollection) {
        this.aclRolCollection = aclRolCollection;
    }

    /**
     * @return
     */
    public CatEnte getEnte() {
        return ente;
    }

    /**
     * @param ente
     */
    public void setEnte(CatEnte ente) {
        this.ente = ente;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        //  : Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AclUser other)) {
            return false;
        }
        return !((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id)));
    }

    @Override
    public String toString() {
        return "" + id;
    }

    /**
     * @return
     */
    public PeFirma getFirma() {
        return firma;
    }

    /**
     * @param firma
     */
    public void setFirma(PeFirma firma) {
        this.firma = firma;
    }

    /**
     * @return
     */
    public Boolean getEsSuperUser() {
        return esSuperUser;
    }

    /**
     * @param esSuperUser
     */
    public void setEsSuperUser(Boolean esSuperUser) {
        this.esSuperUser = esSuperUser;
    }

    /**
     * @return
     */
    public Boolean getEsUrbano() {
        return esUrbano;
    }

    /**
     * @param esUrbano
     */
    public void setEsUrbano(Boolean esUrbano) {
        this.esUrbano = esUrbano;
    }

    /**
     * @return
     */
    public String getUsuarioSigm() {
        return usuarioSigm;
    }

    /**
     * @param usuarioSigm
     */
    public void setUsuarioSigm(String usuarioSigm) {
        this.usuarioSigm = usuarioSigm;
    }

    /**
     * @return
     */
    public CatEnte getFuncionario() {
        return this.ente;
    }

    /**
     * @param ente
     */
    public void setFuncionario(CatEnte ente) {
        this.setEnte(ente);
    }

    /**
     * @return
     */
    public Boolean getEstado() {
        return this.sisEnabled;
    }

    /**
     * @param sisEnabled
     */
    public void setEstado(Boolean sisEnabled) {
        this.sisEnabled = sisEnabled;
    }

    public Boolean getCaducarClave() {
        return caducarClave;
    }

    public void setCaducarClave(Boolean caducarClave) {
        this.caducarClave = caducarClave;
    }

    public Date getFechaCaducidad() {
        return fechaCaducidad;
    }

    public void setFechaCaducidad(Date fechaCaducidad) {
        this.fechaCaducidad = fechaCaducidad;
    }

    public String getFormPrinc() {
        return formPrinc;
    }

    public void setFormPrinc(String formPrinc) {
        this.formPrinc = formPrinc;
    }

}
