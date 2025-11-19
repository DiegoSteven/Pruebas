package org.ibarra.catastro.repository;

import org.ibarra.catastro.entity.configuracion.Persona;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonaRepository extends JpaRepository<Persona, Long> {


}
