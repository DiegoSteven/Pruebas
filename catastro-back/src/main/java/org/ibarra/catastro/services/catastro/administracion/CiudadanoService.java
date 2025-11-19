package org.ibarra.catastro.services.catastro.administracion;


import jakarta.persistence.criteria.Predicate;
import org.ibarra.catastro.entity.ibarra.CiuCiudadano;
import org.ibarra.catastro.repository.administracion.CiudadanoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

@Service
public class CiudadanoService {

    @Autowired
    private CiudadanoRepository ciudadanoRepository;

    /**
     * Listar ciudadanos con paginación y filtros opcionales
     * Optimizado para solo traer los datos necesarios para la lista
     * Usa Specification de Spring Data JPA para queries dinámicas sin SQL directo
     */
    public Page<CiuCiudadano> listarCiudadanos(
            int page,
            int size,
            String sortBy,
            String sortDir,
            String cedRuc,
            String apellidoPat,
            String apellidoMat,
            String primerNombre,
            String segundoNombre) {

        // Crear Specification con filtros dinámicos
        Specification<CiuCiudadano> spec = crearSpecification(cedRuc, apellidoPat, apellidoMat, primerNombre, segundoNombre);

        // Crear Pageable con ordenamiento
        Sort sort = crearSort(sortBy, sortDir);
        Pageable pageable = PageRequest.of(page, size, sort);

        // Ejecutar query usando Specification
        return ciudadanoRepository.findAll(spec, pageable);
    }

    /**
     * Crea un Specification para filtros dinámicos
     * Solo agrega condiciones si el filtro tiene valor
     * Usa búsqueda case-insensitive con LIKE
     */
    private Specification<CiuCiudadano> crearSpecification(
            String cedRuc, String apellidoPat, String apellidoMat,
            String primerNombre, String segundoNombre) {

        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (StringUtils.hasText(cedRuc)) {
                String pattern = "%" + cedRuc.trim().toLowerCase() + "%";
                predicates.add(cb.like(cb.lower(root.get("ciuCedRuc")), pattern));
            }

            if (StringUtils.hasText(apellidoPat)) {
                String pattern = "%" + apellidoPat.trim().toLowerCase() + "%";
                predicates.add(cb.like(cb.lower(root.get("ciuApellidoPat")), pattern));
            }

            if (StringUtils.hasText(apellidoMat)) {
                String pattern = "%" + apellidoMat.trim().toLowerCase() + "%";
                predicates.add(cb.like(cb.lower(root.get("ciuApellidoMat")), pattern));
            }

            if (StringUtils.hasText(primerNombre)) {
                String pattern = "%" + primerNombre.trim().toLowerCase() + "%";
                predicates.add(cb.like(cb.lower(root.get("ciuPrimerNombre")), pattern));
            }

            if (StringUtils.hasText(segundoNombre)) {
                String pattern = "%" + segundoNombre.trim().toLowerCase() + "%";
                predicates.add(cb.like(cb.lower(root.get("ciuSegundoNombre")), pattern));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }

    /**
     * Crea un Sort basado en el campo y dirección especificados
     */
    private Sort crearSort(String sortBy, String sortDir) {
        String campo = (sortBy != null && !sortBy.isEmpty()) ? sortBy : "ciuCedRuc";
        Sort.Direction direction = (sortDir != null && sortDir.equalsIgnoreCase("DESC"))
                ? Sort.Direction.DESC
                : Sort.Direction.ASC;
        return Sort.by(direction, campo);
    }

    /**
     * Obtener ciudadano por cédula/RUC
     */
    public CiuCiudadano obtenerCiudadanoPorCedRuc(String cedRuc) {
        if (!StringUtils.hasText(cedRuc)) {
            return null;
        }
        return ciudadanoRepository.findByCiuCedRuc(cedRuc.trim());
    }

    /**
     * Guardar ciudadano (crear o actualizar)
     */
    @Transactional
    public CiuCiudadano guardarCiudadano(CiuCiudadano ciudadano) {
        if (ciudadano == null) {
            throw new IllegalArgumentException("Debe proporcionar un ciudadano válido");
        }
        if (!StringUtils.hasText(ciudadano.getCiuCedRuc())) {
            throw new IllegalArgumentException("La cédula/RUC es obligatoria");
        }
        return ciudadanoRepository.save(ciudadano);
    }
}


