package org.ibarra.catastro.resource.catastro.administracion;

import org.ibarra.catastro.entity.GeDepartamento;
import org.ibarra.catastro.services.catastro.administracion.DepartamentoService;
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

@RestController
@RequestMapping("/departamentos")
public class DepartamentoResource implements Serializable {

    private static final long serialVersionUID = 1L;
    private static final Logger LOG = Logger.getLogger(DepartamentoResource.class.getName());

    @Autowired
    private DepartamentoService departamentoService;

    @GetMapping
    public ResponseEntity<Page<GeDepartamento>> listarDepartamentos(@RequestParam(defaultValue = "0") int page,
                                                                    @RequestParam(defaultValue = "20") int size,
                                                                    @RequestParam(defaultValue = "nombre") String sortBy,
                                                                    @RequestParam(defaultValue = "ASC") String sortDir,
                                                                    @RequestParam(required = false) String nombre) {
        Sort sort = sortDir.equalsIgnoreCase("ASC") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<GeDepartamento> departamentos = departamentoService.listarDepartamentos(pageable, nombre);
        return ResponseEntity.ok(departamentos);
    }

    @GetMapping("/activos")
    public ResponseEntity<List<GeDepartamento>> listarActivos() {
        return ResponseEntity.ok(departamentoService.listarDepartamentosActivos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<GeDepartamento> obtenerDepartamento(@PathVariable Long id) {
        GeDepartamento departamento = departamentoService.obtenerDepartamento(id);
        if (departamento == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(departamento);
    }

    @PostMapping
    public ResponseEntity<GeDepartamento> guardarDepartamento(@RequestBody GeDepartamento departamento) {
        try {
            GeDepartamento guardado = departamentoService.guardarDepartamento(departamento);
            return ResponseEntity.ok(guardado);
        } catch (IllegalArgumentException iae) {
            LOG.warning("Validación al guardar departamento: " + iae.getMessage());
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            LOG.severe("Error al guardar departamento: " + e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }
}
