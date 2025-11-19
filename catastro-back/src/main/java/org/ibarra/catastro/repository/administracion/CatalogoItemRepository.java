package org.ibarra.catastro.repository.administracion;

import org.ibarra.catastro.entity.CtlgItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigInteger;
import java.util.List;

@Repository
public interface CatalogoItemRepository extends JpaRepository<CtlgItem, Long> {

    List<CtlgItem> findByCatalogoIdOrderByOrdenAsc(Long catalogoId);

    List<CtlgItem> findByPadreOrderByOrdenAsc(BigInteger padre);

    @Query("SELECT MAX(i.orden) FROM CtlgItem i WHERE i.catalogo.id = :catalogoId")
    Integer findMaxOrdenByCatalogo(@Param("catalogoId") Long catalogoId);

    @Query("SELECT i FROM CtlgItem i WHERE i.catalogo.nombre = :nombreCatalogo ORDER BY i.orden ASC")
    List<CtlgItem> findByCatalogoNombreOrderByOrdenAsc(@Param("nombreCatalogo") String nombreCatalogo);
}
