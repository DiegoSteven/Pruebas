package com.origami.catastro.extras.procesos.ventanilla.models;

import com.modulo.catastro.models.configuracion.Servidor;
import com.modulo.catastro.models.session.Persona;
import com.modulo.catastro.utils.SisVars;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

/**
 * @author Administrator
 */
public class CentroCosto implements Serializable {

    private Long id;
    private String descripcion;
    private String nombre;
    private String estado;
    private String codigo;
    private Long nivel;
    private Long secuencial;
    private CentroCosto padre;
    private CatalogoItem tipo;
    private BigDecimal valorTemp;
    private String abreviatura;
    private Clasificadores programa;
    private Servidor servidor;
    private Integer periodoDesde;
    private Integer periodoHasta;
    private Long referencia;
    private List<Cargo> cargo;
    private List<Persona> persona;
    private Cargo cargos;
    private Persona personas;
    private String nombreReferencia;
    private String descripcionNomina;

    //    private CentroCosto centroReferencia;
    public CentroCosto() {
        estado = SisVars.estadoActivo;
    }

    public CentroCosto(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Long getNivel() {
        return nivel;
    }

    public void setNivel(Long nivel) {
        this.nivel = nivel;
    }

    public Long getSecuencial() {
        return secuencial;
    }

    public void setSecuencial(Long secuencial) {
        this.secuencial = secuencial;
    }

    public CentroCosto getPadre() {
        return padre;
    }

    public void setPadre(CentroCosto padre) {
        this.padre = padre;
    }

    public CatalogoItem getTipo() {
        return tipo;
    }

    public void setTipo(CatalogoItem tipo) {
        this.tipo = tipo;
    }

    public BigDecimal getValorTemp() {
        return valorTemp;
    }

    public void setValorTemp(BigDecimal valorTemp) {
        this.valorTemp = valorTemp;
    }

    public String getAbreviatura() {
        return abreviatura;
    }

    public void setAbreviatura(String abreviatura) {
        this.abreviatura = abreviatura;
    }

    public Clasificadores getPrograma() {
        return programa;
    }

    public void setPrograma(Clasificadores programa) {
        this.programa = programa;
    }

    public Integer getPeriodoDesde() {
        return periodoDesde;
    }

    public void setPeriodoDesde(Integer periodoDesde) {
        this.periodoDesde = periodoDesde;
    }

    public Integer getPeriodoHasta() {
        return periodoHasta;
    }

    public void setPeriodoHasta(Integer periodoHasta) {
        this.periodoHasta = periodoHasta;
    }

    public Long getReferencia() {
        return referencia;
    }

    public void setReferencia(Long referencia) {
        this.referencia = referencia;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 13 * hash + Objects.hashCode(this.id);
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
        final CentroCosto other = (CentroCosto) obj;
        if (!Objects.equals(this.id, other.id)) {
            return false;
        }
        return true;
    }

    public Servidor getServidor() {
        return servidor;
    }

    public void setServidor(Servidor servidor) {
        this.servidor = servidor;
    }

    public List<Cargo> getCargo() {
        return cargo;
    }

    public void setCargo(List<Cargo> cargo) {
        this.cargo = cargo;
    }

    public List<Persona> getPersona() {
        return persona;
    }

    public void setPersona(List<Persona> persona) {
        this.persona = persona;
    }

    public Cargo getCargos() {
        return cargos;
    }

    public void setCargos(Cargo cargos) {
        this.cargos = cargos;
    }

    public Persona getPersonas() {
        return personas;
    }

    public void setPersonas(Persona personas) {
        this.personas = personas;
    }

    public String getNombreReferencia() {
        return nombreReferencia;
    }

    public void setNombreReferencia(String nombreReferencia) {
        this.nombreReferencia = nombreReferencia;
    }

    public String getDescripcionNomina() {
        return descripcionNomina;
    }

    public void setDescripcionNomina(String descripcionNomina) {
        this.descripcionNomina = descripcionNomina;
    }

    @Override
    public String toString() {
        return "CentroCosto{" + "id=" + id + ", descripcion=" + descripcion + ", nombre=" + nombre + ", estado=" + estado + ", codigo=" + codigo + ", nivel=" + nivel + ", secuencial=" + secuencial + ", padre=" + padre + ", tipo=" + tipo + ", valorTemp=" + valorTemp + ", abreviatura=" + abreviatura + ", programa=" + programa + ", servidor=" + servidor + ", periodoDesde=" + periodoDesde + ", periodoHasta=" + periodoHasta + ", referencia=" + referencia + ", cargo=" + cargo + ", persona=" + persona + ", cargos=" + cargos + ", personas=" + personas + '}';
    }

}
