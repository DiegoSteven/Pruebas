/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.modulo.catastro.beans;

import com.modulo.catastro.entities.CtlgItem;
import com.modulo.catastro.services.interfaces.RestService;
import com.modulo.catastro.utils.SisVars;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * @author Anyelo
 * Migrado para usar endpoints REST en lugar de Entitymanager
 */
@Named
@ApplicationScoped
public class AppSimpleList implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    protected RestService restService;

    /**
     * Obtiene items de un catálogo por nombre usando endpoints REST
     * Solo retorna items del catálogo especificado (filtrado correctamente)
     *
     * @param nameCatalogo Nombre del catálogo (ej: "cliente.estado_civil", "cliente.identificacion")
     * @return Lista de items del catálogo especificado, ordenados por orden
     */
    public List<CtlgItem> findCatalogoItem(String nameCatalogo) {
        if (nameCatalogo == null || nameCatalogo.trim().isEmpty()) {
            return new ArrayList<>();
        }
        try {
            String baseUrl = SisVars.ws;
            if (!baseUrl.endsWith("/")) {
                baseUrl += "/";
            }
            // Usar el endpoint que filtra por nombre de catálogo
            String url = baseUrl + "catalogos/nombre/" + java.net.URLEncoder.encode(nameCatalogo.trim(), "UTF-8") + "/items";
            List<CtlgItem> items = restService.methodListGET(url, CtlgItem[].class);
            return items != null ? items : new ArrayList<>();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    /**
     * Buscar un item específico por nombre de catálogo y nombre de item
     * TODO: Migrar a REST cuando sea necesario
     */
    public CtlgItem findCatalogoItem(String nameCatalogo, String nombreItem) {
        // Por ahora, buscar en la lista completa del catálogo
        List<CtlgItem> items = findCatalogoItem(nameCatalogo);
        if (items != null && nombreItem != null) {
            for (CtlgItem item : items) {
                if (nombreItem.equals(item.getValor()) || nombreItem.equals(item.getCodename())) {
                    return item;
                }
            }
        }
        return null;
    }

    /**
     * Buscar items hijos de un item padre
     * TODO: Migrar a REST cuando sea necesario
     */
    public List<CtlgItem> findItemPadre(CtlgItem padre) {
        if (padre == null || padre.getId() == null) {
            return new ArrayList<>();
        }
        try {
            String baseUrl = SisVars.ws;
            if (!baseUrl.endsWith("/")) {
                baseUrl += "/";
            }
            String url = baseUrl + "catalogos/items/" + padre.getId() + "/hijos";
            List<CtlgItem> items = restService.methodListGET(url, CtlgItem[].class);
            return items != null ? items : new ArrayList<>();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}
