package com.modulo.catastro.services.interfaces;

import com.modulo.catastro.entities.AclUser;
import com.modulo.catastro.entities.CatEnte;
import com.modulo.catastro.models.Provincia;
import com.modulo.catastro.models.RespuestaWs;
import com.modulo.catastro.models.UsuarioDetalle;
import com.modulo.catastro.models.configuracion.CatalogoItem;
import com.modulo.catastro.models.session.Canton;
import com.modulo.catastro.models.session.Persona;
import com.modulo.catastro.models.session.PersonaContacto;
import com.modulo.catastro.models.session.ServidorDatos;
import jakarta.ejb.Local;

import java.util.List;

@Local
public interface ConfiguracionService {

    List<CatalogoItem> listaItems(String codigo);

    List<CatalogoItem> catalogoItem(String codigo);

    Persona guardarPersona(Persona p);

    Persona getPersonaDinardap(Persona persona);

    Persona getPersona(String valorBusqueda, String tipo);

    Persona getPersonaIdentificacion(String numIdentificacion);

    Persona buscarPersona(Persona persona);

    List<PersonaContacto> personaContacto(Long personaId);

    CatalogoItem getItem(Long tipoIdentificacion);

    public ServidorDatos getDatoServidorXpersona(Long idPersona, String numIdentificacion);

    public UsuarioDetalle getByUsuario(RespuestaWs name_user);

    CatalogoItem getItemCodigo(String catalogo, String itemCodigo);

    List<Provincia> provincias();

    List<Canton> cantones(Provincia provincia);

    Object guardarCatalogoItem(CatalogoItem parametroSeleccionado);

    AclUser findByIdentificacion(String identificacion);

    CatEnte findByIdentificacione(String identificacion);

    List<AclUser> findAllOrderActivos();

    AclUser findByUsuario(String nameUser);

    List<AclUser> buscarUsuarioRol(String directorCatastro);

    String nombreUsuarioByRol(String directorCatastro);
}
