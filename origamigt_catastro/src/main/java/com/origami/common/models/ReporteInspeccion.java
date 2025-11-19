/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package com.origami.common.models;

import java.util.List;
import org.primefaces.barcelona.domain.Document;

/**
 *
 * @author AngelNavarro-Org
 */
public class ReporteInspeccion {

    private Document noEdifi;
    private Document noPisos;
    private Document estCons;
    private Document edadCon;
    private Document valEdif;
    private Document areaEdif;
    private List<Document> props;

    public ReporteInspeccion() {
    }

    public Document getNoEdifi() {
        return noEdifi;
    }

    public void setNoEdifi(Document noEdifi) {
        this.noEdifi = noEdifi;
    }

    public Document getNoPisos() {
        return noPisos;
    }

    public void setNoPisos(Document noPisos) {
        this.noPisos = noPisos;
    }

    public Document getEstCons() {
        return estCons;
    }

    public void setEstCons(Document estCons) {
        this.estCons = estCons;
    }

    public Document getEdadCon() {
        return edadCon;
    }

    public void setEdadCon(Document edadCon) {
        this.edadCon = edadCon;
    }

    public Document getValEdif() {
        return valEdif;
    }

    public void setValEdif(Document valEdif) {
        this.valEdif = valEdif;
    }

    public List<Document> getProps() {
        return props;
    }

    public void setProps(List<Document> props) {
        this.props = props;
    }

    public Document getAreaEdif() {
        return areaEdif;
    }

    public void setAreaEdif(Document areaEdif) {
        this.areaEdif = areaEdif;
    }

    @Override
    public String toString() {
        return "ReporteInspeccion{" + "noEdifi=" + noEdifi + ", noPisos=" + noPisos + ", estCons=" + estCons + ", edadCon=" + edadCon + ", valEdif=" + valEdif + ", props=" + props + '}';
    }

}
