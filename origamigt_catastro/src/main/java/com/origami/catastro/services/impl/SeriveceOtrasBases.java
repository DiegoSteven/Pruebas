/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.services.impl;

import com.origami.catastro.extras.models.Radicado;
import com.origami.common.util.DataBaseParameters;
import com.origami.app.config.SisVars;
import com.origami.session.UserSession;
import com.origami.sql.SqlTransaction;
import com.origami.entitymanager.Entitymanager;

import jakarta.ejb.Singleton;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import javax.sql.DataSource;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author Angel Navarro
 */
// @Alternative
// @Priority(1000)
@Singleton
@ApplicationScoped

public class SeriveceOtrasBases {

    private static final Logger LOG = Logger.getLogger(SeriveceOtrasBases.class.getName());

    @Inject
    private DataBaseConectionIB baseConectionQuipux;
    @jakarta.inject.Inject
    private SqlTransaction transaction;
    @Inject
    protected Entitymanager manager;
    @Inject
    private UserSession sess;

    /**
     * @param numTramite
     * @return
     */
    public Radicado getDataQuipux(String numTramite) {
        try {
            DataBaseParameters dbp = null;
            try {
                dbp = new DataBaseParameters(SisVars.driverClassSgmDocs,
                        SisVars.urlSgmDocs, SisVars.userNameSgmDocs, SisVars.passwordSgmDocs);
            } catch (Exception e) {
                //         DataBaseParameters
                System.out.println("No se puede conectar a base quipux");
                return new Radicado();
            }
            try {
                DataSource dataSource = this.baseConectionQuipux.getDataSource(dbp);
                List<Object> paramt = new ArrayList<>();
                paramt.add("%".concat(numTramite).concat("%"));
                Radicado find = this.transaction.find(dataSource.getConnection(),
                        "SELECT r.radi_nume_text, r.radi_asunto, radi_fech_ofic FROM radicado r "
                                + "WHERE r.radi_nume_text LIKE ? ORDER BY radi_nume_radi DESC LIMIT 1;",
                        paramt, new Radicado());
                return find;
            } catch (SQLException e) {
                LOG.log(Level.SEVERE, numTramite, e);
                return null;
            }
        } catch (Exception e) {
            return null;
        }
    }

    public Integer countFactura(String codigo) {
        try {
            String sql = "SELECT count(r.be_id) FROM rentas.ren_bandeja_especies r "
                    + "WHERE (r.be_contribuyente_facrtua='%s' OR r.be_factura='%s') AND "
                    + "(r.be_estado='F' OR r.be_estado='X') AND r.be_especie=6";
            Object find = manager.getNativeQuery(String.format(sql, codigo, codigo));
            if (find != null) {
                Integer countFactPag = Integer.valueOf(find.toString());
                return countFactPag;
            }
            return 0;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public Integer getIdFact(String codigo) {
        String sqlGetId = "SELECT be_id as id FROM rentas.ren_bandeja_especies "
                + "WHERE (be_contribuyente_facrtua= '%s' OR be_factura= '%s') AND "
                + "(be_estado='F' OR be_estado='X') AND be_especie=6 LIMIT 1";
        Integer id = (Integer) manager.getNativeQuery(String.format(sqlGetId, codigo, codigo));
        if (id != null) {
            return id;
        } else {
            System.out.println("No se puedo obtener el id de la especie usuario " + this.sess.getNameUser());
        }
        return 0;
    }


}
