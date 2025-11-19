package org.ibarra.catastro.repository;

import org.ibarra.catastro.entity.CatPredioCultivo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CatPredioCultivoRepository extends JpaRepository<CatPredioCultivo, Long> {

    List<CatPredioCultivo> findByPredio_IdAndEstado(Long predioId, String estado);
}
