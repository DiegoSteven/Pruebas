/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.ibarra.catastro.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.Formula;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

/**
 *
 * @author ORIGAMI
 */
@Entity
@Table(name = "ficha_mercado", schema = "sgm_app")
public class FichaMercado implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;
    @JoinColumn(name = "mercado", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private Mercado mercado;
    @JoinColumn(name = "predio", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private CatPredio predio;
    @Column(name = "fecha_registro")
    @Temporal(jakarta.persistence.TemporalType.DATE)
    private Date fechaRegistro;
    @Column(name = "correo")
    private String correo;
    @Column(name = "telefono")
    private String telefono;
    @Column(name = "nombre_completo_conyuge")
    private String nombreCompletoConyuge;
    @Column(name = "cedula_conyuge")
    private String cedulaConyuge;
    @Column(name = "ocup_propietario")
    private Boolean ocupPropietario;
    @Column(name = "ocup_arrendado")
    private Boolean ocupArrendado;
    @Column(name = "ocup_otro")
    private Boolean ocupOtro;
    @Column(name = "ocup_descripcion")
    private String ocupDescripcion;
    @Column(name = "tipo_ocupacion_meses")
    private BigInteger tipoOcupacionMeses;
    @Column(name = "tipo_ocupacion_anios")
    private BigInteger tipoOcupacionAnios;
    @Column(name = "nro_contrato")
    private String nroContrato;
    @Column(name = "contrato_fec_ini")
    @Temporal(jakarta.persistence.TemporalType.DATE)
    private Date contratoFecIni;
    @Column(name = "contrato_fec_fin")
    @Temporal(jakarta.persistence.TemporalType.DATE)
    private Date contratoFecFin;
    @Column(name = "fecha_ultimo_pago")
    @Temporal(jakarta.persistence.TemporalType.DATE)
    private Date contratoUltimoPago;
    @Column(name = "patente_municipal")
    private Boolean patenteMunicipal;
    @Column(name = "guardia_privada")
    private Boolean guardiaPrivada;
    @Column(name = "tipo_producto")
    private String tipoProducto;
    @Column(name = "anio_patente")
    private BigInteger anioPatente;
    @Column(name = "mesa")
    private Boolean mesa;
    @Column(name = "cobacha")
    private Boolean cobacha;
    @Column(name = "local")
    private Boolean local;
    @Column(name = "madera")
    private Boolean madera;
    @Column(name = "hormigon")
    private Boolean hormigon;
    @Column(name = "metalica")
    private Boolean metalica;
    @Column(name = "mixta")
    private Boolean mixta;
    @Column(name = "contrato")
    private Boolean contrato;
    @Column(name = "ultimo_pago")
    private Boolean ultimoPago;
    @Column(name = "patente")
    private Boolean patente;
    @Column(name = "observaciones")
    private String observaciones;
    @Column(name = "nombre_encuestador")
    private String nombreEncuestador;
    @Column(name = "secuencia_censo")
    private String secuenciaCenso;
    @Column(name = "fecha_creacion")
    @Temporal(jakarta.persistence.TemporalType.DATE)
    private Date fechaCreacion;
    @Column(name = "fecha_modificacion")
    @Temporal(jakarta.persistence.TemporalType.DATE)
    private Date fechaModificacion;
    @Column(name = "usuario_creacion")
    private String usuarioCreacion;
    @Column(name = "usuario_modifica")
    private String usuarioModificacion;
    @JoinColumn(name = "estado_civil", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private CtlgItem estadoCivil;
    @Column(name = "ocupante")
    private BigInteger ocupante;
    @Column(name = "arrendador")
    private BigInteger arrendador;
    @Column(name = "nro_puesto")
    private String nroPuesto;
    @Column(name = "estado")
    private Boolean estado;
    @Column(name = "frente_1")
    private BigDecimal frente1;
    @Column(name = "frente_2")
    private BigDecimal frente2;
    @Column(name = "fondo_1")
    private BigDecimal fondo1;
    @Column(name = "fondo_2")
    private BigDecimal fondo2;
    @Formula("(select ciu.ciu_nombre_completo from pciudadano.ciu_ciudadano as ciu where ciu.ciu_codigo=ocupante)")
    private String nombreOcupante;
    @Formula("(select ciu.ciu_nombre_completo from pciudadano.ciu_ciudadano as ciu where ciu.ciu_codigo=arrendador)")
    private String nombreArrendador;
    @Formula("(select ciu.ciu_ced_ruc from pciudadano.ciu_ciudadano as ciu where ciu.ciu_codigo=ocupante)")
    private String identificacionOcupante;
    @Formula("(select ciu.ciu_ced_ruc from pciudadano.ciu_ciudadano as ciu where ciu.ciu_codigo=arrendador)")
    private String identificacionArrendador;
    @Column(name = "reg_identificacion_ocupante")
    private String regIdentificacionOcupante;
    @Column(name = "reg_nacionalidad_ocupante")
    private String regNacionalidadOcupante;
    @Column(name = "reg_nombre_ocupante")
    private String regNombreOcupante;
    @Column(name = "reg_email_ocupante")
    private String regEmailOcupante;
    @Column(name = "reg_estado_civil")
    private String regEstadoCivil;
    @Column(name = "estado_local")
    private String estadoLocal;

    public FichaMercado() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Mercado getMercado() {
        return mercado;
    }

    public void setMercado(Mercado mercado) {
        this.mercado = mercado;
    }

    public CatPredio getPredio() {
        return predio;
    }

    public void setPredio(CatPredio predio) {
        this.predio = predio;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getNombreCompletoConyuge() {
        return nombreCompletoConyuge;
    }

    public void setNombreCompletoConyuge(String nombreCompletoConyuge) {
        this.nombreCompletoConyuge = nombreCompletoConyuge;
    }

    public String getCedulaConyuge() {
        return cedulaConyuge;
    }

    public void setCedulaConyuge(String cedulaConyuge) {
        this.cedulaConyuge = cedulaConyuge;
    }

    public Boolean getOcupPropietario() {
        return ocupPropietario;
    }

    public void setOcupPropietario(Boolean ocupPropietario) {
        this.ocupPropietario = ocupPropietario;
    }

    public Boolean getOcupArrendado() {
        return ocupArrendado;
    }

    public void setOcupArrendado(Boolean ocupArrendado) {
        this.ocupArrendado = ocupArrendado;
    }

    public Boolean getOcupOtro() {
        return ocupOtro;
    }

    public void setOcupOtro(Boolean ocupOtro) {
        this.ocupOtro = ocupOtro;
    }

    public String getOcupDescripcion() {
        return ocupDescripcion;
    }

    public void setOcupDescripcion(String ocupDescripcion) {
        this.ocupDescripcion = ocupDescripcion;
    }

    public BigInteger getTipoOcupacionMeses() {
        return tipoOcupacionMeses;
    }

    public void setTipoOcupacionMeses(BigInteger tipoOcupacionMeses) {
        this.tipoOcupacionMeses = tipoOcupacionMeses;
    }

    public BigInteger getTipoOcupacionAnios() {
        return tipoOcupacionAnios;
    }

    public void setTipoOcupacionAnios(BigInteger tipoOcupacionAnios) {
        this.tipoOcupacionAnios = tipoOcupacionAnios;
    }

    public String getNroContrato() {
        return nroContrato;
    }

    public void setNroContrato(String nroContrato) {
        this.nroContrato = nroContrato;
    }

    public Date getContratoFecIni() {
        return contratoFecIni;
    }

    public void setContratoFecIni(Date contratoFecIni) {
        this.contratoFecIni = contratoFecIni;
    }

    public Date getContratoFecFin() {
        return contratoFecFin;
    }

    public void setContratoFecFin(Date contratoFecFin) {
        this.contratoFecFin = contratoFecFin;
    }

    public Date getContratoUltimoPago() {
        return contratoUltimoPago;
    }

    public void setContratoUltimoPago(Date contratoUltimoPago) {
        this.contratoUltimoPago = contratoUltimoPago;
    }

    public Boolean getPatenteMunicipal() {
        return patenteMunicipal;
    }

    public void setPatenteMunicipal(Boolean patenteMunicipal) {
        this.patenteMunicipal = patenteMunicipal;
    }

    public Boolean getGuardiaPrivada() {
        return guardiaPrivada;
    }

    public void setGuardiaPrivada(Boolean guardiaPrivada) {
        this.guardiaPrivada = guardiaPrivada;
    }

    public String getTipoProducto() {
        return tipoProducto;
    }

    public void setTipoProducto(String tipoProducto) {
        this.tipoProducto = tipoProducto;
    }

    public Boolean getMesa() {
        return mesa;
    }

    public void setMesa(Boolean mesa) {
        this.mesa = mesa;
    }

    public Boolean getCobacha() {
        return cobacha;
    }

    public void setCobacha(Boolean cobacha) {
        this.cobacha = cobacha;
    }

    public Boolean getLocal() {
        return local;
    }

    public void setLocal(Boolean local) {
        this.local = local;
    }

    public Boolean getMadera() {
        return madera;
    }

    public void setMadera(Boolean madera) {
        this.madera = madera;
    }

    public Boolean getHormigon() {
        return hormigon;
    }

    public void setHormigon(Boolean hormigon) {
        this.hormigon = hormigon;
    }

    public Boolean getMetalica() {
        return metalica;
    }

    public void setMetalica(Boolean metalica) {
        this.metalica = metalica;
    }

    public Boolean getMixta() {
        return mixta;
    }

    public void setMixta(Boolean mixta) {
        this.mixta = mixta;
    }

    public Boolean getContrato() {
        return contrato;
    }

    public void setContrato(Boolean contrato) {
        this.contrato = contrato;
    }

    public Boolean getUltimoPago() {
        return ultimoPago;
    }

    public void setUltimoPago(Boolean ultimoPago) {
        this.ultimoPago = ultimoPago;
    }

    public Boolean getPatente() {
        return patente;
    }

    public void setPatente(Boolean patente) {
        this.patente = patente;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public String getNombreEncuestador() {
        return nombreEncuestador;
    }

    public void setNombreEncuestador(String nombreEncuestador) {
        this.nombreEncuestador = nombreEncuestador;
    }

    public String getSecuenciaCenso() {
        return secuenciaCenso;
    }

    public void setSecuenciaCenso(String secuenciaCenso) {
        this.secuenciaCenso = secuenciaCenso;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public Date getFechaModificacion() {
        return fechaModificacion;
    }

    public void setFechaModificacion(Date fechaModificacion) {
        this.fechaModificacion = fechaModificacion;
    }

    public String getUsuarioCreacion() {
        return usuarioCreacion;
    }

    public void setUsuarioCreacion(String usuarioCreacion) {
        this.usuarioCreacion = usuarioCreacion;
    }

    public String getUsuarioModificacion() {
        return usuarioModificacion;
    }

    public void setUsuarioModificacion(String usuarioModificacion) {
        this.usuarioModificacion = usuarioModificacion;
    }

    public CtlgItem getEstadoCivil() {
        return estadoCivil;
    }

    public void setEstadoCivil(CtlgItem estadoCivil) {
        this.estadoCivil = estadoCivil;
    }

    public BigInteger getOcupante() {
        return ocupante;
    }

    public void setOcupante(BigInteger ocupante) {
        this.ocupante = ocupante;
    }

    public BigInteger getArrendador() {
        return arrendador;
    }

    public void setArrendador(BigInteger arrendador) {
        this.arrendador = arrendador;
    }

    public String getNroPuesto() {
        return nroPuesto;
    }

    public void setNroPuesto(String nroPuesto) {
        this.nroPuesto = nroPuesto;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    public String getNombreOcupante() {
        return nombreOcupante;
    }

    public void setNombreOcupante(String nombreOcupante) {
        this.nombreOcupante = nombreOcupante;
    }

    public String getNombreArrendador() {
        return nombreArrendador;
    }

    public void setNombreArrendador(String nombreArrendador) {
        this.nombreArrendador = nombreArrendador;
    }

    public String getIdentificacionOcupante() {
        return identificacionOcupante;
    }

    public void setIdentificacionOcupante(String identificacionOcupante) {
        this.identificacionOcupante = identificacionOcupante;
    }

    public String getIdentificacionArrendador() {
        return identificacionArrendador;
    }

    public void setIdentificacionArrendador(String identificacionArrendador) {
        this.identificacionArrendador = identificacionArrendador;
    }

    public BigInteger getAnioPatente() {
        return anioPatente;
    }

    public void setAnioPatente(BigInteger anioPatente) {
        this.anioPatente = anioPatente;
    }

    public BigDecimal getFrente1() {
        return frente1;
    }

    public void setFrente1(BigDecimal frente1) {
        this.frente1 = frente1;
    }

    public BigDecimal getFrente2() {
        return frente2;
    }

    public void setFrente2(BigDecimal frente2) {
        this.frente2 = frente2;
    }

    public BigDecimal getFondo1() {
        return fondo1;
    }

    public void setFondo1(BigDecimal fondo1) {
        this.fondo1 = fondo1;
    }

    public BigDecimal getFondo2() {
        return fondo2;
    }

    public void setFondo2(BigDecimal fondo2) {
        this.fondo2 = fondo2;
    }

    public String getRegIdentificacionOcupante() {
        return regIdentificacionOcupante;
    }

    public void setRegIdentificacionOcupante(String regIdentificacionOcupante) {
        this.regIdentificacionOcupante = regIdentificacionOcupante;
    }

    public String getRegNacionalidadOcupante() {
        return regNacionalidadOcupante;
    }

    public void setRegNacionalidadOcupante(String regNacionalidadOcupante) {
        this.regNacionalidadOcupante = regNacionalidadOcupante;
    }

    public String getRegNombreOcupante() {
        return regNombreOcupante;
    }

    public void setRegNombreOcupante(String regNombreOcupante) {
        this.regNombreOcupante = regNombreOcupante;
    }

    public String getRegEmailOcupante() {
        return regEmailOcupante;
    }

    public void setRegEmailOcupante(String regEmailOcupante) {
        this.regEmailOcupante = regEmailOcupante;
    }


    public String getRegEstadoCivil() {
        return regEstadoCivil;
    }

    public void setRegEstadoCivil(String regEstadoCivil) {
        this.regEstadoCivil = regEstadoCivil;
    }

    public String getEstadoLocal() {
        return estadoLocal;
    }

    public void setEstadoLocal(String estadoLocal) {
        this.estadoLocal = estadoLocal;
    }

    @Override
    public String toString() {
        return "FichaMercado{" + "id=" + id + ", mercado=" + mercado + ", predio=" + predio + ", fechaRegistro=" + fechaRegistro + ", correo=" + correo + ", telefono=" + telefono + ", nombreCompletoConyuge=" + nombreCompletoConyuge + ", cedulaConyuge=" + cedulaConyuge + ", ocupPropietario=" + ocupPropietario + ", ocupArrendado=" + ocupArrendado + ", ocupOtro=" + ocupOtro + ", ocupDescripcion=" + ocupDescripcion + ", tipoOcupacionMeses=" + tipoOcupacionMeses + ", tipoOcupacionAnios=" + tipoOcupacionAnios + ", nroContrato=" + nroContrato + ", contratoFecIni=" + contratoFecIni + ", contratoFecFin=" + contratoFecFin + ", contratoUltimoPago=" + contratoUltimoPago + ", patenteMunicipal=" + patenteMunicipal + ", guardiaPrivada=" + guardiaPrivada + ", tipoProducto=" + tipoProducto + ", anioPatente=" + anioPatente + ", mesa=" + mesa + ", cobacha=" + cobacha + ", local=" + local + ", madera=" + madera + ", hormigon=" + hormigon + ", metalica=" + metalica + ", mixta=" + mixta + ", contrato=" + contrato + ", ultimoPago=" + ultimoPago + ", patente=" + patente + ", observaciones=" + observaciones + ", nombreEncuestador=" + nombreEncuestador + ", secuenciaCenso=" + secuenciaCenso + ", fechaCreacion=" + fechaCreacion + ", fechaModificacion=" + fechaModificacion + ", usuarioCreacion=" + usuarioCreacion + ", usuarioModificacion=" + usuarioModificacion + ", estadoCivil=" + estadoCivil + ", ocupante=" + ocupante + ", arrendador=" + arrendador + ", nroPuesto=" + nroPuesto + ", estado=" + estado + ", frente1=" + frente1 + ", frente2=" + frente2 + ", fondo1=" + fondo1 + ", fondo2=" + fondo2 + ", nombreOcupante=" + nombreOcupante + ", nombreArrendador=" + nombreArrendador + ", identificacionOcupante=" + identificacionOcupante + ", identificacionArrendador=" + identificacionArrendador + '}';
    }

}
