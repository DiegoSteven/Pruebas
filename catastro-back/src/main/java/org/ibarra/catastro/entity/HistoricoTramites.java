/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity;

import jakarta.persistence.*;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.*;

/**
 * @author Anyelo
 */
@Entity
@Table(name = "historico_tramites", schema = EsquemaConfig.FLOW, uniqueConstraints = {
        @UniqueConstraint(columnNames = {"id"})})

public class HistoricoTramites implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id_tramite", nullable = false)
    private Long idTramite;
    @Column(name = "id")
    private Long id;
    @Column(name = "id_proceso", length = 100)
    private String idProceso;
    @Column(name = "id_proceso_temp", length = 100)
    private String idProcesoTemp;
    @Column(name = "num_predio", columnDefinition = "bigint")
    private BigInteger numPredio;
    @Column(name = "estado", length = 15)
    private String estado;
    @Column(name = "liquidacion_aprobada")
    private Boolean liquidacionAprobada;
    @JoinColumn(name = "tipo_tramite", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private GeTipoTramite tipoTramite;
    @Column(name = "fecha")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecha;
    @JoinColumn(name = "urbanizacion", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private CatCiudadela urbanizacion;
    @Column(name = "nombre_propietario", length = 250)
    private String nombrePropietario;
    @Column(name = "mz", length = 20)
    private String mz;
    @Column(name = "solar", length = 20)
    private String solar;
    @Column(name = "tipo_tramite_nombre", length = 200)
    private String tipoTramiteNombre;
    @Column(name = "correos")
    private String correos;
    @Column(name = "telefonos")
    private String telefonos;
    @Column(name = "num_liquidacion", columnDefinition = "bigint")
    private BigInteger numLiquidacion;
    @Column(name = "valor_liquidacion", precision = 19, scale = 2)
    private BigDecimal valorLiquidacion;
    @Column(name = "observacion", length = 4000)
    private String observacion;
    @Column(name = "user_creador")
    private Long userCreador;
    @Column(name = "num_tramite_x_departamento", columnDefinition = "bigint")
    private BigInteger numTramiteXDepartamento;
    @Column(name = "carpeta_rep")
    private String carpetaRep;
    @JoinColumn(name = "solicitante", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private CatEnte solicitante;
    @Column(name = "correccion")
    private Long correccion = 0L;
    @Transient
    private String fechaCorrecta;
    @JoinColumn(name = "usuario_liminacion", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private AclUser usuarioEliminacion;
    @Transient
    private Long referenciaId;
    @Transient
    private String tramite;


    @Transient
    private Collection<HistoricoTramiteDet> historicoTramiteDetCollection;
    @Transient
    private Collection<Observaciones> observacionesCollection;

    /**
     *
     */
    public HistoricoTramites() {
    }

    /**
     * @param idTramite
     */
    public HistoricoTramites(Long idTramite) {
        this.idTramite = idTramite;
    }

    public Long getReferenciaId() {
        return referenciaId;
    }

    public void setReferenciaId(Long referenciaId) {
        this.referenciaId = referenciaId;
    }

    /**
     * @return
     */
    public Long getIdTramite() {
        return idTramite;
    }

    /**
     * @param idTramite
     */
    public void setIdTramite(Long idTramite) {
        this.idTramite = idTramite;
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
    public String getIdProceso() {
        return idProceso;
    }

    /**
     * @param idProceso
     */
    public void setIdProceso(String idProceso) {
        this.idProceso = idProceso;
    }

    /**
     * @return
     */
    public String getIdProcesoTemp() {
        return idProcesoTemp;
    }

    /**
     * @param idProcesoTemp
     */
    public void setIdProcesoTemp(String idProcesoTemp) {
        this.idProcesoTemp = idProcesoTemp;
    }

    /**
     * @return
     */
    public BigInteger getNumPredio() {
        return numPredio;
    }

    /**
     * @param numPredio
     */
    public void setNumPredio(BigInteger numPredio) {
        this.numPredio = numPredio;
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
    public GeTipoTramite getTipoTramite() {
        return tipoTramite;
    }

    /**
     * @param tipoTramite
     */
    public void setTipoTramite(GeTipoTramite tipoTramite) {
        this.tipoTramite = tipoTramite;
    }

    /**
     * @return
     */
    public Date getFecha() {
        return fecha;
    }

    /**
     * @param fecha
     */
    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    /**
     * @return
     */
    public CatCiudadela getUrbanizacion() {
        return urbanizacion;
    }

    /**
     * @param urbanizacion
     */
    public void setUrbanizacion(CatCiudadela urbanizacion) {
        this.urbanizacion = urbanizacion;
    }

    /**
     * @return
     */
    public String getNombrePropietario() {
        return nombrePropietario;
    }

    /**
     * @param nombrePropietario
     */
    public void setNombrePropietario(String nombrePropietario) {
        this.nombrePropietario = nombrePropietario;
    }

    /**
     * @return
     */
    public String getMz() {
        return mz;
    }

    /**
     * @param mz
     */
    public void setMz(String mz) {
        this.mz = mz;
    }

    /**
     * @return
     */
    public String getSolar() {
        return solar;
    }

    /**
     * @param solar
     */
    public void setSolar(String solar) {
        this.solar = solar;
    }

    /**
     * @return
     */
    public String getTipoTramiteNombre() {
        return tipoTramiteNombre;
    }

    /**
     * @param tipoTramiteNombre
     */
    public void setTipoTramiteNombre(String tipoTramiteNombre) {
        this.tipoTramiteNombre = tipoTramiteNombre;
    }

    /**
     * @return
     */
    public String getCorreos() {
        return correos;
    }

    /**
     * @param correos
     */
    public void setCorreos(String correos) {
        this.correos = correos;
    }

    /**
     * @return
     */
    public String getTelefonos() {
        return telefonos;
    }

    /**
     * @param telefonos
     */
    public void setTelefonos(String telefonos) {
        this.telefonos = telefonos;
    }

    /**
     * @return
     */
    public BigInteger getNumLiquidacion() {
        return numLiquidacion;
    }

    /**
     * @param numLiquidacion
     */
    public void setNumLiquidacion(BigInteger numLiquidacion) {
        this.numLiquidacion = numLiquidacion;
    }

    /**
     * @return
     */
    public BigDecimal getValorLiquidacion() {
        return valorLiquidacion;
    }

    /**
     * @param valorLiquidacion
     */
    public void setValorLiquidacion(BigDecimal valorLiquidacion) {
        this.valorLiquidacion = valorLiquidacion;
    }

    /**
     * @return
     */
    public String getObservacion() {
        return observacion;
    }

    /**
     * @param observacion
     */
    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    /**
     * @return
     */
    public Long getUserCreador() {
        return userCreador;
    }

    /**
     * @param userCreador
     */
    public void setUserCreador(Long userCreador) {
        this.userCreador = userCreador;
    }

    /**
     * @return
     */
    public BigInteger getNumTramiteXDepartamento() {
        return numTramiteXDepartamento;
    }

    /**
     * @param numTramiteXDepartamento
     */
    public void setNumTramiteXDepartamento(BigInteger numTramiteXDepartamento) {
        this.numTramiteXDepartamento = numTramiteXDepartamento;
    }

    /**
     * @return
     */
    public String getCarpetaRep() {
        return carpetaRep;
    }

    /**
     * @param carpetaRep
     */
    public void setCarpetaRep(String carpetaRep) {
        this.carpetaRep = carpetaRep;
    }

    /**
     * @return
     */
    public CatEnte getSolicitante() {
        return solicitante;
    }

    /**
     * @param solicitante
     */
    public void setSolicitante(CatEnte solicitante) {
        this.solicitante = solicitante;
    }

    /**
     * @return
     */
    public String getFechaCorrecta() {
        return fechaCorrecta;
    }

    /**
     * @param fechaCorrecta
     */
    public void setFechaCorrecta(String fechaCorrecta) {
        this.fechaCorrecta = fechaCorrecta;
    }

    /**
     * @return
     */
    public Collection<Observaciones> getObservacionesCollection() {
        return observacionesCollection;
    }

    /**
     * @param observacionesCollection
     */
    public void setObservacionesCollection(Collection<Observaciones> observacionesCollection) {
        this.observacionesCollection = observacionesCollection;
    }

    /**
     * @return
     */
    public Collection<HistoricoTramiteDet> getHistoricoTramiteDetCollection() {
        if (historicoTramiteDetCollection != null) {
            Collections.sort((List) historicoTramiteDetCollection,
                    (HistoricoTramiteDet p1, HistoricoTramiteDet p2) -> {
                        if (p1.getPredio() == null) {
                            return -1;
                        }
                        if (p2.getPredio() == null) {
                            return 1;
                        }
                        if (p1.getPredio() == null && p2.getPredio() == null) {
                            return 0;
                        }
                        return new BigInteger(p1.getPredio().getClaveCat()).compareTo(new BigInteger(p2.getPredio().getClaveCat()));
                    });
        }
        return historicoTramiteDetCollection;
    }

    /**
     * @param historicoTramiteDetCollection
     */
    public void setHistoricoTramiteDetCollection(Collection<HistoricoTramiteDet> historicoTramiteDetCollection) {
        this.historicoTramiteDetCollection = historicoTramiteDetCollection;
    }

    /**
     * @return
     */
    public Long getCorreccion() {
        return correccion;
    }

    /**
     * @param correccion
     */
    public void setCorreccion(Long correccion) {
        this.correccion = correccion;
    }

    /**
     * @return
     */
    public Boolean getLiquidacionAprobada() {
        return liquidacionAprobada;
    }

    /**
     * @param liquidacionAprobada
     */
    public void setLiquidacionAprobada(Boolean liquidacionAprobada) {
        this.liquidacionAprobada = liquidacionAprobada;
    }

    /**
     * @return
     */
    public Long getNumTramite() {
        return id;
    }

    /**
     * @param date
     */
    public void setFechaIngreso(Date date) {
        this.fecha = date;
    }

    /**
     * @param numTramite
     */
    public void setNumTramite(long numTramite) {
        this.id = numTramite;
    }

    /**
     * @param findReferencia
     */
    public void setNombreBeneficiario(String findReferencia) {
        this.nombrePropietario = findReferencia;
    }

    public String getNombreBeneficiario() {
        return this.nombrePropietario;
    }

    public AclUser getUsuarioEliminacion() {
        return usuarioEliminacion;
    }

    public void setUsuarioEliminacion(AclUser usuarioEliminacion) {
        this.usuarioEliminacion = usuarioEliminacion;
    }

    public String getTramite() {
        return tramite;
    }

    public void setTramite(String tramite) {
        this.tramite = tramite;
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 41 * hash + Objects.hashCode(this.idTramite);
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
        final HistoricoTramites other = (HistoricoTramites) obj;
        return Objects.equals(this.idTramite, other.idTramite);
    }

    @Override
    public String toString() {
        return "HistoricoTramites{" + "idTramite=" + idTramite + ", id=" + id + ", idProceso="
                + idProceso + ", idProcesoTemp=" + idProcesoTemp + ", numPredio=" + numPredio
                + ", estado=" + estado + ", urbanizacion=" + urbanizacion + ", usuarioEliminacion="
                + usuarioEliminacion + '}';
    }

}
