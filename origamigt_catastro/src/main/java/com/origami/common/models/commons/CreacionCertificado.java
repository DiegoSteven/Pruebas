package com.origami.common.models.commons;

import com.origami.catastro.extras.models.Radicado;
import com.origami.common.util.Utils;
import com.origami.sgm.entities.CatPredio;
import com.origami.sgm.entities.CatPredioEdificacion;
import com.origami.sgm.entities.CatPredioPropietario;
import com.origami.sgm.entities.FormatoReporte;
import com.origami.catastro.extras.procesos.ventanilla.models.Persona;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class CreacionCertificado {

    private String petIdentificacion;
    private String petNombres;
    private String otroNombres;
    private String otroCedRUc;
    private String otroObservaciones;
    private String otroTipo;
    private BigDecimal avaluoPlussolar;
    private BigDecimal avaluoPlusconstruccion;
    private BigDecimal AvaluoPluObraComplement;
    private BigDecimal avaluoPlusmunicipal;

    private Boolean certificadoAvaluoIndividual = Boolean.TRUE;
    private Boolean isFacturado = false;
    private String codigo;
    private Integer tipo = 1;
    private Integer tipoConsulta = 1;
    private Integer idFact;
    private Integer countFactura;
    private Integer anioValorizacion = Utils.getAnio(new Date());
    private Radicado radicado;
    private CatPredio seleccion;
    private List<CatPredio> seleccionados;
    private List<CatPredio> predios;
    private CatPredioPropietario cpp;

    private FormatoReporte faux;
    private FormatoReporte frep;
    private CatPredioEdificacion bloqueSeleccionado;
    private List<CatPredioPropietario> predioPropietarios;
    private String ciuRuc;
    private String detalle;
    private String clavesPredios;
    private String nombreCert;
    private Persona solicitante;


    public Boolean getCertificadoAvaluo() {
        if (frep != null) {
            // frep.id eq 1
            return frep.getId() == 1;
        }
        return false;
    }

    public boolean mostrarAgregar() {
        if (frep == null) {
            return false;
        } else if (frep.getCodigo().equals("CERTIFICADO DE BIENES")) {
            return true;
        }
        return false;
    }

    public Integer getCountFactura() {
        return countFactura;
    }

    public void setCountFactura(Integer countFactura) {
        this.countFactura = countFactura;
    }

    public Integer getTipoConsulta() {
        return tipoConsulta;
    }

    public void setTipoConsulta(Integer tipoConsulta) {
        this.tipoConsulta = tipoConsulta;
    }

    public String getPetIdentificacion() {
        return petIdentificacion;
    }

    public void setPetIdentificacion(String petIdentificacion) {
        this.petIdentificacion = petIdentificacion;
    }

    public String getPetNombres() {
        return petNombres;
    }

    public void setPetNombres(String petNombres) {
        this.petNombres = petNombres;
    }

    public String getOtroNombres() {
        return otroNombres;
    }

    public void setOtroNombres(String otroNombres) {
        this.otroNombres = otroNombres;
    }

    public String getOtroCedRUc() {
        return otroCedRUc;
    }

    public void setOtroCedRUc(String otroCedRUc) {
        this.otroCedRUc = otroCedRUc;
    }

    public String getOtroObservaciones() {
        return otroObservaciones;
    }

    public void setOtroObservaciones(String otroObservaciones) {
        this.otroObservaciones = otroObservaciones;
    }

    public String getOtroTipo() {
        return otroTipo;
    }

    public void setOtroTipo(String otroTipo) {
        this.otroTipo = otroTipo;
    }

    public BigDecimal getAvaluoPlussolar() {
        return avaluoPlussolar;
    }

    public void setAvaluoPlussolar(BigDecimal avaluoPlussolar) {
        this.avaluoPlussolar = avaluoPlussolar;
    }

    public BigDecimal getAvaluoPlusconstruccion() {
        return avaluoPlusconstruccion;
    }

    public void setAvaluoPlusconstruccion(BigDecimal avaluoPlusconstruccion) {
        this.avaluoPlusconstruccion = avaluoPlusconstruccion;
    }

    public BigDecimal getAvaluoPluObraComplement() {
        return AvaluoPluObraComplement;
    }

    public void setAvaluoPluObraComplement(BigDecimal avaluoPluObraComplement) {
        AvaluoPluObraComplement = avaluoPluObraComplement;
    }

    public BigDecimal getAvaluoPlusmunicipal() {
        return avaluoPlusmunicipal;
    }

    public void setAvaluoPlusmunicipal(BigDecimal avaluoPlusmunicipal) {
        this.avaluoPlusmunicipal = avaluoPlusmunicipal;
    }

    public FormatoReporte getFaux() {
        return faux;
    }

    public void setFaux(FormatoReporte faux) {
        this.faux = faux;
    }

    public FormatoReporte getFrep() {
        return frep;
    }

    public void setFrep(FormatoReporte frep) {
        this.frep = frep;
    }

    public Radicado getRadicado() {
        return radicado;
    }

    public void setRadicado(Radicado radicado) {
        this.radicado = radicado;
    }

    public Boolean getFacturado() {
        return isFacturado;
    }

    public void setFacturado(Boolean facturado) {
        isFacturado = facturado;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Integer getTipo() {
        return tipo;
    }

    public void setTipo(Integer tipo) {
        this.tipo = tipo;
    }

    public Integer getIdFact() {
        return idFact;
    }

    public void setIdFact(Integer idFact) {
        this.idFact = idFact;
    }

    public CatPredio getSeleccion() {
        return seleccion;
    }

    public void setSeleccion(CatPredio seleccion) {
        this.seleccion = seleccion;
    }

    public List<CatPredio> getSeleccionados() {
        return seleccionados;
    }

    public void setSeleccionados(List<CatPredio> seleccionados) {
        this.seleccionados = seleccionados;
    }

    public List<CatPredio> getPredios() {
        if (predios == null) {
            predios = new ArrayList<>();
        }
        return predios;
    }

    public void setPredios(List<CatPredio> predios) {
        this.predios = predios;
    }

    public CatPredioPropietario getCpp() {
        return cpp;
    }

    public void setCpp(CatPredioPropietario cpp) {
        this.cpp = cpp;
    }

    public CatPredioEdificacion getBloqueSeleccionado() {
        return bloqueSeleccionado;
    }

    public void setBloqueSeleccionado(CatPredioEdificacion bloqueSeleccionado) {
        this.bloqueSeleccionado = bloqueSeleccionado;
    }

    public List<CatPredioPropietario> getPredioPropietarios() {
        if (predioPropietarios == null) {
            predioPropietarios = new ArrayList<>();
        }
        return predioPropietarios;
    }

    public void setPredioPropietarios(List<CatPredioPropietario> predioPropietarios) {
        this.predioPropietarios = predioPropietarios;
    }

    public String getCiuRuc() {
        return ciuRuc;
    }

    public void setCiuRuc(String ciuRuc) {
        this.ciuRuc = ciuRuc;
    }

    public String getDetalle() {
        return detalle;
    }

    public void setDetalle(String detalle) {
        this.detalle = detalle;
    }

    public Persona getSolicitante() {
        if (this.solicitante == null) {
            if (cpp != null) {
                this.solicitante = new Persona(cpp.getCiuCedRuc());
            }
        }
        return this.solicitante;
    }

    public void setSolicitante(Persona solicitante) {
        this.solicitante = solicitante;
    }

    public Boolean getCertificadoAvaluoIndividual() {
        return certificadoAvaluoIndividual;
    }

    public void setCertificadoAvaluoIndividual(Boolean certificadoAvaluoIndividual) {
        this.certificadoAvaluoIndividual = certificadoAvaluoIndividual;
    }

    public String getClavesPredios() {
        return clavesPredios;
    }

    public void setClavesPredios(String clavesPredios) {
        this.clavesPredios = clavesPredios;
    }

    public String getNombreCert() {
        return nombreCert;
    }

    public void setNombreCert(String nombreCert) {
        this.nombreCert = nombreCert;
    }

    public Integer getAnioValorizacion() {
        return anioValorizacion;
    }

    public void setAnioValorizacion(Integer anioValorizacion) {
        this.anioValorizacion = anioValorizacion;
    }


    public CreacionCertificado cloneCertificado() {
        CreacionCertificado c = null;
        try {
            c = new CreacionCertificado();
            c.setPetIdentificacion(this.petIdentificacion);
            c.setPetNombres(this.petNombres);
            c.setOtroNombres(this.otroNombres);
            c.setOtroCedRUc(this.otroCedRUc);
            c.setOtroObservaciones(this.otroObservaciones);
            c.setOtroTipo(this.otroTipo);
            c.setAvaluoPlussolar(this.avaluoPlussolar);
            c.setAvaluoPlusconstruccion(this.avaluoPlusconstruccion);
            c.setAvaluoPluObraComplement(this.AvaluoPluObraComplement);
            c.setAvaluoPlusmunicipal(this.avaluoPlusmunicipal);
            c.setCertificadoAvaluoIndividual(this.certificadoAvaluoIndividual);
            c.setCountFactura(this.countFactura);
            c.setCodigo(this.codigo);
            c.setTipo(this.tipo);
            c.setTipoConsulta(this.tipoConsulta);
            c.setIdFact(this.idFact);
            c.setAnioValorizacion(this.anioValorizacion);
            c.setRadicado(this.radicado);
            c.setSeleccion(null);
            c.setSeleccionados(null);
            c.setPredios(null);
            c.setCpp(null);
            c.setBloqueSeleccionado(null);
            c.setPredioPropietarios(null);
            c.setCiuRuc(this.ciuRuc);
            c.setDetalle(this.detalle);
            c.setClavesPredios(this.clavesPredios);
            c.setNombreCert(this.nombreCert);
            c.setSolicitante(this.solicitante);
            c.setFacturado(this.isFacturado);
            c.setFaux(null);
            c.setFrep(this.frep);


            c.setPredioPropietarios(null);
            c.setSeleccionados(null);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return c;
    }
}
