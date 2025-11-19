/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities;

import com.origami.sgm.database.SchemasConfig;
import jakarta.persistence.Table;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.*;

/**
 * @author Anyelo
 */



public class HistoricoTramites implements Serializable {

    private static final long serialVersionUID = 1L;
    
    
    
    
    
    private Long idTramite;
    
    private Long id;
    
    
    private String idProceso;
    
    
    private String idProcesoTemp;
    
    private BigInteger numPredio;
    
    
    private String estado;
    
    private Boolean liquidacionAprobada;
    
    
    private GeTipoTramite tipoTramite;
    
    
    private Date fecha;
    
    
    private CatCiudadela urbanizacion;
    
    
    private String nombrePropietario;
    
    
    private String mz;
    
    
    private String solar;
    
    
    private String tipoTramiteNombre;
    
    private String correos;
    
    private String telefonos;
    
    private BigInteger numLiquidacion;
    
    private BigDecimal valorLiquidacion;
    
    
    private String observacion;
    
    private Long userCreador;
    
    private BigInteger numTramiteXDepartamento;
    
    private String carpetaRep;
    
    
    private CatEnte solicitante;
    
    private Long correccion = 0L;
    
    
    private Collection<HistoricoTramiteDet> historicoTramiteDetCollection;
    
    
    private Collection<Observaciones> observacionesCollection;
    
    private String fechaCorrecta;
    
    
    private AclUser usuarioEliminacion;
    
    private Long referenciaId;
    
    private String tramite;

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
