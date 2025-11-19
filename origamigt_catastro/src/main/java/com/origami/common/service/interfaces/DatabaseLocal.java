
package com.origami.common.service.interfaces;

import jakarta.ejb.Local;
import javax.sql.DataSource;
import java.sql.Connection;

/**
 *
 * @author AngelNavarro
 */
@Local
public interface DatabaseLocal {

    /**
     *
     * @param base
     * @return
     */
    public DataSource getDataSource(String base);

    /**
     *
     * @param base
     * @return
     */
    public Connection getConnection(String base);

}
