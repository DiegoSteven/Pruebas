/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.services.ejbs;

import com.modulo.catastro.entities.CatEnte;
import com.modulo.catastro.entities.CatPredio;
import com.modulo.catastro.entities.EnteSecuencia;
import com.modulo.catastro.entities.HistoricoTramites;
import com.modulo.catastro.models.BusquedaModel;
import com.origami.entitymanager.Entitymanager;
import com.origami.sgm.database.SchemasConfig;
import com.origami.sgm.services.interfaces.SeqGenMan;
import jakarta.ejb.*;
import jakarta.inject.Inject;

import java.math.BigInteger;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Calendar;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author AngelNavarro
 */
@Singleton(name = "seqManager")
@Lock(LockType.READ)

@ConcurrencyManagement(ConcurrencyManagementType.CONTAINER)
public class SeqGenManEjb implements SeqGenMan {

    @Inject
    private Entitymanager manager;
    @Inject
    private Entitymanager services;


    /**
     * Genera la secuencia de los numero de segimiento del
     * {@link HistoricoTramites}
     *
     * @param app Para la aplicacion actual se envia 'SGM'
     * @return numero de segimiento(columna de {@link HistoricoTramites}).
     */
    @Override
    @Lock(LockType.WRITE)
    public Long getSecuenciasTram(String app) {
        Long x = 0L;
        try {
            Connection cx = manager.getConnection();
            if (cx != null) {
                try (PreparedStatement ps = cx.prepareStatement("INSERT INTO " + SchemasConfig.SECUENCIAS + ".SECUENCIA(id, tramite, aplicacion) values(DEFAULT, DEFAULT, ?)", PreparedStatement.RETURN_GENERATED_KEYS)) {
                    ps.setString(1, app);
                    ps.executeUpdate();
                    ResultSet rs = ps.getGeneratedKeys();
                    if (rs.next()) {
                        x = rs.getLong(2);
                    }
                    ps.getConnection().commit();
                }
                cx.close();
            } else {
                System.out.println("Coneccion para la tabla secuencia es nuloi");
            }
        } catch (SQLException e) {
            Logger.getLogger(SeqGenManEjb.class.getName()).log(Level.SEVERE, null, e);
        }
        return x;

    }

    /**
     * Consulta el ultimo N�mero de predio generado en CatPredio y lo incrementa
     * en uno, se asigna el n�mero de predio al campo numPredio y envia a
     * persistir la entiti para retornar la misma entiti persistida.
     *
     * @param predio Entiti CatPredio
     * @return CatPredio
     */
    @Override
    @Lock(LockType.WRITE)
    public CatPredio generarNumPredioAndGuardarCatPredio(CatPredio predio) {
        try {
            if (predio.getNumPredio() == null) {
                // "SELECT MAX(cp.numPredio) FROM CatPredio cp ";
                BusquedaModel model = BusquedaModel.builder("CatPredio")
                        .functions("numPredio", "MAX")
                        .build();
                Object sequence = manager.max(Long.class, model);
                Long l;
                if (sequence == null) {
                    l = 1L;
                } else {
                    l = Long.parseLong(sequence.toString()) + 1L;
                }
                // "SELECT cp1 FROM CatPredio cp1 WHERE cp1.numPredio = :numPredio";
                model = BusquedaModel.builder(CatPredio.class.getSimpleName())
                        .where("numPredio", l)
                        .build();
                CatPredio temp = (CatPredio) manager.findModel(CatPredio.class, model);
                if (temp == null) {
                    predio.setNumPredio(new BigInteger(l.toString()));
                    if (predio.getId() == null) {
                        return (CatPredio) manager.persist(predio);
                    } else {
                        predio.setFecMod(new Date());
                        manager.persist(predio);
                        return predio;
                    }
                } else {
                    return null;
                }
            } else {
                if (predio.getId() == null) {
                    return (CatPredio) manager.persist(predio);
                } else {
                    manager.persist(predio);
                    return predio;
                }
            }
        } catch (Exception e) {
            Logger.getLogger(SeqGenManEjb.class.getName()).log(Level.SEVERE, null, e);
        }
        return null;
    }

    /**
     * @param ente
     * @return
     */
    @Override
    @Lock(LockType.WRITE)
    public CatEnte guardarOActualizarEnte(CatEnte ente) {
        EnteSecuencia secuencia = new EnteSecuencia();
        Calendar c = Calendar.getInstance();
        Integer anio = c.get(Calendar.YEAR);
        secuencia.setAnio(new BigInteger(anio.toString()));
        if (ente.getCiRuc() == null || ente.getCiRuc().equals("")) {
            BigInteger secu = new BigInteger("0");
            secu = (BigInteger) services.getNativeQuery("SELECT max(es.secuencia) FROM " + SchemasConfig.SECUENCIAS + ".ente_secuencia es");
            if (secu == null) {
                secu = new BigInteger("300000000000001");
            } else {
                secu = secu.add(BigInteger.ONE);
            }
            secuencia.setSecuencia(secu);
            secuencia = (EnteSecuencia) services.persist(secuencia);
            ente.setCiRuc(secu.toString());
        }
        if (ente.getId() == null) {
            return (CatEnte) manager.persist(ente);
        } else {
            manager.persist(ente);
            return ente;
        }
    }

    @Override
    public Long getSecuencia(String numero_tramite) {
        return this.getSecuenciasTram("SGM");
    }

}
