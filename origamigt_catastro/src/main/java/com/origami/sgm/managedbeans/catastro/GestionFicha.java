/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.managedbeans.catastro;

import com.origami.catastro.services.impl.ServiceDataBaseIb;
import com.origami.common.util.JsfUtil;
import com.origami.common.util.Utils;
import com.origami.app.config.SisVars;
import com.origami.session.ServletSession;
import com.origami.session.UserSession;
import com.origami.sgm.entities.AclUser;
import com.origami.sgm.entities.CatCiudadela;
import com.origami.sgm.entities.CatParroquia;
import com.origami.sgm.entities.CatPredio;
import com.origami.sgm.entities.CatPredioS4;
import com.origami.sgm.entities.CatPropiedadItem;
import com.origami.sgm.entities.CatTipoConjunto;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import com.origami.catastro.extras.geotx.model.PredioAllService;
import com.origami.entitymanager.Entitymanager;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

/**
 *
 * @author ANGEL NAVARRO
 */
@Named
@ViewScoped
public class GestionFicha implements Serializable {

    private static final Logger LOG = Logger.getLogger(GestionFicha.class.getName());

    private CatPredio predio;
    @Inject
    private UserSession sess;
    @Inject
    private ServletSession ss;
    @jakarta.inject.Inject
    protected CatastroServices catast;
    @Inject
    protected Entitymanager em;
    @Inject
    protected ServiceDataBaseIb dataBaseIb;

    @PostConstruct
    protected void load() {
        predio = new CatPredio();
        if (SisVars.PROVINCIA != null) {
            predio.setProvincia(SisVars.PROVINCIA);
        }
        if (SisVars.CANTON != null) {
            predio.setCanton(SisVars.CANTON);
        }
        predio.setBloque(Short.valueOf("0"));
        predio.setUnidad(Short.valueOf("0"));
        predio.setPiso(Short.valueOf("0"));
    }

    public void registrar() {
        if (estaDibujado()) {
            if (predio.getTipoConjunto() == null || predio.getCiudadela() == null) {
                JsfUtil.addInformationMessage("Datos Invalidos", "Los datos marcados como (*) son Obligatorios");
                JsfUtil.update("frmMain");
                return;
            } else {
                if (predio.getProvincia() > 0 && predio.getCanton() > 0 && predio.getParroquia() > 0
                        && predio.getZona() > 0 && predio.getSector() > 0 && predio.getMz() > 0
                        && predio.getSolar() > 0) {
                    predio.setUsuarioCreador(new AclUser(sess.getUserId()));
                    predio.setInstCreacion(new Date());
                    predio.setEstado("A");
                    predio.setLote(predio.getSolar());
                    predio.setMzdiv(Short.valueOf("0"));
                    predio.setPropiedadHorizontal(false);
                    this.setNamePredioByCiudadela();
                    if (catast.existePredio(predio) == true) {
                        predio = new CatPredio();
                        JsfUtil.addInformationMessage("Predio ya ha sido anteriormente registrado", "");
                        JsfUtil.update("frmMain");
                        return;
                    }
                    CatPredio p = new CatPredio();
                    p = predio;
                    CatPredioS4 s4 = p.getCatPredioS4();
                    predio = this.registrarPredio();
                    if (predio != null && predio.getId() != null) {
                        if (predio.getNumPredio() != null || predio.getNumPredio().compareTo(BigInteger.ZERO) <= 0) {
                            this.predio = catast.generarNumPredio(predio);
                            if (s4 != null) {
                                s4.setPredio(predio);
                                em.persist(s4);
                            }
                        }
                        JsfUtil.addInformationMessage("Nota!", "Matricula Inmobiliaria registrada satisfactoriamente ");
                        JsfUtil.executeJS("PF('dlgMatricula').show()");
                    } else {
                        predio = p;
                        JsfUtil.update("frmMain");
                    }
                } else {
                    JsfUtil.addInformationMessage("Datos Invalidos", "Los datos marcados como (*) son Obligatorios");
                }
            }
        } else {
            JsfUtil.addInformationMessage("No dibujado !", " predio no se ecuentra dibujado.");
        }
    }

