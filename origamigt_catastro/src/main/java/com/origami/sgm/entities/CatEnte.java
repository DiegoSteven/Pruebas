/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.google.gson.annotations.Expose;
import com.origami.common.util.CtlgItemDeserializer;
import com.origami.common.util.Utils;
import com.origami.sgm.database.SchemasConfig;
import jakarta.persistence.Table;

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



public class CatEnte implements Serializable {

    private static final long serialVersionUID = 8799656478674716638L;



    


    @Expose
    private Long id;



    

    @Expose
    private Boolean esPersona = Boolean.TRUE;

    private BigInteger codUsuario;


    @Expose
    private String ciRuc;
    

    @Expose
    private String nombres;
    

    @Expose
    private String apellidos;

    private String direccion;

    @JsonIgnore
    private BigInteger representanteLegal;

    
    private Date fechaNacimiento;

    
    

    private String estado = "A";
    

    private String userCre;

    
    private Date fechaCre;
    

    private String userMod;

    
    private Date fechaMod;
    

    private String nombreComercial;
    

    @Expose
    private String razonSocial;
    

    private String regProf;
    

    private String tituloProf;

    private Boolean excepcionales = false;

    private String estadoCorrecion;
    
    private String telefono;
    
    private String correo;
    
    private List<EnteCorreo> enteCorreoCollection = new ArrayList<>();
    
    private List<EnteTelefono> enteTelefonoCollection = new ArrayList<>();

    private Boolean esTerceraEdad = false;

    
    
    @JsonDeserialize(using = CtlgItemDeserializer.class)
    private CtlgItem discapacidad;

    private BigDecimal porcentaje;
    
    
    private CatNacionalidad nacionalidad;
    
    
    private CatPais pais;

    
    
    @JsonDeserialize(using = CtlgItemDeserializer.class)
    private CtlgItem estadoCivil;
    
    
    private CtlgItem tipoDocumento;

    private Boolean personeriaJuridica = false;

    private BigInteger conyuge;


    private Boolean llevaContabilidad;
    
    private String condicionCiudadano;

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
        if (!(object instanceof CatEnte)) {
            return false;
        }
        CatEnte other = (CatEnte) object;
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
     * Devuelve los Nombres si es una persona natural y la razon social si es
     * juridica
     *
     * @return Nombres del ente
     */
    public String getNombreCompleto() {
        if (Boolean.TRUE.equals(esPersona)) {
            return Utils.isEmpty(apellidos) + " " + Utils.isEmpty(nombres);
        } else {
            return Utils.isEmpty(razonSocial);
        }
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
