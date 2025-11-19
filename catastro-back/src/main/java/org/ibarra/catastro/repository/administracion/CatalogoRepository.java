package org.ibarra.catastro.repository.administracion;

import org.ibarra.catastro.entity.CtlgCatalogo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CatalogoRepository extends JpaRepository<CtlgCatalogo, Long> {

    Optional<CtlgCatalogo> findByNombreIgnoreCase(String nombre);

    Page<CtlgCatalogo> findByNombreContainingIgnoreCase(String nombre, Pageable pageable);
}
