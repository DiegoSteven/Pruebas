package com.origami.common.service;

import com.origami.sgm.entities.MsgFormatoNotificacion;
import jakarta.ejb.Stateless;

/**
 *
 * @author AngelNavarro
 */
@Stateless
@jakarta.enterprise.context.Dependent
public class MsgFormatoNotificacionService extends AbstractService<MsgFormatoNotificacion> {

    /**
     *
     */
    private static final long serialVersionUID = 1L;
    

    /**
     *
     */
    public MsgFormatoNotificacionService() {
        super(MsgFormatoNotificacion.class);
    }


}
