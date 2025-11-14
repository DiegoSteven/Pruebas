package com.origami.catastro.extras.procesos.ventanilla.services;

import com.modulo.catastro.models.BusquedaModel;
import com.modulo.catastro.models.configuracion.Servidor;
import com.modulo.catastro.models.session.ServidorDatos;
import com.modulo.catastro.services.interfaces.RestService;
import com.modulo.catastro.utils.SisVars;
import com.origami.catastro.extras.procesos.ventanilla.models.UnidadAdministrativa;
import jakarta.ejb.Stateless;
import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;

import java.io.Serializable;
import java.util.List;

@Stateless(name = "talentoHumanoService")
@Dependent
public class TalentoHumanoService implements Serializable {
    private static final long serialVersionUID = 1L;


    @Inject
    private RestService service;

    public Servidor obtenerServidorXidPersona(Long id) {
        try {
            BusquedaModel b = BusquedaModel.builder("Servidor")
                    .where("persona", id)
                    .where("estado", SisVars.estadoActivo).build();
            List<Servidor> result = (List<Servidor>) service.methodListPOST(b,
                    SisVars.wsAdministrativo.concat("busquedas/findBy"), Servidor[].class);
            System.out.println("Resultado = " + result.get(0));
            return result.get(0);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public ServidorDatos findServidorDatosById(Long servidor) {
        return (ServidorDatos) service.methodPOST(SisVars.wsAdministrativo + "servidor/findServidorDatosById/" + servidor,
                ServidorDatos.class);
    }

    public UnidadAdministrativa getUnidadAdministrativaById(Long id) {
        return (UnidadAdministrativa) service.methodPOST(SisVars.wsTalentoHumano + "unidadAdministrativa/getUnidadById/" + id, UnidadAdministrativa.class);
    }

    public String buscarAccionPersonalServidor(Long idservidor) {
        return (String) service.methodPOST(SisVars.wsTalentoHumano + "accionPersonal/buscarcargo/servidor/" + idservidor, String.class);
    }

    public List<ServidorDatos> servidoresXunidad(Long unidad) {
        return (List<ServidorDatos>) service.methodListPOST(SisVars.wsTalentoHumano.concat("unidadAdministrativa/servidoresDireccionUnidades?padre=" + unidad),
                ServidorDatos[].class);
    }
}
