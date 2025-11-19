package org.ibarra.catastro.repository;

import org.ibarra.catastro.entity.CatPredioLinderos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CatPredioLinderosRepository extends JpaRepository<CatPredioLinderos, Long> {

    List<CatPredioLinderos> findByPredio_IdAndEstado(Long predioId, String estado);
}
