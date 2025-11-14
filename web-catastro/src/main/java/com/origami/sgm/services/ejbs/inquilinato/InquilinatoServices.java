/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.origami.sgm.services.ejbs.inquilinato;

import com.modulo.catastro.entities.CatPredio;
import com.modulo.catastro.entities.CatalogoItemInquilinato;
import com.modulo.catastro.entities.InquilinatoCabecera;
import com.modulo.catastro.entities.InquilinatoDetalle;
import com.modulo.catastro.models.BusquedaModel;
import com.modulo.catastro.services.AbstractService;
import com.origami.catastro.extras.entities.ibarra.CiuCiudadano;
import com.origami.entitymanager.Entitymanager;
import jakarta.inject.Inject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @author ORIGAMIEC
 */
@jakarta.ejb.Stateless
@jakarta.enterprise.context.Dependent
public class InquilinatoServices extends AbstractService<InquilinatoCabecera> {

    private static final long serialVersionUID = 1L;

    public InquilinatoServices() {
        super(InquilinatoCabecera.class);
    }

    @Inject
    private Entitymanager entitymanager;

    public Integer generarEmisionInquilinato(InquilinatoCabecera inquilinatoCabecera, String usuario) {
        Integer resultado = -1;
        try {
//            resultado = (Integer) em.createNativeQuery("select * from sgm_app.sp_emision_inquilinato_solicitud_avaluos(?1,?2)").setParameter(1, inquilinatoCabecera.getId().intValue()).setParameter(2, usuario).getSingleResult();
            System.out.println("RESULTADO: " + resultado);
        } catch (Exception ex) {
            System.out.println("ERROR AL GENERAR LA EMISION: " + ex.getMessage());
            resultado = -1;
        }
        return resultado;
    }

    public List<InquilinatoDetalle> listaInquilinosActivos() {
        List<InquilinatoDetalle> inquilinos = new ArrayList<>();
        try {
//            inquilinos = em.createQuery("select a from InquilinatoDetalle as a where a.estado=true ").setMaxResults(10).getResultList();
            BusquedaModel model = BusquedaModel.builder("InquilinatoDetalle")
                    .where("estado", true)
                    .build();
            inquilinos = entitymanager.findAll(model, InquilinatoDetalle[].class);
//            System.out.println("inquilinos: " + inquilinos);
        } catch (Exception ex) {
            inquilinos = new ArrayList<>();
        }
        return inquilinos;
    }

    public List<String> nombresInquilinos() {
        List<String> nombresInquilinos = new ArrayList<>();
        try {
//            nombresInquilinos = em.createQuery("select a.nombreInquilino from InquilinatoDetalle as a where a.estado=true GROUP BY a.nombreInquilino").getResultList();
        } catch (Exception ex) {
            nombresInquilinos = new ArrayList<>();
            System.out.println("ERROR : " + ex);
        }
        return nombresInquilinos;
    }

    public List<String> nombresPropietarios() {
        List<String> propietarios = new ArrayList<>();
        try {
//            propietarios = em.createQuery("select a.extras.nombresCompletos from CatPredioPropietario as a where a.estado='A' ").getResultList();
        } catch (Exception ex) {
            propietarios = new ArrayList<>();
            System.out.println("ERROR : " + ex);
        }
        return propietarios;
    }

    public CiuCiudadano buscarCiudadano(String cedula) {
        List<CiuCiudadano> ciudadanos = new ArrayList<>();
        CiuCiudadano ciu = new CiuCiudadano();
        try {
//            ciudadanos = em.createQuery("select a from CiuCiudadano as a where a.ciuCedRuc like ?1 and a.ciuEstado='A'").setParameter(1, cedula).getResultList();
            BusquedaModel model = BusquedaModel.builder("CiuCiudadano")
                    .where("ciuCedRuc", new BusquedaModel.WhereCondition("like", Arrays.asList(cedula)))
                    .where("ciuEstado", "A")
                    .build();
            ciudadanos = entitymanager.findAll(model, CiuCiudadano[].class);

            if (!ciudadanos.isEmpty()) {
                ciu = ciudadanos.get(0);
            } else {
                ciu = null;
            }
        } catch (Exception ex) {
            ciu = null;
            System.out.println("ERROR : " + ex);
        }
        return ciu;
    }

