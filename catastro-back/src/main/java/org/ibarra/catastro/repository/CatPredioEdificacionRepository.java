package org.ibarra.catastro.repository;

import org.ibarra.catastro.entity.CatPredioEdificacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CatPredioEdificacionRepository extends JpaRepository<CatPredioEdificacion, Long> {

    List<CatPredioEdificacion> findByPredio_IdAndEstado(Long predioId, String estado);
}
