package org.ibarra.catastro.resource.catastro.proceso;

import org.ibarra.catastro.entity.GeTipoTramite;
import org.ibarra.catastro.services.GeTipoTramiteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/tipo-tramite")
public class ProcesoResources {

    @Autowired
    private GeTipoTramiteService geTipoTramiteService;

    @GetMapping
    public List<GeTipoTramite> getAll() {
        return geTipoTramiteService.findAll();
    }
}