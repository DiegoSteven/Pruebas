/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.origami.sgm.bpm.managedbeans.catastro;

import com.origami.common.lazy.LazyModel;
import com.origami.common.util.JsfUtil;
import com.origami.session.UserSession;
import com.origami.sgm.entities.Mercado;
import com.origami.sgm.entities.TarifasArriendo;
import com.origami.sgm.services.ejbs.arriendo.MercadoService;
import com.origami.sgm.services.ejbs.arriendo.TarifaArriendoService;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.primefaces.PrimeFaces;

/**
 *
 * @author ORIGAMI
 */
@Named(value = "TarifasArriendoMB")
@ViewScoped
public class TarifasArriendoMB implements Serializable {
    
    @Inject
    private UserSession userSession;
    @Inject
    private TarifaArriendoService tarifasArriendoService;
    @Inject
    private MercadoService mercadoService;
    
    private TarifasArriendo tarifasArriendo;
    private Boolean ver;
    private int codigoAccion;
    private Short periodoSeleccionado;
    private List<Mercado> mercados;
    
    private LazyModel<TarifasArriendo> tarifasArriendoLazyModel;
    
    @PostConstruct
    public void initialize() {
        this.tarifasArriendo = new TarifasArriendo();
        this.tarifasArriendoLazyModel = new LazyModel<>(TarifasArriendo.class);
        this.tarifasArriendoLazyModel.getSorteds().put("codigo", "ASC");
        this.tarifasArriendoLazyModel.getFilterss().put("estado", true);
        this.mercados = mercadoService.getMercadosActivos();
    }
    
    public void form(TarifasArriendo tarifasArriendo, Boolean accion) {
        this.ver = accion;
        this.tarifasArriendo = new TarifasArriendo();
//        this.partidas = new ArrayList<>();
        if (tarifasArriendo != null) {
            this.tarifasArriendo = tarifasArriendo;
        }
        PrimeFaces.current().executeScript("PF('tarifasArriendoDlg').show()");
        PrimeFaces.current().ajax().update("formTarifasArriendo");
    }
    
    public void saveEdit() {
        boolean edit = tarifasArriendo.getId() != null;
        if (edit) {
            tarifasArriendo.setFechaModificacion(new Date());
            tarifasArriendo.setUsuarioModificacion(userSession.getNameUser());
            edit(tarifasArriendo);
        } else {
            tarifasArriendo.setFechaCreacion(new Date());
            tarifasArriendo.setEstado(Boolean.TRUE);
            tarifasArriendo.setUsuarioCreacion(userSession.getNameUser());
            tarifasArriendo = tarifasArriendoService.create(tarifasArriendo);
        }
        PrimeFaces.current().executeScript("PF('tarifasArriendoDlg').hide()");
        PrimeFaces.current().ajax().update("tarifasArriendoTable");
        JsfUtil.addSuccessMessage("Tarifa de Arrendamiento ", (edit ? "Editado" : " Registrado") + " con éxito.");
    }
    
    public void delete(TarifasArriendo tarifasArriendo) {
//        if (tarifasArriendoService.findRelacionados(tarifasArriendo)) {
//            JsfUtil.addWarningMessage("AVISO!!!", "No se puede eliminar porque tiene relaciones con los locales");
//        }
        tarifasArriendo.setEstado(Boolean.FALSE);
        edit(tarifasArriendo);
        JsfUtil.addSuccessMessage("Arrendamiento", "Eliminada con éxito");
    }
    
    public void edit(TarifasArriendo tarifasArriendo) {
        tarifasArriendo.setFechaModificacion(new Date());
        tarifasArriendo.setUsuarioModificacion(userSession.getNameUser());
        tarifasArriendoService.edit(tarifasArriendo);
    }
    
    public void openDlgActualizar() {
//        this.listaPeriodo = periodoService.findByNamedQuery("MasterCatalogo.findByCatalogoAndTipo", new Object[]{"tipo_cuenta", "CC"});
//        if (listaPeriodo != null) {
//            int indice = listaPeriodo.size();
//            if (!listaPeriodo.isEmpty() && indice == 1) {
//                periodoSeleccionado = listaPeriodo.get(0).getAnio();
//            } else {
//                periodoSeleccionado = listaPeriodo.get(indice - 1).getAnio();
//            }
//        } else {
//            this.periodoSeleccionado = opcionBusqueda.getAnio();
//        }
        PrimeFaces.current().ajax().update("listPeriodos");
        PrimeFaces.current().executeScript("PF('actualizarDlg').show()");
    }
    
