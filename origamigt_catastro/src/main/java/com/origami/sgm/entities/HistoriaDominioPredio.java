package com.origami.sgm.entities;

import com.google.gson.annotations.Expose;
import com.origami.annotations.ReportField;
import com.origami.sgm.database.SchemasConfig;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.Objects;

@jakarta.persistence.Entity
@jakarta.persistence.Table(name = "historia_dominio_predio", schema = SchemasConfig.APP1)
public class HistoriaDominioPredio implements Serializable {

    private static final long serialVersionUID = 1L;
    
    
    
    @Expose
    private Long id;
    
    @Expose
    
    private CatEscrituraPropietario escrituraPropietario;
    
    @Expose
    
    private CatPredio predio;
    
    @Expose
    @ReportField(description = "Clave Catastral")
    private String claveCat;
    
    @Expose
    @ReportField(description = "Clave Catastral Ant.")
    private String predialant;
    
    @Expose
    @ReportField(description = "Nombre Propietario")
    private String nombresPropietario;
    
    @Expose
    @ReportField(description = "Identificación")
    private String identificacion;
    
    @Expose
    @ReportField(description = "Notaria")
    private String notaria;
    
    @Expose
    @ReportField(description = "Canton")
    private String canton;
    
    @Expose
    @ReportField(description = "Fecha Escritura")
    
    private Date fecEscritura;
    
    @Expose
    @ReportField(description = "nombre_notario")
    private String nombreNotario;
    
    @Expose
    @ReportField(description = "Fecha Inscripcion")
    
    private Date fecInscripcion;
    
    @ReportField(description = "Cuantia")
    @Expose
    private BigDecimal precioCompra;
    
    @Expose
    @ReportField(description = "Folio")
    private String folio;
    
    @Expose
    @ReportField(description = "Numero de Tramite")
    private String numTramite;
    
    @Expose
    @ReportField(description = "Numero de Registro")
    private String numRegistro;
    
    @Expose
    @ReportField(description = "Numero de actualización")
    private Integer numRepertorio;
    
    @Expose
    @ReportField(description = "Nombre Parroquia")
    private String nombreParroquia;
    
    @Expose
    @ReportField(description = "Estado Transferencia")
    private String estadoTransferencia;

    /**
     *
     */
    public HistoriaDominioPredio() {
    }

    /**
     *
     * @param id
     */
    public HistoriaDominioPredio(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    } 

    public CatEscrituraPropietario getEscrituraPropietario() {
        return escrituraPropietario;
    }

    public void setEscrituraPropietario(CatEscrituraPropietario escrituraPropietario) {
        this.escrituraPropietario = escrituraPropietario;
    }

    public CatPredio getPredio() {
        return predio;
    }

    public void setPredio(CatPredio predio) {
        this.predio = predio;
    }

    public String getClaveCat() {
        return claveCat;
    }

    public void setClaveCat(String claveCat) {
        this.claveCat = claveCat;
    }

    public String getPredialant() {
        return predialant;
    }

    public void setPredialant(String predialant) {
        this.predialant = predialant;
    }

    public String getNombresPropietario() {
        return nombresPropietario;
    }

    public void setNombresPropietario(String nombresPropietario) {
        this.nombresPropietario = nombresPropietario;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public String getNotaria() {
        return notaria;
    }

    public void setNotaria(String notaria) {
        this.notaria = notaria;
    }

    public String getNombreNotario() {
        return nombreNotario;
    }

    public void setNombreNotario(String nombreNotario) {
        this.nombreNotario = nombreNotario;
    }

    public String getCanton() {
        return canton;
    }

    public void setCanton(String canton) {
        this.canton = canton;
    }

    public Date getFecEscritura() {
        return fecEscritura;
    }

    public void setFecEscritura(Date fecEscritura) {
        this.fecEscritura = fecEscritura;
    }

    public Date getFecInscripcion() {
        return fecInscripcion;
    }

    public void setFecInscripcion(Date fecInscripcion) {
        this.fecInscripcion = fecInscripcion;
    }

    public BigDecimal getPrecioCompra() {
        return precioCompra;
    }

    public void setPrecioCompra(BigDecimal precioCompra) {
        this.precioCompra = precioCompra;
    }

    public String getFolio() {
        return folio;
    }

    public void setFolio(String folio) {
        this.folio = folio;
    }

    public String getNumTramite() {
        return numTramite;
    }

    public void setNumTramite(String numTramite) {
        this.numTramite = numTramite;
    }

    public String getNumRegistro() {
        return numRegistro;
    }

    public void setNumRegistro(String numRegistro) {
        this.numRegistro = numRegistro;
    }

    public Integer getNumRepertorio() {
        return numRepertorio;
    }

    public void setNumRepertorio(Integer numRepertorio) {
        this.numRepertorio = numRepertorio;
    }

    public String getNombreParroquia() {
        return nombreParroquia;
    }

    public void setNombreParroquia(String nombreParroquia) {
        this.nombreParroquia = nombreParroquia;
    }

    public String getEstadoTransferencia() {
        return estadoTransferencia;
    }

    public void setEstadoTransferencia(String estadoTransferencia) {
        this.estadoTransferencia = estadoTransferencia;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        HistoriaDominioPredio that = (HistoriaDominioPredio) o;
        return id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "HistoriaDominioPredio{" +
                "id=" + id +
                ", predio=" + predio +
                ", claveCat='" + claveCat + '\'' +
                ", predialant='" + predialant + '\'' +
                ", nombresPropietario='" + nombresPropietario + '\'' +
                ", identificacion='" + identificacion + '\'' +
                ", notaria='" + notaria + '\'' +
                ", canton='" + canton + '\'' +
                ", fecEscritura=" + fecEscritura +
                ", fecInscripcion=" + fecInscripcion +
                ", precioCompra=" + precioCompra +
                ", folio='" + folio + '\'' +
                ", numTramite='" + numTramite + '\'' +
                ", numRegistro='" + numRegistro + '\'' +
                ", numRepertorio='" + numRepertorio + '\'' +
                ", nombreParroquia='" + nombreParroquia + '\'' +
                ", estadoTransferencia='" + estadoTransferencia + '\'' +
                '}';
    }
}

