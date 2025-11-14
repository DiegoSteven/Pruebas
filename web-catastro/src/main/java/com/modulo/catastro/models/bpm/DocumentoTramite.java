/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.modulo.catastro.models.bpm;

import org.primefaces.model.file.UploadedFile;

/**
 * @author Administrator
 */
public class DocumentoTramite {

    private Long id;
    private HistoricoTramite tramite;
    private TipoTramiteRequisito requisito;
    private String descripcion;
    private String referenciaDoc;
    private String claseName;
    private String idReferencia;
    private UploadedFile file;
    private Boolean eliminar;

    public DocumentoTramite() {

    }

    public DocumentoTramite(TipoTramiteRequisito requisito) {
        this.requisito = requisito;
    }

    public DocumentoTramite(String claseName, String idReferencia) {
        this.claseName = claseName;
        this.idReferencia = idReferencia;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TipoTramiteRequisito getRequisito() {
        return requisito;
    }

    public void setRequisito(TipoTramiteRequisito requisito) {
        this.requisito = requisito;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getReferenciaDoc() {
        return referenciaDoc;
    }

    public void setReferenciaDoc(String referenciaDoc) {
        this.referenciaDoc = referenciaDoc;
    }

    public String getClaseName() {
        return claseName;
    }

    public void setClaseName(String claseName) {
        this.claseName = claseName;
    }

    public String getIdReferencia() {
        return idReferencia;
    }

    public void setIdReferencia(String idReferencia) {
        this.idReferencia = idReferencia;
    }

    public UploadedFile getFile() {
        return file;
    }

    public void setFile(UploadedFile file) {
        this.file = file;
    }

    public HistoricoTramite getTramite() {
        return tramite;
    }

    public void setTramite(HistoricoTramite tramite) {
        this.tramite = tramite;
    }

    public Boolean getEliminar() {
        return eliminar;
    }

    public void setEliminar(Boolean eliminar) {
        this.eliminar = eliminar;
    }

    @Override
    public String toString() {
        return "DocumentoTramite{" + "id=" + id + ", requisito=" + requisito + ", descripcion=" + descripcion + ", referenciaDoc=" + referenciaDoc + ", claseName=" + claseName + ", idReferencia=" + idReferencia + ", file=" + file + '}';
    }

}
