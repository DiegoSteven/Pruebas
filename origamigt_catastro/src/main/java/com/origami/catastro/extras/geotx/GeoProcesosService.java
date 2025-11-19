package com.origami.catastro.extras.geotx;

import com.origami.app.config.SisVars;
import com.origami.catastro.extras.entities.ibarra.EjeComercialPredio;
import com.origami.catastro.extras.entities.ibarra.ValoraAfectacion;
import com.origami.catastro.extras.entities.ibarra.ValoraMnz;
import com.origami.catastro.extras.geotx.entity.GeoPrediosDivididos;
import com.origami.catastro.extras.geotx.entity.GeoProcesoDivision;
import com.origami.catastro.extras.geotx.model.*;
import com.origami.catastro.services.impl.ServiceDataBaseIb;
import com.origami.common.util.EntityBeanCopy;
import com.origami.common.util.JsfUtil;
import com.origami.common.util.Utils;
import com.origami.entitymanager.Entitymanager;
import com.origami.session.UserSession;
import com.origami.sgm.entities.CatPredio;
import com.origami.sgm.entities.CatPredioClasificRural;
import com.origami.sgm.entities.CtlgItem;
import com.origami.sgm.entities.models.EstadosPredio;
import com.origami.sgm.events.DivisionPrediosPost;
import com.origami.sgm.events.EliminacionPredioPost;
import com.origami.sgm.geo.CtEjesValor;
import com.origami.sgm.services.ejbs.ServiceLists;
import com.origami.sgm.services.listener.ListenerEvent;
import jakarta.ejb.Lock;
import jakarta.ejb.LockType;
import jakarta.ejb.Singleton;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Contiene los metodos para el procesamiento y validacion del proceso de
 * fracionamiento.
 *
 * @author Fernando
 */
@ApplicationScoped
@Singleton
@Lock(LockType.READ)
public class GeoProcesosService extends GeoServiceMaster {

    private static final Logger LOG = Logger.getLogger(GeoProcesosService.class.getName());

    /**
     *
     */
    @Inject
    protected PredioTableMetadata predioTM;

    /**
     *
     */
    @Inject
    protected GeoProcesoDivisionFacade divfac;

    /**
     *
     */
    @Inject
    protected GeoValidations valid;

    /**
     *
     */
    @Inject
    protected ServiceDataBaseIb dataBaseIb;

    /**
     *
     */
    @Inject
    protected ServiceLists catalogos;

    /**
     *
     */
    @Inject
    protected UserSession userSession;
    @Inject
    private ListenerEvent listenerEvt;
    @Inject
    private Entitymanager manager;
    @Inject
    private com.origami.sgm.services.interfaces.catastro.CatastroServices catas;

    /**
     * Optiene el registro del predio que esta en procesos de division
     *
     * @param codigoPredial Clave catastral del predio a dividir
     * @param tipoPredio
     * @return
     * @throws java.lang.Exception
     */
    public GeoProcesoDivision getProcesoDivisionData(String codigoPredial, String tipoPredio) throws Exception {
        GeoProcesoDivision procDiv = (GeoProcesoDivision) manager.find("SELECT pd FROM GeoProcesoDivision pd WHERE pd.codigo = :codigo AND activo = true", new String[]{"codigo"}, new Object[]{codigoPredial});
        if (procDiv == null) {
            procDiv = this.createProcesoDivision(codigoPredial, tipoPredio);
        } else {
            this.eliminarDivPredios(procDiv);
            procDiv = this.createProcesoDivision(codigoPredial, tipoPredio);
        }

        return procDiv;
    }

