package com.origami.sgm.events;

import com.origami.sgm.entities.CatPredio;

/**
 *
 *
 * @author Fernando
 */
public class GenerarHistoricoPredioPost {

    private String jsonAnt;
    private String jsonPost;
    private String observacion;
    private String user;
    private CatPredio predio;
    private CatPredio predioPost;
    private Boolean updatePredio = Boolean.FALSE;

    /**
     *
     */
    public GenerarHistoricoPredioPost() {
    }

    /**
     *
     * @param jsonAnt Json Anterior
     * @param jsonPost Json Actual
     * @param observacion Observacion
     * @param user Usuario
     * @param predioPost Predio Actual
     */
    public GenerarHistoricoPredioPost(String jsonAnt, String jsonPost, String observacion, String user, CatPredio predioPost) {
        this.jsonAnt = jsonAnt;
        this.jsonPost = jsonPost;
        this.observacion = observacion;
        this.predioPost = predioPost;
        this.user = user;
    }

    /**
     *
     * @param observacion
     * @param user
     * @param predio
     * @param predioPost
     */
    public GenerarHistoricoPredioPost(String observacion, String user, CatPredio predio, CatPredio predioPost) {
        this.observacion = observacion;
        this.user = user;
        this.predio = predio;
        this.predioPost = predioPost;
    }

    /**
     *
     * @return
     */
    public String getJsonAnt() {
        return jsonAnt;
    }

    /**
     *
     * @param jsonAnt
     */
    public void setJsonAnt(String jsonAnt) {
        this.jsonAnt = jsonAnt;
    }

    /**
     *
     * @return
     */
    public String getJsonPost() {
        return jsonPost;
    }

    /**
     *
     * @param jsonPost
     */
    public void setJsonPost(String jsonPost) {
        this.jsonPost = jsonPost;
    }

    /**
     *
     * @return
     */
    public CatPredio getPredio() {
        return predio;
    }

    /**
     *
     * @param predio
     */
    public void setPredio(CatPredio predio) {
        this.predio = predio;
    }

    /**
     *
     * @return
     */
    public String getObservacion() {
        return observacion;
    }

    /**
     *
     * @param observacion
     */
    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    /**
     *
     * @return
     */
    public String getUser() {
        return user;
    }

    /**
     *
     * @param user
     */
    public void setUser(String user) {
        this.user = user;
    }

    /**
     *
     * @return
     */
    public Boolean getUpdatePredio() {
        return updatePredio;
    }

    /**
     *
     * @param updatePredio
     */
    public void setUpdatePredio(Boolean updatePredio) {
        this.updatePredio = updatePredio;
    }

    /**
     *
     * @return
     */
    public CatPredio getPredioPost() {
        return predioPost;
    }

    /**
     *
     * @param predioPost
     */
    public void setPredioPost(CatPredio predioPost) {
        this.predioPost = predioPost;
    }

}