    public void closeDlgActualizar() {
        if (periodoSeleccionado == 0) {
            JsfUtil.addWarningMessage("AVISO!!!", "Debe seleccionar un período");
            return;
        }
        List<TarifasArriendo> temp = tarifasArriendoService.getTarifasList();
//        for (TarifasArriendo index : temp) {
//            index.setCuentaCobro(getCuenta(index.getCuentaCobro()));
//            index.setCuentaBanco(getCuenta(index.getCuentaBanco()));
//            index.setCuentaIngreso(getCuenta(index.getCuentaIngreso()));
//            index.setCuentaIvaIngreso(getCuenta(index.getCuentaIvaIngreso()));
//            index.setCuentaIvaEgreso(getCuenta(index.getCuentaIvaEgreso()));
//            index.setItemPresupuesto(presupuestoService.findPresupuestoByCodigoAndPerido(index.getItemPresupuesto().getPartida(), periodoSeleccionado));
//            tarifasArriendoService.edit(index);
//        }
        PrimeFaces.current().ajax().update("cuentasPresupuestarioTable");
        PrimeFaces.current().executeScript("PF('actualizarDlg').hide()");
        JsfUtil.addSuccessMessage("INFO!!!", "Se actualizaron los registros de las tarifas de arriendo");
    }

//    private ContCuentas getCuenta(ContCuentas cuenta) {
//        if (cuenta != null) {
//            return null;
////            return cuentaContableService.findCuentaContableByCodigoAndPerido(cuenta.getCodigo(), periodoSeleccionado);
//        } else {
//            return null;
//        }
//    }
    public TarifasArriendo getTarifasArriendo() {
        return tarifasArriendo;
    }
    
    public void setTarifasArriendo(TarifasArriendo tarifasArriendo) {
        this.tarifasArriendo = tarifasArriendo;
    }
    
    public Boolean getVer() {
        return ver;
    }
    
    public void setVer(Boolean ver) {
        this.ver = ver;
    }

//    public List<CatalogoItem> getCanonArrendamientoList() {
//        return canonArrendamientoList;
//    }
//
//    public void setCanonArrendamientoList(List<CatalogoItem> canonArrendamientoList) {
//        this.canonArrendamientoList = canonArrendamientoList;
//    }
    public LazyModel<TarifasArriendo> getTarifasArriendoLazyModel() {
        return tarifasArriendoLazyModel;
    }
    
    public void setTarifasArriendoLazyModel(LazyModel<TarifasArriendo> tarifasArriendoLazyModel) {
        this.tarifasArriendoLazyModel = tarifasArriendoLazyModel;
    }

//    public OpcionBusqueda getOpcionBusqueda() {
//        return opcionBusqueda;
//    }
//
//    public void setOpcionBusqueda(OpcionBusqueda opcionBusqueda) {
//        this.opcionBusqueda = opcionBusqueda;
//    }
//    public ContCuentas getCuentaContableSeleccionado() {
//        return cuentaContableSeleccionado;
//    }
//
//    public void setCuentaContableSeleccionado(ContCuentas cuentaContableSeleccionado) {
//        this.cuentaContableSeleccionado = cuentaContableSeleccionado;
//    }
//    public LazyModel<ContCuentas> getCuentaContableLazyModel() {
//        return cuentaContableLazyModel;
//    }
//
//    public void setCuentaContableLazyModel(LazyModel<ContCuentas> cuentaContableLazyModel) {
//        this.cuentaContableLazyModel = cuentaContableLazyModel;
//    }
//    public List<Presupuesto> getPartidas() {
//        return partidas;
//    }
//    public void setPartidas(List<Presupuesto> partidas) {
//        this.partidas = partidas;
//    }
    public Short getPeriodoSeleccionado() {
        return periodoSeleccionado;
    }
    
    public void setPeriodoSeleccionado(Short periodoSeleccionado) {
        this.periodoSeleccionado = periodoSeleccionado;
    }

//    public List<MasterCatalogo> getListaPeriodo() {
//        return listaPeriodo;
//    }
//
//    public void setListaPeriodo(List<MasterCatalogo> listaPeriodo) {
//        this.listaPeriodo = listaPeriodo;
//    }
//    public List<CatalogoItem> getCategorias() {
//        return categorias;F
//    }
//
//    public void setCategorias(List<CatalogoItem> categorias) {
//        this.categorias = categorias;
//    }
    public List<Mercado> getMercados() {
        return mercados;
    }
    
    public void setMercados(List<Mercado> mercados) {
        this.mercados = mercados;
    }
}
