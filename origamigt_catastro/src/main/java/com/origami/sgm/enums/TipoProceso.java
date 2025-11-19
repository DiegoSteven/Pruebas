/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.enums;

/**
 * @author dfcalderio
 */
public enum TipoProceso {

    /**
     *
     */
    CREAR_PREDIO(1, "CREAR PREDIO NUEVO"),

    /**
     *
     */
    FUSIONAR_PREDIOS(2, "FUSIONAR PREDIOS"),

    /**
     *
     */
    DIVIDIR_PREDIO(3, "DIVIDIR PREDIO"),

    /**
     *
     */
    ACTUALIZAR_DATOS(4, "ACTUALIZAR DATOS"),

    /**
     *
     */
    ACTUALIZAR_CONSTRUCCION(5, "ACTUALIZAR CONSTRUCCION"),

    /**
     *
     */
    ELIMINAR_PREDIO(4, "ELIMINAR PREDIO"),

    /**
     *
     */
    ACTIALIZAR_AREAS_LINDEROS(6, "ACTUALIZAR AREAS Y LINDEROS");

    private final int code;
    private final String descripcion;

    private TipoProceso(int codigo, String descripcion) {
        this.code = codigo;
        this.descripcion = descripcion;
    }

    /**
     * @return
     */
    public int getCode() {
        return code;
    }

    /**
     * @return
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * @param code
     * @return
     */
    public TipoProceso byCode(int code) {
        for (TipoProceso value : TipoProceso.values()) {
            if (value.getCode() == code) {
                return value;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return "TipoProceso{" +
                "code=" + code +
                ", descripcion='" + descripcion + '\'' +
                '}';
    }
}
