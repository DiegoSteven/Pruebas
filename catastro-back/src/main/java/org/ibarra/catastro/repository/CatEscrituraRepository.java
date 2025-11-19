package org.ibarra.catastro.repository;

import org.ibarra.catastro.entity.CatEscritura;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CatEscrituraRepository extends JpaRepository<CatEscritura, Long> {

    List<CatEscritura> findByPredio_IdAndEstado(Long predioId, String estado);
}
