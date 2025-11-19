package org.ibarra.catastro.resource.catastro.administracion;

import org.ibarra.catastro.entity.ibarra.CiuCiudadano;
import org.ibarra.catastro.services.catastro.administracion.CiudadanoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.Serializable;
import java.util.logging.Logger;

/**
 * REST Controller para gestión de ciudadanos
 * Migrado desde: Ciudadanos.java - vista /catastro/dlgs/Ciudadanos.xhtml
 *
 * @author Diego Hidalgo
 */
@RestController
@RequestMapping("/ciudadanos")
public class CiudadanoResource implements Serializable {

    private static final long serialVersionUID = 1L;
    private static final Logger LOG = Logger.getLogger(CiudadanoResource.class.getName());

    @Autowired
    private CiudadanoService ciudadanoService;

    /**
     * Listar ciudadanos con paginación y filtros opcionales
     * Optimizado para solo traer los datos necesarios para la lista
     */
    @GetMapping
    public ResponseEntity<Page<CiuCiudadano>> listarCiudadanos(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "ciuCedRuc") String sortBy,
            @RequestParam(defaultValue = "ASC") String sortDir,
            @RequestParam(required = false) String cedRuc,
            @RequestParam(required = false) String apellidoPat,
            @RequestParam(required = false) String apellidoMat,
            @RequestParam(required = false) String primerNombre,
            @RequestParam(required = false) String segundoNombre) {

        Page<CiuCiudadano> ciudadanos = ciudadanoService.listarCiudadanos(
                page, size, sortBy, sortDir,
                cedRuc, apellidoPat, apellidoMat, primerNombre, segundoNombre);
        return ResponseEntity.ok(ciudadanos);
    }

    /**
     * Obtener ciudadano por cédula/RUC
     */
    @GetMapping("/{cedRuc}")
    public ResponseEntity<CiuCiudadano> obtenerCiudadano(@PathVariable String cedRuc) {
        CiuCiudadano ciudadano = ciudadanoService.obtenerCiudadanoPorCedRuc(cedRuc);
        if (ciudadano != null) {
            return ResponseEntity.ok(ciudadano);
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * Crear o actualizar ciudadano
     */
    @PostMapping
    public ResponseEntity<CiuCiudadano> guardarCiudadano(@RequestBody CiuCiudadano ciudadano) {
        try {
            CiuCiudadano ciudadanoGuardado = ciudadanoService.guardarCiudadano(ciudadano);
            return ResponseEntity.ok(ciudadanoGuardado);
        } catch (IllegalArgumentException iae) {
            LOG.warning("Validación al guardar ciudadano: " + iae.getMessage());
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            LOG.severe("Error al guardar ciudadano: " + e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }
}
