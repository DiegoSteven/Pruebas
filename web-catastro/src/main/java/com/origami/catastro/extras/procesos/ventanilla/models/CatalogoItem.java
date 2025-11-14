package com.origami.catastro.extras.procesos.ventanilla.models;


import com.modulo.catastro.utils.SisVars;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.Objects;

/**
 * @author arturo
 * @author Criss Intriago
 */
public class CatalogoItem implements Serializable {

    private Long id;
    private String codigo;
    private Catalogo catalogo;
    private String descripcion;
    private Boolean defaultValue;
    private String estado;
    private Integer orden;
    private Double porcentaje;
    private Double porcentajeRetencion;
    private Boolean porcentajeLibre;
    private String tipoImpuesto;
    private String texto;
    private CatalogoItem padre;
    private Long referencia;
    private BigDecimal valor;
    private Integer cantidad;
    private String usuarioCreate;
    private String usuarioEdit;
    private String usuarioDelete;
    private Date fechaCreate;
    private Date fechaEdit;
    private Date fechaDelete;

    public CatalogoItem() {
        this.cantidad = 0;
        this.estado = SisVars.estadoActivo;
    }

    public CatalogoItem(Integer orden) {
        this.orden = orden;
        this.estado = SisVars.estadoActivo;
    }

    public CatalogoItem(Long id, String codigo, Catalogo catalogo, String descripcion, Boolean defaultValue, String estado, Integer orden, Double porcentaje, Double porcentajeRetencion, Boolean porcentajeLibre, String tipoImpuesto, String texto, CatalogoItem padre, Long referencia, BigDecimal valor) {
        this.id = id;
        this.codigo = codigo;
        this.catalogo = catalogo;
        this.descripcion = descripcion;
        this.defaultValue = defaultValue;
        this.estado = estado;
        this.orden = orden;
        this.porcentaje = porcentaje;
        this.porcentajeRetencion = porcentajeRetencion;
        this.porcentajeLibre = porcentajeLibre;
        this.tipoImpuesto = tipoImpuesto;
        this.texto = texto;
        this.padre = padre;
        this.referencia = referencia;
        this.valor = valor;
    }

    public CatalogoItem(Long id) {
        this.id = id;
    }

    public CatalogoItem(Long idm, String texto) {
        this.id = id;
        this.texto = texto;
    }

    public CatalogoItem(Catalogo catalogo, String estado) {
        this.catalogo = catalogo;
        this.estado = estado;
    }

    public CatalogoItem(String codigo, Catalogo catalogo, String estado) {
        this.catalogo = catalogo;
        this.estado = estado;
        this.codigo = codigo;
    }

    public CatalogoItem(Long id, String codigo, String estado) {
        this.id = id;
        this.codigo = codigo;
        this.estado = estado;
    }

    public CatalogoItem(String codigo) {
        this.codigo = codigo;
        this.estado = SisVars.estadoActivo;
    }

    public CatalogoItem(String codigo, Catalogo catalogo) {
        this.codigo = codigo;
        this.catalogo = catalogo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Catalogo getCatalogo() {
        return catalogo;
    }

    public void setCatalogo(Catalogo catalogo) {
        this.catalogo = catalogo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Boolean getDefaultValue() {
        return defaultValue;
    }

    public void setDefaultValue(Boolean defaultValue) {
        this.defaultValue = defaultValue;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Integer getOrden() {
        return orden;
    }

    public void setOrden(Integer orden) {
        this.orden = orden;
    }

    public Double getPorcentaje() {
        return porcentaje;
    }

    public void setPorcentaje(Double porcentaje) {
        this.porcentaje = porcentaje;
    }

    public Double getPorcentajeRetencion() {
        return porcentajeRetencion;
    }

    public void setPorcentajeRetencion(Double porcentajeRetencion) {
        this.porcentajeRetencion = porcentajeRetencion;
    }

    public Boolean getPorcentajeLibre() {
        return porcentajeLibre;
    }

    public void setPorcentajeLibre(Boolean porcentajeLibre) {
        this.porcentajeLibre = porcentajeLibre;
    }

    public String getTipoImpuesto() {
        return tipoImpuesto;
    }

    public void setTipoImpuesto(String tipoImpuesto) {
        this.tipoImpuesto = tipoImpuesto;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    public CatalogoItem getPadre() {
        return padre;
    }

    public void setPadre(CatalogoItem padre) {
        this.padre = padre;
    }

    public Long getReferencia() {
        return referencia;
    }

    public void setReferencia(Long referencia) {
        this.referencia = referencia;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public String getUsuarioCreate() {
        return usuarioCreate;
    }

    public void setUsuarioCreate(String usuarioCreate) {
        this.usuarioCreate = usuarioCreate;
    }

    public String getUsuarioEdit() {
        return usuarioEdit;
    }

    public void setUsuarioEdit(String usuarioEdit) {
        this.usuarioEdit = usuarioEdit;
    }

    public String getUsuarioDelete() {
        return usuarioDelete;
    }

    public void setUsuarioDelete(String usuarioDelete) {
        this.usuarioDelete = usuarioDelete;
    }

    public Date getFechaCreate() {
        return fechaCreate;
    }

    public void setFechaCreate(Date fechaCreate) {
        this.fechaCreate = fechaCreate;
    }

    public Date getFechaEdit() {
        return fechaEdit;
    }

    public void setFechaEdit(Date fechaEdit) {
        this.fechaEdit = fechaEdit;
    }

    public Date getFechaDelete() {
        return fechaDelete;
    }

    public void setFechaDelete(Date fechaDelete) {
        this.fechaDelete = fechaDelete;
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 29 * hash + Objects.hashCode(this.id);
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
        final CatalogoItem other = (CatalogoItem) obj;
        return Objects.equals(this.id, other.id);
    }

    @Override
    public String toString() {
        return "CatalogoItem{" + "id=" + id + ", codigo=" + codigo + ", catalogo=" + catalogo + ", descripcion=" + descripcion + ", defaultValue=" + defaultValue + ", estado=" + estado + ", orden=" + orden + ", porcentaje=" + porcentaje + ", porcentajeRetencion=" + porcentajeRetencion + ", porcentajeLibre=" + porcentajeLibre + ", tipoImpuesto=" + tipoImpuesto + ", texto=" + texto + ", padre=" + padre + ", referencia=" + referencia + ", valor=" + valor + ", cantidad=" + cantidad + ", usuarioCreate=" + usuarioCreate + ", usuarioEdit=" + usuarioEdit + ", usuarioDelete=" + usuarioDelete + ", fechaCreate=" + fechaCreate + ", fechaEdit=" + fechaEdit + ", fechaDelete=" + fechaDelete + '}';
    }

}
