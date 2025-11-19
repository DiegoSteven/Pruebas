package com.origami.catastro.extras.procesos.ventanilla.models;


import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.Objects;

public class Rubro implements Serializable {

    private Long id;
    private String nombre;
    private BigDecimal valor;
    private Boolean porcentaje;
    private String estado;
    private Boolean ingreso;
    private Date fechaActualizacion;
    private Boolean origen;
    private Boolean tipoValor;
    private CatalogoItem clasificacion;
    private Boolean iess;
    private Boolean ingresoAgravado;
    private String abreviatura;
    private Boolean distributivo;

    public Rubro() {
        this.porcentaje = Boolean.TRUE;
        this.ingreso = Boolean.TRUE;
        this.tipoValor = Boolean.TRUE;
        this.ingresoAgravado = Boolean.TRUE;
        this.iess = Boolean.FALSE;
        this.distributivo=Boolean.FALSE;
    }

    public Rubro(Long id) {
        this.id = id;
    }

    public Rubro(String abreviatura) {
        this.abreviatura = abreviatura;
    }

    public Rubro(Long id, String abreviatura) {
        this.id = id;
        this.abreviatura = abreviatura;
    }

    public Rubro(String estado, Boolean ingreso) {
        this.estado = estado;
        this.ingreso = ingreso;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public Boolean getPorcentaje() {
        return porcentaje;
    }

    public void setPorcentaje(Boolean porcentaje) {
        this.porcentaje = porcentaje;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Boolean getIngreso() {
        return ingreso;
    }

    public void setIngreso(Boolean ingreso) {
        this.ingreso = ingreso;
    }

    public Date getFechaActualizacion() {
        return fechaActualizacion;
    }

    public void setFechaActualizacion(Date fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    public Boolean getOrigen() {
        return origen;
    }

    public void setOrigen(Boolean origen) {
        this.origen = origen;
    }

    public Boolean getTipoValor() {
        return tipoValor;
    }

    public void setTipoValor(Boolean tipoValor) {
        this.tipoValor = tipoValor;
    }

    public CatalogoItem getClasificacion() {
        return clasificacion;
    }

    public void setClasificacion(CatalogoItem clasificacion) {
        this.clasificacion = clasificacion;
    }

    public Boolean getIess() {
        return iess;
    }

    public void setIess(Boolean iess) {
        this.iess = iess;
    }

    public Boolean getIngresoAgravado() {
        return ingresoAgravado;
    }

    public void setIngresoAgravado(Boolean ingresoAgravado) {
        this.ingresoAgravado = ingresoAgravado;
    }

    public String getAbreviatura() {
        return abreviatura;
    }

    public void setAbreviatura(String abreviatura) {
        this.abreviatura = abreviatura;
    }

    public Boolean getDistributivo() {
        return distributivo;
    }

    public void setDistributivo(Boolean distributivo) {
        this.distributivo = distributivo;
    }
    
 
    @Override
    public int hashCode() {
        int hash = 3;
        hash = 83 * hash + Objects.hashCode(this.id);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Rubro other = (Rubro) obj;
        if (!Objects.equals(this.id, other.id)) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "Rubro{" + "id=" + id + ", nombre=" + nombre + ", valor=" + valor + ", porcentaje=" + porcentaje + ", estado=" + estado + ", ingreso=" + ingreso + ", fechaActualizacion=" + fechaActualizacion + ", origen=" + origen + ", tipoValor=" + tipoValor + ", clasificacion=" + clasificacion + ", iess=" + iess + ", ingresoAgravado=" + ingresoAgravado + ", abreviatura=" + abreviatura + ", distributivo=" + distributivo + '}';
    }

   

}
