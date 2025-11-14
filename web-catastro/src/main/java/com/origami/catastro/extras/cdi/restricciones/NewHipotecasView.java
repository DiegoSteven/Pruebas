/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.cdi.restricciones;

import com.modulo.catastro.entities.CatPredio;
import com.modulo.catastro.entities.CtlgItem;
import com.modulo.catastro.entities.FinanPrestamoPredio;
import com.modulo.catastro.entities.models.TasaAmortizacion;
import com.modulo.catastro.session.UserSession;
import com.modulo.catastro.utils.JsfUtil;
import com.modulo.catastro.utils.Utils;
import com.origami.catastro.extras.entities.ibarra.FinanPrestamo;
import com.origami.catastro.extras.entities.ibarra.FinanSaldoPrestamo;
import com.origami.catastro.services.impl.ServiceDataBaseIb;
import com.origami.sgm.lazymodels.CatPredioLazy;
import com.origami.sgm.lazymodels.CatPredioPropietarioLazy;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author TIC
 */
@Named
@ViewScoped
public class NewHipotecasView implements Serializable {

    private static final Logger LOG = Logger.getLogger(MantRestriccionPredio.class.getName());

    @Inject
    private ServiceDataBaseIb service;
    @Inject
    private CatastroServices catastroServices;
    @Inject
    private UserSession usuario;

    private FinanPrestamoPredio hipoteca;
    private CatPredio predio;
    private Long idPredio;
    private Long codigoPrestamo;
    private Boolean ver;
    private List<FinanPrestamo> finanPrestamo;
    private List<CtlgItem> modalidadCredito;
    private CatPredioLazy predioLazy;
    private List<FinanSaldoPrestamo> finanSaldoPrestamo;
    private List<TasaAmortizacion> tasaAmortizacions;
    private Boolean estado;
    private CatPredioPropietarioLazy propietarioLazy;

    /**
     * Cuando es un metodo llamado por el evento preRenderView, se tiene que
     * verificar que sea diferente de AjaxRequest
     */
    public void initView() {
        if (!JsfUtil.isAjaxRequest()) {
            if (codigoPrestamo == null) {
                hipoteca = new FinanPrestamoPredio();
                predio = new CatPredio();
                estado = true;
            } else {
                //predio=catastroServices.getPredioId(idPredio);
                hipoteca = service.getHipotecaPredioPorCodigoPrestamo(codigoPrestamo);
                if (this.hipoteca.getPredio() != null) {
                    this.predio = this.hipoteca.getPredio();
                } else {
                    predio = new CatPredio();
                }
                estado = false;
            }
            finanPrestamo = (List<FinanPrestamo>) Utils.cloneClass(service.getFinanPrestamos());
            modalidadCredito = catastroServices.getItemsByCatalogo("predio.modalidad_prestamo");
            this.buscarPredio();
        }
    }

    public void generarAmortizacion() {
        System.out.println("Generando Amortizacion CodigoP " + hipoteca.getCodigoPrestamo());
        try {
            tasaAmortizacions = service.getAmortizacion(hipoteca.getCodigoPrestamo());
            JsfUtil.addInformationMessage("Tasa Amortización", "Tasa Amortización generada con exito");
        } catch (Exception e) {
            JsfUtil.addErrorMessage("Tasa Amortización", "Ocurrion un error al generar la tasa de amorticización: " + e.getMessage());
            LOG.log(Level.SEVERE, "", e);
        }
    }

    public void seleccionarPredio(CatPredio predio) {
        try {
            this.predio = predio;
            this.hipoteca.setPredio(predio);
            JsfUtil.addInformationMessage("Clave Encontrada", predio.getClaveCat());
            JsfUtil.update("frmRestriccion");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Buscar Predio", e);
        }
    }

    public void buscarPredio() {
        try {
            predioLazy = new CatPredioLazy("A");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Buscar Predio", e);
        }
    }