    public List<InquilinatoDetalle> buscarInquilinoCriterio(String campoBuscar, int criterio) {
        List<InquilinatoDetalle> inquilinos = new ArrayList<>();
        try {
            //trae todo
            /*if (criterio == 0) {
                inquilinos = em.createQuery("select a from InquilinatoDetalle as a where a.estado=true").setMaxResults(50).getResultList();
            }
            //nombre
            if (criterio == 1) {
                inquilinos = em.createQuery("select a from InquilinatoDetalle as a where a.nombreInquilino like ?1 and a.estado=true").setParameter(1, campoBuscar).getResultList();
            }
            //cedula
            if (criterio == 2) {
                inquilinos = em.createQuery("select a from InquilinatoDetalle as a where a.cedulaInquilino like ?1 and a.estado=true").setParameter(1, campoBuscar).getResultList();
            }
            //clave
            if (criterio == 3) {
                inquilinos = em.createQuery("select a from InquilinatoDetalle as a where a.inquilinatoCabecera.predio.claveCat like ?1 and a.estado=true").setParameter(1, campoBuscar).getResultList();
            }
//nombre propietario
            if (criterio == 4) {
                List<InquilinatoDetalle> inqui = new ArrayList<>();
                List<CatPredioPropietario> propietarios = new ArrayList<>();
                propietarios = em.createQuery("select a from CatPredioPropietario as a where a.extras.nombresCompletos like ?1 and a.estado='A' and a.predio.estado='A'").setParameter(1, campoBuscar).getResultList();
                System.out.println("SIZE: NOMBRE " + propietarios);
                if (!propietarios.isEmpty()) {
                    for (CatPredioPropietario p : propietarios) {
                        inqui = em.createQuery("select a from InquilinatoDetalle as a where a.inquilinatoCabecera.predio = ?1").setParameter(1, p.getPredio()).getResultList();
                        inquilinos.addAll(inqui);
                    }
                    System.out.println("IF:");
                } else {
                    System.out.println("ELSE:");
                    inquilinos = new ArrayList<>();
                }
                System.out.println("inquilinos: " + inquilinos.size());
            }

//cedula propietario
            if (criterio == 5) {
                List<InquilinatoDetalle> inqui = new ArrayList<>();
                List<CatPredioPropietario> propietarios = new ArrayList<>();
                propietarios = em.createQuery("select a from CatPredioPropietario as a where a.ciuCedRuc = ?1 and a.estado='A' and a.predio.estado='A'").setParameter(1, campoBuscar).getResultList();
                System.out.println("SIZE: CEDULA" + propietarios);
                if (!propietarios.isEmpty()) {
                    for (CatPredioPropietario p : propietarios) {
                        inqui = em.createQuery("select a from InquilinatoDetalle as a where a.inquilinatoCabecera.predio = ?1").setParameter(1, p.getPredio()).getResultList();
                        inquilinos.addAll(inqui);
                    }
                } else {
                    inquilinos = new ArrayList<>();
                }
            }
            if (criterio == 6) {
                if (campoBuscar == null) {
                    inquilinos = em.createQuery("select a from InquilinatoDetalle as a where a.estado=true").setParameter(1, campoBuscar).getResultList();
                } else {
                    inquilinos = em.createQuery("select a from InquilinatoDetalle as a where a.inquilinatoCabecera.predio.tipoPredio like ?1 and a.estado=true").setParameter(1, campoBuscar).getResultList();
                }
            }*/
        } catch (Exception ex) {
            inquilinos = new ArrayList<>();
            System.out.println("ERROR : " + ex);
        }
        return inquilinos;

    }

    public CatPredio buscarClaveCatastral(String claveBuscar) {
        CatPredio p = new CatPredio();
        try {
//            List<CatPredio> predios = em.createQuery("select a from CatPredio as a where a.claveCat like ?1 and a.estado ='A'").setParameter(1, claveBuscar).getResultList();
            BusquedaModel model = BusquedaModel.builder("CatalogoItemInquilinato")
                    .where("claveCat", new BusquedaModel.WhereCondition("like", Arrays.asList("%" + claveBuscar + "%")))
                    .where("estado", "A")
                    .pageSize(50)
                    .build();
            List<CatPredio> predios = entitymanager.findAll(model, CatPredio[].class);
            if (!predios.isEmpty()) {
                p = predios.get(0);
            } else {
                p = null;
            }
        } catch (Exception ex) {
            System.out.println("ERROR : " + ex);
        }
        return p;
    }

    public List<CatalogoItemInquilinato> traerCatalogoCategorias(String catalogo) {
        List<CatalogoItemInquilinato> catalogoItem = new ArrayList<>();
        try {
//            catalogoItem = em.createQuery("select a from CatalogoItemInquilinato as a where a.catalogo.codigo like ?1 and a.estado = true").setParameter(1, catalogo).getResultList();
            BusquedaModel model = BusquedaModel.builder("CatalogoItemInquilinato")
                    .where("catalogo.codigo", new BusquedaModel.WhereCondition("like", Arrays.asList("%" + catalogo + "%")))
                    .where("estado", true)
                    .pageSize(50)
                    .build();
            catalogoItem = entitymanager.findAll(model, CatalogoItemInquilinato[].class);
        } catch (Exception ex) {
            System.out.println("ERROR : " + ex);
        }
        return catalogoItem;
    }

    public List<InquilinatoDetalle> listaInquilinosActivosPredio(CatPredio predio) {
        List<InquilinatoDetalle> inquilinos = new ArrayList<>();
        try {
//            inquilinos = em.createQuery("select a from InquilinatoDetalle as a where a.estado=true and a.inquilinatoCabecera.predio =?1 ").setParameter(1, predio).setMaxResults(50).getResultList();
            BusquedaModel model = BusquedaModel.builder("InquilinatoDetalle")
                    .where("inquilinatoCabecera.predio.id", predio.getId())
                    .where("estado", true)
                    .pageSize(50)
                    .build();
            inquilinos = entitymanager.findAll(model, InquilinatoDetalle[].class);
//            System.out.println("inquilinos: " + inquilinos);
        } catch (Exception ex) {
            inquilinos = new ArrayList<>();
        }
        return inquilinos;
    }
}