    /**
     * Realiza la consulta de todos los poligonos dibujados
     *
     * @param codigoPredial
     * @param tipoPredio
     * @return
     * @throws java.lang.Exception
     */
    protected GeoProcesoDivision createProcesoDivision(String codigoPredial, String tipoPredio) throws Exception {
        List<PredioAllService> polygons = this.dataBaseIb.getDatosGraficosPredio(codigoPredial, Arrays.asList("*"));
        if (Utils.isEmpty(polygons)) {
            com.origami.common.util.JsfUtil.addErrorMessage("Error", "No se encontraron polígonos divididos.");
            throw new GeoProcesosException("No se encontraron polígonos divididos.");
        }
        if (polygons.size() < 2) {
            com.origami.common.util.JsfUtil.addErrorMessage("Error", "No se encontraron polígonos divididos.");
            throw new GeoProcesosException("No se encontraron polígonos divididos.");
        }
        if (tipoPredio.equalsIgnoreCase("R")) {
            if (activarCalidadSueloRural) {
                List<CtCalidadSueloRuralPredio> tempClasificacion = polygons.get(0).getClSueloRural();
                if (tempClasificacion.size() <= 0) {
                    com.origami.common.util.JsfUtil.addErrorMessage("Error", "No existe calidad de suelo para el predio matrix.");
                    throw new GeoProcesosException("No existe calidad de suelo para el predio matrix.");
                }
            }
        }
        Map<Integer, Short> validaNumeracion = new HashMap<>();

        if (polygons.size() > 1) {
            for (PredioAllService cp1 : polygons) {
                if (cp1.getArea() == null) {
                    com.origami.common.util.JsfUtil.addErrorMessage("Error", "Se encuentran poliginos sin areas. Gid " + cp1.getGid() + " sin area.");
                    throw new GeoProcesosException("Se encuentran poliginos sin areas. Gid " + cp1.getGid() + " sin area.");
                }

                if (cp1.getArea().doubleValue() <= 0.25) {
                    System.out.println("Area " + cp1.getArea());
                    com.origami.common.util.JsfUtil.addErrorMessage("Error", "Se encuentran poliginos con areas menores a 3 metros cuadrados. Gid: " + cp1.getGid() + ".");
                    throw new GeoProcesosException("Se encuentran poliginos con areas menores a 3 metros cuadrados.");
                }

                if (cp1.getNumeracion() == null) {
                    com.origami.common.util.JsfUtil.addErrorMessage("Error", "Divididos sin el atributo numeracion.");
                    throw new GeoProcesosException("Divididos sin el atributo numeracion.");
                }
                this.valid.checkPredioPolygonConflictos(cp1.getGid());
                Short get = validaNumeracion.get(cp1.getManzana());
                if (get == null) {
                    validaNumeracion.put(cp1.getManzana(), cp1.getNumeracion());
                } else {
                    if (cp1.getNumeracion().compareTo(get) == 0) {
                        com.origami.common.util.JsfUtil.addErrorMessage("Error", "Exite dos predios con la misma numeración.");
                        throw new GeoProcesosException("Exite dos predios con la misma numeración.");
                    }
                }
                // Verificamos que existe manzana creada
                String mz = null;
                if ((cp1.getManzana() != null) && (cp1.getManzana() > 0)) {
                    mz = codigoPredial.substring(0, 8) + Utils.completarCadenaConCeros(cp1.getManzana().toString(), 3);
                } else {
                    mz = codigoPredial.substring(0, 11);
                }

                if (tipoPredio.equalsIgnoreCase("U")) {
                    if ((cp1.getManzana() != null) && (cp1.getManzana() > 0)) {
                        if (this.existeManzana(mz) == null) {
                            com.origami.common.util.JsfUtil.addErrorMessage("Error", "No existe manzana " + cp1.getManzana() + " en la capa " + this.predioTM.getCtManzanas());
                            throw new GeoProcesosException("No existe manzana " + cp1.getManzana() + " en la capa " + this.predioTM.getCtManzanas());
                        }
                    }
                    // VERIFICAMOS QUE EXISTA LA MANZANA NUEVA CREADA
                    // DENTRO DEL METODOS VERIFICA EL EJE DE VALOS Y LA AFECTACION DEL PREDIO SI TIENEN
                    this.verificarValoraManzana(mz, codigoPredial.subSequence(0, 13).toString(), null);
                    System.out.println("Activar la valoracion en mz... linea 201");
                } else {
                    if (activarCalidadSueloRural) {
                        this.valid.checkPredioPolygonConflictosCalidad(cp1.getGid().intValue());
                        List<CtCalidadSueloRuralPredio> findDivisionPolygonsCalidad = cp1.getClSueloRural();
                        // VERIFICAMOS QUE EXISTA CLASE DE SUELO CREADAS PARA EL PREDIO NUEVO
                        if (Utils.isEmpty(findDivisionPolygonsCalidad)) {
                            com.origami.common.util.JsfUtil.addErrorMessage("Error", "No se encontro calidad de suelo para uno de los predios nuevos con gid " + cp1.getGid());
                            throw new GeoProcesosException("No se encontro calidad de suelo para uno de los predios nuevos con gid " + cp1.getGid());
                        }
                        BigDecimal areaCalidadSuelo = BigDecimal.ZERO;
                        // Sumamos las areas de las clases de suelo
                        for (CtCalidadSueloRuralPredio ctcspr : findDivisionPolygonsCalidad) {
                            areaCalidadSuelo = areaCalidadSuelo.add(ctcspr.getArea());
                        }
                        // Verificamos que el area del predio sea igual a la suma de las areas de las clase de suelo.
                        if (!(cp1.getArea().setScale(2, RoundingMode.HALF_UP).doubleValue() == areaCalidadSuelo.setScale(2, RoundingMode.HALF_UP).doubleValue())) {
                            if (!(cp1.getArea().setScale(1, RoundingMode.HALF_UP).doubleValue() == areaCalidadSuelo.setScale(1, RoundingMode.HALF_UP).doubleValue())) {
                                com.origami.common.util.JsfUtil.addErrorMessage("Error", "El area del predio con la suma de las areas de la calidad del suelo no son iguales. Area de predio "
                                        + cp1.getArea().setScale(1, RoundingMode.HALF_UP) + " area de Calidades " + areaCalidadSuelo.setScale(1, RoundingMode.HALF_UP));
                                System.out.println(cp1.getGid() + " Area del predio tx " + cp1.getArea().setScale(2, RoundingMode.HALF_UP) + ", area del clase de suelo " + areaCalidadSuelo.setScale(2, RoundingMode.HALF_UP));
                                throw new GeoProcesosException("El area del predio con la suma de las areas de la calidad del suelo no son iguales ");
                            }
                        }
                    }
                }
            }
        }
        // crear proceso division
        GeoProcesoDivision procDiv = new GeoProcesoDivision();
        procDiv.setCodigo(codigoPredial);
        procDiv.setActivo(Boolean.TRUE);
        this.manager.persist(procDiv);
        // crear los predios a dividir
        for (PredioAllService cp1 : polygons) {
            GeoPrediosDivididos predDiv = new GeoPrediosDivididos();
            predDiv.setGid(cp1.getGid().intValue());
            predDiv.setProcesoDiv(procDiv);
            predDiv.setNumeracion(cp1.getNumeracion());
            predDiv.setArea(cp1.getArea());
            if ((cp1.getManzana() != null) && (cp1.getManzana() > 0)) {
                predDiv.setCodigoNuevo(cp1.getManzana().toString());
            } else { // SE CREARA O ACREGAR A MANZANA.
                predDiv.setCodigoNuevo(null);
            }
            predDiv.setPoly(cp1);
            this.manager.persist(predDiv);
        }
        GeoProcesoDivision procDivResult = (GeoProcesoDivision) manager.find("SELECT pd FROM GeoProcesoDivision pd WHERE pd.codigo = :codigo AND activo = true", new String[]{"codigo"}, new Object[]{codigoPredial});
        return procDivResult;
    }

    /**
     * Realiza la validacion si existen los clases de suelo, ademas validad el
     * area del predio sea igual al area de la calidad de suelo
     *
     * @param pol Poligono a validar la calidad de suelo
     * @throws GeoProcesosException Excepcion si ocurre algun error
     */
    public void validarClasesSuelo(PrediosTx pol) throws GeoProcesosException {
        PredioAllService geoPredio = this.dataBaseIb.getDatosGraficosPredio(pol.getGid().intValue(), Arrays.asList("claseSuelo,vias"));
        this.valid.checkPredioPolygonConflictosCalidad(pol.getCodigo());
        if (geoPredio == null) {
            com.origami.common.util.JsfUtil.addErrorMessage("", "No se encontro predio.");
            throw new GeoProcesosException("No se encontro calidad de suelo para uno de los predios nuevos ");
        }
        List<CtCalidadSueloRuralPredio> findDivisionPolygonsCalidad = geoPredio.getClSueloRural();
        // VERIFICAMOS QUE EXISTA CLASE DE SUELO CREADAS PARA EL PREDIO NUEVO
        if (Utils.isEmpty(findDivisionPolygonsCalidad)) {
            com.origami.common.util.JsfUtil.addErrorMessage("Error", "No se encontro calidad de suelo para uno de los predios nuevos.");
            throw new GeoProcesosException("No se encontro calidad de suelo para uno de los predios nuevos ");
        }
        BigDecimal areaCalidadSuelo = BigDecimal.ZERO;
        // Sumamos las areas de las clases de suelo
        for (CtCalidadSueloRuralPredio ctcspr : findDivisionPolygonsCalidad) {
            areaCalidadSuelo = areaCalidadSuelo.add(ctcspr.getArea());
            this.valid.checkPredioPolygonConflictosCalidad(ctcspr.getCodigo());
        }
        // Verificamos que el area del predio sea igual a la suma de las areas de las clase de suelo.
        if (!(pol.getArea().setScale(2, RoundingMode.HALF_UP).doubleValue() == areaCalidadSuelo.setScale(2, RoundingMode.HALF_UP).doubleValue())) {
            if (!(pol.getArea().setScale(1, RoundingMode.HALF_UP).doubleValue() == areaCalidadSuelo.setScale(1, RoundingMode.HALF_UP).doubleValue())) {
                com.origami.common.util.JsfUtil.addErrorMessage("Error", "El area del predio con la suma de las areas de la calidad del suelo no son iguales. Area de predio "
                        + pol.getArea().setScale(1, RoundingMode.HALF_UP) + " area de Calidades " + areaCalidadSuelo.setScale(1, RoundingMode.HALF_UP));
                System.out.println(pol.getGid() + " Area del predio tx " + pol.getArea().setScale(2, RoundingMode.HALF_UP) + ", area del clase de suelo " + areaCalidadSuelo.setScale(2, RoundingMode.HALF_UP));
                throw new GeoProcesosException("El area del predio con la suma de las areas de la calidad del suelo no son iguales ");
            }
        }
    }

