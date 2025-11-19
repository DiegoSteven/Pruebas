/*
 *  Origami Solutions
 */
package com.origami.session;

import java.io.Serializable;
import java.util.List;

/**
 *
 * @author fernando
 */
public interface WfUserSession extends Serializable {

    /**
     *
     * @return
     */
    String getDepartamento();

    /**
     *
     * @return
     */
    Boolean getEsDirector();

    /**
     *
     * @return
     */
    String getName();

    /**
     *
     * @return
     */
    String getNameUser();

    /**
     *
     * @return
     */
    String getNombrePersonaLogeada();

    //Long getRolId();

    /**
     *
     * @return
     */
    Boolean getTemp();

    /**
     *
     * @return
     */
    String getUrlSolicitada();

    /**
     *
     * @return
     */
    Long getUserId();

    /**
     *
     * @return
     */
    List<Long> getRoles();

    /**
     *
     * @return
     */
    List<Long> getDepts();

    /**
     *
     * @return
     */
    String getIpClient();

}
