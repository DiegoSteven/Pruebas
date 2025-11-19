package com.origami.sgm.events;

import com.origami.sgm.entities.models.Tipo;
import java.math.BigInteger;
import java.util.Map;

/**
 *
 * @author AngelNavarro
 */
public class AfectacionPost {

    private String codigo;
    private Map<String, Tipo> codigos;
    private String tipo;
    private BigInteger numPredio;

    /**
     *
     * @return
     */
    public String getCodigo() {
        return codigo;
    }

    /**
     *
     * @param codigo
     */
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    /**
     *
     * @return
     */
    public String getTipo() {
        return tipo;
    }

    /**
     *
     * @param tipo
     */
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    /**
     *
     * @return
     */
    public BigInteger getNumPredio() {
        return numPredio;
    }

    /**
     *
     * @param numPredio
     */
    public void setNumPredio(BigInteger numPredio) {
        this.numPredio = numPredio;
    }

    /**
     * El key es la clave catastral y el value es numero de predio(codigo unico)
     *
     * @return Mapa con los codigos y numero de predios generados
     */
    public Map<String, Tipo> getCodigos() {
        return codigos;
    }

    /**
     * El key es la clave catastral y el value es numero de predio(codigo unico)
     *
     * @param codigos Mapa con las clave y el numero de predio en el value
     */
    public void setCodigos(Map<String, Tipo> codigos) {
        this.codigos = codigos;
    }

}
