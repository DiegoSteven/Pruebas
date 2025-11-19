/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.origami.sgm.services.ejbs.inquilinato;

import com.origami.app.config.CONFIG;
import com.origami.common.service.AbstractService;
import com.origami.sgm.entities.CatPredioEdificacion;
import com.origami.sgm.entities.CatPredioPropietario;
import com.origami.sgm.entities.CtlgItem;
import com.origami.sgm.entities.InquilinatoDetalle;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ORIGAMIEC
 */
@jakarta.ejb.Stateless
@jakarta.enterprise.context.Dependent
public class InquilinatoDetalleService extends AbstractService<InquilinatoDetalle> {

    private static final long serialVersionUID = 1L;

    @PersistenceContext(unitName = CONFIG.PERSISTENCE_UNIT)
    private EntityManager em;

    public InquilinatoDetalleService() {
        super(InquilinatoDetalle.class);
    }

    

    public List<InquilinatoDetalle> inquilinatosPredios(String clave) {
        List<InquilinatoDetalle> inquilinatos = new ArrayList<>();
        try {
            inquilinatos = em.createQuery("select a from InquilinatoDetalle as a where a.inquilinatoCabecera.predio.claveCat = ?1 and a.inquilinatoCabecera.estado=true").setParameter(1, clave).getResultList();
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
            edif = em.createQuery("select a from CatPredioEdificacion as a where a.id = ?1").setParameter(1, id).getResultList();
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
            propietarios = em.createQuery("select a from CatPredioPropietario as a where a.ciuCedRuc = ?1 and a.predio.estado ='A' and a.estado='A' ").setParameter(1, identificacion).getResultList();
        } catch (Exception ex) {
            System.out.println("Error: " + ex);
        }
        return propietarios;
    }

    public List<CatPredioPropietario> listaPropietariosNombre(String names) {
        List<CatPredioPropietario> propietarios = new ArrayList<>();
        try {
            propietarios = em.createQuery("select a from CatPredioPropietario as a where a.extras.nombresCompletos like ?1 and a.predio.estado='A' and a.estado='A'").setParameter(1, names).getResultList();
        } catch (Exception ex) {
            System.out.println("Error: " + ex);
        }
        return propietarios;
    }

    public List<CtlgItem> cargarNivels(CatPredioEdificacion edificacion) {
        List<CtlgItem> niveles = new ArrayList<>();
        try {
            niveles = em.createQuery("select a.nivel from CatEdificacionPisosDet as a where a.edificacion = ?1 ").setParameter(1, edificacion).getResultList();
        } catch (Exception ex) {
            System.out.println("Error: " + ex);
        }
        return niveles;
    }

    public CtlgItem cargarNivel(Long id) {
        List<CtlgItem> niveles = new ArrayList<>();
        CtlgItem n = new CtlgItem();
        try {
            niveles = em.createQuery("select a from CtlgItem as a where a.id = ?1 ").setParameter(1, id).getResultList();
            if (!niveles.isEmpty()) {
                n = niveles.get(0);
            } else {
                n = null;
            }
        } catch (Exception ex) {
            System.out.println("Error: " + ex);
        }
        return n;
    }
}
