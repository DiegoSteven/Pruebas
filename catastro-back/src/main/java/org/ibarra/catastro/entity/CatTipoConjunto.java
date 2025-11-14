/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity;

import com.google.gson.annotations.Expose;
import com.origami.annotations.Report;
import com.origami.annotations.ReportField;
import jakarta.persistence.*;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;

/**
 * @author AngelNavarro
 */
@Report(description = "Espacio Urbano / Rural", isCatatalog = true, showTree = false)
@Entity
@Table(name = "cat_tipo_conjunto", schema = EsquemaConfig.APP1)

public class CatTipoConjunto implements Serializable {

    private static final long serialVersionUID = 8799656478674716638L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id", nullable = false)
    @Expose
    private Long id;
    @ReportField(description = "Nombre")
    @Column(name = "nombre", nullable = false, length = 80)
    @Expose
    private String nombre;
    @Column(name = "estado")
    private Boolean estado = true;

    /**
     *
     */
    public CatTipoConjunto() {
    }

    /**
     * @param id
     */
    public CatTipoConjunto(Long id) {
        this.id = id;
    }

    /**
     * @param id
     * @param nombre
     */
    public CatTipoConjunto(Long id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    /**
     * @return
     */
    public Long getId() {
        return id;
    }

    /**
     * @param id
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * @return
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * @param nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * @return
     */
    public Boolean getEstado() {
        return estado;
    }

    /**
     * @param estado
     */
    public void setEstado(Boolean estado) {
        this.estado = estado;
    }


    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        //  : Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CatTipoConjunto)) {
            return false;
        }
        CatTipoConjunto other = (CatTipoConjunto) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "CatTipoConjunto[ id=" + id + " ]";
    }

}
