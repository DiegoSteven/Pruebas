/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.google.gson.annotations.Expose;
import jakarta.persistence.*;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * @author AngelNavarro
 */
@Entity
@Table(name = "cat_ente", schema = EsquemaConfig.APP1, uniqueConstraints = {
        @UniqueConstraint(columnNames = {"ci_ruc"})})

public class CatEnte implements Serializable {

    private static final long serialVersionUID = 8799656478674716638L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id", nullable = false)
    @Expose
    private Long id;


    @Column(name = "es_persona", nullable = false)
    @Expose
    private Boolean esPersona = Boolean.TRUE;
    @Column(name = "cod_usuario")
    private BigInteger codUsuario;

    @Column(name = "ci_ruc")
    @Expose
    private String ciRuc;
    @Column(name = "nombres", length = 500)
    @Expose
    private String nombres;
    @Column(name = "apellidos", length = 500)
    @Expose
    private String apellidos;
    @Column(name = "direccion", length = 500)
    private String direccion;
    @Column(name = "representante_legal")
    @JsonIgnore
    private BigInteger representanteLegal;
    @Column(name = "fecha_nacimiento")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaNacimiento;
    @Column(name = "estado", nullable = false, length = 1)
    private String estado = "A";
    @Column(name = "user_cre", length = 100)
    private String userCre;
    @Column(name = "fecha_cre")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCre;
    @Column(name = "user_mod", length = 100)
    private String userMod;
    @Column(name = "fecha_mod")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaMod;
    @Column(name = "nombre_comercial", length = 500)
    private String nombreComercial;
    @Column(name = "razon_social", length = 500)
    @Expose
    private String razonSocial;
    @Column(name = "reg_prof", length = 20)
    private String regProf;
    @Column(name = "titulo_prof", length = 80)
    private String tituloProf;
    @Column(name = "excepcionales")
    private Boolean excepcionales = false;
    @Column(name = "estado_correccion", length = 1)
    private String estadoCorrecion;
    @Transient
    private String telefono;
    @Transient
    private String correo;
    @Column(name = "es_tercera_edad")
    private Boolean esTerceraEdad = false;

