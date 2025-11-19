package org.ibarra.catastro.repository;

import org.ibarra.catastro.dto.catastro.EstadoCount;
import org.ibarra.catastro.entity.CatPredio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface PredioRepository extends JpaRepository<CatPredio, Long> {

    @Query(value = "SELECT a.estado as estado, COUNT(a) as count from CatPredio a group by a.estado order by a.estado")
    List<EstadoCount> conteoEstado();

    @Query(value = "SELECT sum(a.avaluoSolar) FROM CatPredio a WHERE a.estado='A' AND a.propiedadHorizontal=false AND a.fichaMadre=true")
    BigDecimal sumAvaluoTerreno();

    @Query(value = "SELECT sum(a.avaluoConstruccion) FROM CatPredio a WHERE a.estado='A' AND a.propiedadHorizontal=false AND a.fichaMadre=true")
    BigDecimal sumAvaluoConstruccion();

    @Query(value = "SELECT sum(a.avaluoMunicipal) FROM CatPredio a WHERE a.estado='A' AND a.propiedadHorizontal=false AND a.fichaMadre=true")
    BigDecimal sumAvaluoPropiedad();

    @Query(value = "SELECT count(a.id) FROM CatPredio a WHERE a.tipoPredio = :tipoPredio AND a.estado='A'")
    Long counteoTotalTipoPredio(String tipoPredio);

    @Query(value = "SELECT count(a.id) FROM CatPredio a WHERE a.propiedad.nombre like :nombre")
    Long counteoPredioTipoPropiedad(String nombre);

    CatPredio findByPredialant(String predialante);

    CatPredio findByClaveCat(String claveCat);
}
