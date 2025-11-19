/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.services.ejbs;

import com.modulo.catastro.beans.AppSimpleList;
import com.modulo.catastro.entities.*;
import com.modulo.catastro.models.BusquedaModel;
import com.origami.catastro.extras.entities.ibarra.EjeComercial;
import com.origami.entitymanager.Entitymanager;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import jakarta.ejb.Singleton;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.math.BigInteger;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Ejb para realizar consulta solo a los diferentes catalogos o lista que sean
 * de uso frecuente.
 *
 * @author Angel Navarro
 */
@Named
@Singleton

@ApplicationScoped
public class ServiceLists {

    private static final Logger LOG = Logger.getLogger(ServiceLists.class.getName());

    @Inject
    private Entitymanager manager;
    @Inject
    private CatastroServices catas;
    @Inject
    private AppSimpleList appSimpleList;

    //**********************************//
    //********Listas de Catastro********//
    //**********************************//

    /**
     * @return
     */
    public List<CatCiudadela> getCiudadelas() {
        return manager.findAllObjectOrder(CatCiudadela.class, new String[]{"nombre"}, Boolean.TRUE);
    }

    /**
     *
     * @return Retorna todos los FnExoneracionClase sin proxis
     */
    /**
     * Si el prefijo es nulo devualve todos los RenTipoValor
     *
     * @param argumento
     * @return
     */
    public List<CtlgItem> getListado(String argumento) {
        if (argumento == null) {
            return null;
        }
        return appSimpleList.findCatalogoItem(argumento);
    }

    /**
     * Si el argumento es nulo devualve todos los RenTipoValor
     *
     * @param argumento
     * @return
     */
    public List<CtlgItem> getCtlgItem(String argumento) {
        if (argumento == null) {
            return null;
        }
        return appSimpleList.findCatalogoItem(argumento);
    }

    /**
     * @param padre
     * @return
     */
    public List<CtlgItem> getListado(CtlgItem padre) {
        if (padre == null) {
            return null;
        }
        List<CtlgItem> items = appSimpleList.findItemPadre(padre);
        return items;
    }

    /**
     * @return
     */
    public List<CatCanton> getCantones() {
        return manager.findAllEntCopy(CatCanton.class);
    }

    /**
     * @return
     */
    public List<CatProvincia> getProvincias() {
        return manager.findAllEntCopy(CatProvincia.class);
    }

    /**
     * @param codnac
     * @return
     */
    public CatProvincia obtenerCatProvinciaxCodNac(Integer codnac) {
        if (codnac == null) {
            return null;
        }
        // "SELECT i1 FROM CatProvincia i1 WHERE i1.codNac=:codNac"
        BusquedaModel model = BusquedaModel.builder("CatCanton")
                .where("codNac", codnac)
                .build();
        return (CatProvincia) manager.findModel(CatProvincia.class, model);
    }

    /**
     * @param codnac
     * @return
     */
    public CatCanton obtenerCatCatonxCodNac(String codnac) {
        // "SELECT i1 FROM CatCaton i1 WHERE i1.codNac=:codNac"
        BusquedaModel model = BusquedaModel.builder("CatCaton")
                .where("codNac", codnac)
                .build();
        CatCanton canton = (CatCanton) manager.findModel(CatCanton.class, model);
        return canton;
    }

    /**
     * @param prov
     * @return
     */
    public List<CatCanton> getCantones(CatProvincia prov) {
        if (prov == null) {
            /*return getCantones();*/
            return null;
        } else {
            Map<String, Object> mp = new HashMap<>();
            mp.put("idProvincia.id", prov.getId());
            return manager.findObjectByParameterList(CatCanton.class, mp);
        }

    }

    public List<CatParroquia> getParroquias(CatCanton canton) {
        if (canton == null) {
            return null;
        } else {
            Map<String, Object> mp = new HashMap<>();
            mp.put("idCanton.id", canton.getId());
            return manager.findObjectByParameterList(CatParroquia.class, mp);
        }
    }

    /**
     * @return
     */
    public List<CatTipoConjunto> getTiposConjunto() {
        return manager.findAllEntCopy(CatTipoConjunto.class);
    }

    public List<CatTiposDominio> getTiposDominio() {
        return manager.findAllEntCopy(CatTiposDominio.class);
    }

    /**
     * @param tipoConjunto
     * @return
     */
    public List<CatCiudadela> getCiudadelaTipo(CatTipoConjunto tipoConjunto) {
        try {
            if (tipoConjunto != null) {
                return catas.getCiudadelasByTipoConjunto(tipoConjunto);
            } else {
                return catas.getCiudadelasByTipoConjunto(null);
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "getCiudadelas", e);
        }
        return null;
    }

    /**
     * @return
     */
    public List<EjeComercial> getCatalogoEjes() {
        return this.manager.findObjectByParameterOrderList(EjeComercial.class, null, new String[]{"codigo"}, Boolean.TRUE);
    }

    /**
     * @param padre
     * @param orden
     * @return
     */
    public CtlgItem getItemByPadre(BigInteger padre, Integer orden) {
        Map<String, Object> map = new HashMap<>();
        map.put("padre", padre);
        map.put("orden", orden);
        return manager.findObjectByParameter(CtlgItem.class, map);
    }

    /**
     * @param prediobloquerevestpiso
     * @param orden
     * @return
     */
    public CtlgItem getItemByCatalagoOrder(String prediobloquerevestpiso, Integer orden) {
        try {
            Map<String, Object> paramt = new HashMap<>();
            paramt.put("orden", orden);
            paramt.put("catalogo.nombre", prediobloquerevestpiso);
            return this.manager.findObjectByParameter(CtlgItem.class, paramt);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
        return null;
    }

    /**
     * Trae el listadao de item que tenga el catalogo.
     *
     * @param argumento Nombre del catalogo.
     * @return
     */
    public CtlgCatalogo getCatalogoNombre(String argumento) {
        Map<String, Object> paramt = new HashMap<>();
        paramt.put("nombre", argumento);
        return this.manager.findObjectByParameter(CtlgCatalogo.class, paramt);
    }

    /**
     * Obtiene todos los Departamentos que contenga la tabla GeDepartamento.
     *
     * @return Lista de GeDepartamento.
     */
    public List<GeDepartamento> getDepartamentos() {
        BusquedaModel model = new BusquedaModel();
        model.setEntity("GeDepartamento");
        model.setUnicoResultado(false);
        model.addSort("nombre", "ASC");
        return manager.findAll(model,  GeDepartamento[].class);
    }

    /**
     * @param paramt
     * @return
     */
    public CatEnte getCatEnteByParemt(Map paramt) {
        return (CatEnte) manager.findObjectByParameter(CatEnte.class, paramt);
    }

}
