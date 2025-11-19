package org.ibarra.catastro.repository;

import org.ibarra.catastro.entity.CatPredioClasificRural;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CatPredioClasificRuralRepository extends JpaRepository<CatPredioClasificRural, Long> {

    List<CatPredioClasificRural> findByPredio_IdAndEstado(Long predioId, String estado);
}
