/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity;

import jakarta.persistence.*;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;

/**
 * @author AngelNavarro
 */
@Entity
@Table(name = "ge_documentos_etiquetas", schema = EsquemaConfig.APP1)

public class GeDocumentosEtiquetas implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "palabra_clave", length = 255)
    private String palabraClave;
    @Column(name = "palabra", length = 255)
    private String palabra;
    @JoinColumn(name = "documento", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private GeDocumentos documento;

    /**
     *
     */
    public GeDocumentosEtiquetas() {
    }

    /**
     * @param id
     */
    public GeDocumentosEtiquetas(Long id) {
        this.id = id;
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
    public String getPalabraClave() {
        return palabraClave;
    }

    /**
     * @param palabraClave
     */
    public void setPalabraClave(String palabraClave) {
        this.palabraClave = palabraClave;
    }

    /**
     * @return
     */
    public String getPalabra() {
        return palabra;
    }

    /**
     * @param palabra
     */
    public void setPalabra(String palabra) {
        this.palabra = palabra;
    }

    /**
     * @return
     */
    public GeDocumentos getDocumento() {
        return documento;
    }

    /**
     * @param documento
     */
    public void setDocumento(GeDocumentos documento) {
        this.documento = documento;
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
        if (!(object instanceof GeDocumentosEtiquetas)) {
            return false;
        }
        GeDocumentosEtiquetas other = (GeDocumentosEtiquetas) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "GeDocumentosEtiquetas[ id=" + id + " ]";
    }

}