    /**
     * Nueva Implementacion
     *
     * @param pol
     * @throws GeoProcesosException
     */
    public void validarClasesSuelo(PredioAllService pol) throws GeoProcesosException {
        this.valid.checkPredioPolygonConflictosCalidad(pol.getCodigo());
        List<CtCalidadSueloRuralPredio> findDivisionPolygonsCalidad = pol.getClSueloRural();
        // VERIFICAMOS QUE EXISTA CLASE DE SUELO CREADAS PARA EL PREDIO NUEVO
        if (Utils.isEmpty(findDivisionPolygonsCalidad)) {
            com.origami.common.util.JsfUtil.addErrorMessage("Error", "No se encontro calidad de suelo para uno de los predios nuevos.");
            throw new GeoProcesosException("No se encontro calidad de suelo para uno de los predios nuevos ");
        }
        BigDecimal areaCalidadSuelo = BigDecimal.ZERO;
        // Sumamos las areas de las clases de suelo
        for (CtCalidadSueloRuralPredio ctcspr : findDivisionPolygonsCalidad) {
            areaCalidadSuelo = areaCalidadSuelo.add(ctcspr.getArea());
            this.valid.checkPredioPolygonConflictosCalidad(ctcspr.getCodigo());
        }
        // Verificamos que el area del predio sea igual a la suma de las areas de las clase de suelo.
        if (!(pol.getArea().setScale(2, RoundingMode.HALF_UP).doubleValue() == areaCalidadSuelo.setScale(2, RoundingMode.HALF_UP).doubleValue())) {
            if (!(pol.getArea().setScale(1, RoundingMode.HALF_UP).doubleValue() == areaCalidadSuelo.setScale(1, RoundingMode.HALF_UP).doubleValue())) {
                com.origami.common.util.JsfUtil.addErrorMessage("Error", "El area del predio con la suma de las areas de la calidad del suelo no son iguales. Area de predio "
                        + pol.getArea().setScale(1, RoundingMode.HALF_UP) + " area de Calidades " + areaCalidadSuelo.setScale(1, RoundingMode.HALF_UP));
                System.out.println(pol.getGid() + " Area del predio tx " + pol.getArea().setScale(2, RoundingMode.HALF_UP) + ", area del clase de suelo " + areaCalidadSuelo.setScale(2, RoundingMode.HALF_UP));
                throw new GeoProcesosException("El area del predio con la suma de las areas de la calidad del suelo no son iguales ");
            }
        }
    }

    /**
     * Elimina GeoProcesoDivision y el detalle.
     *
     * @param procDiv GeoProcesoDivision a elimnar.
     */
    protected void eliminarDivPredios(GeoProcesoDivision procDiv) {
        this.dataBaseIb.getManager().deleteList(procDiv.getPredios());
        this.dataBaseIb.getManager().delete(procDiv);
    }

    /**
     * @param codigo
     */
    public void deshabilitarPredio(String codigo) {
        LOG.warning("Modificar a servicio");
        StringBuilder sqlb = new StringBuilder("UPDATE ").append(this.predioTM.getTablename()).append(" SET ")
                .append(this.predioTM.getEnableColumn()).append(" = FALSE WHERE codigo = '").append(codigo)
                .append("';");
        this.manager.executeNativeQuery(sqlb.toString(), null);
    }

    /**
     * @param codigo
     */
    public void rehabilitarPredio(String codigo) {
        LOG.warning("Modificar a servicio");
        StringBuilder sqlb = new StringBuilder("UPDATE ").append(this.predioTM.getTablename()).append(" SET ")
                .append(this.predioTM.getEnableColumn()).append(" = true WHERE codigo = '").append(codigo).append("';");
        this.manager.executeNativeQuery(sqlb.toString(), null);
    }

    /**
     * @param codigos
     */
    public void deshabilitarPredios(List<String> codigos) {
        codigos.stream().forEach((cc) -> {
            this.deshabilitarPredio(cc);
        });
    }

    public ResultadoProceso updatePredioNuevo(DivisionPrediosPost dppevent) {
        try {
            // Obtenemos el predio que fue dividido junto con las claves resultantes
            GeoProcesoDivision procDiv = this.divfac.getByCodigo(dppevent.getCodPredioDividir());
            if (procDiv == null) {
                ResultadoProceso m = new ResultadoProceso();
                m.setCodigoerror("CRE001");
                m.setMensajeerror("No se encontro datos del predios en proceso de afectacion " + dppevent.getCodPredioDividir());
                return m;
            }
            System.out.println("Predios " + dppevent.getCodPredioDividir());
            List<PrediosTx> pts = new ArrayList<>(dppevent.getCodigos().size() + 1);
            int count = 0;
            for (GeoPrediosDivididos predioDiv : procDiv.getPredios()) {
                System.out.println(predioDiv.getGid() + " Predio div " + predioDiv.getPredio());
                CatPredio p = null;
                if (predioDiv.getGid() == 0) {
                    predioDiv.setCodigoNuevo(dppevent.getCodPredioDividir());
                    manager.persist(predioDiv);
                }
                if (predioDiv.getPredio() != null) {
                    p = this.manager.find(CatPredio.class, predioDiv.getPredio());
                } else {
                    p = catas.getPredioByClaveCat(predioDiv.getCodigoNuevo(), "P");
                }
                if (p == null) {
                    ResultadoProceso m = new ResultadoProceso();
                    m.setCodigoerror("CRE001");
                    m.setMensajeerror("No se encontro predio relacionado a gid " + predioDiv.getGid());
                    p = new CatPredio();
                    p.setClaveCat(Utils.get(dppevent.getCodigos().keySet(), count));
                    p.setNumPredio(Utils.get(dppevent.getCodigos().values(), count));
//                    return m;
                }
                PrediosTx px = new PrediosTx();
                px.setGid(predioDiv.getGid().longValue());
                px.setCodigo(p.getClaveCat());
                px.setNroPredio(p.getNumPredio());
                pts.add(px);
                count++;
            }
            com.origami.common.util.JsonUtil js = new com.origami.common.util.JsonUtil();
            RestTemplate restTemplate = new RestTemplate();
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            String jsp = js.toJsonNotSerializeNulls(pts);
            HttpEntity<String> request = new HttpEntity<>(jsp, headers);
            String url = SisVars.getPathGeoApi().concat("predio/proceso/creacion/div/actualizar/codigo");
            System.out.println("Url " + url + "\n" + jsp);
            ResponseEntity<ResultadoProceso> resultPost = restTemplate.postForEntity(url, request, ResultadoProceso.class);
            if (resultPost.hasBody()) {
                ResultadoProceso body = resultPost.getBody();
                if (body.getCodigoerror().equalsIgnoreCase("CRE002")) {
                    procDiv.setActivo(false);
                    manager.persist(procDiv);
                }
                return resultPost.getBody();
            } else {
                ResultadoProceso m = new ResultadoProceso();
                m.setCodigoerror("CRE001");
                m.setMensajeerror("Servicio no retorno datos.");
                return null;
            }

        } catch (Exception e) {
            ResultadoProceso m = new ResultadoProceso();
            m.setCodigoerror("CRE001");
            m.setMensajeerror(e.getMessage());
            LOG.log(Level.SEVERE, "", e);
            return m;
        }
    }

