package org.ibarra.catastro.repository.administracion;

import org.ibarra.catastro.entity.configuracion.Persona;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CatalogoRepository extends JpaRepository<Persona, Long> {
}
