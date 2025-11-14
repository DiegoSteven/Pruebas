package com.origami.catastro.extras.procesos.ventanilla.models;

import com.modulo.catastro.models.Provincia;
import com.modulo.catastro.utils.SisVars;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.Objects;

public class CargoRubro implements Serializable {

    private Long id;
    private Cargo cargo;
    private Rubro rubro;
    private Integer periodo;
    private String estado;
    private Integer proyeccion;
    private BigDecimal inicial;
    private String partida;
    private Long tramite;
    private Long codigoReforma;
    private Long referencia;
    private Long estadoPre;
    private BigDecimal suplementaria;
    private BigDecimal codificado;
    private BigDecimal reduccion;
    private BigDecimal traspasoIncremento;
    private BigDecimal traspasoReduccion;
    private BigDecimal reserva;
    private BigDecimal comprometido;
    private String descripcion;
    private Boolean presupuestoAprobado;
    private Date fechaActualizacion;
    private Clasificadores actividad;
    private Clasificadores proyecto;
    private Provincia provincia;
    private Long canton;
    private Clasificadores subproyecto;
    private Clasificadores distribuidor;
    private CentroCosto centroCosto;
    private Boolean seleccionar;
    //reforma
    private BigDecimal pagadoRol;
    private BigDecimal saldo;
    private BigDecimal afectacion;
    private Long reformaBorrador;
    private String nombreActividadProyectoGestion;

    public CargoRubro() {
        this.estado = SisVars.estadoActivo;
        this.proyeccion = 12;
        this.inicial = BigDecimal.ZERO;
        this.suplementaria = BigDecimal.ZERO;
        this.codificado = BigDecimal.ZERO;
        this.reduccion = BigDecimal.ZERO;
        this.traspasoIncremento = BigDecimal.ZERO;
        this.traspasoReduccion = BigDecimal.ZERO;
        this.reserva = BigDecimal.ZERO;
        this.comprometido = BigDecimal.ZERO;
        this.presupuestoAprobado = Boolean.FALSE;
    }

    public CargoRubro(Cargo cargo, String estado) {
        this.cargo = cargo;
        this.estado = estado;
    }

    public CargoRubro(Cargo cargo, Integer periodo, String estado) {
        this.cargo = cargo;
        this.periodo = periodo;
        this.estado = estado;
    }

    public CargoRubro(Rubro rubro, Integer periodo, Clasificadores proyecto, CentroCosto centroCosto) {
        this.rubro = rubro;
        this.periodo = periodo;
        this.proyecto = proyecto;
        this.centroCosto = centroCosto;
    }

    public CargoRubro(Rubro rubro, Integer periodo, Clasificadores proyecto) {
        this.rubro = rubro;
        this.periodo = periodo;
        this.proyecto = proyecto;
    }

    public CargoRubro(Cargo cargo, Integer periodo, String estado, Long codigoReforma) {
        this.cargo = cargo;
        this.periodo = periodo;
        this.estado = estado;
        this.codigoReforma = codigoReforma;
    }

