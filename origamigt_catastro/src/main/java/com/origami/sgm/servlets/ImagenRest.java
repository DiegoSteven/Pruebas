package com.origami.sgm.servlets;

import java.io.Serializable;
import java.util.logging.Level;
import java.util.logging.Logger;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;

import com.origami.common.service.interfaces.RestService;
import com.origami.app.config.SisVars;

/**
 *
 * @author origamiec
 */
@Named("imagenCP")
@Path("/imagenCP")
public class ImagenRest implements Serializable {

    private static final Logger LOG = Logger.getLogger(ImagenRest.class.getName());

    @Inject
    private RestService ibarraService;

    @GET
    @Path("/qr/{qr}")
    @Produces("image/png")
    public byte[] qrVerificacion(@PathParam("qr") String imagen) {
        try {
            System.out.println("imagen " + imagen);
            return (byte[]) ibarraService.methodGET(SisVars.wsDocs + "api/qr/codigoVerificacionQR-" + imagen, byte[].class);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
        return null;
    }

}
