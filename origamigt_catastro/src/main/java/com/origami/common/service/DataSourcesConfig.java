
package com.origami.common.service;

import com.origami.common.service.interfaces.DatabaseLocal;

import jakarta.ejb.Stateless;
import javax.sql.DataSource;
import java.sql.Connection;

/**
 *
 * @author ANGEL NAVARRO
 */
@Stateless
@jakarta.enterprise.context.Dependent
public class DataSourcesConfig implements DatabaseLocal {


    /**
     *
     * @param config_db NOMBRE DEL KEY CON QUE EMPIEZA LA CONFIGURACION DE
     * CONEXION A LA BASE DE DATOS
     * @return {@link DataSource} con la conexion a la base de dato.
     */
    @Override
    public DataSource getDataSource(String config_db) {
        return null;
    }

    /**
     *
     * @param config_db
     * @return
     */
    @Override
    public Connection getConnection(String config_db) {
        return null;
    }
}
