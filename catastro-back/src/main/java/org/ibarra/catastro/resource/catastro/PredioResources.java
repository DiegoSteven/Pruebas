package org.ibarra.catastro.resource.catastro;

import org.ibarra.catastro.dto.catastro.BusquedaPredial;
import org.ibarra.catastro.dto.catastro.PredioTotales;
import org.ibarra.catastro.entity.CatEscritura;
import org.ibarra.catastro.entity.CatPredio;
import org.ibarra.catastro.services.catastro.PredioServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/predios")
public class PredioResources {

    @Autowired
    private PredioServices predioServices;

    @PostMapping(path = "/totales")
    public ResponseEntity<PredioTotales> totales() {
        try {
            return new ResponseEntity<>(predioServices.getPredioTotales(), HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping(path = "/escrituras/guardar")
    public ResponseEntity<CatEscritura> guardarEscritura(@RequestBody CatEscritura escritura) {
        try {
            CatEscritura guardada = predioServices.guardarEscritura(escritura);
            return new ResponseEntity<>(guardada, HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping(path = "/fichaPredial")
    public ResponseEntity<CatPredio> fichaPredial(@RequestBody BusquedaPredial buscaPredial) {
        try {
            return new ResponseEntity<>(predioServices.fichaPredial(buscaPredial), HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
