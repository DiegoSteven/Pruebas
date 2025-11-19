package org.ibarra.catastro.repository;

import org.ibarra.catastro.entity.CatEscritura;
import org.ibarra.catastro.entity.CatPredioPropietario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CatPredioPropietarioRepository extends JpaRepository<CatPredioPropietario, Long> {

    List<CatPredioPropietario> findByPredio_IdAndEstado(Long predioId, String estado);
}
