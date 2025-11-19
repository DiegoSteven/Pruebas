package com.origami.catastro.extras.geotx;

import com.origami.catastro.extras.geotx.model.BloquePredio;
import com.origami.catastro.extras.geotx.model.ResultadoProceso;

import java.util.List;
import java.util.logging.Logger;

/**
 * Clase abstacta que contiene los metodos de procesamiento y consulta sobre la
 * tabla de bloques.
 *
 * @author Angel Navarro
 */
public abstract class GeoMasterBloqueFacade extends GeoServiceMaster {

    private static final Logger LOG = Logger.getLogger(GeoMasterBloqueFacade.class.getName());

    /**
     *
     * @return
     */
    public String getTableName() {
        return "geodata.ct_bloque_constructivo";
    }

    /**
     *
     * @param bloques
     * @return // * @throws Exception //
     */
    public ResultadoProceso enableBloque(List<BloquePredio> bloques) throws Exception {
//        try {
//            RestTemplate restTemplate = new RestTemplate(Utils.getClientHttpRequestFactory(SisVars.SERVICE_USER, SisVars.SERVICE_PASS));
//            URI uri = new URI(SisVars.getPathGeoApi() + "predio/proceso/all/ident/" + gidPredioTx);
//            ResponseEntity<PredioAllService> result = restTemplate.getForEntity(uri, PredioAllService.class);
//            if (result.getBody() != null) {
//                return result.getBody();
//            } else {
//                return null;
//            }
//        } catch (Exception e) {
//            LOG.log(Level.SEVERE, e.getMessage());
//        }
        System.out.println("Falta implemantacion de eliminacion de bloques");
        return null;
    }

    /**
     *
     * @param bloques
     * @throws Exception
     */
    public void deleteTx(List<BloquePredio> bloques) throws Exception {
        LOG.warning("Modificar a servico");
        bloques.forEach(cb -> {
//            this.manager.executeNativeQuery(" DELETE FROM " + ptm.getTransBloque() + " WHERE gid = ?1 ; ", new Object[]{cb.getGid()});
        });
        System.out.println("deleteTx");
    }

    /**
     *
     * @param alias
     * @return
     */
    public String getSelectTemplate(String alias) {
        return " " + alias + ".gid AS gid, " + alias + ".blo_cod AS codigo, " + alias + ".habilitado AS habilitado, "
                + alias + ".num_bloq AS num, " + alias + ".piso AS piso, " + "round(CAST(ST_Area(" + alias + ".geom) AS numeric), 2) AS area ";
    }

    /**
     *
     * @param codigo
     * @param num
     * @param codigoNew
     * @param numNew
     */
    public void updateClaveYNum(String codigo, Short num, String codigoNew, Short numNew) {
        LOG.warning("Modificar a servico");
        StringBuilder sb = new StringBuilder();
        sb.append(" UPDATE ").append(ptm.getGeoBloque()).append(" SET blo_cod = '").append(codigoNew).append("', num_bloq = ")
                .append(numNew).append(" WHERE blo_cod = '").append(codigo).append("' AND num_bloq = ").append(num);
//        boolean exec = this.manager.executeNativeQuery(sb.toString(), null);
    }

    /**
     *
     * @param codigo
     * @param codigoNewPh
     * @param num
     */
    public void updateClaveYNumPh(String codigo, String codigoNewPh, Short num) {
        LOG.warning("Modificar a servico");
        StringBuilder sb = new StringBuilder();
        sb.append(" UPDATE geodata.temp_bloque SET codigo_ph = '").append(codigoNewPh).append("' WHERE blo_cod = '")
                .append(codigo).append("' AND numeracion = ").append(num);
//        boolean exec = this.manager.executeNativeQuery(sb.toString(), null);
//        System.out.println("updateClaveYNumPh " + sb + " Ejecutado >> " + exec);
    }

}
