package org.ibarra.catastro.repository.administracion;


import org.ibarra.catastro.entity.GeDepartamento;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DepartamentoRepository extends JpaRepository<GeDepartamento, Long> {

    Page<GeDepartamento> findByNombreContainingIgnoreCase(String nombre, Pageable pageable);

    List<GeDepartamento> findByEstadoOrderByNombreAsc(boolean estado);
}