    @JoinColumn(name = "discapacidad", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private CtlgItem discapacidad;
    @Column(name = "porcentaje", scale = 2, precision = 3)
    private BigDecimal porcentaje;
    @JoinColumn(name = "nacionalidad", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private CatNacionalidad nacionalidad;
    @JoinColumn(name = "pais", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private CatPais pais;

    @JoinColumn(name = "estado_civil", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private CtlgItem estadoCivil;
    @JoinColumn(name = "tipo_documento", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private CtlgItem tipoDocumento;
    @Column(name = "personeria_juridica")
    private Boolean personeriaJuridica = false;
    @Column(name = "conyuge")
    private BigInteger conyuge;

    @Column(name = "lleva_contabilidad")
    private Boolean llevaContabilidad;
    @Transient
    private String condicionCiudadano;
    @Transient
    private List<EnteCorreo> enteCorreoCollection = new ArrayList<>();
    @Transient
    private List<EnteTelefono> enteTelefonoCollection = new ArrayList<>();

    /**
     *
     */
    public CatEnte() {
    }

    /**
     * @param id
     */
    public CatEnte(Long id) {
        this.id = id;
    }

    /**
     * @param id
     * @param esPersona
     * @param estado
     */
    public CatEnte(Long id, Boolean esPersona, String estado) {
        this.id = id;
        this.esPersona = esPersona;
        this.estado = estado;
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
    public String getCiRuc() {
        return ciRuc;
    }

    /**
     * @param ciRuc
     */
    public void setCiRuc(String ciRuc) {
        this.ciRuc = ciRuc;
    }

    /**
     * @return
     */
    public String getNombres() {
        return nombres;
    }

    /**
     * @param nombres
     */
    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    /**
     * @return
     */
    public String getApellidos() {
        return apellidos;
    }

    /**
     * @param apellidos
     */
    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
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
    public String getDireccion() {
        return direccion;
    }

    /**
     * @param direccion
     */
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    /**
     * @return
     */
    public BigInteger getRepresentanteLegal() {
        return representanteLegal;
    }

    /**
     * @param representanteLegal
     */
    public void setRepresentanteLegal(BigInteger representanteLegal) {
        this.representanteLegal = representanteLegal;
    }

    /**
     * @return
     */
    public Date getFechaNacimiento() {
        return fechaNacimiento;
    }

    /**
     * @param fechaNacimiento
     */
    public void setFechaNacimiento(Date fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    /**
     * @return
     */
    public String getEstado() {
        return estado;
    }

    /**
     * @param estado
     */
    public void setEstado(String estado) {
        this.estado = estado;
    }

    /**
     * @return
     */
    public String getUserCre() {
        return userCre;
    }

    /**
     * @param userCre
     */
    public void setUserCre(String userCre) {
        this.userCre = userCre;
    }

    /**
     * @return
     */
    public Date getFechaCre() {
        return fechaCre;
    }

    /**
     * @param fechaCre
     */
    public void setFechaCre(Date fechaCre) {
        this.fechaCre = fechaCre;
    }

    /**
     * @return
     */
    public String getUserMod() {
        return userMod;
    }

    /**
     * @param userMod
     */
    public void setUserMod(String userMod) {
        this.userMod = userMod;
    }

    /**
     * @return
     */
    public Date getFechaMod() {
        return fechaMod;
    }

    /**
     * @param fechaMod
     */
    public void setFechaMod(Date fechaMod) {
        this.fechaMod = fechaMod;
    }

    /**
     * @return
     */
    public String getNombreComercial() {
        return nombreComercial;
    }

    /**
     * @param nombreComercial
     */
    public void setNombreComercial(String nombreComercial) {
        this.nombreComercial = nombreComercial;
    }

    /**
     * @return
     */
    public String getRazonSocial() {
        return razonSocial;
    }

    /**
     * @param razonSocial
     */
    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    /**
     * @return
     */
    public String getRegProf() {
        return regProf;
    }

    /**
     * @param regProf
     */
    public void setRegProf(String regProf) {
        this.regProf = regProf;
    }

    /**
     * @return
     */
    public String getTituloProf() {
        return tituloProf;
    }

    /**
     * @param tituloProf
     */
    public void setTituloProf(String tituloProf) {
        this.tituloProf = tituloProf;
    }

    /**
     * @return
     */
    public Boolean getExcepcionales() {
        return excepcionales;
    }

    /**
     * @param excepcionales
     */
    public void setExcepcionales(Boolean excepcionales) {
        this.excepcionales = excepcionales;
    }

    /**
     * @return
     */
    public List<EnteCorreo> getEnteCorreoCollection() {
        return enteCorreoCollection;
    }

    /**
     * @param enteCorreoCollection
     */
    public void setEnteCorreoCollection(List<EnteCorreo> enteCorreoCollection) {
        this.enteCorreoCollection = enteCorreoCollection;
    }


    /**
     * @return
     */
    public List<EnteTelefono> getEnteTelefonoCollection() {
        return enteTelefonoCollection;
    }

    /**
     * @param enteTelefonoCollection
     */
    public void setEnteTelefonoCollection(List<EnteTelefono> enteTelefonoCollection) {
        this.enteTelefonoCollection = enteTelefonoCollection;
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
        if (!(object instanceof CatEnte other)) {
            return false;
        }
        return !((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id)));
    }

    @Override
    public String toString() {
        return "CatEnte[ id=" + id + " ]";
    }

    /**
     * @return
     */
    public BigInteger getCodUsuario() {
        return codUsuario;
    }

    /**
     * @param codUsuario
     */
    public void setCodUsuario(BigInteger codUsuario) {
        this.codUsuario = codUsuario;
    }

    /**
     * @return
     */
    public String getEstadoCorrecion() {
        return estadoCorrecion;
    }

    /**
     * @param estadoCorrecion
     */
    public void setEstadoCorrecion(String estadoCorrecion) {
        this.estadoCorrecion = estadoCorrecion;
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
    public String getEdad() {
        if (fechaNacimiento != null) {
            Calendar c = Calendar.getInstance();
            c.setTime(fechaNacimiento);
            Calendar c1 = Calendar.getInstance();
            c1.setTime(new Date());
            int diff = c1.get(Calendar.YEAR) - c.get(Calendar.YEAR);
            if (c.get(Calendar.MONTH) > c1.get(Calendar.MONTH)
                    || (c.get(Calendar.MONTH) == c1.get(Calendar.MONTH) && c.get(Calendar.DATE) > c1.get(Calendar.DATE))) {
                diff--;
            }
            if (estado.equalsIgnoreCase("F")) {
                return "Fallecido";
            } else {
                return "" + diff;
            }
        } else {
            return "0";
        }
    }

    /**
     * @param date1
     * @param date2
     * @param timeUnit
     * @return
     */
    public static long getDateDiff(Date date1, Date date2, TimeUnit timeUnit) {
        long diffInMillies = date2.getTime() - date1.getTime();
        return timeUnit.convert(diffInMillies, TimeUnit.MILLISECONDS);
    }

    /**
     * @return
     */
    public String getTelefonos() {
        if (enteTelefonoCollection == null) {
            return "";
        }
        String s = "";
        Integer i = 0;

        for (EnteTelefono temp : enteTelefonoCollection) {
            i++;
            if (i != enteTelefonoCollection.size()) {
                s = s + temp.getTelefono() + "; ";
            } else {
                s = s + temp.getTelefono();
            }
        }
        return s;
    }

    /**
     * @return
     */
    public String getEmails() {
        if (enteCorreoCollection == null) {
            return "";
        }
        String s = "";
        Integer i = 0;

        for (EnteCorreo temp : enteCorreoCollection) {
            i++;
            if (i != enteTelefonoCollection.size()) {
                s = s + temp.getEmail() + ", ";
            } else {
                s = s + temp.getEmail();
            }
        }
        return s;
    }

    /**
     * @return
     */
    public Boolean getEsTerceraEdad() {
        return esTerceraEdad;
    }

    /**
     * @param esTerceraEdad
     */
    public void setEsTerceraEdad(Boolean esTerceraEdad) {
        this.esTerceraEdad = esTerceraEdad;
    }

    /**
     * @return
     */
    public CtlgItem getDiscapacidad() {
        return discapacidad;
    }

    /**
     * @param discapacidad
     */
    public void setDiscapacidad(CtlgItem discapacidad) {
        this.discapacidad = discapacidad;
    }

    /**
     * @return
     */
    public BigDecimal getPorcentaje() {
        return porcentaje;
    }

    /**
     * @param porcentaje
     */
    public void setPorcentaje(BigDecimal porcentaje) {
        this.porcentaje = porcentaje;
    }

    /**
     * @return
     */
    public CatNacionalidad getNacionalidad() {
        return nacionalidad;
    }

    /**
     * @param nacionalidad
     */
    public void setNacionalidad(CatNacionalidad nacionalidad) {
        this.nacionalidad = nacionalidad;
    }

    /**
     * @return
     */
    public CatPais getPais() {
        return pais;
    }

    /**
     * @param pais
     */
    public void setPais(CatPais pais) {
        this.pais = pais;
    }

    /**
     * @return
     */
    public CtlgItem getEstadoCivil() {
        return estadoCivil;
    }

    /**
     * @param estadoCivil
     */
    public void setEstadoCivil(CtlgItem estadoCivil) {
        this.estadoCivil = estadoCivil;
    }

    /**
     * @return
     */
    public CtlgItem getTipoDocumento() {
        return tipoDocumento;
    }

    /**
     * @param tipoDocumento
     */
    public void setTipoDocumento(CtlgItem tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    /**
     * @return
     */
    public Boolean getPersoneriaJuridica() {
        return personeriaJuridica;
    }

    /**
     * @param personeriaJuridica
     */
    public void setPersoneriaJuridica(Boolean personeriaJuridica) {
        this.personeriaJuridica = personeriaJuridica;
    }

    /**
     * @return
     */
    public BigInteger getConyuge() {
        return conyuge;
    }

    /**
     * @param conyuge
     */
    public void setConyuge(BigInteger conyuge) {
        this.conyuge = conyuge;
    }

    /**
     * @return
     */
    public Boolean getLlevaContabilidad() {
        return llevaContabilidad;
    }

    /**
     * @param llevaContabilidad
     */
    public void setLlevaContabilidad(Boolean llevaContabilidad) {
        this.llevaContabilidad = llevaContabilidad;
    }

    /**
     * @return
     */
    public String getIdentificacion() {
        return this.ciRuc;
    }

    public CatEnte getPersona() {
        return this;
    }

    public String getCondicionCiudadano() {
        return condicionCiudadano;
    }

    public void setCondicionCiudadano(String condicionCiudadano) {
        this.condicionCiudadano = condicionCiudadano;
    }
}
