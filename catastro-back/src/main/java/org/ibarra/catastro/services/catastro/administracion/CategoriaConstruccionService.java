package org.ibarra.catastro.services.catastro.administracion;

import org.ibarra.catastro.entity.CatEdfCategProp;
import org.ibarra.catastro.entity.CatEdfProp;
import org.ibarra.catastro.repository.administracion.CategoriaConstruccionRepository;
import org.ibarra.catastro.repository.administracion.CategoriaPropiedadRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.Collections;
import java.util.List;

/**
 * Servicio para gestión de categorías de construcción y sus propiedades
 * Migrado desde: CatEdfCategoriaMant.java - toda la lógica de persistencia
 *
 * @author Diego Hidalgo
 */
@Service
public class CategoriaConstruccionService {

    @Autowired
    private CategoriaConstruccionRepository categoriaRepository;

    @Autowired
    private CategoriaPropiedadRepository propiedadRepository;

    // ==================== OPERACIONES DE CATEGORÍAS ====================

    /**
     * Listar categorías con paginación y filtro opcional por nombre
     * Migrado de: CatEdfCategoriaMant.init() - BaseLazyDataModel<CatEdfCategProp>
     */
    public Page<CatEdfCategProp> listarCategorias(Pageable pageable, String filtroNombre) {
        if (StringUtils.hasText(filtroNombre)) {
            return categoriaRepository.findByNombreContainingIgnoreCase(filtroNombre.trim(), pageable);
        }
        return categoriaRepository.findAll(pageable);
    }

    /**
     * Guardar categoría (crear o actualizar)
     * Migrado de: CatEdfCategoriaMant.guardar()
     */
    @Transactional
    public CatEdfCategProp guardarCategoria(CatEdfCategProp categoria) {
        if (categoria == null) {
            throw new IllegalArgumentException("Debe proporcionar una categoría válida");
        }
        // Limpiar la colección de propiedades antes de guardar (como en el frontend)
        categoria.setCatEdfPropCollection1(null);
        return categoriaRepository.save(categoria);
    }

    /**
     * Obtener categoría por ID
     * Migrado de: CatEdfCategoriaMant.editar()
     */
    public CatEdfCategProp obtenerCategoriaPorId(Long id) {
        return categoriaRepository.findById(id).orElse(null);
    }

    /**
     * Eliminar categoría
     * Migrado de: CatEdfCategoriaMant.eliminar()
     */
    @Transactional
    public void eliminarCategoria(Long categoriaId) {
        if (categoriaId == null) {
            throw new IllegalArgumentException("Debe indicar la categoría a eliminar");
        }
        // Verificar si tiene propiedades asociadas
        long countPropiedades = propiedadRepository.countByCategoriaId(categoriaId);
        if (countPropiedades > 0) {
            throw new IllegalArgumentException("No se puede eliminar la categoría porque tiene " + countPropiedades + " propiedad(es) asociada(s)");
        }
        if (!categoriaRepository.existsById(categoriaId)) {
            throw new IllegalArgumentException("La categoría no existe");
        }
        categoriaRepository.deleteById(categoriaId);
    }

    // ==================== OPERACIONES DE PROPIEDADES ====================

    /**
     * Listar propiedades por categoría
     * Migrado de: CatEdfCategoriaMant - catEdfPropCollection en el dataTable
     */
    public List<CatEdfProp> listarPropiedadesPorCategoria(Long categoriaId) {
        if (categoriaId == null) {
            return Collections.emptyList();
        }
        return propiedadRepository.findByCategoriaIdOrderByOrdenAsc(categoriaId);
    }

    /**
     * Guardar propiedad (crear o actualizar)
     * Migrado de: CatEdfCategoriaMant.guardarPropiedad()
     */
    @Transactional
    public CatEdfProp guardarPropiedad(CatEdfProp propiedad) {
        if (propiedad == null) {
            throw new IllegalArgumentException("Debe proporcionar una propiedad válida");
        }
        if (propiedad.getCategoria() == null || propiedad.getCategoria().getId() == null) {
            throw new IllegalArgumentException("Debe indicar la categoría a la que pertenece la propiedad");
        }
        Long categoriaId = propiedad.getCategoria().getId();
        if (!categoriaRepository.existsById(categoriaId)) {
            throw new IllegalArgumentException("La categoría indicada no existe");
        }
        // Asignar la categoría (como en el frontend)
        propiedad.setCategoria(new CatEdfCategProp(categoriaId));
        return propiedadRepository.save(propiedad);
    }

    /**
     * Eliminar propiedad
     * Migrado de: CatEdfCategoriaMant.eliminarPropiedad()
     */
    @Transactional
    public void eliminarPropiedad(Long propiedadId) {
        if (propiedadId == null) {
            throw new IllegalArgumentException("Debe indicar la propiedad a eliminar");
        }
        if (!propiedadRepository.existsById(propiedadId)) {
            throw new IllegalArgumentException("La propiedad no existe");
        }
        propiedadRepository.deleteById(propiedadId);
    }
}
