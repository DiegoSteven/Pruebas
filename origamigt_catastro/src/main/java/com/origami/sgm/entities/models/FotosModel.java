/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities.models;

import com.google.gson.annotations.Expose;
import org.primefaces.model.DefaultStreamedContent;
import org.primefaces.model.StreamedContent;

import java.io.ByteArrayInputStream;
import java.io.Serializable;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Angel Navarro
 */
public class FotosModel implements Serializable {

    private static final Logger LOG = Logger.getLogger(FotosModel.class.getName());

    @Expose
    private String id;
    @Expose
    private String image;

    /**
     *
     * @param foto
     */
    public FotosModel(String foto) {
        this.id = foto;
    }

    /**
     *
     * @return
     */
    public String getId() {
        return id;
    }

    /**
     *
     * @param id
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     *
     * @return
     */
    public String getImage() {
        return image;
    }

    /**
     *
     * @param image
     */
    public void setImage(String image) {
        this.image = image;
    }

    /**
     *
     * @return
     */
    public byte[] getImageFromBase64() {
        try {
            if (image == null) {
                return null;
            }
            return jakarta.xml.bind.DatatypeConverter.parseBase64Binary(image);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Error al obtener image con id " + id, e);
            return null;
        }
    }

    /**
     *
     * @return
     */
    public StreamedContent getImageStreamed() {
        if (image != null) {
            return DefaultStreamedContent.builder().contentType("image/jpg").name(id)
                    .stream(() -> new ByteArrayInputStream(getImageFromBase64())).build();
        } else {
            System.out.println("Image null");
            return null;
        }
    }

    @Override
    public String toString() {
        return "com.origami.sgm.entities.models.FotosModel [" + id + "]";
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof String) {
            return this.id != null && this.id.equals(obj);
        }
        if (!(obj instanceof FotosModel)) {
            return false;
        }
        FotosModel other = (FotosModel) obj;
        return !((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id)));
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 23 * hash + Objects.hashCode(this.id);
        return hash;
    }

}
