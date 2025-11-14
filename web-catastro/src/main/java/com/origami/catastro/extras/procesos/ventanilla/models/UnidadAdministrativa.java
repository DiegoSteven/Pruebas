package com.origami.catastro.extras.procesos.ventanilla.models;


import com.modulo.catastro.models.configuracion.Servidor;
import com.modulo.catastro.models.session.ServidorDatos;
import com.modulo.catastro.utils.SisVars;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

public class UnidadAdministrativa implements Serializable {

    private Long id;
    private UnidadAdministrativa padre;
    private String codigo;
    private String nombre;
    private Date vigencia;
    private Date caducidad;
    private String estado;
    private String urlImagen;
    private String ubicacion;
    private CatalogoItem tipo;
    private Servidor responsable;
    private ServidorDatos director;

    public UnidadAdministrativa() {
        this.responsable = new Servidor();
        this.estado = SisVars.estadoActivo;
    }

    public UnidadAdministrativa(Long id) {
        this.id = id;
    }

    public UnidadAdministrativa(Long id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public UnidadAdministrativa(UnidadAdministrativa padre, String estado) {
        this.padre = padre;
        this.estado = estado;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public UnidadAdministrativa getPadre() {
        return padre;
    }

    public void setPadre(UnidadAdministrativa padre) {
        this.padre = padre;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Date getVigencia() {
        return vigencia;
    }

    public void setVigencia(Date vigencia) {
        this.vigencia = vigencia;
    }

    public Date getCaducidad() {
        return caducidad;
    }

    public void setCaducidad(Date caducidad) {
        this.caducidad = caducidad;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getUrlImagen() {
        return urlImagen;
    }

    public void setUrlImagen(String urlImagen) {
        this.urlImagen = urlImagen;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public CatalogoItem getTipo() {
        return tipo;
    }

    public void setTipo(CatalogoItem tipo) {
        this.tipo = tipo;
    }

    public Servidor getResponsable() {
        return responsable;
    }

    public void setResponsable(Servidor responsable) {
        this.responsable = responsable;
    }

    public ServidorDatos getDirector() {
        return director;
    }

    public void setDirector(ServidorDatos director) {
        this.director = director;
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 47 * hash + Objects.hashCode(this.id);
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
        final UnidadAdministrativa other = (UnidadAdministrativa) obj;
        return Objects.equals(this.id, other.id);
    }

    @Override
    public String toString() {
        return "UnidadAdministrativa{" +
                "id=" + id +
                ", padre=" + padre +
                ", codigo='" + codigo + '\'' +
                ", nombre='" + nombre + '\'' +
                ", vigencia=" + vigencia +
                ", caducidad=" + caducidad +
                ", estado='" + estado + '\'' +
                ", urlImagen='" + urlImagen + '\'' +
                ", ubicacion='" + ubicacion + '\'' +
                ", tipo=" + tipo +
                ", responsable=" + responsable +
                ", director=" + director +
                '}';
    }
}
