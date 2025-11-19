package org.ibarra.catastro.repository.administracion;

import org.ibarra.catastro.entity.ibarra.CiuCiudadano;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface CiudadanoRepository extends JpaRepository<CiuCiudadano, String>, JpaSpecificationExecutor<CiuCiudadano> {

    /**
     * Buscar ciudadano por cédula/RUC exacto
     */
    CiuCiudadano findByCiuCedRuc(String ciuCedRuc);
}