    /**
     * @param tempGid
     * @param codigo
     */
    public void asentarPoligonoTx(Long tempGid, String codigo) {
        LOG.warning("Modificar a servicio");
        // ELIMINAR EL PREDIO
        StringBuilder sb = new StringBuilder();
        sb.append("INSERT INTO ").append(this.predioTM.getTablename())
                .append(" (codigo, geom, ficha_alfanumerica) SELECT '").append(codigo)
                .append("', geom, '").append(this.getFichaUrlLocal(codigo))
                .append("' FROM ").append(this.predioTM.getTransTableName()).append(" WHERE gid = ")
                .append(tempGid);
        this.manager.executeNativeQuery(sb.toString(), null);
        this.syncPoligonoTx(tempGid, codigo);
    }

    /**
     * @param gid
     * @param codigo
     */
    public void syncPoligonoTx(Long gid, String codigo) {
        LOG.warning("Modificar a servicio");
        StringBuilder sb = new StringBuilder("UPDATE ").append(this.predioTM.getTransTableName())
                .append(" SET codigo = E'").append(codigo)
                .append("', ficha_alfanumerica = '").append(this.getFichaUrlLocal(codigo)).append("' ")
                .append(" WHERE gid = ").append(gid);

        this.manager.executeNativeQuery(sb.toString(), null);
    }

    /**
     * @param elimEvt
     */
    public void eliminarPredio(EliminacionPredioPost elimEvt) {

        String cod = elimEvt.getCodPredio();
        this.deshabilitarPredio(cod);
    }

    /**
     * @param division
     */
    public void actualizarDataDivision(GeoProcesoDivision division) {
        try {

//            Session sess = HiberUtil.getSession();
//            sess.update(division);
            for (GeoPrediosDivididos predio : division.getPredios()) {
                manager.update(predio);
            }
//            sess.flush();
        } catch (Exception e) {
            Logger.getLogger(GeoProcesosService.class.getName()).log(Level.SEVERE, null, e);
        }
    }

    /**
     * @param tempGid
     * @param codigo
     * @param numPredio
     * @param tipo
     */
    public void asentarPoligonoTx(Long tempGid, String codigo, BigInteger numPredio, String tipo) {
        StringBuilder sb = new StringBuilder();
        sb.append("INSERT INTO ").append(this.predioTM.getTablename())
                .append(" (codigo, geom, ficha_alfanumerica, nro_predio, tipo) SELECT '").append(codigo)
                .append("', geom, ?1, ?2, ?3 FROM ").append(this.predioTM.getTransTableName())
                .append(" WHERE gid = ").append(tempGid);
        this.manager.executeNativeQuery(sb.toString(), new Object[]{this.getFichaUrlLocal(codigo), numPredio, tipo});
        this.syncPoligonoTx(tempGid, codigo, numPredio, tipo);
    }

    /**
     * @param gid
     * @param codigo
     * @param numPredio
     * @param tipo
     */
    public void syncPoligonoTx(Long gid, String codigo, BigInteger numPredio, String tipo) {
        StringBuilder sb = new StringBuilder("UPDATE ").append(this.predioTM.getTransTableName())
                .append(" SET codigo = E'").append(codigo)
                .append("', ficha_alfanumerica = '").append(this.getFichaUrlLocal(codigo)).append("' ")
                .append(", nro_predio = ").append(numPredio).append(", tipo = '")
                .append(tipo.equalsIgnoreCase("U") ? "URBANO" : "RURAL").append("'").append(" WHERE gid = ")
                .append(gid);
        this.manager.executeNativeQuery(sb.toString(), null);
    }

    /**
     * Verifica si existe la manzana creada en Ct_manzanas clave de manzana de
     * 13 digitos
     *
     * @param mznCod Codigo de Manzana de 13 digitos
     * @return true si existe caso contrario false
     * @throws java.lang.Exception
     */
    public Boolean existeManzana(String mznCod) throws Exception {
        StringBuilder sb = new StringBuilder("SELECT true FROM ").append(this.predioTM.getCtManzanas()).append(" WHERE mzn_cod = ?1 ");
        return (Boolean) manager.getNativeQuery(sb.toString(), new Object[]{mznCod});
    }

    /**
     * @param mz Clave de la manzana del predio (3 digitos).
     * @param claveMzMatris Clave de la manzana del predio que se desmanbra (3
     * digitos). Solo para cuando se desmenbra de un predio caso contrario este
     * parametro es nulo.
     * @param predioAll
     * @throws GeoProcesosException
     */
    public void verificarValoraManzana(String mz, String claveMzMatris, com.origami.catastro.extras.geotx.model.PredioAllService predioAll) throws GeoProcesosException {
//        String name = mz.substring(0, 10) + mz.substring(11, 13);
        String name = mz;
        ValoraMnz valoraMz = this.dataBaseIb.getValoraMzn(name);
        if (valoraMz == null) {
            try {
                CtSectoresValor sectorValor = predioAll.getCtSectoresValor();
                if (sectorValor == null) {
                    JsfUtil.addErrorMessage("", "No se encontro sector de valor.");
                    throw new GeoProcesosException("No se encontro sector de valor.");
                } else {
                    ValoraMnz valoraMatrix = null;
                    if (!mz.equals(name)) {
                        if (claveMzMatris != null) {
                            valoraMatrix = this.dataBaseIb.getValoraMzn(mz);
                        }
                    }
                    valoraMz = new ValoraMnz(mz, mz.substring(4, 6),
                            mz.substring(6, 7), mz.substring(7, 8), mz.substring(8, 11), BigDecimal.ZERO,
                            Integer.valueOf(sectorValor.getNZona()), sectorValor.getCostoDeZ(), BigDecimal.ZERO);
                    if (valoraMatrix != null) {
                        // ASIGNAMOS EL TOTAL DE MANZANA DE LA CUAL SE DESMENBRO
                        valoraMz.setTotal(valoraMatrix.getTotal());
                        // Calculamos el costo de la zona
                        if (valoraMatrix.getTotal().doubleValue() > sectorValor.getTotalZona().doubleValue()) {
                            valoraMz.setCosto(sectorValor.getCostoDeZ());
                        } else {
                            valoraMz.setCosto(
                                    (valoraMatrix.getTotal().multiply(sectorValor.getCostoDeZ(), MathContext.DECIMAL32))
                                            .divide(sectorValor.getTotalZona(), 2, RoundingMode.HALF_UP));
                        }
                    }
                    // Ponderacion de la manzana
                    this.dataBaseIb.getManager().persist(valoraMz);
                }
            } catch (Exception e) {
                LOG.log(Level.SEVERE, mz, e);
                com.origami.common.util.JsfUtil.addErrorMessage("Error.", "No se pudo crear Registro en la tabla valora_mnz " + mz);
                throw new GeoProcesosException("No se pudo crear Registro en la tabla valora_mnz " + mz);
            }
        }
    }

