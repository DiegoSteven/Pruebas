package com.origami.catastro.extras.geotx;

import com.origami.common.util.JsfUtil;
import com.origami.sgm.entities.CatPredio;
import com.origami.sgm.events.CreacionPredioPost;
import com.origami.catastro.extras.geotx.model.PredioAllService;
import com.origami.catastro.extras.geotx.model.PrediosTx;
import com.origami.catastro.extras.geotx.model.ResultadoProceso;
import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;
import jakarta.ejb.Lock;
import jakarta.ejb.LockType;
import jakarta.ejb.Singleton;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

/**
 * Contiene los metodos para la integracion con la basegráfica al momento de
 * realizar el proceso de Creacion de predio.
 *
 * @author Angel Navarro
 */
@ApplicationScoped
@Singleton
@Lock(LockType.READ)

public class CreacionServ extends BpmServiceMaster {

    private static final Logger LOG = Logger.getLogger(CreacionServ.class.getName());

    /**
     *
     * @param creEvt
     */
    public void agregarPredio(@Observes CreacionPredioPost creEvt) {
        ResultadoProceso msg = this.updatePredioNuevo(creEvt.getPredio());
        System.out.println("Proceso finalizado " + msg);
    }

    public ResultadoProceso updatePredioNuevo(PrediosTx p) {
        try {
            p.setFechaCreacion(null);
            p.setFecha(null);
            com.origami.common.util.JsonUtil js = new com.origami.common.util.JsonUtil();
            RestTemplate restTemplate = new RestTemplate();
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            String jsp = js.toJsonNotSerializeNulls(p);
            HttpEntity<String> request = new HttpEntity<>(js.toJsonNotSerializeNulls(p), headers);
            String url = getUrlBaseGeoApi().concat("/predio/proceso/creacion/actualizar/codigo");
            System.out.println("Url " + url + "\n" + jsp);
            ResponseEntity<ResultadoProceso> resultPost = restTemplate.postForEntity(url, request, ResultadoProceso.class);
            if (resultPost.hasBody()) {
                return resultPost.getBody();
            } else {
                ResultadoProceso m = new ResultadoProceso();
                m.setCodigoerror("CRE001");
                m.setMensajeerror("Servicio no retorno datos.");
                return null;
            }
        } catch (Exception e) {
            ResultadoProceso m = new ResultadoProceso();
            m.setCodigoerror("CRE001");
            m.setMensajeerror(e.getMessage());
            LOG.log(Level.SEVERE, e.getMessage());
            return m;
        }
    }

    /**
     *
     * @param numTramite
     * @return
     */
    public PredioAllService detectPoligono(String numTramite) throws GeoProcesosException {
        CatPredio p = new CatPredio();
        p.setClaveCat("#" + numTramite);
        p.setPropiedadHorizontal(false);
        PredioAllService pol = dataBaseIb.getDatosGraficosPredio(p, Arrays.asList("*"));
        if (pol == null) {
            JsfUtil.addErrorMessage("Error al completar tarea", "No se encontró el polígono.");
//            throw new GeoProcesosException("No se encontró el polígono.");
            return null;
        }

        // REALIZAMOS LAS VALIDACIONES DE LAS CLASE DE SUELO
        if (activarCalidadSueloRural) {
            if (pol.getTipo().toUpperCase().startsWith("RUR")) {
                try {
                    geoServ.validarClasesSuelo(pol);
                } catch (GeoProcesosException e) {
                    JsfUtil.addErrorMessage("Error al completar tarea", e.getMessage());
                    return null;
                }
            }
        }

        return pol;
    }

}
