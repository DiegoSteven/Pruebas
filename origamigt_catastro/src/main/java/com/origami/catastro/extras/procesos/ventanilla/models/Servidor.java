package com.origami.catastro.extras.procesos.ventanilla.models;

import com.origami.app.config.SisVars;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

public class Servidor implements Serializable {

    private Long id;
    private Date ingreso;
    private Date salida;
    private Persona persona;
    private Cargo cargos;
    private Clasificadores programa;
    private CentroCosto centroCosto;
    private String estado;
    private CatalogoItem estadoCivil;
    private CatalogoItem etnia;
    private String emailInstitucion;
    private String telefonoOficina;
    private String actividad;
    private String extencion;
    private String nombreConyugue;
    private String cedulaConyugue;
    private CatalogoItem tipoSangre;
    private String nombreEmergencia;
    private String apellidoEmergencia;
    private String telefonoEmergencia;
    private CatalogoItem motivoSalida;
    private String actaSalida;
    private Date fechaActa;
    private String codBiometrico;
    private Boolean realizaHoraExtra;
    private Integer maxioHoraExtra;
    private String puntoMarcacion;
    private Boolean jubilado;
    private Integer diaAcumuladoVacacion;
    private String descripcionSalida;
    private Boolean decimoTercero;
    private Boolean decimoCuarto;
    private Boolean fondosReserva;
    private Boolean derechoFondosReserva;
    private String rutaFirmaDigital;
    private Boolean enfermedad;
    private String numCargasFamiliar;
    private String telefonoInstitucional;
    private String extensionTelefonica;
    private CatalogoItem parentescoFamiliar;
    private Boolean cargaFamiliar;
    private String cargo;
    private ServidorCargo servidorCargo;
    private Boolean cargoAsignado;
    private String documento;
    private CatalogoItem parentescoFamiliar2;
    private String nombreEmergenciaSegundo;
    private String apellidoEmergenciaSegundo;
    private String telefonoEmergenciaSegundo;
    private String nombreCargo;
    private Boolean discapacidad;
    private String nombreEnfermedad;
    private Boolean familiarEnfermedad;
    private Boolean familiarDiscapacidad;
    private CatalogoItem parentescoFamiliarEnfermedad;
    private CatalogoItem parentescoFamiliarDiscapacidad;
    private String porcentajeDiscapacidad;
    private String porcentajeDiscapacidadFamiliar;
    private String tipoDiscapacidad;
    private String tipoDiscapacidadFamiliar;
    private Integer anioLaborado;
    private Integer mesLaborado;
    private BigDecimal derechoVacacion;
    private String programas;
    private String centroCost;
    private List<CentroCosto> centrosd;

    private String observacion;

    //private Integer centroCostos;
    private String nombre;
    private String apellido;
    private String tipo;
    private TareaVariable tareaAsignada;

    public Servidor() {
        persona = new Persona();
        cargos = new Cargo();
        centrosd = new ArrayList<>();
        centroCosto = new CentroCosto();
        estado = SisVars.estadoActivo;
        decimoCuarto = Boolean.TRUE;
        decimoTercero = Boolean.TRUE;
        fondosReserva = Boolean.FALSE;
        derechoFondosReserva = Boolean.FALSE;
        enfermedad = Boolean.FALSE;
        jubilado = Boolean.FALSE;
        realizaHoraExtra = Boolean.FALSE;
        cargaFamiliar = Boolean.FALSE;
        discapacidad = Boolean.FALSE;
        nombreEnfermedad = "";
        familiarEnfermedad = Boolean.FALSE;
        familiarDiscapacidad = Boolean.FALSE;
    }

    public Servidor(Long id, String emailInstitucion) {
        this.id = id;
        this.emailInstitucion = emailInstitucion;
    }

    public Servidor(Cargo cargos) {
        this.cargos = cargos;
    }

    public Servidor(CentroCosto centroCosto) {
        this.centroCosto = centroCosto;
    }

    public Servidor(Long id) {
        this.id = id;
    }

    public Servidor(Long id, Integer anioLaborado, Integer mesLaborado, BigDecimal derechoVacacion) {
        this.id = id;
        this.anioLaborado = anioLaborado;
        this.mesLaborado = mesLaborado;
        this.derechoVacacion = derechoVacacion;
    }

    public Servidor(Long id, Integer anioLaborado, Integer mesLaborado, BigDecimal derechoVacacion, Date ingreso) {
        this.id = id;
        this.anioLaborado = anioLaborado;
        this.mesLaborado = mesLaborado;
        this.derechoVacacion = derechoVacacion;
        this.ingreso = ingreso;
    }

