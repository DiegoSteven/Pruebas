package com.origami.sgm.managedbeans.component;

import com.origami.common.util.JsfUtil;
import com.origami.session.ServletSession;
import com.origami.session.UserSession;
import com.origami.sgm.database.Querys;
import com.origami.sgm.entities.CatPredio;
import com.origami.sgm.entities.CatPredioObraInterna;
import com.origami.sgm.entities.CtlgItem;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import com.origami.catastro.extras.geotx.model.CtObrasInternasModel;
import com.origami.entitymanager.Entitymanager;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

/**
 *
 * @author AngelNavarro
 */
@Named
@ViewScoped
public class ObrasInternas implements Serializable {

    private static final Logger LOG = Logger.getLogger(ObrasInternas.class.getName());
    private Boolean nuevo;
    private CatPredioObraInterna obrInterna;
    private CtObrasInternasModel geoObraInterna;
    private String idCatPredioObraInterna;
    private String idPredio;
    private String esNuevo;
    private String ver;
    private Boolean esVer;

    private List<CtlgItem> materiales;

    @jakarta.inject.Inject
    private CatastroServices ejb;
    @Inject
    private UserSession us;
    @Inject
    private ServletSession ss;
    @jakarta.inject.Inject
    private Entitymanager manager;
    private String keyGeoObra = "geoObraInter";

    /**
     *
     */
    public void initView() {
        try {
            if (!JsfUtil.isAjaxRequest()) {
                nuevo = Boolean.valueOf(esNuevo);
                esVer = Boolean.valueOf(ver);
                if (nuevo) {
                    if (idPredio == null) {
                        return;
                    }
                    obrInterna = new CatPredioObraInterna();
                    obrInterna.setPredio(new CatPredio(Long.valueOf(idPredio)));
                    obrInterna.setUsuario(us.getName_user());
                    obrInterna.setEstado("A");
                    geoObraInterna = (CtObrasInternasModel) ss.getParametro(keyGeoObra);
                    if (geoObraInterna != null) {
                        obrInterna.setArea(geoObraInterna.getArea());
                        if (geoObraInterna.getCantidad() != null) {
                            obrInterna.setCantidad(new BigDecimal(geoObraInterna.getCantidad() + ""));
                        }
                        if (geoObraInterna.getTipoObra() != null) {
                            obrInterna.setTipo(ejb.getItemByCatalagoOrder("predio_obra_internas", BigInteger.valueOf(geoObraInterna.getTipoObra())));
                        }
                        if (geoObraInterna.getEdad() != null) {
                            obrInterna.setEdad(ejb.getItemByCatalagoOrder("edad.bloque", BigInteger.valueOf(geoObraInterna.getEdad())));
                        }
                        if (geoObraInterna.getEstadoConservacion() != null) {
                            obrInterna.setConservacion(ejb.getItemByCatalagoOrder("estado.conservacion", BigInteger.valueOf(geoObraInterna.getEstadoConservacion())));
                        }
//                        this.calcularAvaluo();
                    }
                } else {
                    if (idCatPredioObraInterna == null) {
                        return;
                    }
                    if (Long.valueOf(idCatPredioObraInterna) > 0l) {
                        obrInterna = ejb.getPredioObraInternaById(Long.valueOf(idCatPredioObraInterna));
                    } else {
                        obrInterna = (CatPredioObraInterna) JsfUtil.getSessionBean("obraInterna");
                        JsfUtil.setSessionBean("obraInterna", null);
                        if (obrInterna == null) {
                            return;
                        }
                    }

                }
            }
        } catch (Exception ne) {
            LOG.log(Level.SEVERE, null, ne);
        }
    }

    /**
     *
     * @param prot
     */
    public void referenciarMaterial(CtlgItem prot) {
        if (obrInterna.getTipo() != null) {
            System.out.println(obrInterna.getTipo());
        }
        if (prot != null) {
            materiales = manager.findAllEntCopy(Querys.getCtlgItemByParent, new String[]{"padre"}, new Object[]{prot.getId()});
        } else {
            JsfUtil.addWarningMessage("Advertencia!", "Elija el tipo de prototipo arquitectonico");
        }
    }

    private Boolean validarCampos() {
//        En caso de necesitar controlar el material de las obras internas
//        if (obrInterna.getMaterial() == null) {
//             JsfUtil.addErrorMessage("Error", "Debe seleccionar el material de la obra interna");
//             return false;
//        }
        if (obrInterna.getConservacion() == null) {
            JsfUtil.addErrorMessage("Error", "Debe seleccionar el estado de conservación");
            return false;
        }
        return true;
    }

