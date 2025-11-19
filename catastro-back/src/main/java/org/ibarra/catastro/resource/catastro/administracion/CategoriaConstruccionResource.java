package org.ibarra.catastro.resource.catastro.administracion;


import org.ibarra.catastro.entity.CatEdfCategProp;
import org.ibarra.catastro.entity.CatEdfProp;
import org.ibarra.catastro.services.catastro.administracion.CategoriaConstruccionService;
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
 * REST Controller para gestión de categorías de construcción y sus propiedades
 * Migrado desde: CatEdfCategoriaMant.java - toda la lógica de frontend
 *
 * @author Diego Hidalgo
 */
@RestController
@RequestMapping("/categorias-construccion")
public class CategoriaConstruccionResource implements Serializable {

    private static final long serialVersionUID = 1L;
    private static final Logger LOG = Logger.getLogger(CategoriaConstruccionResource.class.getName());

    @Autowired
    private CategoriaConstruccionService categoriaService;

    // ==================== ENDPOINTS DE CATEGORÍAS ====================

    /**
     * Listar categorías con paginación
     * Migrado de: CatEdfCategoriaMant.init() - BaseLazyDataModel
     */
    @GetMapping
    public ResponseEntity<Page<CatEdfCategProp>> listarCategorias(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "guiOrden") String sortBy,
            @RequestParam(defaultValue = "ASC") String sortDir,
            @RequestParam(required = false) String nombre) {

        Sort sort = sortDir.equalsIgnoreCase("ASC") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<CatEdfCategProp> categorias = categoriaService.listarCategorias(pageable, nombre);
        return ResponseEntity.ok(categorias);
    }

    /**
     * Obtener categoría por ID
     * Migrado de: CatEdfCategoriaMant.editar()
     */
    @GetMapping("/{id}")
    public ResponseEntity<CatEdfCategProp> obtenerCategoria(@PathVariable Long id) {
        CatEdfCategProp categoria = categoriaService.obtenerCategoriaPorId(id);
        if (categoria != null) {
            return ResponseEntity.ok(categoria);
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * Crear o actualizar categoría
     * Migrado de: CatEdfCategoriaMant.guardar()
     */
    @PostMapping
    public ResponseEntity<CatEdfCategProp> guardarCategoria(@RequestBody CatEdfCategProp categoria) {
        try {
            CatEdfCategProp categoriaGuardada = categoriaService.guardarCategoria(categoria);
            return ResponseEntity.ok(categoriaGuardada);
        } catch (IllegalArgumentException iae) {
            LOG.warning("Validación al guardar categoría: " + iae.getMessage());
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            LOG.severe("Error al guardar categoría: " + e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Eliminar categoría
     * Migrado de: CatEdfCategoriaMant.eliminar()
     * Usa POST para compatibilidad con frontend
     */
    @PostMapping("/{categoriaId}/delete")
    public ResponseEntity<Void> eliminarCategoria(@PathVariable Long categoriaId) {
        try {
            categoriaService.eliminarCategoria(categoriaId);
            return ResponseEntity.ok().build();
        } catch (IllegalArgumentException iae) {
            LOG.warning("Validación al eliminar categoría: " + iae.getMessage());
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            LOG.severe("Error al eliminar categoría: " + e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }

    // ==================== ENDPOINTS DE PROPIEDADES ====================

    /**
     * Guardar propiedad (crear o actualizar)
     * Migrado de: CatEdfCategoriaMant.guardarPropiedad()
     */
    @PostMapping("/propiedades")
    public ResponseEntity<CatEdfProp> guardarPropiedad(@RequestBody CatEdfProp propiedad) {
        try {
            CatEdfProp propiedadGuardada = categoriaService.guardarPropiedad(propiedad);
            return ResponseEntity.ok(propiedadGuardada);
        } catch (IllegalArgumentException iae) {
            LOG.warning("Validación al guardar propiedad: " + iae.getMessage());
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            LOG.severe("Error al guardar propiedad: " + e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Eliminar propiedad
     * Migrado de: CatEdfCategoriaMant.eliminarPropiedad()
     * Usa POST para compatibilidad con frontend
     */
    @PostMapping("/propiedades/{propiedadId}/delete")
    public ResponseEntity<Void> eliminarPropiedad(@PathVariable Long propiedadId) {
        try {
            categoriaService.eliminarPropiedad(propiedadId);
            return ResponseEntity.ok().build();
        } catch (IllegalArgumentException iae) {
            LOG.warning("Validación al eliminar propiedad: " + iae.getMessage());
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            LOG.severe("Error al eliminar propiedad: " + e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Listar propiedades de una categoría
     * Migrado de: CatEdfCategoriaMant - dataTable de propiedades
     */
    @GetMapping("/{categoriaId}/propiedades")
    public ResponseEntity<List<CatEdfProp>> listarPropiedadesPorCategoria(@PathVariable Long categoriaId) {
        List<CatEdfProp> propiedades = categoriaService.listarPropiedadesPorCategoria(categoriaId);
        return ResponseEntity.ok(propiedades);
    }
}