    /**
     * Consulta en la tabla {@link EjeComercialPredio} en cualquier estado.
     * 1>>ACTIVO, 0>> INACTIVO
     *
     * @param predio predio verificar si esta es la {@link EjeComercialPredio}
     * @return Listado de ejes que se encuantra el predio.
     */
    public List<EjeComercialPredio> getEjeComercialPredio(CatPredio predio) {
        Map<String, Object> map = new HashMap<>();
        map.put("codCatastralPredio", predio.getClaveCat());
        map.put("estado", 1);
        // map.put("estado", 1);
        return this.dataBaseIb.getManager().findObjectByParameterList(EjeComercialPredio.class, map);
    }

    /**
     * Verifica si la {@code claveMatrixAnt} esta en la tabla
     * {@link EjeComercialPredio} Clona los datos del eje y registra el predio
     * nuevo en eje, para el caso que {@code claveMatrixAnt} entonces solo se
     * hara la consulta espacial, ademas permite verificar si el predio esta en
     * la tabla de {@link ValoraAfectacion}.
     *
     * @param predioMatriz Clave Catastral nueva del predio matriz, para el caso
     * que se nulo se asumira como la creacion de predio nuevo
     * @param predioNuevo Clave Catastral nueva del predio nuevo.
     * @param poly
     * @return {@link EjeComercialPredio} para nuevo predio.
     */
    public CtEjesValor verificarEjeValor(CatPredio predioMatriz, CatPredio predioNuevo, PredioAllService poly) {
        if (java.util.Objects.nonNull(predioNuevo)) {
            try {
                List<EjeComercialPredio> ejesPredio = null;
                // Verificamos que exista el registro del predio que se desmembro en la tabla
                // EjeComercialPredio
                // Si la clave es nula se asumira que es la creacion de un predio nuevo.
                if (java.util.Objects.nonNull(predioMatriz)) {
                    ejesPredio = this.getEjeComercialPredio(predioMatriz);
                    this.verificarValoraAfectacion(predioMatriz, predioNuevo, null, poly);
                }
                String sql = "SELECT CAST(cev.gid AS integer), cev.descripcion, cev.valor, cev.codigo, cev.estado, cev.buffer "
                        + "FROM " + this.ptm.getTransTableName() + " pt "
                        + "INNER JOIN geodata.ct_ejes_valor cev ON ST_intersects(St_Buffer(cev.geom, cev.buffer, 'endcap=flat join=round'), pt.geom) "
                        + "WHERE pt.codigo = ? ORDER BY cev.valor DESC LIMIT 1";
                List<CtEjesValor> ejesValor = this.dataBaseIb.getManager().nativeQuery(sql,
                        new Object[]{predioNuevo.getClaveCat()}, CtEjesValor.class);
                // SI EL PREDIO NO ESTA EN LA TABLA EjeComercialPredio VERIFICAMOS REALIZANDO LA
                // CONSULTA ESPACIAL.
                // QUE ESTE FUERA DEL RANDO CASO CONTRARIO LO AGREGAMOS A LA TABLA
                System.out.println("Verificando predio en eje: " + predioNuevo.getClaveCat());
                CtEjesValor cevPredioNuevo = null;
                if (Utils.isEmpty(ejesPredio)) {
                    if (Utils.isNotEmpty(ejesValor)) {
                        System.out.println("##Predio Nuevo en eje: " + ejesValor);
                        for (CtEjesValor cev : ejesValor) {
                            EjeComercialPredio ejeP = new EjeComercialPredio();
                            ejeP.setAfectacionPredio(BigDecimal.ZERO);
                            ejeP.setCodCatastralPredio(predioNuevo.getPredialant());
                            ejeP.setCodigoEjeComercial(cev.getCodigo());
                            ejeP.setEstado(Integer.valueOf(cev.getEstado()));
                            this.dataBaseIb.getManager().persist(ejeP);
                            cevPredioNuevo = cev;
                        }
                        return cevPredioNuevo;
                    }
                } else {
                    if (Utils.isNotEmpty(ejesValor)) {
                        System.out.println("##Copiando eje a predio nuevo... " + predioNuevo.getClaveCat());
                        for (EjeComercialPredio ecp : ejesPredio) {
                            List<EjeComercialPredio> ejeComercialPredio = this.getEjeComercialPredio(predioNuevo);
                            EjeComercialPredio ejePredioNuevo = new EjeComercialPredio();
                            if (Utils.isEmpty((Collection) ejeComercialPredio)) {
                                BeanUtils.copyProperties(ecp, ejePredioNuevo, new String[]{"id"});
                                ejePredioNuevo.setCodCatastralPredio(predioNuevo.getPredialant());
                                this.dataBaseIb.getManager().persist(ejePredioNuevo);
                                cevPredioNuevo = ejesValor.get(0);
                            }
                        }
                        return cevPredioNuevo;
                    }
                }
            } catch (NumberFormatException | BeansException e) {
                LOG.log(Level.SEVERE, "Procesando eje de clave matriz: " + predioMatriz.getClaveCat(), e);
            }
        } else {
            throw new GeoProcesosException(
                    "No se pudo crear Registro en la tabla EjeComercialPredio " + predioMatriz.getClaveCat());
        }
        return null;
    }

