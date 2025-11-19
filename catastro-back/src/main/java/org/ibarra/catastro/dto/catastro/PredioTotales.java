package org.ibarra.catastro.dto.catastro;

import java.math.BigDecimal;

public class PredioTotales {

    private Long numPredios;
    private Long numPrediosActivos;
    private Long numPrediosInactivos;
    private Long numPrediosHistorico;
    private Long numPrediosOtros;
    private Long conteoPrediosUrbanos;
    private Long conteoPrediosRurales;
    private Long numPrediosPrivados;
    private Long numPrediosPublicos;
    private BigDecimal avaluosTerrenos;
    private BigDecimal avaluosConstruccion;
    private BigDecimal avaluosPropiedad;


    public Long getNumPredios() {
        return numPredios;
    }

    public void setNumPredios(Long numPredios) {
        this.numPredios = numPredios;
    }

    public Long getNumPrediosActivos() {
        return numPrediosActivos;
    }

    public void setNumPrediosActivos(Long numPrediosActivos) {
        this.numPrediosActivos = numPrediosActivos;
    }

    public Long getNumPrediosInactivos() {
        return numPrediosInactivos;
    }

    public void setNumPrediosInactivos(Long numPrediosInactivos) {
        this.numPrediosInactivos = numPrediosInactivos;
    }

    public Long getNumPrediosHistorico() {
        return numPrediosHistorico;
    }

    public void setNumPrediosHistorico(Long numPrediosHistorico) {
        this.numPrediosHistorico = numPrediosHistorico;
    }

    public Long getNumPrediosOtros() {
        return numPrediosOtros;
    }

    public void setNumPrediosOtros(Long numPrediosOtros) {
        this.numPrediosOtros = numPrediosOtros;
    }

    public Long getConteoPrediosUrbanos() {
        return conteoPrediosUrbanos;
    }

    public void setConteoPrediosUrbanos(Long conteoPrediosUrbanos) {
        this.conteoPrediosUrbanos = conteoPrediosUrbanos;
    }

    public Long getConteoPrediosRurales() {
        return conteoPrediosRurales;
    }

    public void setConteoPrediosRurales(Long conteoPrediosRurales) {
        this.conteoPrediosRurales = conteoPrediosRurales;
    }

    public Long getNumPrediosPrivados() {
        return numPrediosPrivados;
    }

    public void setNumPrediosPrivados(Long numPrediosPrivados) {
        this.numPrediosPrivados = numPrediosPrivados;
    }

    public Long getNumPrediosPublicos() {
        return numPrediosPublicos;
    }

    public void setNumPrediosPublicos(Long numPrediosPublicos) {
        this.numPrediosPublicos = numPrediosPublicos;
    }

    public BigDecimal getAvaluosTerrenos() {
        return avaluosTerrenos;
    }

    public void setAvaluosTerrenos(BigDecimal avaluosTerrenos) {
        this.avaluosTerrenos = avaluosTerrenos;
    }

    public BigDecimal getAvaluosConstruccion() {
        return avaluosConstruccion;
    }

    public void setAvaluosConstruccion(BigDecimal avaluosConstruccion) {
        this.avaluosConstruccion = avaluosConstruccion;
    }

    public BigDecimal getAvaluosPropiedad() {
        return avaluosPropiedad;
    }

    public void setAvaluosPropiedad(BigDecimal avaluosPropiedad) {
        this.avaluosPropiedad = avaluosPropiedad;
    }

    @Override
    public String toString() {
        return "PredioTotales{" +
                "numPredios=" + numPredios +
                ", numPrediosActivos=" + numPrediosActivos +
                ", numPrediosInactivos=" + numPrediosInactivos +
                ", numPrediosHistorico=" + numPrediosHistorico +
                ", conteoPrediosUrbanos=" + conteoPrediosUrbanos +
                ", conteoPrediosRurales=" + conteoPrediosRurales +
                ", numPrediosPrivados=" + numPrediosPrivados +
                ", numPrediosPublicos=" + numPrediosPublicos +
                ", avaluosTerrenos=" + avaluosTerrenos +
                ", avaluosConstruccion=" + avaluosConstruccion +
                ", avaluosPropiedad=" + avaluosPropiedad +
                '}';
    }
}
