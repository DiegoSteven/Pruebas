package com.origami.common.util.ejb;

import com.origami.common.util.DataBaseConfigs;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.Lock;
import jakarta.ejb.LockType;
import jakarta.ejb.Singleton;
import javax.sql.DataSource;

/**
 * @author AngelNavarro
 */
@Singleton(name = "dataSource")
@Lock(LockType.READ)
public class DataSourceEjb {

    private DataBaseConfigs dbc = null;
    private DataSource ds = null;
    private DataSource mds = null;
    private DataSource sgmDocsds = null;
    private DataSource dbOld = null;
    private DataSource dbOldAct = null;

    /**
     *
     */
    @PostConstruct
    protected void init() {
        dbc = new DataBaseConfigs();
        ds = dbc.getDataSource(1);
        mds = dbc.getDataSource(2);
        sgmDocsds = dbc.getDataSource(3);
        dbOld = dbc.getDataSource(4);
        dbOldAct = dbc.getDataSource(5);
    }

    /**
     *
     * @return
     */
    public DataSource getDataSource() {
        return ds;
    }

    /**
     *
     * @return
     */
    public DataSource getMsqlDataSource() {
        return mds;
    }

    /**
     *
     * @return
     */
    public DataSource getSgmDocsDataSource() {
        return sgmDocsds;
    }

    /**
     *
     * @return
     */
    public DataSource getDbOldDataSource() {
        return dbOld;
    }

    /**
     *
     * @return
     */
    public DataSource getDbOldActDataSource() {
        return dbOldAct;
    }

}
