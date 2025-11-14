package org.ibarra.catastro.resource;

import jakarta.servlet.http.HttpServletResponse;
import org.ibarra.catastro.dto.DatosReporte;
import org.ibarra.catastro.services.ReporteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@RequestMapping("/reporte")
public class ReporteResource {

    @Autowired
    private ReporteService service;

    @RequestMapping(method = RequestMethod.POST)
    public void reporte(@RequestBody DatosReporte data, HttpServletResponse response) {
        try {
            streamReport(response, service.generarReporte(data), data.getNombreArchivo());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    protected void streamReport(HttpServletResponse response, byte[] data, String name)
            throws IOException {

        response.setContentType("application/pdf");
        response.setHeader("Content-disposition", "attachment; filename=" + name);
        if (data != null && data.length > 0) {
            response.setContentLength(data.length);
            response.getOutputStream().write(data);
        }
        response.getOutputStream().flush();
    }
}
