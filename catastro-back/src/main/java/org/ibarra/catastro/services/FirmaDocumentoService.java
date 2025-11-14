package org.ibarra.catastro.services;


import org.ibarra.catastro.config.AppProps;
import org.ibarra.catastro.dto.RespuestaWs;
import org.ibarra.catastro.entity.configuracion.CatalogoItem;
import org.ibarra.catastro.entity.configuracion.FirmaDocumento;
import org.ibarra.catastro.util.Constantes;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.logging.Logger;

@Service
public class FirmaDocumentoService {
    private static final Logger logger = Logger.getLogger(FirmaDocumentoService.class.getName());
    @Autowired
    private AppProps appProps;
    @Autowired
    private RestService restService;
    @Autowired
    private ReporteService reporteService;


    public FirmaDocumento firmanteDocumento(Long referencia, String usuario, String motivo, String palabraDesde, String palabraHasta, Integer movX, Integer movY, Long servidor, String detalle) {
        FirmaDocumento firmaDocumento = firmanteDocumento(referencia, usuario, motivo, palabraDesde, palabraHasta, movX, movY, servidor);
        firmaDocumento.setDetalle(detalle);

        return firmaDocumento;
    }

    public RespuestaWs generarFirmaDocumentoEntity(List<FirmaDocumento> list, String documento, Long tipoId, Long estadoId) {
        try {
            setValoresFirmaDocumento(list, documento, tipoId, estadoId);
            guardar(list);
            return new RespuestaWs(Boolean.TRUE, null, Constantes.generaFirmaDocumento);
        } catch (Exception e) {
            e.printStackTrace();
            return new RespuestaWs(Boolean.FALSE, null, Constantes.intenteNuevamente);
        }
    }

    private void setValoresFirmaDocumento(List<FirmaDocumento> list, String documento, Long tipoId, Long estadoId) {
        for (FirmaDocumento firmaDocumento : list) {
            firmaDocumento.setDocumento(documento);
            firmaDocumento.setFecha(new Date());
            firmaDocumento.setTipo(new CatalogoItem(tipoId));
            firmaDocumento.setEstado(new CatalogoItem(estadoId));

        }
    }

    public void guardar(FirmaDocumento documentos) {
        String url = appProps.getUrlAdministrativo() + "firmaDocumento/guardarInactivarFirma";
        restService.restPOST(url, documentos, FirmaDocumento.class);
    }

    public void guardar(List<FirmaDocumento> documentos) {
        String url = appProps.getUrlAdministrativo() + "firmaDocumento/guardarInactivarFirmas";
        restService.restPOST(url, documentos, FirmaDocumento[].class);
    }

    public FirmaDocumento firmanteDocumento(Long referencia, String usuario, String motivo, String palabraDesde,
                                            String palabraHasta, Integer movX, Integer movY, Long servidor) {
        FirmaDocumento firmaDocumento = new FirmaDocumento();
        firmaDocumento.setReferencia(referencia);
        firmaDocumento.setUsuario(usuario);
        firmaDocumento.setMotivo(motivo);
        firmaDocumento.setMovimientoX(movX);
        firmaDocumento.setMovimientoY(movY);
        firmaDocumento.setPalabraDesde(palabraDesde);
        firmaDocumento.setPalabraHasta(palabraHasta);
        firmaDocumento.setServidor(servidor);
        return firmaDocumento;
    }


}
