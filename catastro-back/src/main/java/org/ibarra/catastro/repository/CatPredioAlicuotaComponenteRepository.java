package org.ibarra.catastro.repository;

import org.ibarra.catastro.entity.CatPredioAlicuotaComponente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CatPredioAlicuotaComponenteRepository extends JpaRepository<CatPredioAlicuotaComponente, Long> {

    List<CatPredioAlicuotaComponente> findByPredio_Id(Long predioId);
}
