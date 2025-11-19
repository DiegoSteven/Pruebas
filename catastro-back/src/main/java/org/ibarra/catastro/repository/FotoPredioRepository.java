package org.ibarra.catastro.repository;

import org.ibarra.catastro.entity.FotoPredio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FotoPredioRepository extends JpaRepository<FotoPredio, Long> {

    List<FotoPredio> findByIdPredioOrCodPredioAndSisEnabled(Long idPredio, Long codPredio, Boolean sisEnabled);
}
