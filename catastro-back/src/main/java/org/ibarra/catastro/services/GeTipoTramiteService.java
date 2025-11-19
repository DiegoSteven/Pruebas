package org.ibarra.catastro.services;

import org.ibarra.catastro.entity.GeTipoTramite;
import org.ibarra.catastro.repository.GeTipoTramiteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GeTipoTramiteService {

    @Autowired
    private GeTipoTramiteRepository repository;

    public List<GeTipoTramite> findAll() {
        return repository.findAll();
    }
}