    /**
     *
     */
    public void agregarObraInterna() {
        try {
            if (obrInterna == null) {
                JsfUtil.addErrorMessage("Error", "No se encontro registro a guardar");
                return;
            }
            if (!validarCampos()) {
                return;
            }
            obrInterna.setFecha(new Date());
            JsfUtil.closeDialog(ejb.guardarObraInterna(obrInterna, us.getName_user()));
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    /**
     *
     */
    public void modificarObraInterna() {
        try {
            if (obrInterna == null) {
                JsfUtil.addErrorMessage("Error", "No se encontro registro a actualizar");
                return;
            }
            if (!validarCampos()) {
                return;
            }
            obrInterna.setModificado(us.getName_user());
            obrInterna = ejb.guardarObraInterna(obrInterna, us.getName_user());
            JsfUtil.closeDialog(obrInterna);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    /**
     * Realiza el calculo del avaluo de la obra complementaria. que es el
     * producto de area*cantidad*factor_material
     */
    public void calcularAvaluo() {
        // Validadmos que el area no sea nula
        if (obrInterna.getArea() == null) {
            JsfUtil.addErrorMessage("Error", "Debe Ingresar el Area");
            return;
        }
        // valodamos que el area sea mayor a cero
        if (obrInterna.getArea().compareTo(BigDecimal.ZERO) <= 0) {
            JsfUtil.addErrorMessage("Error", "Debe Ingresar el Area");
            return;
        }
        // Validadmos que la cantidad no sea nula
        if (obrInterna.getCantidad() == null) {
            JsfUtil.addErrorMessage("Error", "Debe Ingresar la Cantidad");
            return;
        }
        // Validadmos que la cantidad sea mayor a cero
        if (obrInterna.getCantidad().compareTo(BigDecimal.ZERO) <= 0) {
            JsfUtil.addErrorMessage("Error", "Debe Ingresar la Cantidad");
            return;
        }
        //Validadmos que el material se haya seleccionado
        if (obrInterna.getMaterial() == null) {
            JsfUtil.addErrorMessage("Error", "Debe Seleccionar el Material");
            return;
        }
        // Validamos que e lmaterial tenga factor ingresado
        if (obrInterna.getMaterial().getFactor() == null) {
            JsfUtil.addErrorMessage("Error", "El Material " + obrInterna.getMaterial().getValor() + " no tiene factor.");
            return;
        }

        BigDecimal multiply = obrInterna.getArea().multiply(obrInterna.getCantidad()).multiply(obrInterna.getMaterial().getFactor());
        obrInterna.setAvaluo(multiply);
    }

    /**
     *
     * @return
     */
    public Boolean getNuevo() {
        return nuevo;
    }

    /**
     *
     * @param nuevo
     */
    public void setNuevo(Boolean nuevo) {
        this.nuevo = nuevo;
    }

    /**
     *
     * @return
     */
    public CatPredioObraInterna getObrInterna() {
        return obrInterna;
    }

    /**
     *
     * @param obrInterna
     */
    public void setObrInterna(CatPredioObraInterna obrInterna) {
        this.obrInterna = obrInterna;
    }

    /**
     *
     * @return
     */
    public String getIdCatPredioObraInterna() {
        return idCatPredioObraInterna;
    }

    /**
     *
     * @param idCatPredioObraInterna
     */
    public void setIdCatPredioObraInterna(String idCatPredioObraInterna) {
        this.idCatPredioObraInterna = idCatPredioObraInterna;
    }

    /**
     *
     * @return
     */
    public String getIdPredio() {
        return idPredio;
    }

    /**
     *
     * @param idPredio
     */
    public void setIdPredio(String idPredio) {
        this.idPredio = idPredio;
    }

    /**
     *
     * @return
     */
    public String getEsNuevo() {
        return esNuevo;
    }

    /**
     *
     * @param esNuevo
     */
    public void setEsNuevo(String esNuevo) {
        this.esNuevo = esNuevo;
    }

    /**
     *
     * @return
     */
    public CatastroServices getEjb() {
        return ejb;
    }

    /**
     *
     * @param ejb
     */
    public void setEjb(CatastroServices ejb) {
        this.ejb = ejb;
    }

    /**
     *
     * @return
     */
    public UserSession getUs() {
        return us;
    }

    /**
     *
     * @param us
     */
    public void setUs(UserSession us) {
        this.us = us;
    }

    /**
     *
     * @return
     */
    public List<CtlgItem> getMateriales() {
        return materiales;
    }

    /**
     *
     * @param materiales
     */
    public void setMateriales(List<CtlgItem> materiales) {
        this.materiales = materiales;
    }

    /**
     *
     * @return
     */
    public String getVer() {
        return ver;
    }

    /**
     *
     * @param ver
     */
    public void setVer(String ver) {
        this.ver = ver;
    }

    /**
     *
     * @return
     */
    public Boolean getEsVer() {
        return esVer;
    }

    /**
     *
     * @param esVer
     */
    public void setEsVer(Boolean esVer) {
        this.esVer = esVer;
    }

    public CtObrasInternasModel getGeoObraInterna() {
        return geoObraInterna;
    }

    public void setGeoObraInterna(CtObrasInternasModel geoObraInterna) {
        this.geoObraInterna = geoObraInterna;
    }

}
