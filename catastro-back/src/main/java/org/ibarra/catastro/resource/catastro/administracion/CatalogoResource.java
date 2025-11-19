package org.ibarra.catastro.resource.catastro.administracion;

import org.ibarra.catastro.entity.CtlgCatalogo;
import org.ibarra.catastro.entity.CtlgItem;
import org.ibarra.catastro.services.catastro.administracion.CatalogoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.Serializable;
import java.util.List;
import java.util.logging.Logger;

/**
 * REST Controller para gestión de catálogos y sus items
 *
 * @author Diego Hidalgo
 */
@RestController
@RequestMapping("/catalogos")
public class CatalogoResource implements Serializable {

    private static final long serialVersionUID = 1l;
    private static final Logger LOG = Logger.getLogger(CatalogoResource.class.getName());

    @Autowired
    private CatalogoService catalogoService;

    // ==================== ENDPOINTS DE CATÁLOGO ====================

    /**
     * Listar catálogos con paginación
     */
    @GetMapping
    public ResponseEntity<Page<CtlgCatalogo>> listarCatalogos(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "nombre") String sortBy,
            @RequestParam(defaultValue = "ASC") String sortDir,
            @RequestParam(required = false) String nombre) {

        Sort sort = sortDir.equalsIgnoreCase("ASC") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<CtlgCatalogo> catalogos = catalogoService.listarCatalogos(pageable, nombre);
        return ResponseEntity.ok(catalogos);
    }

    /**
     * Listar items de un catálogo por nombre
     * IMPORTANTE: Este endpoint debe estar ANTES de /{id} para evitar conflictos de rutas
     * Usado por el frontend para cargar combos filtrados (ej: cliente.estado_civil, cliente.identificacion, etc.)
     */
    @GetMapping("/nombre/{nombreCatalogo}/items")
    public ResponseEntity<List<CtlgItem>> listarItemsPorNombreCatalogo(@PathVariable String nombreCatalogo) {
        List<CtlgItem> items = catalogoService.listarItemsPorNombreCatalogo(nombreCatalogo);
        return ResponseEntity.ok(items);
    }

    /**
     * Obtener catálogo por ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<CtlgCatalogo> obtenerCatalogo(@PathVariable Long id) {
        CtlgCatalogo catalogo = catalogoService.obtenerCatalogoPorId(id);
        if (catalogo != null) {
            return ResponseEntity.ok(catalogo);
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * Crear o actualizar catálogo
     */
    @PostMapping
    public ResponseEntity<CtlgCatalogo> guardarCatalogo(@RequestBody CtlgCatalogo catalogo) {
        try {
            CtlgCatalogo catalogoGuardado = catalogoService.guardarCatalogo(catalogo);
            return ResponseEntity.ok(catalogoGuardado);
        } catch (IllegalArgumentException iae) {
            LOG.warning("Validación al guardar catálogo: " + iae.getMessage());
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            LOG.severe("Error al guardar catálogo: " + e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }

    // ==================== ENDPOINTS DE ITEMS ====================

    /**
     * Listar items de un catálogo por ID
     */
    @GetMapping("/{catalogoId}/items")
    public ResponseEntity<List<CtlgItem>> listarItemsPorCatalogo(@PathVariable Long catalogoId) {
        List<CtlgItem> items = catalogoService.listarItemsPorCatalogo(catalogoId);
        return ResponseEntity.ok(items);
    }

    /**
     * Guardar item (crear o actualizar)
     */
    @PostMapping("/items")
    public ResponseEntity<CtlgItem> guardarItem(@RequestBody CtlgItem item) {
        try {
            CtlgItem itemGuardado = catalogoService.guardarItem(item);
            return ResponseEntity.ok(itemGuardado);
        } catch (IllegalArgumentException iae) {
            LOG.warning("Validación al guardar item: " + iae.getMessage());
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            LOG.severe("Error al guardar item: " + e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Eliminar item
     * También acepta POST para compatibilidad con frontend que no tiene método DELETE
     */
    @DeleteMapping("/items/{itemId}")
    @PostMapping("/items/{itemId}/delete")
    public ResponseEntity<Void> eliminarItem(@PathVariable Long itemId) {
        try {
            catalogoService.eliminarItem(itemId);
            return ResponseEntity.ok().build();
        } catch (IllegalArgumentException iae) {
            LOG.warning("Validación al eliminar item: " + iae.getMessage());
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            LOG.severe("Error al eliminar item: " + e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Listar items hijos de un item padre
     */
    @GetMapping("/items/{padreId}/hijos")
    public ResponseEntity<List<CtlgItem>> listarItemsHijos(@PathVariable Long padreId) {
        List<CtlgItem> items = catalogoService.listarItemsHijos(padreId);
        return ResponseEntity.ok(items);
    }

    /**
     * Generar orden automático para items de un catálogo
     */
    @PostMapping("/{catalogoId}/generar-orden")
    public ResponseEntity<Void> generarOrdenAutomatico(@PathVariable Long catalogoId) {
        try {
            catalogoService.generarOrdenAutomatico(catalogoId);
            return ResponseEntity.ok().build();
        } catch (IllegalArgumentException iae) {
            LOG.warning("Validación al generar orden: " + iae.getMessage());
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            LOG.severe("Error al generar orden: " + e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }


}
