package org.ibarra.catastro.entity.configuracion;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import org.hibernate.annotations.Formula;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

@Entity
@Table(name = "persona", schema = EsquemaConfig.adm_fin_public)
public class Persona implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String numIdentificacion;
    private String nombre;
    private String apellido;
    private String domicilio;
    private String correo;
    private String telefono;
    private String celular;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date fechaNacimiento;
    private Boolean discapacidad;
    private String numConadis;
    private Boolean estado;
    private Date fechaCreacion;
    @JoinColumn(name = "canton", referencedColumnName = "id")
    @ManyToOne
    private Canton canton;
    private Integer porcentajeDiscapacidad;
    private String estadoCivil;
    private String tituloProfesional;
    private String codigo;
    private String genero;
    private String representanteLegal;
    private String condicionCiudadano;
    private Date fechaExpedicion;
    private Long tipoIdentificacion;
    private Boolean sexo;
    private Boolean naturalezaJuridica;
    private String direccionPrestServ;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "clasificacion", referencedColumnName = "id")
    private CatalogoItem clasificacion;
    private Integer tipoIdentificador;
    private String observacion;
    @Column(name = "contribuyente_especial")
    private Boolean contribuyenteEspecial;
    @Transient
    private String correoInstitucional;
    @Formula("(select (case when length(num_identificacion) = 10 then concat(trim(nombre),' ',trim(apellido)) else (case when (nombre is null or trim(nombre) = '') then trim(apellido) else trim(nombre) end) end))")
    private String nombreApellido;

    @Formula("(select (case when length(num_identificacion) = 10 then concat(trim(nombre),' ',trim(apellido)) else (case when (nombre is null or trim(nombre) = '') then trim(apellido) else trim(nombre) end) end))")
    private String nombreCompleto;

    private String cargo;

    public Persona() {
    }

    public Persona(Long id, String numIdentificacion, String nombre, String apellido, String domicilio, String correo, String telefono, String celular, Boolean discapacidad, String numConadis, Boolean estado, String estadoCivil, Long tipoIdentificacion, Integer porcentajeDiscapacidad, Boolean sexo, String condicionCiudadano,
                   String representanteLegal, Boolean naturalezaJuridica, String direccionPrestServ, Date fechaNacimiento, String nombreCompleto) {
        this.id = id;
        this.numIdentificacion = numIdentificacion;
        this.nombre = nombre;
        this.apellido = apellido;
        this.domicilio = domicilio;
        this.correo = correo;
        this.telefono = telefono;
        this.celular = celular;
        this.discapacidad = discapacidad;
        this.numConadis = numConadis;
        this.estado = estado;
        this.estadoCivil = estadoCivil;
        this.tipoIdentificacion = tipoIdentificacion;
        this.porcentajeDiscapacidad = porcentajeDiscapacidad;
        this.sexo = sexo;
        this.condicionCiudadano = condicionCiudadano;
        this.representanteLegal = representanteLegal;
        this.naturalezaJuridica = naturalezaJuridica;
        this.direccionPrestServ = direccionPrestServ;
        this.fechaNacimiento = fechaNacimiento;
        //     this.nombreCompleto = nombreCompleto;
    }


    public Persona(Long id) {
        this.id = id;
    }

    public Persona(Long id, String nombre, String apellido) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
    }

    public Persona(String identificacion) {
        this.numIdentificacion = identificacion;
    }

    public Persona(String identificacion, String nombre, String apellido, String domicilio, String correo, String celular, String telefono, Date fechaCreacion, Boolean estado) {
        this.numIdentificacion = identificacion;
        this.nombre = nombre;
        this.apellido = apellido;
        this.domicilio = domicilio;
        this.correo = correo;
        this.celular = celular;
        this.telefono = telefono;
        this.fechaCreacion = fechaCreacion;
        this.estado = estado;
    }

    public Persona(Long id, String numIdentificacion, String nombre, Boolean estado, Date fechaCreacion) {
        this.id = id;
        this.numIdentificacion = numIdentificacion;
        this.nombre = nombre;
        this.estado = estado;
        this.fechaCreacion = fechaCreacion;
    }

    public Persona(String numIdentificacion, Long tipoIdentificacion) {
        this.numIdentificacion = numIdentificacion;
        this.tipoIdentificacion = tipoIdentificacion;
        this.estado = true;
    }

    public Persona(String numIdentificacion, String nombre, String apellido, String domicilio, String correo, String telefono, Boolean sexo) {
        this.numIdentificacion = numIdentificacion;
        this.nombre = nombre;
        this.apellido = apellido;
        this.domicilio = domicilio;
        this.correo = correo;
        this.telefono = telefono;
        this.sexo = sexo;
    }

    public Persona(Long id, String numIdentificacion) {
        if (id != null) {
            this.id = id;
        } else {
            this.numIdentificacion = numIdentificacion;
        }
        this.estado = true;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumIdentificacion() {
        return numIdentificacion;
    }

    public void setNumIdentificacion(String numIdentificacion) {
        this.numIdentificacion = numIdentificacion;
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

    public String getDomicilio() {
        return domicilio;
    }

    public void setDomicilio(String domicilio) {
        this.domicilio = domicilio;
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

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public Date getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(Date fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public Boolean getDiscapacidad() {
        return discapacidad;
    }

    public void setDiscapacidad(Boolean discapacidad) {
        this.discapacidad = discapacidad;
    }

    public String getNumConadis() {
        return numConadis;
    }

    public void setNumConadis(String numConadis) {
        this.numConadis = numConadis;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public Canton getCanton() {
        return canton;
    }

    public void setCanton(Canton canton) {
        this.canton = canton;
    }

    public Integer getPorcentajeDiscapacidad() {
        return porcentajeDiscapacidad;
    }

    public void setPorcentajeDiscapacidad(Integer porcentajeDiscapacidad) {
        this.porcentajeDiscapacidad = porcentajeDiscapacidad;
    }

    public String getEstadoCivil() {
        return estadoCivil;
    }

    public void setEstadoCivil(String estadoCivil) {
        this.estadoCivil = estadoCivil;
    }

    public String getTituloProfesional() {
        return tituloProfesional;
    }

    public void setTituloProfesional(String tituloProfesional) {
        this.tituloProfesional = tituloProfesional;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getRepresentanteLegal() {
        return representanteLegal;
    }

    public void setRepresentanteLegal(String representanteLegal) {
        this.representanteLegal = representanteLegal;
    }

    public String getCondicionCiudadano() {
        return condicionCiudadano;
    }

    public void setCondicionCiudadano(String condicionCiudadano) {
        this.condicionCiudadano = condicionCiudadano;
    }

    public Date getFechaExpedicion() {
        return fechaExpedicion;
    }

    public void setFechaExpedicion(Date fechaExpedicion) {
        this.fechaExpedicion = fechaExpedicion;
    }

    public Long getTipoIdentificacion() {
        return tipoIdentificacion;
    }

    public void setTipoIdentificacion(Long tipoIdentificacion) {
        this.tipoIdentificacion = tipoIdentificacion;
    }

    public Boolean getSexo() {
        return sexo;
    }

    public void setSexo(Boolean sexo) {
        this.sexo = sexo;
    }

    public Boolean getNaturalezaJuridica() {
        return naturalezaJuridica;
    }

    public void setNaturalezaJuridica(Boolean naturalezaJuridica) {
        this.naturalezaJuridica = naturalezaJuridica;
    }

    public String getDireccionPrestServ() {
        return direccionPrestServ;
    }

    public void setDireccionPrestServ(String direccionPrestServ) {
        this.direccionPrestServ = direccionPrestServ;
    }

    public CatalogoItem getClasificacion() {
        return clasificacion;
    }

    public void setClasificacion(CatalogoItem clasificacion) {
        this.clasificacion = clasificacion;
    }

    public Integer getTipoIdentificador() {
        return tipoIdentificador;
    }

    public void setTipoIdentificador(Integer tipoIdentificador) {
        this.tipoIdentificador = tipoIdentificador;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public Boolean getContribuyenteEspecial() {
        return contribuyenteEspecial;
    }

    public void setContribuyenteEspecial(Boolean contribuyenteEspecial) {
        this.contribuyenteEspecial = contribuyenteEspecial;
    }

    public String getCorreoInstitucional() {
        return correoInstitucional;
    }

    public void setCorreoInstitucional(String correoInstitucional) {
        this.correoInstitucional = correoInstitucional;
    }

    public String getNombreApellido() {
        return nombreApellido;
    }

    public void setNombreApellido(String nombreApellido) {
        this.nombreApellido = nombreApellido;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Persona persona = (Persona) o;
        return Objects.equals(id, persona.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Persona{" +
                "id=" + id +
                ", numIdentificacion='" + numIdentificacion + '\'' +
                ", nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", domicilio='" + domicilio + '\'' +
                ", correo='" + correo + '\'' +
                ", telefono='" + telefono + '\'' +
                ", celular='" + celular + '\'' +
                ", fechaNacimiento=" + fechaNacimiento +
                ", discapacidad=" + discapacidad +
                ", numConadis='" + numConadis + '\'' +
                ", estado=" + estado +
                ", fechaCreacion=" + fechaCreacion +
                ", canton=" + canton +
                ", porcentajeDiscapacidad=" + porcentajeDiscapacidad +
                ", estadoCivil='" + estadoCivil + '\'' +
                ", tituloProfesional='" + tituloProfesional + '\'' +
                ", codigo='" + codigo + '\'' +
                ", genero='" + genero + '\'' +
                ", representanteLegal='" + representanteLegal + '\'' +
                ", condicionCiudadano='" + condicionCiudadano + '\'' +
                ", fechaExpedicion=" + fechaExpedicion +
                ", tipoIdentificacion=" + tipoIdentificacion +
                ", sexo=" + sexo +
                ", naturalezaJuridica=" + naturalezaJuridica +
                ", direccionPrestServ='" + direccionPrestServ + '\'' +
                ", clasificacion=" + clasificacion +
                ", tipoIdentificador=" + tipoIdentificador +
                ", observacion='" + observacion + '\'' +
                ", contribuyenteEspecial=" + contribuyenteEspecial +
                '}';
    }
}