    public Servidor(Persona persona) {
        this.persona = persona;
    }

    public Servidor(Persona persona, String estado) {
        this.persona = persona;
        this.estado = estado;
    }

    public Servidor(String estado) {
        this.estado = estado;
    }

    public Servidor(String estadoInactivo, String estadoInactivo0) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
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

    public Persona getPersona() {
        return persona;
    }

    public void setPersona(Persona persona) {
        this.persona = persona;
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

    public Integer getMaxioHoraExtra() {
        return maxioHoraExtra;
    }

    public void setMaxioHoraExtra(Integer maxioHoraExtra) {
        this.maxioHoraExtra = maxioHoraExtra;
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

    public String getNumCargasFamiliar() {
        return numCargasFamiliar;
    }

    public void setNumCargasFamiliar(String numCargasFamiliar) {
        this.numCargasFamiliar = numCargasFamiliar;
    }

    public String getTelefonoInstitucional() {
        return telefonoInstitucional;
    }

    public void setTelefonoInstitucional(String telefonoInstitucional) {
        this.telefonoInstitucional = telefonoInstitucional;
    }

    public String getExtensionTelefonica() {
        return extensionTelefonica;
    }

    public void setExtensionTelefonica(String extensionTelefonica) {
        this.extensionTelefonica = extensionTelefonica;
    }

    public Boolean getCargaFamiliar() {
        return cargaFamiliar;
    }

    public void setCargaFamiliar(Boolean cargaFamiliar) {
        this.cargaFamiliar = cargaFamiliar;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public ServidorCargo getServidorCargo() {
        return servidorCargo;
    }

    public void setServidorCargo(ServidorCargo servidorCargo) {
        this.servidorCargo = servidorCargo;
    }

    public Boolean getCargoAsignado() {
        return cargoAsignado;
    }

    public void setCargoAsignado(Boolean cargoAsignado) {
        this.cargoAsignado = cargoAsignado;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getNombreEmergenciaSegundo() {
        return nombreEmergenciaSegundo;
    }

    public void setNombreEmergenciaSegundo(String nombreEmergenciaSegundo) {
        this.nombreEmergenciaSegundo = nombreEmergenciaSegundo;
    }

    public String getApellidoEmergenciaSegundo() {
        return apellidoEmergenciaSegundo;
    }

    public void setApellidoEmergenciaSegundo(String apellidoEmergenciaSegundo) {
        this.apellidoEmergenciaSegundo = apellidoEmergenciaSegundo;
    }

    public String getTelefonoEmergenciaSegundo() {
        return telefonoEmergenciaSegundo;
    }

    public void setTelefonoEmergenciaSegundo(String telefonoEmergenciaSegundo) {
        this.telefonoEmergenciaSegundo = telefonoEmergenciaSegundo;
    }

    public String getNombreCargo() {
        return nombreCargo;
    }

    public void setNombreCargo(String nombreCargo) {
        this.nombreCargo = nombreCargo;
    }

    public Boolean getDiscapacidad() {
        return discapacidad;
    }

    public void setDiscapacidad(Boolean discapacidad) {
        this.discapacidad = discapacidad;
    }

    public String getNombreEnfermedad() {
        return nombreEnfermedad;
    }

    public void setNombreEnfermedad(String nombreEnfermedad) {
        this.nombreEnfermedad = nombreEnfermedad;
    }

    public Boolean getFamiliarEnfermedad() {
        return familiarEnfermedad;
    }

    public void setFamiliarEnfermedad(Boolean familiarEnfermedad) {
        this.familiarEnfermedad = familiarEnfermedad;
    }

    public Boolean getFamiliarDiscapacidad() {
        return familiarDiscapacidad;
    }

    public void setFamiliarDiscapacidad(Boolean familiarDiscapacidad) {
        this.familiarDiscapacidad = familiarDiscapacidad;
    }

    public String getPorcentajeDiscapacidad() {
        return porcentajeDiscapacidad;
    }

    public void setPorcentajeDiscapacidad(String porcentajeDiscapacidad) {
        this.porcentajeDiscapacidad = porcentajeDiscapacidad;
    }

    public String getPorcentajeDiscapacidadFamiliar() {
        return porcentajeDiscapacidadFamiliar;
    }

    public void setPorcentajeDiscapacidadFamiliar(String porcentajeDiscapacidadFamiliar) {
        this.porcentajeDiscapacidadFamiliar = porcentajeDiscapacidadFamiliar;
    }

    public String getTipoDiscapacidad() {
        return tipoDiscapacidad;
    }

    public void setTipoDiscapacidad(String tipoDiscapacidad) {
        this.tipoDiscapacidad = tipoDiscapacidad;
    }

    public String getTipoDiscapacidadFamiliar() {
        return tipoDiscapacidadFamiliar;
    }

    public void setTipoDiscapacidadFamiliar(String tipoDiscapacidadFamiliar) {
        this.tipoDiscapacidadFamiliar = tipoDiscapacidadFamiliar;
    }

    public Integer getAnioLaborado() {
        return anioLaborado;
    }

    public void setAnioLaborado(Integer anioLaborado) {
        this.anioLaborado = anioLaborado;
    }

    public Integer getMesLaborado() {
        return mesLaborado;
    }

    public void setMesLaborado(Integer mesLaborado) {
        this.mesLaborado = mesLaborado;
    }

    public BigDecimal getDerechoVacacion() {
        return derechoVacacion;
    }

    public void setDerechoVacacion(BigDecimal derechoVacacion) {
        this.derechoVacacion = derechoVacacion;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Clasificadores getPrograma() {
        return programa;
    }

    public void setPrograma(Clasificadores programa) {
        this.programa = programa;
    }

    public CentroCosto getCentroCosto() {
        return centroCosto;
    }

    public void setCentroCosto(CentroCosto centroCosto) {
        this.centroCosto = centroCosto;
    }

    public Cargo getCargos() {
        return cargos;
    }

    public void setCargos(Cargo cargos) {
        this.cargos = cargos;
    }

    public String getProgramas() {
        return programas;
    }

    public void setProgramas(String programas) {
        this.programas = programas;
    }

    public String getCentroCost() {
        return centroCost;
    }

    public void setCentroCost(String centroCost) {
        this.centroCost = centroCost;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public List<CentroCosto> getCentrosd() {
        return centrosd;
    }

    public void setCentrosd(List<CentroCosto> centrosd) {
        this.centrosd = centrosd;
    }

    public TareaVariable getTareaAsignada() {
        return tareaAsignada;
    }

    public void setTareaAsignada(TareaVariable tareaAsignada) {
        this.tareaAsignada = tareaAsignada;
    }

    public CatalogoItem getEstadoCivil() {
        return estadoCivil;
    }

    public void setEstadoCivil(CatalogoItem estadoCivil) {
        this.estadoCivil = estadoCivil;
    }

    public CatalogoItem getEtnia() {
        return etnia;
    }

    public void setEtnia(CatalogoItem etnia) {
        this.etnia = etnia;
    }

    public CatalogoItem getTipoSangre() {
        return tipoSangre;
    }

    public void setTipoSangre(CatalogoItem tipoSangre) {
        this.tipoSangre = tipoSangre;
    }

    public CatalogoItem getMotivoSalida() {
        return motivoSalida;
    }

    public void setMotivoSalida(CatalogoItem motivoSalida) {
        this.motivoSalida = motivoSalida;
    }

    public CatalogoItem getParentescoFamiliar() {
        return parentescoFamiliar;
    }

    public void setParentescoFamiliar(CatalogoItem parentescoFamiliar) {
        this.parentescoFamiliar = parentescoFamiliar;
    }

    public CatalogoItem getParentescoFamiliar2() {
        return parentescoFamiliar2;
    }

    public void setParentescoFamiliar2(CatalogoItem parentescoFamiliar2) {
        this.parentescoFamiliar2 = parentescoFamiliar2;
    }

    public CatalogoItem getParentescoFamiliarEnfermedad() {
        return parentescoFamiliarEnfermedad;
    }

    public void setParentescoFamiliarEnfermedad(CatalogoItem parentescoFamiliarEnfermedad) {
        this.parentescoFamiliarEnfermedad = parentescoFamiliarEnfermedad;
    }

    public CatalogoItem getParentescoFamiliarDiscapacidad() {
        return parentescoFamiliarDiscapacidad;
    }

    public void setParentescoFamiliarDiscapacidad(CatalogoItem parentescoFamiliarDiscapacidad) {
        this.parentescoFamiliarDiscapacidad = parentescoFamiliarDiscapacidad;
    }

    public Servidor(Persona persona, Cargo cargos, Clasificadores programa, CentroCosto centroCosto) {
        this.persona = persona;
        this.cargos = cargos;
        this.programa = programa;
        this.centroCosto = centroCosto;
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 59 * hash + Objects.hashCode(this.id);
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
        final Servidor other = (Servidor) obj;
        if (!Objects.equals(this.id, other.id)) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "Servidor{" +
                "id=" + id +
                ", ingreso=" + ingreso +
                ", salida=" + salida +
                ", persona=" + persona +
                ", cargos=" + cargos +
                ", programa=" + programa +
                ", centroCosto=" + centroCosto +
                ", estado='" + estado + '\'' +
                ", estadoCivil=" + estadoCivil +
                ", etnia=" + etnia +
                ", emailInstitucion='" + emailInstitucion + '\'' +
                ", telefonoOficina='" + telefonoOficina + '\'' +
                ", actividad='" + actividad + '\'' +
                ", extencion='" + extencion + '\'' +
                ", nombreConyugue='" + nombreConyugue + '\'' +
                ", cedulaConyugue='" + cedulaConyugue + '\'' +
                ", tipoSangre=" + tipoSangre +
                ", nombreEmergencia='" + nombreEmergencia + '\'' +
                ", apellidoEmergencia='" + apellidoEmergencia + '\'' +
                ", telefonoEmergencia='" + telefonoEmergencia + '\'' +
                ", motivoSalida=" + motivoSalida +
                ", actaSalida='" + actaSalida + '\'' +
                ", fechaActa=" + fechaActa +
                ", codBiometrico='" + codBiometrico + '\'' +
                ", realizaHoraExtra=" + realizaHoraExtra +
                ", maxioHoraExtra=" + maxioHoraExtra +
                ", puntoMarcacion='" + puntoMarcacion + '\'' +
                ", jubilado=" + jubilado +
                ", diaAcumuladoVacacion=" + diaAcumuladoVacacion +
                ", descripcionSalida='" + descripcionSalida + '\'' +
                ", decimoTercero=" + decimoTercero +
                ", decimoCuarto=" + decimoCuarto +
                ", fondosReserva=" + fondosReserva +
                ", derechoFondosReserva=" + derechoFondosReserva +
                ", rutaFirmaDigital='" + rutaFirmaDigital + '\'' +
                ", enfermedad=" + enfermedad +
                ", numCargasFamiliar='" + numCargasFamiliar + '\'' +
                ", telefonoInstitucional='" + telefonoInstitucional + '\'' +
                ", extensionTelefonica='" + extensionTelefonica + '\'' +
                ", parentescoFamiliar=" + parentescoFamiliar +
                ", cargaFamiliar=" + cargaFamiliar +
                ", cargo='" + cargo + '\'' +
                ", servidorCargo=" + servidorCargo +
                ", cargoAsignado=" + cargoAsignado +
                ", documento='" + documento + '\'' +
                ", parentescoFamiliar2=" + parentescoFamiliar2 +
                ", nombreEmergenciaSegundo='" + nombreEmergenciaSegundo + '\'' +
                ", apellidoEmergenciaSegundo='" + apellidoEmergenciaSegundo + '\'' +
                ", telefonoEmergenciaSegundo='" + telefonoEmergenciaSegundo + '\'' +
                ", nombreCargo='" + nombreCargo + '\'' +
                ", discapacidad=" + discapacidad +
                ", nombreEnfermedad='" + nombreEnfermedad + '\'' +
                ", familiarEnfermedad=" + familiarEnfermedad +
                ", familiarDiscapacidad=" + familiarDiscapacidad +
                ", parentescoFamiliarEnfermedad=" + parentescoFamiliarEnfermedad +
                ", parentescoFamiliarDiscapacidad=" + parentescoFamiliarDiscapacidad +
                ", porcentajeDiscapacidad='" + porcentajeDiscapacidad + '\'' +
                ", porcentajeDiscapacidadFamiliar='" + porcentajeDiscapacidadFamiliar + '\'' +
                ", tipoDiscapacidad='" + tipoDiscapacidad + '\'' +
                ", tipoDiscapacidadFamiliar='" + tipoDiscapacidadFamiliar + '\'' +
                ", anioLaborado=" + anioLaborado +
                ", mesLaborado=" + mesLaborado +
                ", derechoVacacion=" + derechoVacacion +
                ", programas='" + programas + '\'' +
                ", centroCost='" + centroCost + '\'' +
                ", centrosd=" + centrosd +
                ", observacion='" + observacion + '\'' +
                ", nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", tipo='" + tipo + '\'' +
                ", tareaAsignada=" + tareaAsignada +
                '}';
    }
}
