package org.ibarra.catastro.repository.administracion;


import org.ibarra.catastro.entity.CatEdfCategProp;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repositorio para CatEdfCategProp (Categorías de Construcción)
 * Migrado desde: CatEdfCategoriaMant.java - BaseLazyDataModel con Entitymanager
 */
@Repository
public interface CategoriaConstruccionRepository extends JpaRepository<CatEdfCategProp, Long> {

    /**
     * Busca categorías por nombre (ignorando mayúsculas/minúsculas)
     */
    Page<CatEdfCategProp> findByNombreContainingIgnoreCase(String nombre, Pageable pageable);

    /**
     * Busca categoría por nombre exacto
     */
    Optional<CatEdfCategProp> findByNombreIgnoreCase(String nombre);
}
