package org.ibarra.catastro.entity;

import com.google.gson.annotations.Expose;
import com.origami.annotations.ReportField;
import jakarta.persistence.*;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.Objects;

@Entity
@Table(name = "historia_dominio_predio", schema = EsquemaConfig.APP1)
public class HistoriaDominioPredio implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Column(name = "id", nullable = false)
    @Expose
    private Long id;
    @JoinColumn(name = "id", referencedColumnName = "id", insertable = false, updatable = false)
    @Expose
    @ManyToOne
    private CatEscrituraPropietario escrituraPropietario;
    @JoinColumn(name = "predio", referencedColumnName = "id")
    @Expose
    @ManyToOne
    private CatPredio predio;
    @Column(name = "clave_cat")
    @Expose
    @ReportField(description = "Clave Catastral")
    private String claveCat;
    @Column(name = "predialant")
    @Expose
    @ReportField(description = "Clave Catastral Ant.")
    private String predialant;
    @Column(name = "nombres_propietario")
    @Expose
    @ReportField(description = "Nombre Propietario")
    private String nombresPropietario;
    @Column(name = "identificacion")
    @Expose
    @ReportField(description = "Identificación")
    private String identificacion;
    @Column(name = "notaria")
    @Expose
    @ReportField(description = "Notaria")
    private String notaria;
    @Column(name = "canton")
    @Expose
    @ReportField(description = "Canton")
    private String canton;
    @Column(name = "fec_escritura")
    @Expose
    @ReportField(description = "Fecha Escritura")
    @Temporal(TemporalType.DATE)
    private Date fecEscritura;
    @Column(name = "nombre_notario")
    @Expose
    @ReportField(description = "nombre_notario")
    private String nombreNotario;
    @Column(name = "fec_inscripcion")
    @Expose
    @ReportField(description = "Fecha Inscripcion")
    @Temporal(TemporalType.DATE)
    private Date fecInscripcion;
    @Column(name = "precio_compra")
    @ReportField(description = "Cuantia")
    @Expose
    private BigDecimal precioCompra;
    @Column(name = "folio")
    @Expose
    @ReportField(description = "Folio")
    private String folio;
    @Column(name = "num_tramite")
    @Expose
    @ReportField(description = "Numero de Tramite")
    private String numTramite;
    @Column(name = "num_registro")
    @Expose
    @ReportField(description = "Numero de Registro")
    private String numRegistro;
    @Column(name = "num_repertorio")
    @Expose
    @ReportField(description = "Numero de actualización")
    private Integer numRepertorio;
    @Column(name = "nombre_parroquia")
    @Expose
    @ReportField(description = "Nombre Parroquia")
    private String nombreParroquia;
    @Column(name = "estado_transferencia")
    @Expose
    @ReportField(description = "Estado Transferencia")
    private String estadoTransferencia;

    /**
     *
     */
    public HistoriaDominioPredio() {
    }

    /**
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

