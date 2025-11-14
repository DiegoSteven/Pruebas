package com.origami.catastro.extras.procesos.ventanilla.models;


import com.modulo.catastro.models.configuracion.Servidor;
import com.modulo.catastro.models.session.Persona;
import com.modulo.catastro.utils.SisVars;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

public class Cargo implements Serializable {

    private Long id;
    private String nombreCargo;
    private String estado;
    private Date fechaActualizacion;
    private UnidadAdministrativa unidad;
    private EscalaSalarial escalaSalarial;
    private String codigo;
    private Boolean activo;
    private Boolean asignado;
    private CatalogoItem contrato;
    private CatalogoItem tempo;
    private PerfilCargo perfilCargo;
    private Clasificadores programa;
    private List<CargoRubro> cargoRubroList;
    private CentroCosto centroCosto;
    private String partida;
    private Integer numRegistro;
    private Integer periodo;
    private Date desde;
    private Date hasta;
    public String partidaPresupuestaria;
    private Boolean partidaAsignada;
    private Long proyectoEntregable;
    private String partidaAnterior;
    private Long escalaAnt;
    private Persona persona;
    private Servidor servidor;

    public Cargo() {
        this.estado = SisVars.estadoActivo;
        this.numRegistro = 1;
        this.cargoRubroList = new ArrayList<>();
//        this.programa = new Clasificadores();
//        this.perfilCargo = new PerfilCargo();
//      
        this.activo = Boolean.TRUE;
        this.asignado = Boolean.FALSE;
    }

    public Cargo(Persona persona, Servidor servidor) {
        this.persona = persona;
        this.servidor = servidor;
    }

    public Cargo(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombreCargo() {
        return nombreCargo;
    }

    public void setNombreCargo(String nombreCargo) {
        this.nombreCargo = nombreCargo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Date getFechaActualizacion() {
        return fechaActualizacion;
    }

    public void setFechaActualizacion(Date fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    public UnidadAdministrativa getUnidad() {
        return unidad;
    }

    public void setUnidad(UnidadAdministrativa unidad) {
        this.unidad = unidad;
    }

    public EscalaSalarial getEscalaSalarial() {
        return escalaSalarial;
    }

    public void setEscalaSalarial(EscalaSalarial escalaSalarial) {
        this.escalaSalarial = escalaSalarial;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    public Boolean getAsignado() {
        return asignado;
    }

    public void setAsignado(Boolean asignado) {
        this.asignado = asignado;
    }

    public Integer getNumRegistro() {
        return numRegistro;
    }

    public void setNumRegistro(Integer numRegistro) {
        this.numRegistro = numRegistro;
    }

    public List<CargoRubro> getCargoRubroList() {
        return cargoRubroList;
    }

    public void setCargoRubroList(List<CargoRubro> cargoRubroList) {
        this.cargoRubroList = cargoRubroList;
    }

    public Integer getPeriodo() {
        return periodo;
    }

    public void setPeriodo(Integer periodo) {
        this.periodo = periodo;
    }

    public PerfilCargo getPerfilCargo() {
        return perfilCargo;
    }

    public void setPerfilCargo(PerfilCargo perfilCargo) {
        this.perfilCargo = perfilCargo;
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

    public String getPartida() {
        return partida;
    }

    public void setPartida(String partida) {
        this.partida = partida;
    }

    public String getPartidaPresupuestaria() {
        return partidaPresupuestaria;
    }

    public void setPartidaPresupuestaria(String partidaPresupuestaria) {
        this.partidaPresupuestaria = partidaPresupuestaria;
    }

    public Date getDesde() {
        return desde;
    }

    public void setDesde(Date desde) {
        this.desde = desde;
    }

    public Date getHasta() {
        return hasta;
    }

    public void setHasta(Date hasta) {
        this.hasta = hasta;
    }

    public Boolean getPartidaAsignada() {
        return partidaAsignada;
    }

    public void setPartidaAsignada(Boolean partidaAsignada) {
        this.partidaAsignada = partidaAsignada;
    }

    public Long getProyectoEntregable() {
        return proyectoEntregable;
    }

    public void setProyectoEntregable(Long proyectoEntregable) {
        this.proyectoEntregable = proyectoEntregable;
    }

    public String getPartidaAnterior() {
        return partidaAnterior;
    }

    public void setPartidaAnterior(String partidaAnterior) {
        this.partidaAnterior = partidaAnterior;
    }

    public Long getEscalaAnt() {
        return escalaAnt;
    }

    public void setEscalaAnt(Long escalaAnt) {
        this.escalaAnt = escalaAnt;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 67 * hash + Objects.hashCode(this.id);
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
        final Cargo other = (Cargo) obj;
        return Objects.equals(this.id, other.id);
    }

    public Persona getPersona() {
        return persona;
    }

    public void setPersona(Persona persona) {
        this.persona = persona;

    }

    public Servidor getServidor() {
        return servidor;
    }

    public void setServidor(Servidor servidor) {
        this.servidor = servidor;
    }

    @Override
    public String toString() {
        return "Cargo{" + "id=" + id + ", nombreCargo=" + nombreCargo + ", estado=" + estado + ", fechaActualizacion=" + fechaActualizacion + ", unidad=" + unidad + ", escalaSalarial="
                + escalaSalarial + ", codigo=" + codigo + ", activo=" + activo + ", asignado=" + asignado + ", perfilCargo=" + perfilCargo + ", programa=" + programa
                + ", cargoRubroList=" + cargoRubroList + ", centroCosto=" + centroCosto + ", partida=" + partida + ", numRegistro=" + numRegistro + ", periodo=" + periodo
                + ", desde=" + desde + ", hasta=" + hasta + ", partidaPresupuestaria=" + partidaPresupuestaria + ", partidaAsignada=" + partidaAsignada + ", proyectoEntregable=" + proyectoEntregable
                + ", partidaAnterior=" + partidaAnterior + ", escalaAnt=" + escalaAnt + ", persona=" + persona + ", servidor=" + servidor + '}';
    }

}
