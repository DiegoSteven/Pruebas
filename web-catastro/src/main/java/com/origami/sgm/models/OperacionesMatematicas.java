/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.models;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;

/**
 * Modelo de datos para realizar operaciones matematicas, va acumulando los
 * valores dependiendo de la operacion que se le indique y con el metodo
 * getValor() obtiene el resultado que la operacion de los valores acumulados
 *
 * @author AngelNavarro
 */
public class OperacionesMatematicas implements Serializable {

    private static final long serialVersionUID = 1L;
    private String operador = "M";
    private BigDecimal valorMul;
    private BigDecimal valorDiv;
    private BigDecimal valorSum;
    private BigDecimal valorRes;

    public OperacionesMatematicas(BigDecimal valor, String operador) {
        this.operador = operador;
        valorMul = BigDecimal.ZERO;
        valorDiv = BigDecimal.ZERO;
        valorSum = BigDecimal.ZERO;
        valorRes = BigDecimal.ZERO;
        add(valor, operador);
    }

    /**
     * Acumula el valor ingresado dependiendo de la operacion que se le indique
     *
     * @param valor    Valor a agregar
     * @param operador 'S' para Suma, 'R' para resta, 'M' para multiplicacion,
     *                 'D' para division
     * @return Operacion de
     */
    public BigDecimal add(BigDecimal valor, String operador) {
        switch (operador) {
            case "M":
                if (valorMul.doubleValue() == 0) {
                    valorMul = valor;
                } else {
                    valorMul = valorMul.multiply(valor, MathContext.DECIMAL32);
                }
                break;
            case "D":
                if (valorDiv.doubleValue() == 0) {
                    valorDiv = valor;
                } else {
                    valorDiv = valorDiv.divide(valor, MathContext.DECIMAL32);
                }
                break;
            case "R":
                valorRes = valorRes.add(valor, MathContext.DECIMAL32);
                break;
            default:
                valorSum = valorSum.add(valor, MathContext.DECIMAL32);
                break;
        }
        return getValor();
    }

    public BigDecimal getValor() {
        if (valorMul.doubleValue() == 0) {
            return valorDiv.add(valorSum).subtract(valorRes).setScale(5, RoundingMode.HALF_UP);
        }
        if (valorDiv.doubleValue() == 0) {
            return valorMul.add(valorSum).subtract(valorRes).setScale(5, RoundingMode.HALF_UP);
        }
        return ((valorMul.divide(valorDiv, MathContext.DECIMAL32)).add(valorSum)).subtract(valorRes).setScale(5, RoundingMode.HALF_UP);
    }

    @Override
    public String toString() {
        return "OperacionesMatematicas{" + "operador=" + operador + ", valorMul=" + valorMul + ", valorDiv=" + valorDiv + ", valorSum=" + valorSum + ", valorRes=" + valorRes + '}';
    }

}
