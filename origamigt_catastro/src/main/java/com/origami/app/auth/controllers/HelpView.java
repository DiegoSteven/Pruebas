/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.app.auth.controllers;

import java.io.Serializable;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import org.primefaces.model.StreamedContent;

/**
 *
 * @author ANGEL NAVARRO
 */
@Named
@ViewScoped
public class HelpView implements Serializable {

    /**
     *
     *
     */
    private static final long serialVersionUID = 1L;

    private String data;
    private Boolean esVideo;
    private StreamedContent media;

    /**
     *
     */
    @PostConstruct
    public void initView() {
        data = "/resources/sigef/ma/MANUAL_DE_USUARIO_SISTEMA_ORIGAMI_GT.pdf";
        esVideo = false;
    }

    /**
     *
     * @param data
     * @param esVideo
     */
    public void mediaFile(String data, Boolean esVideo) {
        if (esVideo) {
//            setData(valoresService.findByCodigo("ATLANTIS_URL_MEDIA_VIDEOS_CAP") + data);
        } else {
            setData(data);
        }
    }

    /**
     *
     * @return
     */
    public String getData() {
        return data;
    }

    /**
     *
     * @param data
     */
    public void setData(String data) {
        this.data = data;
    }

    /**
     *
     * @return
     */
    public Boolean getEsVideo() {
        return esVideo;
    }

    /**
     *
     * @param esVideo
     */
    public void setEsVideo(Boolean esVideo) {
        this.esVideo = esVideo;
    }

    /**
     *
     * @return
     */
    public StreamedContent getMedia() {
        return media;
    }

    /**
     *
     * @param media
     */
    public void setMedia(StreamedContent media) {
        this.media = media;
    }

}
