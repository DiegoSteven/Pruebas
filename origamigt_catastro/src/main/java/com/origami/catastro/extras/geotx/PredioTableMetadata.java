package com.origami.catastro.extras.geotx;

import jakarta.enterprise.context.ApplicationScoped;

/**
 * Contiene en nombre de las tablas de la basegráfica.
 *
 * @author Fernando
 */
@ApplicationScoped
public class PredioTableMetadata {

    private final String schema = "geodata";
    private String tablename = schema + ".geo_solar";
    private String geomColumn = "geom";
    private String codigoColumn = "codigo";
    private String enableColumn = "habilitado";
    private Integer srid = 32717;
    private String geomType = "MULTIPOLYGON";

    private String TransTableName = schema + ".predios_tx";
    private String TransTableIdColumn = "gid";
    private String TransTableProcessColumn = "process_id";

    // TABLAS DE BLOQUES
    private String transBloque = schema + ".temp_bloque";
    private String geoBloque = schema + ".ct_bloque_constructivo";

    // MANZANAS 
    private String ctManzanas = schema + ".ct_manzanas";
    private String ctSectoresValor = schema + ".ct_sectores_valor";

    /**
     *
     */
    public PredioTableMetadata() {
    }

    /**
     * Devuelve el nombre de la tabla definitiva de los predios.
     *
     * @return <code>tablename</code>
     */
    public String getTablename() {
        return tablename;
    }

    /**
     *
     * @param tablename
     */
    public void setTablename(String tablename) {
        this.tablename = tablename;
    }

    /**
     *
     * @return
     */
    public String getGeomColumn() {
        return geomColumn;
    }

    /**
     *
     * @param geomColumn
     */
    public void setGeomColumn(String geomColumn) {
        this.geomColumn = geomColumn;
    }

    /**
     *
     * @return
     */
    public String getCodigoColumn() {
        return codigoColumn;
    }

    /**
     *
     * @param codigoColumn
     */
    public void setCodigoColumn(String codigoColumn) {
        this.codigoColumn = codigoColumn;
    }

    /**
     *
     * @return
     */
    public String getEnableColumn() {
        return enableColumn;
    }

    /**
     *
     * @param enableColumn
     */
    public void setEnableColumn(String enableColumn) {
        this.enableColumn = enableColumn;
    }

    /**
     *
     * @return
     */
    public Integer getSrid() {
        return srid;
    }

    /**
     *
     * @param srid
     */
    public void setSrid(Integer srid) {
        this.srid = srid;
    }

    /**
     *
     * @return
     */
    public String getGeomType() {
        return geomType;
    }

    /**
     *
     * @param geomType
     */
    public void setGeomType(String geomType) {
        this.geomType = geomType;
    }

    /**
     * Retorna el nombre de la clase transaccional del predio.
     *
     * @return
     */
    public String getTransTableName() {
        return TransTableName;
    }

    /**
     *
     * @param TransTableName
     */
    public void setTransTableName(String TransTableName) {
        this.TransTableName = TransTableName;
    }

    /**
     *
     * @return
     */
    public String getTransTableIdColumn() {
        return TransTableIdColumn;
    }

    /**
     *
     * @param TransTableIdColumn
     */
    public void setTransTableIdColumn(String TransTableIdColumn) {
        this.TransTableIdColumn = TransTableIdColumn;
    }

    /**
     *
     * @return
     */
    public String getTransTableProcessColumn() {
        return TransTableProcessColumn;
    }

    /**
     *
     * @param TransTableProcessColumn
     */
    public void setTransTableProcessColumn(String TransTableProcessColumn) {
        this.TransTableProcessColumn = TransTableProcessColumn;
    }

    /**
     *
     * @return
     */
    public String getTransBloque() {
        return transBloque;
    }

    /**
     *
     * @param transBloque
     */
    public void setTransBloque(String transBloque) {
        this.transBloque = transBloque;
    }

    /**
     *
     * @return
     */
    public String getGeoBloque() {
        return geoBloque;
    }

    /**
     *
     * @param geoBloque
     */
    public void setGeoBloque(String geoBloque) {
        this.geoBloque = geoBloque;
    }

    /**
     *
     * @return
     */
    public String getCtManzanas() {
        return ctManzanas;
    }

    /**
     *
     * @param ctManzanas
     */
    public void setCtManzanas(String ctManzanas) {
        this.ctManzanas = ctManzanas;
    }

    /**
     *
     * @return
     */
    public String getCtSectoresValor() {
        return ctSectoresValor;
    }

    /**
     *
     * @param ctSectoresValor
     */
    public void setCtSectoresValor(String ctSectoresValor) {
        this.ctSectoresValor = ctSectoresValor;
    }

}