    public void guardar() {
        if (hipoteca == null) {
            JsfUtil.addErrorMessage("Error", "Hubo un error al procesar el registro.");
            return;
        }

        if (predio == null) {
            JsfUtil.addErrorMessage("Error", "Debe ingresar la Clave Catastral del predio o Hacer clic en el boton buscar.");
            return;
        }
//        if (predio.getId() == null) {
//            JsfUtil.messageError(null, "Error", "Debe ingresar la Clave Catastral del predio o Hacer clic en el boton buscar.");
//            return;
//        }
        try {
            hipoteca.setPredio(predio);

            hipoteca = service.saveUpdateHipotecaPredio(hipoteca);
            System.out.println("Codigo Prestamos: " + codigoPrestamo);
            try {
                service.guardarAmortizacion(hipoteca.getCodigoPrestamo().intValue());
                JsfUtil.addInformationMessage("Tasa Amortización", "Tasa Amortización generada con exito");
            } catch (Exception e) {
                JsfUtil.addErrorMessage("Tasa Amortización", "Ocurrion un error al generar la tasa de amorticización: " + e.getMessage());
                LOG.log(Level.SEVERE, "", e);
            }

            System.out.println("Guardado" + hipoteca.getCodigoPrestamo());
//
            JsfUtil.closeDialog(hipoteca);
            JsfUtil.addInformationMessage("Registro de Hipoteca realizado", hipoteca.getCodigoPrestamo().toString());
        } catch (Exception e) {
            JsfUtil.addErrorMessage("Error", e.getMessage());
            LOG.log(Level.SEVERE, "Guarda Restriccion", e);
        }
    }

    public void buscarPorCedula() {
        propietarioLazy = new CatPredioPropietarioLazy();
        JsfUtil.update("formPropietario");
        JsfUtil.executeJS("PF('dlgPropietarios').show();");
    }

    /**
     * Cerrar dialog framework
     */
    public void cerrar() {
        JsfUtil.closeDialog(null);
    }

    public FinanPrestamoPredio getHipoteca() {
        return hipoteca;
    }

    public void setHipoteca(FinanPrestamoPredio hipoteca) {
        this.hipoteca = hipoteca;
    }

    public CatPredio getPredio() {
        return predio;
    }

    public void setPredio(CatPredio predio) {
        this.predio = predio;
    }

    public Long getIdPredio() {
        return idPredio;
    }

    public void setIdPredio(Long idPredio) {
        this.idPredio = idPredio;
    }

    public Boolean getVer() {
        return ver;
    }

    public void setVer(Boolean ver) {
        this.ver = ver;
    }

    public CatPredioPropietarioLazy getPropietarioLazy() {
        return propietarioLazy;
    }

    public void setPropietarioLazy(CatPredioPropietarioLazy propietarioLazy) {
        this.propietarioLazy = propietarioLazy;
    }

    public List<FinanPrestamo> getFinanPrestamo() {
        return finanPrestamo;
    }

    public void setFinanPrestamo(List<FinanPrestamo> finanPrestamo) {
        this.finanPrestamo = finanPrestamo;
    }

    public List<CtlgItem> getModalidadCredito() {
        return modalidadCredito;
    }

    public void setModalidadCredito(List<CtlgItem> modalidadCredito) {
        this.modalidadCredito = modalidadCredito;
    }

    public CatPredioLazy getPredioLazy() {
        return predioLazy;
    }

    public void setPredioLazy(CatPredioLazy predioLazy) {
        this.predioLazy = predioLazy;
    }

    public Long getCodigoPrestamo() {
        return codigoPrestamo;
    }

    public void setCodigoPrestamo(Long codigoPrestamo) {
        this.codigoPrestamo = codigoPrestamo;
    }

    public List<FinanSaldoPrestamo> getFinanSaldoPrestamo() {
        return finanSaldoPrestamo;
    }

    public void setFinanSaldoPrestamo(List<FinanSaldoPrestamo> finanSaldoPrestamo) {
        this.finanSaldoPrestamo = finanSaldoPrestamo;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    public List<TasaAmortizacion> getTasaAmortizacions() {
        return tasaAmortizacions;
    }

    public void setTasaAmortizacions(List<TasaAmortizacion> tasaAmortizacions) {
        this.tasaAmortizacions = tasaAmortizacions;
    }

    public UserSession getUsuario() {
        return usuario;
    }

    public void setUsuario(UserSession usuario) {
        this.usuario = usuario;
    }

}