    /**
     * Verifica si la {@code claveMatrixAnt} esta en la tabla
     * {@link EjeComercialPredio} Clona los datos del eje y registra el predio
     * nuevo en eje, para el caso que {@code claveMatrixAnt} entonces solo se
     * hara la consulta espacial, ademas permite verificar si el predio esta en
     * la {@link ValoraAfectacion}.
     *
     * @param predioMatriz Clave Catastral nueva del predio matriz, para el caso
     * que se nulo se asumira como la creacion de predio nuevo
     * @param predioNuevo Clave Catastral nueva del predio nuevo.
     * @param gidPredioTx
     * @param pred
     * @return {@link EjeComercialPredio} para nuevo predio.
     */
    public CtEjesValor verificarEjeValorGidPredioTx(CatPredio predioMatriz, CatPredio predioNuevo,
            Integer gidPredioTx, PredioAllService pred) throws GeoProcesosException {
        if (pred == null) {
            pred = this.dataBaseIb.getDatosGraficosPredio(gidPredioTx, Arrays.asList("*"));
        }
        if (java.util.Objects.nonNull(gidPredioTx)) {
            try {
                List<EjeComercialPredio> ejesPredio = null;
                // Verificamos que exista el registro del predio que se desmembro en la tabla
                // EjeComercialPredio
                // Si la clave es nula se asumira que es la creacion de un predio nuevo.
                if (java.util.Objects.nonNull(predioMatriz)) {
                    System.out.println("Falta implementar eje de predio madre");
                    ejesPredio = this.getEjeComercialPredio(predioMatriz);
                }
                this.verificarValoraAfectacion(predioMatriz, predioNuevo, gidPredioTx, pred);
                // VERIFICA SI EL PREDIO ESTA EN EJE

                CtEjesValor eje = pred.getEjeC();
                // SI EL PREDIO NO ESTA EN LA TABLA EjeComercialPredio VERIFICAMOS REALIZANDO LA
                // CONSULTA ESPACIAL.
                // QUE ESTE FUERA DEL RANDO CASO CONTRARIO LO AGREGAMOS A LA TABLA
                System.out.println("Verificando predio en eje gid: " + gidPredioTx);
                if (eje != null) {
                    EjeComercialPredio ejeP = new EjeComercialPredio();
                    ejeP.setAfectacionPredio(BigDecimal.ONE);
                    ejeP.setCodCatastralPredio(predioNuevo.getClaveCat());
                    ejeP.setCodigoEjeComercial(eje.getCodigo());
                    ejeP.setEstado(Integer.valueOf(eje.getEstado()));
                    this.dataBaseIb.getManager().persist(ejeP);
                }
            } catch (Exception e) {
                LOG.log(Level.SEVERE, "Procesando eje de clave matriz: " + predioMatriz, e);
            }
        } else {
            throw new GeoProcesosException(
                    "No se pudo crear Registro en la tabla EjeComercialPredio " + predioMatriz.getClaveCat());
        }
        return null;
    }