    public boolean estaDibujado() {
        String clave = Utils.claveCatastral(predio);
        predio.setClaveCat(clave);
        System.out.println("Clave predio dibujado: " + clave);
        PredioAllService geoPredio = dataBaseIb.getDatosGraficosPredio(predio, Arrays.asList("predio"));
        if (geoPredio != null) {
            this.predio.setAreaSolar(geoPredio.getArea());
            if (this.predio.getCatPredioS4() == null) {
                this.predio.setCatPredioS4(new CatPredioS4());
            }
            this.predio.getCatPredioS4().setFrente1(geoPredio.getFrente());
            return true;
        }

        return false;
    }

    public void continuar() {
        if (predio.getId() != null) {
            ss.instanciarParametros();
            ss.agregarParametro("idPredio", predio.getId());
            ss.agregarParametro("edit", true);
            ss.agregarParametro("numPredio", predio.getNumPredio());
            JsfUtil.redirectFacesNewTab("/faces/vistaprocesos/catastro/fichaPredial/fichaPredial.xhtml");
            predio = new CatPredio();
        } else {
            JsfUtil.addErrorMessage("Advertencia!", "El predio no registra ninguna matricula inmobiliaria, revise que los datos ingresados sean correctos");
        }
    }

    public void setNamePredioByCiudadela() {
        if (predio.getNombreEdificio() == null) {
            if (predio.getCiudadela() != null) {
                if (predio.getCiudadela().getNombre() != null) {
                    predio.setNombreEdificio(predio.getCiudadela().getNombre());
                }
            }
        } else {
            if (predio.getNombreEdificio().equals("")) {
                if (predio.getCiudadela() != null) {
                    if (predio.getCiudadela().getNombre() != null) {
                        predio.setNombreEdificio(predio.getCiudadela().getNombre());
                    }
                }
            }
        }

    }

    public CatPredio registrarPredio() {
        CatPredio pred = null;
        try {
            if (predio != null) {
                if (predio.getCiudadela() != null && predio.getTipoConjunto() != null) {
                    try {
                        predio.setClaveCat(Utils.claveCatastral(predio));
                        if (predio.getPredialant() == null) {
                            predio.setPredialant(predio.getClaveCat());
                        }
                    } catch (Exception e) {
                        System.out.println("Ocurrio un error al generar la clave catastral");
                    }
                    pred = catast.guardarPredio(predio);
                    if (pred != null) {
                        JsfUtil.addInformationMessage("Nota!", "Datos prediales actualizados satisfactoriamente");
                    } else {
                        JsfUtil.addWarningMessage("Advertencia!", "Ha ocurrido un error al actualizar la informacion predial, verifique que los campos esten ingresados correctamente");
                    }
                } else {
                    JsfUtil.addWarningMessage("Advertencia!", "El tipo de conjunto, la ciudadela y el subsector son obligatorios");
                }

            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
        return pred;
    }

    public List<CatParroquia> getParroquias() {
        return catast.getProrroquias(null);
    }

    public List<CatPropiedadItem> getTiposPropiedad() {
        return em.findAllEntCopy(CatPropiedadItem.class);
    }

    public List<CatTipoConjunto> getTiposConjunto() {
        return em.findAllEntCopy(CatTipoConjunto.class);
    }

    public List<CatCiudadela> getCiudadelas() {
        try {
            if (predio != null) {
                return catast.getCiudadelasByTipoConjunto(this.predio.getTipoConjunto());
            } else {
                return catast.getCiudadelasByTipoConjunto(null);
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "getCiudadelas", e);
        }
        return null;
    }

    public CatPredio getPredio() {
        return predio;
    }

    public void setPredio(CatPredio predio) {
        this.predio = predio;
    }

}
