/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.origami.sgm.services.ejbs.inquilinato;

import com.modulo.catastro.entities.CatPredioEdificacion;
import com.modulo.catastro.entities.CatPredioPropietario;
import com.modulo.catastro.entities.CtlgItem;
import com.modulo.catastro.entities.InquilinatoDetalle;
import com.modulo.catastro.models.BusquedaModel;
import com.modulo.catastro.services.AbstractService;
import com.origami.entitymanager.Entitymanager;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import jakarta.inject.Inject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @author ORIGAMIEC
 */
@jakarta.ejb.Stateless
@jakarta.enterprise.context.Dependent
public class InquilinatoDetalleService extends AbstractService<InquilinatoDetalle> {

    private static final long serialVersionUID = 1L;

    @Inject
    private Entitymanager manager;
    @Inject
    private CatastroServices catastroServices;

    public InquilinatoDetalleService() {
        super(InquilinatoDetalle.class);
    }


    public List<InquilinatoDetalle> inquilinatosPredios(String clave) {
        List<InquilinatoDetalle> inquilinatos = new ArrayList<>();
        try {
//            inquilinatos = em.createQuery("select a from InquilinatoDetalle as a where a.inquilinatoCabecera.predio.claveCat = ?1 and a.inquilinatoCabecera.estado=true").setParameter(1, clave).getResultList();
            BusquedaModel model = BusquedaModel.builder("CatCanton")
                    .where("inquilinatoCabecera.predio.claveCat", clave)
                    .where("inquilinatoCabecera.estado", true)
                    .build();
            inquilinatos = findAll(model);

            if (inquilinatos.isEmpty()) {
                inquilinatos = new ArrayList<>();
            }
        } catch (Exception ex) {
            System.out.println("Error: " + ex);
        }
        return inquilinatos;
    }

    public CatPredioEdificacion buscarEdificacion(Long id) {
        List<CatPredioEdificacion> edif = new ArrayList<>();
        CatPredioEdificacion item = new CatPredioEdificacion();
        try {
//            edif = em.createQuery("select a from CatPredioEdificacion as a where a.id = ?1").setParameter(1, id).getResultList();
            edif .add(manager.find(CatPredioEdificacion.class, id));
            if (!edif.isEmpty()) {
                item = edif.get(0);
            } else {
                item = null;
            }
        } catch (Exception ex) {
            System.out.println("Error: " + ex);
        }
        return item;
    }

    public List<CatPredioPropietario> listaPropietarios(String identificacion) {
        List<CatPredioPropietario> propietarios = new ArrayList<>();
        try {
//            propietarios = em.createQuery("select a from CatPredioPropietario as a where a.ciuCedRuc = ?1 and a.predio.estado ='A' and a.estado='A' ").setParameter(1, identificacion).getResultList();
            propietarios = catastroServices.getPropietariosActivos(identificacion);
        } catch (Exception ex) {
            System.out.println("Error: " + ex);
        }
        return propietarios;
    }

    public List<CatPredioPropietario> listaPropietariosNombre(String names) {
        List<CatPredioPropietario> propietarios = new ArrayList<>();
        try {
//            propietarios = em.createQuery("select a from CatPredioPropietario as a where a.extras.nombresCompletos like ?1 and a.predio.estado='A' and a.estado='A'").setParameter(1, names).getResultList();
            BusquedaModel model = BusquedaModel.builder("CatPredioPropietario")
                    .where("extras.nombresCompletos", new BusquedaModel.WhereCondition("like", Arrays.asList("%" + names + "%")))
                    .where("predio.estado", "A")
                    .where("estado", "A")
                    .build();
        } catch (Exception ex) {
            System.out.println("Error: " + ex);
        }
        return propietarios;
    }

    public List<CtlgItem> cargarNivels(CatPredioEdificacion edificacion) {
        List<CtlgItem> niveles = new ArrayList<>();
        try {
//            niveles = em.createQuery("select a.nivel from CatEdificacionPisosDet as a where a.edificacion = ?1 ").setParameter(1, edificacion).getResultList();
            BusquedaModel model = BusquedaModel.builder("CatEdificacionPisosDet")
                    .where("edificacion.id", edificacion.getId())
                    .functions("nivel", "nivel")
                    .build();
            niveles = manager.findAll(model, CtlgItem[].class);

        } catch (Exception ex) {
            System.out.println("Error: " + ex);
        }
        return niveles;
    }

    public CtlgItem cargarNivel(Long id) {
        List<CtlgItem> niveles = new ArrayList<>();
        CtlgItem n = new CtlgItem();
        try {
            // niveles = em.createQuery("select a from CtlgItem as a where a.id = ?1 ").setParameter(1, id).getResultList();
            BusquedaModel bm = BusquedaModel.builder("CtlgItem")
                    .where("id", id)
                    .unicoResultado(true)
                    .build();
            return (CtlgItem) manager.findModel(CtlgItem.class, bm);
        } catch (Exception ex) {
            System.out.println("Error: " + ex);
        }
        return n;
    }
}