    /**
     * Verifica si el {@code predioMatriz} se encuentra en la tabla
     * {@link ValoraAfectacion} si encuentra un registro copia y crea un nuevo
     * registro con los datos del {@code predioNuevo}, caso contrario no realiza
     * ninguna accion.
     *
     * @param predioMatriz {@link CatPredio} de donde esta saliendo el predio
     * nuevo.
     * @param predioNuevo {@link CatPredio} predio nue
     * @param gidPredioTx
     * @param poly
     */
    public void verificarValoraAfectacion(CatPredio predioMatriz, CatPredio predioNuevo, Integer gidPredioTx, PredioAllService poly) {
        try {
            if (poly == null) {
                poly = this.dataBaseIb.getDatosGraficosPredio(gidPredioTx, Arrays.asList("sectorValor", "bloques", "vias", "claseSuelo"));
            }

            System.out.println("Verificando ValoraAfectacion del predio matriz " + predioNuevo.getClaveCat());
            List<ValoraAfectacion> afectacionesPredio = null;
            if (Objects.nonNull(predioMatriz)) {
                Map<String, Object> map = new HashMap<>();
                map.put("codCatastralPredio", predioMatriz.getClaveCat());
                // map.put("estado", 1);
                afectacionesPredio = this.dataBaseIb.getManager()
                        .findObjectByParameterList(ValoraAfectacion.class, map);
            }
            // si devuelve registro se realiza la creacion de un nuevo con los datos del
            // predio nuevo
            if (Utils.isNotEmpty(afectacionesPredio)) {
                for (ValoraAfectacion valoraAfectacion : afectacionesPredio) {
                    ValoraAfectacion afectacionPredioNuevo = new ValoraAfectacion();
//                    BeanUtils.copyProperties(valoraAfectacion, afectacionPredioNuevo, new String[]{"id"});
                    afectacionPredioNuevo.setId(null);
                    afectacionPredioNuevo.setAfectacion(valoraAfectacion.getAfectacion());
                    afectacionPredioNuevo.setCosto(valoraAfectacion.getCosto());
                    afectacionPredioNuevo.setManzana(valoraAfectacion.getManzana());
                    afectacionPredioNuevo.setValorCalculado(valoraAfectacion.getValorCalculado());
                    afectacionPredioNuevo.setParroquia(valoraAfectacion.getParroquia());
                    afectacionPredioNuevo.setSector(valoraAfectacion.getSector());
                    afectacionPredioNuevo.setZona(valoraAfectacion.getZona());
                    afectacionPredioNuevo.setCodCatastralPredio(predioNuevo.getClaveCat());
                    afectacionPredioNuevo.setObservaciones("Registro generado automaticamante por la tarea");
                    this.dataBaseIb.getManager().persist(afectacionPredioNuevo);
                }
            } else {
                if (gidPredioTx != null) {
                    // OBTENEMOS EL SECTOR DE VALOR DONDE ESTA UBICADO EL PREDIO
                    CtSectoresValor sectorValorPredio = poly.getCtSectoresValor();
                    // VERIFICAR EN CAPA SECTORES DE VALOR
                    String name = predioNuevo.getClaveCat().substring(0, 10) + predioNuevo.getClaveCat().substring(11, 13);
                    ValoraMnz valoraMz = this.dataBaseIb.getValoraMzn(name);
                    if (sectorValorPredio != null) {
                        // SI EL VALOR DE COSTO DE ZONA ES DIFERENTE AL VALOR DE COSTO DE ZONA DEL REGISTRO DE MANZANA
                        // CREAMOS EL REGISTRO UN NUEVO REGISTRO EL LA TABLA AFECTACION
                        if (valoraMz != null) {
                            if (valoraMz.getCostoZona().doubleValue() != sectorValorPredio.getCostoDeZ().doubleValue()) {
                                ValoraAfectacion afectacionPredioNuevo = new ValoraAfectacion();
                                afectacionPredioNuevo.setCodCatastralPredio(predioNuevo.getClaveCat());
                                afectacionPredioNuevo.setManzana(name);
                                afectacionPredioNuevo.setObservaciones("Registro generado automaticamante por la tarea");
                                afectacionPredioNuevo.setParroquia(Utils.completarCadenaConCeros(predioNuevo.getParroquia() + "", 2));
                                afectacionPredioNuevo.setZona(Utils.completarCadenaConCeros(predioNuevo.getZona() + "", 1));
                                afectacionPredioNuevo.setSector(Utils.completarCadenaConCeros(predioNuevo.getSector() + "", 1));
                                afectacionPredioNuevo.setManzana(Utils.completarCadenaConCeros(predioNuevo.getMz() + "", 2));
                                afectacionPredioNuevo.setValorCalculado((valoraMz.getTotal().multiply(sectorValorPredio.getCostoDeZ(), MathContext.DECIMAL32))
                                        .divide(sectorValorPredio.getTotalZona(), 2, RoundingMode.HALF_UP));
                                afectacionPredioNuevo.setCosto(valoraMz.getCosto());
                                afectacionPredioNuevo.setAfectacion(afectacionPredioNuevo.getValorCalculado().divide(valoraMz.getCosto(), 6, RoundingMode.HALF_UP));
                                this.dataBaseIb.getManager().persist(afectacionPredioNuevo);
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Procesando ValoraAfectacion de clave matriz: " +(predioNuevo == null? "No existe clave" : predioNuevo.getClaveCat()), e);
        }
    }

    /**
     * @param predioNuevo
     * @param gid
     * @param catPredioClasificRuralCollection
     * @throws GeoProcesosException
     */
    public void verificarClasificacionsuelo(CatPredio predioNuevo, Integer gid, List<CatPredioClasificRural> catPredioClasificRuralCollection) throws GeoProcesosException {
        CtlgItem defaultUsoSuelo = null;
        if (Utils.isNotEmpty(catPredioClasificRuralCollection)) {
            defaultUsoSuelo = catPredioClasificRuralCollection.get(0).getUsoPredio();
        }
        try {
            List<CtCalidadSueloRuralPredio> calidadesPredio = findDivisionPolygonsCalidad(gid); //
            if (Utils.isEmpty(calidadesPredio)) {
                throw new GeoProcesosException("No se encontro calidad de suelo para uno de los predi");
            }
            List<CatPredioClasificRural> predioClasificRurals = new ArrayList<>();
            BigDecimal areaCalidades = BigDecimal.ZERO;
            for (CtCalidadSueloRuralPredio calidadPredio : calidadesPredio) {
                if (calidadPredio.getArea() == null) {
                    com.origami.common.util.JsfUtil.addErrorMessage("Error", "Error al obtner area del poligono con gid: " + calidadPredio.getGid());
                    throw new GeoProcesosException("Error al obtner area del poligono con gid: " + calidadPredio.getGid());
                }
                if (calidadPredio.getArea().doubleValue() == 0) {
                    com.origami.common.util.JsfUtil.addErrorMessage("Error", "El poligono con gid: " + calidadPredio.getGid() + " retorno area = 0 ");
                    throw new GeoProcesosException("El poligono con gid: " + calidadPredio.getGid() + " retorno area = 0 ");
                }
//                for (CatPredioClasificRural cpr : catPredioClasificRuralCollection) {
//                    if (cpr.getCalidadSuelo().getOrden() == calidadPredio.getCalidadSuelo() && cpr.getSectorHomogeneo().getId() == calidadPredio.getSectorHomogeneo().longValue()) {
//                        System.out.println(" cpr.getCalidadSuelo().getOrden() " + cpr.getCalidadSuelo().getOrden());
//                        System.out.println(" cpr.getSectorHomogeneo().getId() " + cpr.getSectorHomogeneo().getId());
//                        return;
//                    }
//                }
                areaCalidades = areaCalidades.add(calidadPredio.getArea());
                CtlgItem usoSueloTemp = null;
                CtlgItem itemSectorHomogeneo = new CtlgItem(calidadPredio.getSectorHomogeneo().longValue());
                CtlgItem calidadSuelo = (CtlgItem) EntityBeanCopy.clone(this.catalogos.getItemByPadre(calidadPredio.getSectorHomogeneo(), calidadPredio.getCalidadSuelo()));
                if (Utils.isNotEmpty(catPredioClasificRuralCollection)) {
                    for (CatPredioClasificRural pmatriz : catPredioClasificRuralCollection) {
                        if (pmatriz.getSectorHomogeneo().equals(itemSectorHomogeneo)) {
                            if (Objects.equals(pmatriz.getCalidadSuelo(), calidadSuelo)) {
                                usoSueloTemp = pmatriz.getUsoPredio();
                            }
                        }
                    }
                }
                CatPredioClasificRural clasificRural = new CatPredioClasificRural();
                if (calidadPredio.getCodigoUsoSuelo() == null) {
                    if (usoSueloTemp == null) {
                        clasificRural.setUsoPredio(defaultUsoSuelo);
                    } else {
                        clasificRural.setUsoPredio(usoSueloTemp);
                    }
                } else {
                    clasificRural.setUsoPredio(this.catalogos.getItemByCatalagoOrder("predio.uso_solar", calidadPredio.getCodigoUsoSuelo()));
                }
                clasificRural.setPredio(predioNuevo);
                clasificRural.setUsuario(this.userSession.getNameUser());
                clasificRural.setEstado(EstadosPredio.ACTIVO);
                clasificRural.setFecha(new Date());
                clasificRural.setSectorHomogeneo(itemSectorHomogeneo);
                clasificRural.setCalidadSuelo(calidadSuelo);
                clasificRural.setSuperficie(calidadPredio.getArea().divide(BigDecimal.valueOf(10000.00)));

                // AGREGAMOS UNA NUEVA CALIDAD PARA LA PARTE ALFANUMERICA
                BigDecimal valor = listenerEvt.valorTerrenoRural(clasificRural);
                if (valor != null || valor.doubleValue() > 0) {
                    clasificRural.setValorUnitarioHectareaTerreno(valor);
                    clasificRural.setValorTerreno(valor.multiply(clasificRural.getSuperficie()).setScale(4, RoundingMode.HALF_UP));
                }

                clasificRural = (CatPredioClasificRural) this.dataBaseIb.getManager().persist(clasificRural);
                predioClasificRurals.add(clasificRural);
                // ASIGNAMOS LA CLAVE DEL NUEVO PREDIO AL LA CALIDAD DEL SUELO NUEVA
                calidadPredio.setCodigo(predioNuevo.getClaveCat());
                calidadPredio.setNumPredio(predioNuevo.getNumPredio());
                System.out.println("Generando clasificacion de suelo para predio nuevo " + predioNuevo.getNumPredio());
            }
            // Borramos las calidades enteriores
            if (Utils.isNotEmpty(catPredioClasificRuralCollection)) {
                this.dataBaseIb.getManager().deleteList(catPredioClasificRuralCollection);
            }
            // GUARDAMOS LAS CALIDADES NUEVAS ENCONTRADAS
            predioNuevo.setCatPredioClasificRuralCollection(predioClasificRurals);
        } catch (GeoProcesosException e) {
            LOG.log(Level.SEVERE, "ct_calidad_suelo_rural_predio " + gid, e);
            throw new GeoProcesosException("No se encontro calidad del suelo para el gid: " + gid);
        }

    }

    /**
     * @param predioNuevo
     * @param gid
     * @param defaultUsoSuelo
     * @throws GeoProcesosException
     */
    public void verificarClasificacionsuelo1(CatPredio predioNuevo, PredioAllService gid, CtlgItem defaultUsoSuelo) throws GeoProcesosException {
        try {
//            List<CtCalidadSueloRuralPredio> calidadesPredio = findDivisionPolygonsCalidad(gid); //
            List<CtCalidadSueloRuralPredio> calidadesPredio = gid.getClSueloRural();
            if (Utils.isEmpty(calidadesPredio)) {
                throw new GeoProcesosException("No se encontro calidad de suelo para uno de los predios nuevos ");
            }
            List<CatPredioClasificRural> predioClasificRurals = new ArrayList<>();
            BigDecimal areaCalidades = BigDecimal.ZERO;
            for (CtCalidadSueloRuralPredio calidadPredio : calidadesPredio) {
                if (calidadPredio.getArea() == null) {
                    com.origami.common.util.JsfUtil.addErrorMessage("Error", "Error al obtner area del poligono con gid: " + calidadPredio.getGid());
                    throw new GeoProcesosException("Error al obtner area del poligono con gid: " + calidadPredio.getGid());
                }
                if (calidadPredio.getArea().doubleValue() == 0) {
                    com.origami.common.util.JsfUtil.addErrorMessage("Error", "El poligono con gid: " + calidadPredio.getGid() + " retorno area = 0 ");
                    throw new GeoProcesosException("El poligono con gid: " + calidadPredio.getGid() + " retorno area = 0 ");
                }
                areaCalidades = areaCalidades.add(calidadPredio.getArea());
                CtlgItem itemSectorHomogeneo = new CtlgItem(calidadPredio.getSectorHomogeneo().longValue());
                CtlgItem calidadSuelo = (CtlgItem) EntityBeanCopy.clone(this.catalogos.getItemByPadre(calidadPredio.getSectorHomogeneo(), calidadPredio.getCalidadSuelo()));
                CatPredioClasificRural clasificRural = new CatPredioClasificRural();
                if (calidadPredio.getCodigoUsoSuelo() == null) {
                    clasificRural.setUsoPredio(defaultUsoSuelo);
                } else {
                    clasificRural.setUsoPredio(this.catalogos.getItemByCatalagoOrder("predio.uso_solar", calidadPredio.getCodigoUsoSuelo()));
                }
                clasificRural.setPredio(predioNuevo);
                clasificRural.setUsuario(this.userSession.getNameUser());
                clasificRural.setEstado(EstadosPredio.ACTIVO);
                clasificRural.setFecha(new Date());
                clasificRural.setSectorHomogeneo(itemSectorHomogeneo);
                clasificRural.setCalidadSuelo(calidadSuelo);
                clasificRural.setSuperficie(calidadPredio.getArea().divide(BigDecimal.valueOf(10000.00)));

                // AGREGAMOS UNA NUEVA CALIDAD PARA LA PARTE ALFANUMERICA
                BigDecimal valor = listenerEvt.valorTerrenoRural(clasificRural);
                if (valor != null || valor.doubleValue() > 0) {
                    clasificRural.setValorUnitarioHectareaTerreno(valor);
                    clasificRural.setValorTerreno(valor.multiply(clasificRural.getSuperficie()).setScale(4, RoundingMode.HALF_UP));
                }

                clasificRural = (CatPredioClasificRural) this.dataBaseIb.getManager().persist(clasificRural);
                predioClasificRurals.add(clasificRural);
                // ASIGNAMOS LA CLAVE DEL NUEVO PREDIO AL LA CALIDAD DEL SUELO NUEVA
                calidadPredio.setCodigo(predioNuevo.getClaveCat());
                calidadPredio.setNumPredio(predioNuevo.getNumPredio());
                System.out.println("Generando clasificacion de suelo para predio nuevo " + predioNuevo.getNumPredio());
            }
            // GUARDAMOS LAS CALIDADES NUEVAS ENCONTRADAS
            predioNuevo.setCatPredioClasificRuralCollection(predioClasificRurals);
        } catch (GeoProcesosException e) {
            LOG.log(Level.SEVERE, "ct_calidad_suelo_rural_predio " + gid, e);
            throw new GeoProcesosException("No se encontro calidad del suelo para el gid: " + gid);
        }

    }

    /**
     * @param claveCat
     * @return
     * @throws GeoProcesosException
     */
    public List<CtCalidadSueloRuralPredio> findDivisionPolygonsCalidad(String claveCat) throws GeoProcesosException {
        this.valid.checkPredioPolygonConflictosCalidad(claveCat);
        List<CtCalidadSueloRuralPredio> calidadesPredio = dataBaseIb.getManager().nativeQuery(QueryGeo.consultarCalidadSueloByClave, new Object[]{claveCat}, CtCalidadSueloRuralPredio.class);
        if (Utils.isEmpty(calidadesPredio)) {
            com.origami.common.util.JsfUtil.addErrorMessage("Error", "No se encontro calidad de suelo para uno de los predios nuevos.");
            throw new GeoProcesosException("No se encontro calidad de suelo para uno de los predios nuevos ");
        }
        return calidadesPredio;
    }

    /**
     * @param gid
     * @return
     * @throws GeoProcesosException
     */
    public List<CtCalidadSueloRuralPredio> findDivisionPolygonsCalidad(Integer gid) throws GeoProcesosException {
        this.valid.checkPredioPolygonConflictosCalidad(gid);
        PredioAllService geoP = this.dataBaseIb.getDatosGraficosPredio(gid, Arrays.asList("claseSuelo", "vias"));
        List<CtCalidadSueloRuralPredio> calidadesPredio = geoP.getClSueloRural();
        if (Utils.isEmpty(calidadesPredio)) {
            com.origami.common.util.JsfUtil.addErrorMessage("Error", "No se encontro calidad de suelo para uno de los predios nuevos.");
            throw new GeoProcesosException("No se encontro calidad de suelo para uno de los predios nuevos ");
        }
        return calidadesPredio;
    }

    public List<CtCalidadSueloRuralPredio> findDivisionPolygonsCalidad(PredioAllService poly) throws GeoProcesosException {
//        this.valid.checkPredioPolygonConflictosCalidad(poly);
//        List<CtCalidadSueloRuralPredio> calidadesPredio = dataBaseIb.getManager().nativeQuery1(QueryGeo.consultarCalidadSuelo, new Object[]{gid}, CtCalidadSueloRuralPredio.class);
        List<CtCalidadSueloRuralPredio> calidadesPredio = poly.getClSueloRural();
        if (Utils.isEmpty(calidadesPredio)) {
            com.origami.common.util.JsfUtil.addErrorMessage("Error", "No se encontro calidad de suelo para uno de los predios nuevos.");
            throw new GeoProcesosException("No se encontro calidad de suelo para uno de los predios nuevos ");
        }
        return calidadesPredio;
    }

    /**
     * @param codigo
     * @return
     */
    public String getFichaUrlLocal(String codigo) {
        // http://172.16.8.125/sgmEE/faces/vistaprocesos/catastro/fichaPredial/fichaPredial.xhtml?dswid=-2195
        return this.getUrlLocal() + "/faces/vistaprocesos/catastro/fichaPredial/fichaPredial.xhtml?claveCat=" + codigo;
    }

    /**
     * @return
     */
    protected String getUrlLocal() {
        return "http://172.16.8.125/sgmEE";
    }
    
    public PredioAllService obtenerDatosGrafico(Integer gidPredio){
        return this.dataBaseIb.getDatosGraficosPredio(gidPredio, Arrays.asList("*"));
    }

}
