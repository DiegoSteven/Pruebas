package org.ibarra.catastro.services.administracion;

import org.ibarra.catastro.config.AppProps;
import org.ibarra.catastro.dto.RespuestaWs;
import org.ibarra.catastro.entity.configuracion.SalarioBasico;
import org.ibarra.catastro.services.RestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CatalogoService {
    @Autowired
    private AppProps appProps;

    @Autowired
    private RestService restService;

    public RespuestaWs obtenerSecuencia(String code, Integer periodo) {
        RespuestaWs respuestaWs = new RespuestaWs();
        respuestaWs = (RespuestaWs) restService.restPOST(appProps.getUrlAdministrativo() + "configuraciones/secuencia/generar/codigo/" + code + "/periodo/" + periodo, null, RespuestaWs.class);
        return respuestaWs;
    }

    public SalarioBasico salarioBasicoActual() {
        SalarioBasico salario = new SalarioBasico();
        salario = (SalarioBasico) restService.restPOST(appProps.getUrlAdministrativo() + "salarioBasico/consultar/salarioActual", null, SalarioBasico.class);
        return salario;
    }
}
