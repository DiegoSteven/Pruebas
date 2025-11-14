package org.ibarra.catastro.entity.configuracion;


import jakarta.persistence.*;
import org.ibarra.catastro.util.EsquemaConfig;

import java.util.Date;

@Entity
@Table(name = "servidor", schema = EsquemaConfig.adm_fin_public)
public class Servidor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Date ingreso;
    private Date salida;

    private String estado;
    private String emailInstitucion;
    private String telefonoOficina;
    private String actividad;
    private String extencion;
    private String nombreConyugue;
    private String cedulaConyugue;
    private String nombreEmergencia;
    private String apellidoEmergencia;
    private String telefonoEmergencia;
    private String actaSalida;
    private Date fechaActa;
    private String codBiometrico;
    private Boolean realizaHoraExtra;
    private Integer maximoHoraExtra;
    private String puntoMarcacion;
    private Boolean jubilado;
    private Integer diaAcumuladoVacacion;
    private String descripcionSalida;
    private Boolean decimoTercero;
    private Boolean decimoCuarto;
    private Boolean fondosReserva;
    private Boolean derechoFondosReserva;
    private Boolean enfermedad;
    private String rutaFirmaDigital;
    private String cargo;
    @ManyToOne
    @JoinColumn(name = "persona", referencedColumnName = "id")
    private Persona persona;


    public Servidor() {
    }

    public Servidor(Long id) {
        this.id = id;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Date getIngreso() {
        return ingreso;
    }

    public void setIngreso(Date ingreso) {
        this.ingreso = ingreso;
    }

    public Date getSalida() {
        return salida;
    }

    public void setSalida(Date salida) {
        this.salida = salida;
    }


    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }


    public String getEmailInstitucion() {
        return emailInstitucion;
    }

    public void setEmailInstitucion(String emailInstitucion) {
        this.emailInstitucion = emailInstitucion;
    }

    public String getTelefonoOficina() {
        return telefonoOficina;
    }

    public void setTelefonoOficina(String telefonoOficina) {
        this.telefonoOficina = telefonoOficina;
    }

    public String getActividad() {
        return actividad;
    }

    public void setActividad(String actividad) {
        this.actividad = actividad;
    }

    public String getExtencion() {
        return extencion;
    }

    public void setExtencion(String extencion) {
        this.extencion = extencion;
    }

    public String getNombreConyugue() {
        return nombreConyugue;
    }

    public void setNombreConyugue(String nombreConyugue) {
        this.nombreConyugue = nombreConyugue;
    }

    public String getCedulaConyugue() {
        return cedulaConyugue;
    }

    public void setCedulaConyugue(String cedulaConyugue) {
        this.cedulaConyugue = cedulaConyugue;
    }


    public String getNombreEmergencia() {
        return nombreEmergencia;
    }

    public void setNombreEmergencia(String nombreEmergencia) {
        this.nombreEmergencia = nombreEmergencia;
    }

    public String getApellidoEmergencia() {
        return apellidoEmergencia;
    }

    public void setApellidoEmergencia(String apellidoEmergencia) {
        this.apellidoEmergencia = apellidoEmergencia;
    }

    public String getTelefonoEmergencia() {
        return telefonoEmergencia;
    }

    public void setTelefonoEmergencia(String telefonoEmergencia) {
        this.telefonoEmergencia = telefonoEmergencia;
    }


    public String getActaSalida() {
        return actaSalida;
    }

    public void setActaSalida(String actaSalida) {
        this.actaSalida = actaSalida;
    }

    public Date getFechaActa() {
        return fechaActa;
    }

    public void setFechaActa(Date fechaActa) {
        this.fechaActa = fechaActa;
    }

    public String getCodBiometrico() {
        return codBiometrico;
    }

    public void setCodBiometrico(String codBiometrico) {
        this.codBiometrico = codBiometrico;
    }

    public Boolean getRealizaHoraExtra() {
        return realizaHoraExtra;
    }

    public void setRealizaHoraExtra(Boolean realizaHoraExtra) {
        this.realizaHoraExtra = realizaHoraExtra;
    }

    public Integer getMaximoHoraExtra() {
        return maximoHoraExtra;
    }

    public void setMaximoHoraExtra(Integer maximoHoraExtra) {
        this.maximoHoraExtra = maximoHoraExtra;
    }

    public String getPuntoMarcacion() {
        return puntoMarcacion;
    }

    public void setPuntoMarcacion(String puntoMarcacion) {
        this.puntoMarcacion = puntoMarcacion;
    }

    public Boolean getJubilado() {
        return jubilado;
    }

    public void setJubilado(Boolean jubilado) {
        this.jubilado = jubilado;
    }

    public Integer getDiaAcumuladoVacacion() {
        return diaAcumuladoVacacion;
    }

    public void setDiaAcumuladoVacacion(Integer diaAcumuladoVacacion) {
        this.diaAcumuladoVacacion = diaAcumuladoVacacion;
    }

    public String getDescripcionSalida() {
        return descripcionSalida;
    }

    public void setDescripcionSalida(String descripcionSalida) {
        this.descripcionSalida = descripcionSalida;
    }

    public Boolean getDecimoTercero() {
        return decimoTercero;
    }

    public void setDecimoTercero(Boolean decimoTercero) {
        this.decimoTercero = decimoTercero;
    }

    public Boolean getDecimoCuarto() {
        return decimoCuarto;
    }

    public void setDecimoCuarto(Boolean decimoCuarto) {
        this.decimoCuarto = decimoCuarto;
    }

    public Boolean getFondosReserva() {
        return fondosReserva;
    }

    public void setFondosReserva(Boolean fondosReserva) {
        this.fondosReserva = fondosReserva;
    }

    public Boolean getDerechoFondosReserva() {
        return derechoFondosReserva;
    }

    public void setDerechoFondosReserva(Boolean derechoFondosReserva) {
        this.derechoFondosReserva = derechoFondosReserva;
    }

    public String getRutaFirmaDigital() {
        return rutaFirmaDigital;
    }

    public void setRutaFirmaDigital(String rutaFirmaDigital) {
        this.rutaFirmaDigital = rutaFirmaDigital;
    }

    public Boolean getEnfermedad() {
        return enfermedad;
    }

    public void setEnfermedad(Boolean enfermedad) {
        this.enfermedad = enfermedad;
    }

    public Persona getPersona() {
        return persona;
    }

    public void setPersona(Persona persona) {
        this.persona = persona;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    @Override
    public String toString() {
        return "Servidor{" +
                "id=" + id +
                ", ingreso=" + ingreso +
                ", salida=" + salida +
                ", actividad='" + actividad + '\'' +
                '}';
    }
}
