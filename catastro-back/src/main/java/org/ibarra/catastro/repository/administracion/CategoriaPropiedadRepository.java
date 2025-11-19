package org.ibarra.catastro.repository.administracion;


import org.ibarra.catastro.entity.CatEdfProp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigInteger;
import java.util.List;

/**
 * Repositorio para CatEdfProp (Propiedades de Categorías de Construcción)
 * Migrado desde: CatEdfCategoriaMant.java - manager.persist/delete de propiedades
 */
@Repository
public interface CategoriaPropiedadRepository extends JpaRepository<CatEdfProp, Long> {

    /**
     * Busca propiedades por categoría ordenadas por orden
     * Migrado de: CatEdfCategoriaMant - relación catEdfPropCollection
     */
    @Query("SELECT p FROM CatEdfProp p WHERE p.categoria.id = :categoriaId ORDER BY p.orden ASC")
    List<CatEdfProp> findByCategoriaIdOrderByOrdenAsc(@Param("categoriaId") Long categoriaId);

    /**
     * Cuenta propiedades por categoría
     */
    long countByCategoriaId(Long categoriaId);
}

