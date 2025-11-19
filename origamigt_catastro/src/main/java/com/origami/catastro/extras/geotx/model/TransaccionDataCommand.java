/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.geotx.model;

/**
 * Modelo de datos para listar las tareas disponibles en el sistema.
 *
 * @author Dairon Freddy
 */
public class TransaccionDataCommand {

    private String transaccionCode;
    private String tipoTransaccion;
    private String toolTip;
    private boolean requierePredio;
    private boolean requiereLista;

    /**
     *
     */
    public TransaccionDataCommand() {
    }

    /**
     *
     * @param transaccionCode
     * @param tipoTransaccion
     * @param requierePredio
     * @param requiereLista
     */
    public TransaccionDataCommand(String transaccionCode, String tipoTransaccion, boolean requierePredio, boolean requiereLista) {
        this.transaccionCode = transaccionCode;
        this.tipoTransaccion = tipoTransaccion;
        this.requierePredio = requierePredio;
        this.requiereLista = requiereLista;
    }

    /**
     *
     * @param transaccionCode
     * @param tipoTransaccion
     * @param requierePredio
     * @param requiereLista
     * @param toolTip
     */
    public TransaccionDataCommand(String transaccionCode, String tipoTransaccion, boolean requierePredio, boolean requiereLista, String toolTip) {
        this.transaccionCode = transaccionCode;
        this.tipoTransaccion = tipoTransaccion;
        this.requierePredio = requierePredio;
        this.requiereLista = requiereLista;
        this.toolTip = toolTip;
    }

    /**
     *
     * @return
     */
    public String getTransaccionCode() {
        return transaccionCode;
    }

    /**
     *
     * @param transaccionCode
     */
    public void setTransaccionCode(String transaccionCode) {
        this.transaccionCode = transaccionCode;
    }

    /**
     *
     * @return
     */
    public String getTipoTransaccion() {
        return tipoTransaccion;
    }

    /**
     *
     * @param tipoTransaccion
     */
    public void setTipoTransaccion(String tipoTransaccion) {
        this.tipoTransaccion = tipoTransaccion;
    }

    /**
     *
     * @return
     */
    public boolean isRequierePredio() {
        return requierePredio;
    }

    /**
     *
     * @param requierePredio
     */
    public void setRequierePredio(boolean requierePredio) {
        this.requierePredio = requierePredio;
    }

    /**
     *
     * @return
     */
    public boolean isRequiereLista() {
        return requiereLista;
    }

    /**
     *
     * @param requiereLista
     */
    public void setRequiereLista(boolean requiereLista) {
        this.requiereLista = requiereLista;
    }

    /**
     *
     * @return
     */
    public String getToolTip() {
        return toolTip;
    }

    /**
     *
     * @param toolTip
     */
    public void setToolTip(String toolTip) {
        this.toolTip = toolTip;
    }

}
