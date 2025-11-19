package org.ibarra.catastro.services.catastro.administracion;

import org.ibarra.catastro.entity.GeDepartamento;
import org.ibarra.catastro.repository.administracion.DepartamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.math.BigInteger;
import java.util.List;
import java.util.Objects;

@Service
public class DepartamentoService {

    @Autowired
    private DepartamentoRepository departamentoRepository;

    public Page<GeDepartamento> listarDepartamentos(Pageable pageable, String nombre) {
        if (StringUtils.hasText(nombre)) {
            return departamentoRepository.findByNombreContainingIgnoreCase(nombre.trim(), pageable);
        }
        return departamentoRepository.findAll(pageable);
    }

    public List<GeDepartamento> listarDepartamentosActivos() {
        return departamentoRepository.findByEstadoOrderByNombreAsc(true);
    }

    public GeDepartamento obtenerDepartamento(Long id) {
        if (id == null) {
            return null;
        }
        return departamentoRepository.findById(id).orElse(null);
    }

    @Transactional
    public GeDepartamento guardarDepartamento(GeDepartamento departamento) {
        validarDepartamento(departamento);

        // normalizar nombre
        departamento.setNombre(departamento.getNombre().trim());

        // evitar que un departamento sea su propio padre
        if (departamento.getPadre() != null && departamento.getId() != null) {
            if (Objects.equals(departamento.getId(), departamento.getPadre().longValue())) {
                departamento.setPadre(null);
            }
        }

        return departamentoRepository.save(departamento);
    }

    private void validarDepartamento(GeDepartamento departamento) {
        if (departamento == null) {
            throw new IllegalArgumentException("Debe proporcionar un departamento válido");
        }
        if (!StringUtils.hasText(departamento.getNombre())) {
            throw new IllegalArgumentException("El departamento debe tener un nombre");
        }
        if (departamento.getPadre() != null && departamento.getPadre().compareTo(BigInteger.ZERO) < 0) {
            throw new IllegalArgumentException("El identificador del departamento padre es inválido");
        }
    }
}
