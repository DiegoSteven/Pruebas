package com.origami.common.util;

import com.google.gson.annotations.Expose;
import java.util.LinkedList;
import java.util.List;

/**
 *
 * @author AngelNavarro
 */
public class Result {

    @Expose
    private List<Long> lecturas;
    @Expose
    private Boolean ok;
    @Expose
    private String msg;

    /**
     *
     */
    public Result() {
        ok = Boolean.FALSE;
        lecturas = new LinkedList<>();
    }

    /**
     *
     * @return
     */
    public Boolean getOk() {
        return ok;
    }

    /**
     *
     * @param ok
     */
    public void setOk(Boolean ok) {
        this.ok = ok;
    }

    /**
     *
     * @return
     */
    public String getMsg() {
        return msg;
    }

    /**
     *
     * @param msg
     */
    public void setMsg(String msg) {
        this.msg = msg;
    }

    /**
     *
     * @return
     */
    public List<Long> getLecturas() {
        return lecturas;
    }

    /**
     *
     * @param lecturas
     */
    public void setLecturas(List<Long> lecturas) {
        this.lecturas = lecturas;
    }
    
}