    public CargoRubro(Cargo cargo, Integer periodo, Long reformaBorrador) {
        this.cargo = cargo;
        this.periodo = periodo;
        this.estado = SisVars.estadoActivo;
        this.reformaBorrador = reformaBorrador;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Cargo getCargo() {
        return cargo;
    }

    public void setCargo(Cargo cargo) {
        this.cargo = cargo;
    }

    public Rubro getRubro() {
        return rubro;
    }

    public void setRubro(Rubro rubro) {
        this.rubro = rubro;
    }

    public Integer getPeriodo() {
        return periodo;
    }

    public void setPeriodo(Integer periodo) {
        this.periodo = periodo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Integer getProyeccion() {
        return proyeccion;
    }

    public void setProyeccion(Integer proyeccion) {
        this.proyeccion = proyeccion;
    }

    public BigDecimal getInicial() {
        return inicial;
    }

    public void setInicial(BigDecimal inicial) {
        this.inicial = inicial;
    }

    public String getPartida() {
        return partida;
    }

    public void setPartida(String partida) {
        this.partida = partida;
    }

    public Long getTramite() {
        return tramite;
    }

    public void setTramite(Long tramite) {
        this.tramite = tramite;
    }

    public Long getCodigoReforma() {
        return codigoReforma;
    }

    public void setCodigoReforma(Long codigoReforma) {
        this.codigoReforma = codigoReforma;
    }

    public Long getReferencia() {
        return referencia;
    }

    public void setReferencia(Long referencia) {
        this.referencia = referencia;
    }

    public Long getEstadoPre() {
        return estadoPre;
    }

    public void setEstadoPre(Long estadoPre) {
        this.estadoPre = estadoPre;
    }

    public BigDecimal getSuplementaria() {
        return suplementaria;
    }

    public void setSuplementaria(BigDecimal suplementaria) {
        this.suplementaria = suplementaria;
    }

    public BigDecimal getCodificado() {
        return codificado;
    }

    public void setCodificado(BigDecimal codificado) {
        this.codificado = codificado;
    }

    public BigDecimal getReduccion() {
        return reduccion;
    }

    public void setReduccion(BigDecimal reduccion) {
        this.reduccion = reduccion;
    }

    public BigDecimal getTraspasoIncremento() {
        return traspasoIncremento;
    }

    public void setTraspasoIncremento(BigDecimal traspasoIncremento) {
        this.traspasoIncremento = traspasoIncremento;
    }

    public BigDecimal getTraspasoReduccion() {
        return traspasoReduccion;
    }

    public void setTraspasoReduccion(BigDecimal traspasoReduccion) {
        this.traspasoReduccion = traspasoReduccion;
    }

    public BigDecimal getReserva() {
        return reserva;
    }

    public void setReserva(BigDecimal reserva) {
        this.reserva = reserva;
    }

    public BigDecimal getComprometido() {
        return comprometido;
    }

    public void setComprometido(BigDecimal comprometido) {
        this.comprometido = comprometido;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Boolean getPresupuestoAprobado() {
        return presupuestoAprobado;
    }

    public void setPresupuestoAprobado(Boolean presupuestoAprobado) {
        this.presupuestoAprobado = presupuestoAprobado;
    }

    public CentroCosto getCentroCosto() {
        return centroCosto;
    }

    public void setCentroCosto(CentroCosto centroCosto) {
        this.centroCosto = centroCosto;
    }

    public Clasificadores getDistribuidor() {
        return distribuidor;
    }

    public void setDistribuidor(Clasificadores distribuidor) {
        this.distribuidor = distribuidor;
    }

    public Clasificadores getProyecto() {
        return proyecto;
    }

    public void setProyecto(Clasificadores proyecto) {
        this.proyecto = proyecto;
    }

    public Clasificadores getActividad() {
        return actividad;
    }

    public void setActividad(Clasificadores actividad) {
        this.actividad = actividad;
    }

    public Provincia getProvincia() {
        return provincia;
    }

    public void setProvincia(Provincia provincia) {
        this.provincia = provincia;
    }

    public Long getCanton() {
        return canton;
    }

    public void setCanton(Long canton) {
        this.canton = canton;
    }

    public Clasificadores getSubproyecto() {
        return subproyecto;
    }

    public void setSubproyecto(Clasificadores subproyecto) {
        this.subproyecto = subproyecto;
    }

    public Boolean getSeleccionar() {
        return seleccionar;
    }

    public void setSeleccionar(Boolean seleccionar) {
        this.seleccionar = seleccionar;
    }

    public Date getFechaActualizacion() {
        return fechaActualizacion;
    }

    public void setFechaActualizacion(Date fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }


    public BigDecimal getPagadoRol() {
        return pagadoRol;
    }

    public void setPagadoRol(BigDecimal pagadoRol) {
        this.pagadoRol = pagadoRol;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public void setSaldo(BigDecimal saldo) {
        this.saldo = saldo;
    }

    public BigDecimal getAfectacion() {
        return afectacion;
    }

    public void setAfectacion(BigDecimal afectacion) {
        this.afectacion = afectacion;
    }

    public Long getReformaBorrador() {
        return reformaBorrador;
    }

    public void setReformaBorrador(Long reformaBorrador) {
        this.reformaBorrador = reformaBorrador;
    }

    public String getNombreActividadProyectoGestion() {
        return nombreActividadProyectoGestion;
    }

    public void setNombreActividadProyectoGestion(String nombreActividadProyectoGestion) {
        this.nombreActividadProyectoGestion = nombreActividadProyectoGestion;
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 71 * hash + Objects.hashCode(this.id);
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
        final CargoRubro other = (CargoRubro) obj;
        if (!Objects.equals(this.id, other.id)) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "CargoRubro{" + "id=" + id + ", cargo=" + cargo + ", rubro=" + rubro + ", periodo=" + periodo
                + ", estado=" + estado + ", proyeccion=" + proyeccion + ", inicial=" + inicial + ", partida=" + partida
                + ", tramite=" + tramite + ", codigoReforma=" + codigoReforma + ", referencia=" + referencia + ", estadoPre="
                + estadoPre + ", suplementaria=" + suplementaria + ", codificado=" + codificado + ", reduccion=" + reduccion
                + ", traspasoIncremento=" + traspasoIncremento + ", traspasoReduccion=" + traspasoReduccion + ", reserva="
                + reserva + ", comprometido=" + comprometido + ", descripcion=" + descripcion + ", presupuestoAprobado="
                + presupuestoAprobado + ", actividad=" + actividad + ", proyecto=" + proyecto + ", provincia=" + provincia
                + ", canton=" + canton + ", subproyecto=" + subproyecto + ", distribuidor=" + distribuidor + ", centroCosto=" + centroCosto + ", seleccionar=" + seleccionar + '}';
    }

}
