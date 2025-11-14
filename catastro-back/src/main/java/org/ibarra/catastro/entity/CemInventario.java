/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.ibarra.catastro.entity;

import com.origami.annotations.Report;
import jakarta.persistence.*;
import org.hibernate.annotations.Formula;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;
import java.util.Objects;

/**
 * @author eduar
 */
@Entity
@Table(name = "cem_inventario", schema = EsquemaConfig.APP1)
@Report(description = "Cementerios")
public class CemInventario implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;
    @JoinColumn(name = "predio", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private CatPredio predio;
    @Column(name = "codigo")
    private String codigo;
    @Column(name = "descripcion")
    private String descripcion;
    @JoinColumn(name = "cementerio", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private CemCatalogoItem cementerio;
    @Column(name = "ocupado")
    private Boolean ocupado = false;
    @Column(name = "ciudadano")
    private BigInteger ciudadano;
    @Column(name = "fecha_compra")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCompra;
    @JoinColumn(name = "cem_lugar", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private CemCatalogoItem cemLugar;
    @JoinColumn(name = "cem_categoria", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private CemCatalogoItem cemCategoria;
    @JoinColumn(name = "cem_sector", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private CemCatalogoItem cemSector;
    @Column(name = "cem_manzana")
    private String cem_manzana;
    @Column(name = "cem_calle")
    private String cem_calle;
    @Column(name = "cem_numero")
    private String cem_numero;
    @Column(name = "cem_dimensiones")
    private String cem_dimensiones;
    @Column(name = "cem_superficie")
    private String cem_superficie;
    @JoinColumn(name = "cem_tipo", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private CemCatalogoItem cemTipo;
    @Column(name = "cem_observacion")
    private String cemObservacion;
    @Column(name = "cem_bloque")
    private String cemBloque;
    @Column(name = "fecha_ingreso")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaIngreso;
    @Column(name = "usuario_ingreso")
    private String usuarioIngreso;
    @Column(name = "fecha_ultima_modificacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaUltimaModificacion;
    @Column(name = "usuario_ultima_modificacion")
    private String usuarioUltimaModificacion;
    @Column(name = "cem_sector_cadena")
    private String cemSectorCadena;
    @Column(name = "secuencial_anterior")
    private Integer secuencialAnterior;
    @Column(name = "estado")
    private Boolean estado = true;

    @Formula("(select ciu.ciu_ced_ruc from pciudadano.ciu_ciudadano as ciu where ciu.ciu_codigo = ciudadano)")
    private String identificacionCiu;
    @Formula("(select ciu.ciu_nombre_completo from pciudadano.ciu_ciudadano as ciu where ciu.ciu_codigo = ciudadano)")
    private String nombresCiu;

    public CemInventario() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public CatPredio getPredio() {
        return predio;
    }

    public void setPredio(CatPredio predio) {
        this.predio = predio;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public CemCatalogoItem getCementerio() {
        return cementerio;
    }

    public void setCementerio(CemCatalogoItem cementerio) {
        this.cementerio = cementerio;
    }

    public Boolean getOcupado() {
        return ocupado;
    }

    public void setOcupado(Boolean ocupado) {
        this.ocupado = ocupado;
    }

    public BigInteger getCiudadano() {
        return ciudadano;
    }

    public void setCiudadano(BigInteger ciudadano) {
        this.ciudadano = ciudadano;
    }

    public Date getFechaCompra() {
        return fechaCompra;
    }

    public void setFechaCompra(Date fechaCompra) {
        this.fechaCompra = fechaCompra;
    }

    public CemCatalogoItem getCemLugar() {
        return cemLugar;
    }

    public void setCemLugar(CemCatalogoItem cemLugar) {
        this.cemLugar = cemLugar;
    }

    public CemCatalogoItem getCemCategoria() {
        return cemCategoria;
    }

    public void setCemCategoria(CemCatalogoItem cemCategoria) {
        this.cemCategoria = cemCategoria;
    }

    public CemCatalogoItem getCemSector() {
        return cemSector;
    }

    public void setCemSector(CemCatalogoItem cemSector) {
        this.cemSector = cemSector;
    }

    public String getCem_manzana() {
        return cem_manzana;
    }

    public void setCem_manzana(String cem_manzana) {
        this.cem_manzana = cem_manzana;
    }

    public String getCem_calle() {
        return cem_calle;
    }

    public void setCem_calle(String cem_calle) {
        this.cem_calle = cem_calle;
    }

    public String getCem_numero() {
        return cem_numero;
    }

    public void setCem_numero(String cem_numero) {
        this.cem_numero = cem_numero;
    }

    public String getCem_dimensiones() {
        return cem_dimensiones;
    }

    public void setCem_dimensiones(String cem_dimensiones) {
        this.cem_dimensiones = cem_dimensiones;
    }

    public String getCem_superficie() {
        return cem_superficie;
    }

    public void setCem_superficie(String cem_superficie) {
        this.cem_superficie = cem_superficie;
    }

    public CemCatalogoItem getCemTipo() {
        return cemTipo;
    }

    public void setCemTipo(CemCatalogoItem cemTipo) {
        this.cemTipo = cemTipo;
    }

    public String getCemObservacion() {
        return cemObservacion;
    }

    public void setCemObservacion(String cemObservacion) {
        this.cemObservacion = cemObservacion;
    }

    public String getCemBloque() {
        return cemBloque;
    }

    public void setCemBloque(String cemBloque) {
        this.cemBloque = cemBloque;
    }

    public Date getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(Date fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public String getUsuarioIngreso() {
        return usuarioIngreso;
    }

    public void setUsuarioIngreso(String usuarioIngreso) {
        this.usuarioIngreso = usuarioIngreso;
    }

    public Date getFechaUltimaModificacion() {
        return fechaUltimaModificacion;
    }

    public void setFechaUltimaModificacion(Date fechaUltimaModificacion) {
        this.fechaUltimaModificacion = fechaUltimaModificacion;
    }

    public String getUsuarioUltimaModificacion() {
        return usuarioUltimaModificacion;
    }

    public void setUsuarioUltimaModificacion(String usuarioUltimaModificacion) {
        this.usuarioUltimaModificacion = usuarioUltimaModificacion;
    }

    public String getCemSectorCadena() {
        return cemSectorCadena;
    }

    public void setCemSectorCadena(String cemSectorCadena) {
        this.cemSectorCadena = cemSectorCadena;
    }

    public Integer getSecuencialAnterior() {
        return secuencialAnterior;
    }

    public void setSecuencialAnterior(Integer secuencialAnterior) {
        this.secuencialAnterior = secuencialAnterior;
    }

    public String getIdentificacionCiu() {
        return identificacionCiu;
    }

    public void setIdentificacionCiu(String identificacionCiu) {
        this.identificacionCiu = identificacionCiu;
    }

    public String getNombresCiu() {
        return nombresCiu;
    }

    public void setNombresCiu(String nombresCiu) {
        this.nombresCiu = nombresCiu;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 61 * hash + Objects.hashCode(this.id);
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
        final CemInventario other = (CemInventario) obj;
        return Objects.equals(this.id, other.id);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("CemInventario{");
        sb.append("id=").append(id);
        sb.append(", predio=").append(predio);
        sb.append(", codigo=").append(codigo);
        sb.append(", descripcion=").append(descripcion);
        sb.append(", cementerio=").append(cementerio);
        sb.append(", ocupado=").append(ocupado);
        sb.append(", ciudadano=").append(ciudadano);
        sb.append(", fechaCompra=").append(fechaCompra);
        sb.append(", cemLugar=").append(cemLugar);
        sb.append(", cemCategoria=").append(cemCategoria);
        sb.append(", cemSector=").append(cemSector);
        sb.append(", cem_manzana=").append(cem_manzana);
        sb.append(", cem_calle=").append(cem_calle);
        sb.append(", cem_numero=").append(cem_numero);
        sb.append(", cem_dimensiones=").append(cem_dimensiones);
        sb.append(", cem_superficie=").append(cem_superficie);
        sb.append(", cemTipo=").append(cemTipo);
        sb.append(", cemObservacion=").append(cemObservacion);
        sb.append(", cemBloque=").append(cemBloque);
        sb.append(", fechaIngreso=").append(fechaIngreso);
        sb.append(", usuarioIngreso=").append(usuarioIngreso);
        sb.append(", fechaUltimaModificacion=").append(fechaUltimaModificacion);
        sb.append(", usuarioUltimaModificacion=").append(usuarioUltimaModificacion);
        sb.append(", cemSectorCadena=").append(cemSectorCadena);
        sb.append(", secuencialAnterior=").append(secuencialAnterior);
        sb.append(", identificacionCiu=").append(identificacionCiu);
        sb.append(", nombresCiu=").append(nombresCiu);
        sb.append(", estado=").append(estado);
        sb.append('}');
        return sb.toString();
    }

}
