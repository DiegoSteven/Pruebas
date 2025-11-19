/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.database;

import com.origami.common.util.Utils;
import com.origami.sgm.entities.models.EstadosPredio;

import java.util.Date;

/**
 * @author Equipo Origami :v
 */
public class Querys {

    /* CONSULTAS PARA ACLSERVICE */
    public static String getUsuariobyUserPass = "select e from AclUser e where e.usuario = :user and e.pass = :pass and e.sisEnabled=true";
    public static String getAclUserByCiRucEnte = "select u from AclUser u where u.ente.ciRuc = :id";
    public static String getAclUserByUser = "select u from AclUser u where u.usuario = :user";
    public static String getEnteByUsername = "select u.ente from AclUser u where u.usuario = :user";
    public static String getAclUserTecnicosByRol = "select n2 from AclUser n2 join n2.aclRolCollection f2 where f2.id = :idRol AND n2.userIsDirector = false AND n2.sisEnabled = "
            + SchemasConfig.FILTER_ESTADO + "";
    public static String getEnteByIdent = "select e from CatEnte e where e.ciRuc = :ciRuc";
    public static String getIdAclRolByDepts = "select a from AclRol a where a.departamento = :dept AND a.estado= " + SchemasConfig.FILTER_ESTADO + "";

    public static String getListAclRolByDep = "select e from AclRol e where e.departamento.id=:departamento and e.estado = " + SchemasConfig.FILTER_ESTADO + " ORDER BY e.nombre ASC";
    public static String getListAclUserByRol = "SELECT a FROM AclUser a INNER JOIN a.aclRolCollection r WHERE r.id = :idRol AND a.sisEnabled = TRUE ORDER BY a.usuario";
    public static String getListAclRolByDepNull = "select e from AclRol e where e.departamento IS NULL and e.estado = " + SchemasConfig.FILTER_ESTADO + " ORDER BY e.nombre ASC";
    public static String getGeDepartamentoByEstado = "select a from GeDepartamento a where a.estado = :estado";
    public static String getHistoricoTramiteById = "SELECT ht FROM HistoricoTramites ht WHERE ht.id = :id";
    public static String getEstadoHistoricoTramiteById = "SELECT ht.estado FROM HistoricoTramites ht WHERE ht.id = :id";
    public static String getCatPredioEdificacionByPredio = "SELECT v FROM CatPredioEdificacion v WHERE v.predio.id = :predio";
    /* CONSULTAS PARA VENTANILLAPUBLICA */

    /* CONSULTAS TRAMITES */
    public static String getHistoricProceduresByProcId = "SELECT ht FROM HistoricoTramites ht Where ht.idProceso = :idprocess";
    public static String getHistoricProceduresByProcIdTemp = "SELECT ht FROM HistoricoTramites ht Where ht.idProcesoTemp = :idprocess";
    public static String getGeTipoTramiteById = "select u from GeTipoTramite u where u.tipoProceso.id = :id and u.estado = true order by u.descripcion asc";
    public static String getHistoricoTramitesByEnte = "select e from HistoricoTramites e where e.solicitante = :persona ORDER BY e.id DESC";

    /* CONSULTAS CATASTRO */
    public static String getMaxSolar = "SELECT COALESCE(MAX(cp1.solar), 0) FROM CatPredio cp1 WHERE cp1.provincia =:provincia AND cp1.canton =:canton "
            + "AND cp1.parroquia =:parroquia AND cp1.zona = :zonap and cp1.sector=:sectorp AND cp1.mz=:mzp "
            + "AND cp1.estado IN ('" + EstadosPredio.ACTIVO + "','" + EstadosPredio.PENDIENTE + "','" + EstadosPredio.INACTIVO + "') AND cp1.solar < (CASE WHEN cp1.tipoPredio = 'U' THEN 900 ELSE 10000 END)";
    public static String getMaxUnidad = "SELECT COALESCE(MAX(cp1.unidad), 0) FROM CatPredio cp1 WHERE cp1.zona = :zonap and cp1.sector=:sectorp AND cp1.mz=:mzp  AND cp1.parroquia =:parroquia AND cp1.provincia =:provincia AND cp1.canton =:canton AND cp1.bloque=:bloquep AND cp1.piso=:pisop AND cp1.estado IN ('"
            + EstadosPredio.ACTIVO + "','" + EstadosPredio.PENDIENTE + "')";

    public static String getPredioByNumPredio = "SELECT cp1 FROM CatPredio cp1 WHERE cp1.numPredio = :numPredio";
    public static String getPredioByClaveCat = "SELECT cp1 FROM CatPredio cp1 WHERE cp1.claveCat = :claveCat";
    public static String getPredioByCodCat = "SELECT cp1 FROM CatPredio cp1 WHERE cp1.zona = :zonap and cp1.sector=:sectorp AND cp1.mz=:mzp AND cp1.solar=:solarp AND cp1.bloque=:bloquep AND cp1.piso=:pisop AND cp1.unidad=:unidadp AND cp1.provincia =:provincia AND cp1.canton =:canton AND cp1.parroquia =:parroquia";
    public static String getPrediosActivos = "SELECT cp1 FROM CatPredio cp1 WHERE cp1.estado='A'";
    public static String getMaxCatPredio = "SELECT MAX(cp.numPredio) FROM CatPredio cp ";

    /* ACL MENU DEL TEMPLATE */
    public static String getMenuBar = "SELECT mb1 FROM PubGuiMenubar mb1 WHERE mb1.identificador = :ident";
    public static String getMenusOrdenadosPadre = "SELECT m1 FROM PubGuiMenu m1 WHERE m1.menuPadre = :menuPadre ORDER BY m1.numPosicion ASC";
    public static String getMenusOrdenadosBar = "SELECT m1 FROM PubGuiMenu m1 WHERE m1.menubar = :menuBar ORDER BY m1.numPosicion ASC ";
    public static String getCatEdfPropList = "SELECT cp1 FROM CatEdfProp cp1 WHERE cp1.categoria.id=:idCateg ORDER BY cp1.nombre ASC";
    public static String getCatEdfPropListOracle = "SELECT cp1 FROM CatEdfProp cp1 WHERE cp1.categoria.id=:idCateg AND cp1.extras.estado = 'A' ORDER BY cp1.nombre ASC";
    public static String getCatEdificacionesByPredio = "SELECT p FROM CatPredioEdificacion p WHERE p.predio.id = :predioId AND p.estado = 'A' order by p.noEdificacion asc ";
    public static String edificacionesPredioNumEdificacion = "SELECT p FROM CatPredioEdificacion p WHERE p.predio.id = :predioId AND p.noEdificacion = :noEdificacion AND p.estado = 'A' order by p.noEdificacion asc ";
    public static String getNumeroEdificacionesByPredio = "SELECT COUNT(p) FROM CatPredioEdificacion p WHERE p.predio.id = :predioId AND p.estado = 'A'";
    public static String getCtlgItemaASC = "SELECT i1 FROM CtlgItem i1 WHERE i1.catalogo.nombre=:catalogo ORDER BY i1.orden ASC";

    public static String getCatCatonxCodNac = "SELECT i1 FROM CatCaton i1 WHERE i1.codNac=:codNac";
    public static String getCatProvinciaxCodNac = "SELECT i1 FROM CatProvincia i1 WHERE i1.codNac=:codNac";

    public static String getCtlgItemaAvaluosASC = "SELECT i1 FROM CtlgItem i1 WHERE i1.catalogo.nombre=:catalogo AND referencia is null ORDER BY i1.valor ASC";
    public static String getCtlgItemabyPadreASC = "SELECT i1 FROM CtlgItem i1 WHERE i1.padre=:padre AND referencia =:referencia ORDER BY i1.orden ASC";
    public static String getCtlgItemByCatalogoValor = "select e from CtlgItem e where e.catalogo.nombre = :catalogo and e.valor = :valor";
    public static String getUserConMenosTareas = "Select u from UserConTareas u where u.estado='A' and u.rolUser=:codigo and u.peso in (select min(t.peso) from UserConTareas t where t.estado='A' and t.rolUser=:codigorol)";
    public static String getMaxNumFichaByTipo = "SELECT max(reg1.numFicha) FROM RegFicha reg1 WHERE reg1.tipo.id=:tipo";

    public static String getParroquiasByCanton = "SELECT c FROM CatCanton c INNER JOIN c.idProvincia p WHERE c.codigoNacional = :codigoNacional AND p.codNac=:codNac";

    // CatEscritura
    public static String getCatEscrituraByPredioUltima = "SELECT e FROM CatEscritura e WHERE e.predio = :predio and e.estado = 'A' ORDER BY e.id DESC ";

    // CatPredioPropietario
    public static String getCatPropietariosByPredio = "SELECT p FROM CatPredioPropietario p WHERE p.predio.id=:id AND p.estado = '" + EstadosPredio.ACTIVO + "'";
    public static String getCatPropietariosByPredioTemp = "SELECT p FROM CatPredioPropietario p WHERE p.predio.id=:id AND p.estado = '" + EstadosPredio.TEMPORAL + "'";
    public static String getCatPropietarioByEscritura = "SELECT p.propietario FROM CatEscrituraPropietario p WHERE p.escritura.id=:idEscritura";
    public static String getCatEscrituraPropietario = "SELECT p FROM CatEscrituraPropietario p WHERE p.propietario.id=:propietarioId";

    /**
     * El query realiza una busqueda con 'LIKE' y los que tengan estado 'A'.
     * Necesita los parametros nombres, esPersona. Los oredna por el nombre.
     */
    public static String CatEnteByNombresList = "SELECT c FROM CatEnte c WHERE UPPER(c.nombres) LIKE UPPER(:nombres) AND c.esPersona = :esPersona AND c.estado = 'A' ORDER BY c.nombres ASC";
    /**
     * El query realiza una busqueda con 'LIKE' y los que tengan estado 'A'.
     * Necesita los parametros apellidos, esPersona. Los ordena por el apellido.
     */
    public static String CatEnteByApellidoslList = "SELECT c FROM CatEnte c WHERE UPPER(c.apellidos) LIKE UPPER(:apellidos) AND c.esPersona = :esPersona AND c.estado = 'A' ORDER BY c.apellidos ASC";

    /**
     * El query realiza una busqueda con 'LIKE' y los que tengan estado 'A', los
     * ordena por el campo razonSocial. Necesita los parametros apellidos,
     * esPersona.
     */
    public static String CatEnteByRazonSocialListAct = "SELECT c FROM CatEnte c WHERE UPPER(c.razonSocial) LIKE UPPER(:razonSocial) AND c.estado = 'A' ORDER BY c.razonSocial ASC";
    public static String getIdEnte = "SELECT c.id FROM CatEnte c WHERE c.ciRuc = :ciRuc";
    public static String predios = "SELECT p FROM CatPredio p";
    public static String getPrediosById = "SELECT p FROM CatPredio p WHERE p.id =:predioID";
    public static String numPrediosActivos = "SELECT COUNT(p) FROM CatPredio p WHERE p.estado='A'";
    public static String numPredios = "SELECT COUNT(p) FROM CatPredio p";
    public static String numPrediosInactivos = "SELECT COUNT(p) FROM CatPredio p WHERE p.estado='I'";
    public static String numPrediosHistorico = "SELECT COUNT(p) FROM CatPredio p WHERE p.estado='H'";
    // IMPUESTO PREDIAL RURAL
    public static String parroquiasRurales = "SELECT p FROM CatParroquia p WHERE p.id IN (2,3) AND p.estado=true ORDER BY p.descripcion";

    // EMISIONES
    public static String emisionesByTipoAnio = "SELECT COUNT(e) FROM RenLiquidacion e WHERE e.tipoLiquidacion.id=:tipoLiquidacion AND e.anio=:anio";
    public static String cantidadObrasByAnio = "SELECT COUNT(o) FROM MejObra o WHERE o.anio=:anio";
    public static String cantidadSumasAnuales = "SELECT COUNT(s) FROM CatPredioSumasAnualesUbicacion s WHERE s.anio=:anio";
    public static String rangosAnualesUrb = "SELECT COUNT(*) FROM  sgm_app.cat_rango_avaluos  WHERE ? BETWEEN anio_desde AND anio_hasta";
    public static String rangosAnualesRur = "SELECT COUNT(*) FROM  sgm_app.cat_rango_avaluos_rusticos  WHERE ? BETWEEN anio_desde AND anio_hasta";

    // PAGOS
    public static String bancos = "SELECT b FROM RenEntidadBancaria b WHERE b.estado = true and b.tipo = 1";

    // CERTIFICADO AVALUOS
    public static String getCertificadoAval = "select e from CatCertificadoAvaluo e where e.codigo = :codigo and e.estado = " + SchemasConfig.FILTER_ESTADO + "";
    public static String getCertificadobyId = "select e from CatCertificadoAvaluo e where e.id = :id and e.estado = " + SchemasConfig.FILTER_ESTADO + "";

    public static String getFotosPredioMercado = "select e from FotoPredio e where e.codPredio = :codPredio and e.sisEnabled=true";
    public static String getFotosIdPredio = "select e from FotoPredio e where e.idPredio = :predio ORDER BY e.id DESC";
    public static String getFotosBloquePredio = "select e from FotoPredio e where e.bloque IS NOT NULL AND e.codPredio = :codPredio ORDER BY e.id DESC";
    public static String getFotosIdPredioBloque = "select e from FotoPredio e where e.bloque = :bloque";
    public static String getFotosInquilinato = "select e from FotoPredio e where e.idquilinino = :idinquilino ORDER BY e.id DESC";
    public static String getCtlgItemByParent = "select e from CtlgItem e where e.padre = :padre ORDER BY e.orden";
    public static String getFotosCementerio = "select e from CemFoto e where e.cementerio.id = :idCementerio and e.estado = true ORDER BY e.id DESC";
    public static String getDocsCementerio = "select e from CemDocumento e where e.cementerio.id = :idCementerio and e.estado = true ORDER BY e.id DESC";

    // CENSO CAT
    // ORDENES DE TRABAJO
    public static String getOrdenes(String cond) {
        return "select e from OrdenTrabajo e where " + cond;
    }

    public static String getPrediosPendientes = "select e from OrdenDet e where e.estadoDet = 'P' and e.datoAct is not null and e.predio is not null";
    public static String getPropietario = "select e from CatPredioPropietario e where e.ente.ciRuc = :identificacion and e.predio.numPredio = :numPredio";

    public static String getCatalogo = "select e from CtlgItem e where e.catalogo.nombre = :nombre and e.referencia = :referencia";

    /*
     * ESCRITURAS
     */
    public static String getEscriturasByPredio = "SELECT e FROM CatEscritura e WHERE e.predio = :predio ORDER BY e.fecCre DESC";
    public static String getEscriturasRpi = "SELECT e FROM CatEscritura e WHERE e.estado = 'X' AND e.fecInscripcion is not null and e.usuarioRpi is not null ORDER BY e.fecCre DESC";

    public static String getDepreciacion(Integer vidautil, Integer panios, Long estado) {
        String rango_depreciacion = "SELECT  " + " (CASE " + "when  " + estado + " = 86 then rd.nuevo " + "when  "
                + estado + " = 43 then rd.bueno " + "when  " + estado + " = 46 then rd.regular " + "when  " + estado
                + " = 45 then rd.malo " + "when  " + estado + " = 47 then rd.obsoleto else 0 end) as valor  "
                + "FROM sgm_app.rangos_depreciacion rd  " + "WHERE rd.anios = " + "(CASE WHEN " + panios + " = "
                + Utils.getAnio(new Date()) + "  THEN 1 " + "ELSE " + (Utils.getAnio(new Date()) - panios) + " END) "
                + "AND " + vidautil + " BETWEEN rd.vidautildesde AND rd.vidautilhasta";
        return rango_depreciacion;
    }

    /* FUSIONAR PREDIOS */
    public static String getLisPrediosByManzana = "SELECT p FROM CatPredio p WHERE p.parroquia = :parroquia AND p.zona = :zona AND p.sector = :sector AND p.mz = :mz ORDER BY p.parroquia, p.zona, p.sector, p.mz, p.solar, p.bloque, p.piso, p.unidad";
    public static String getMaxCodeByManzana = "SELECT MAX(p.solar) FROM CatPredio p WHERE p.parroquia = :parroquia AND p.zona = :zona AND p.sector = :sector AND p.mz = :mz ";
    public static String getDetallesEdificacion = "SELECT c FROM CatPredioEdificacionProp c WHERE c.edificacion.id = :idEdificacion";

    public static String getPredioS4ByPredio = "SELECT c FROM CatPredioS4 c WHERE c.predio.id = :idPredio";
    public static String getPredioS6ByPredio = "SELECT c FROM CatPredioS6 c WHERE c.predio.id = :idPredio";
    public static String getFotosByPredio = "SELECT f FROM FotoPredio f WHERE f.idPredio = :idPredio";

    public static String getProps = "SELECT c FROM CatEdfProp c LEFT OUTER JOIN c.catPredioEdificacionPropCollection prop WHERE prop.edificacion.id = :idEdificacion AND prop.id = :idProp";
    public static String getCatEdfCategPropByEstado = "SELECT c FROM CatEdfCategProp c WHERE c.extras.estado = :estado ORDER BY c.guiOrden ASC ";
    public static String getCatEdfCategPropByEstadoId = "SELECT c FROM CatEdfCategProp c WHERE c.id = :id AND c.extras.estado = 'A' ORDER BY c.guiOrden ASC";
    public static String getCatEdfPropByEstadoAndCategoria = "SELECT c FROM CatEdfProp c WHERE c.extras.estado = :estado AND c.categoria.id = :idCategoria";
    public static String edificacionesByPredio = "SELECT c FROM CatPredioEdificacion c INNER JOIN c.predio p WHERE p.id = :idPredio AND c.estado = 'A' ORDER BY c.noEdificacion ASC ";

    public static String getIdEscrituraActual = "SELECT max(e.idEscritura)  FROM CatEscritura e WHERE e.predio = :predio";
    public static String getIdEscrituraAnt = "select max(e.idEscritura)" + " from CatEscritura e"
            + " where e.predio = :predio" + " and e.idEscritura < "
            + " (select max(c.idEscritura) from CatEscritura c where c.predio = :predio1)";

    // PROPIEDAD HORIZONTAL
    public static String getPHsByMatriz = "SELECT p FROM CatPredio p WHERE p.predioRaiz = :predioRaiz AND p.estado in (:estado) ORDER BY p.parroquia, p.zona, p.sector, p.mz, p.solar, p.bloque, p.piso, p.unidad";
    public static String getEscriturasByPredioDesc = "SELECT e FROM CatEscritura e INNER JOIN e.predio p WHERE p.id = :idPredio ORDER BY e.fecCre DESC";
    public static String getEscriturasByPredioDescId = "SELECT e FROM CatEscritura e INNER JOIN e.predio p WHERE p.id = :idPredio AND e.estado IN ('" + EstadosPredio.ACTIVO + "') ORDER BY e.idEscritura DESC";
    public static String getEscriturasByPredioDescIdTemp = "SELECT e FROM CatEscritura e INNER JOIN e.predio p WHERE p.id = :idPredio AND e.estado = '" + EstadosPredio.TEMPORAL + "' ORDER BY e.idEscritura DESC";
    // GET AVALUOS COEFICIENTES:
    public static String getAvaluosCoeficientesSolar = "SELECT a FROM AvalCoeficientesSuelo a WHERE a.anioInicio =:anioInicio AND a.anioFin =:anioFin  AND a.categoriaSolar.id =:categoriaSolar";
    public static String getAvaluosCoeficientesConstruccion = "SELECT a FROM AvalCoeficientesSuelo a WHERE a.anioInicio =:anioInicio AND a.anioFin =:anioFin  AND a.categoriaConstruccion.id =:categoriaConstruccion";
    public static String getAvalCoeficientesSueloByCategoriaSolar = "SELECT a FROM AvalCoeficientesSuelo a WHERE a.categoriaSolar.id =:categoriaSolar AND a.anioInicio =:anioInicio AND a.anioFin =:anioFin";
    public static String getAvalCoeficientesSueloByCategoriaConstruccion = "SELECT a FROM AvalCoeficientesSuelo a WHERE a.categoriaConstruccion.id =:categoriaConstruccion AND a.anioInicio =:anioInicio AND a.anioFin =:anioFin";
    public static String getEdadesXZona = "SELECT acp FROM AvalEdadZonaConst acp WHERE acp.zona = :zon AND acp.parroquia = :parr";
    public static String getDepreciacion = "SELECT a FROM AvalDepreciacionSolar a WHERE a.anioInicio =:anioInicio AND a.anioFin =:anioFin";

    public static String getCtlgItemaByCultivos = "SELECT i1 FROM CtlgItem i1 WHERE i1.padre=:padre ORDER BY i1.orden ASC";
    public static String getCtlgItemaByCultivosHijos = "SELECT i1 FROM CtlgItem i1 WHERE i1.hijo=:hijo ORDER BY i1.orden ASC";
    public static String getFinanciamientoPredio = "SELECT f FROM FinanPrestamoPredio f WHERE f.predio = :predio";

    public static String getCiudadano(String ciuCedRuc) {
        return "SELECT c FROM CiuCiudadano c WHERE c.ciuCedRuc = '" + ciuCedRuc + "'";
    }

    public static String getAvaluosHistoricoActualizados = "SELECT a FROM CatPredioAvalHistorico a WHERE a.predio.id =:predioId AND a.anioInicio =:anioInicio AND a.anioFin =:anioFin ORDER BY a.fechaActualizacion DESC";
    public static String getAllAvaluosHistoricoActualizados = "SELECT a FROM CatPredioAvalHistorico a WHERE a.anioInicio =:anioInicio AND a.anioFin =:anioFin";

    public static String getAvalValorSueloByKey = "SELECT c FROM AvalValorSuelo c WHERE c.parroquia =:parroquia AND c.zona =:zona "
            + "AND c.sector =:sector AND c.mz =:mz AND c.anioInicio =:anioInicio AND c.anioFin =:anioFin AND c.solar =:solar";

    public static String existenPropietarios = "SELECT c FROM CatPredioPropietario c INNER JOIN c.predio p WHERE p.id = :idPredio AND c.estado = :estado";
    public static String existePropietario = "SELECT c FROM CatPredioPropietario c INNER JOIN c.predio p INNER JOIN c.ente e WHERE p.id = :idPredio AND e.id = :idEnte AND c.estado = :estado";

    // GET ALL ZONAS - SECTOR - MZ
    public static String getZonas = "SELECT DISTINCT p.zona FROM CatPredio p";
    public static String getSector = "SELECT DISTINCT p.sector FROM CatPredio p";
    public static String getMz = "SELECT DISTINCT p.mz FROM CatPredio p";
    public static String getDptoByName = "SELECT g FROM GeDepartamento g WHERE g.nombre = :nombre";

    // VALOR BASE DE M2
    /*
     *
     * QUERY PARA SABER SI EL PREDIO QUE SE ESTA DIVIDIENDO TIENE UN VALO DEE METTRO
     * CUADRADO ASIGNADO
     *
     */
    public static String getValorM2DivisionFusion = "SELECT cp1 FROM AvalValorSuelo cp1 WHERE cp1.zona = :zonap and cp1.sector=:sectorp "
            + "AND cp1.mz=:mzp AND cp1.solar=:solarp AND cp1.parroquia =:parroquia AND cp1.anioInicio =:anioInicio AND cp1.anioFin =:anioFin";

    public static String getAnioInicioMax = "SELECT MAX(a.anioInicio) FROM AvalValorSuelo a";
    public static String getAnioFinMax = "SELECT MAX(a.anioFin) FROM AvalValorSuelo a";

    /// SABER CCUSANTO HAY EN TOTALES DE AVALUO
    public static String getTotalesPrediosPrivados = "SELECT count(a.id) FROM CatPredio a WHERE a.propiedad.nombre like :nombre";
    public static String getTotalesPrediosPublicos = "SELECT count(a.id) FROM CatPredio a WHERE a.propiedad.nombre like :nombre";
    public static String getTotalesPrediosUrbanosPorTipoPredio = "SELECT count(a.id) FROM CatPredio a WHERE a.tipoPredio = :tipoPredio AND a.estado='A'";

    public static String getTotalesAvaluosTerrenos = "SELECT sum(a.avaluoSolar) FROM CatPredio a WHERE a.estado='A' AND a.propiedadHorizontal=false AND a.fichaMadre=true";
    public static String getTotalesAvaluosConstruccion = "SELECT sum(a.avaluoConstruccion) FROM CatPredio a WHERE a.estado='A' AND a.propiedadHorizontal=false AND a.fichaMadre=true";
    public static String getTotalesAvaluosPropiedad = "SELECT sum(a.avaluoMunicipal) FROM CatPredio a WHERE a.estado='A' AND a.propiedadHorizontal=false AND a.fichaMadre=true";

    public static String getCertificadosVendidoUsuario = "Select us.usuario \"usuarioReporte\", COUNT(cc.num_cert) cantidad, SUM(2.00) total FROM "
            + SchemasConfig.APP1 + ".cat_certificado_avaluo cc INNER JOIN " + SchemasConfig.APP1 + ".acl_user us ON us.usuario = cc.usuario "
            + "WHERE cc.num_cert IS NOT NULL AND CAST(cc.fecha AS DATE) BETWEEN CAST(?1 AS DATE) AND CAST(?2 AS DATE) AND cc.estado = TRUE GROUP BY us.usuario";
    public static String getCertificadosVendidoUsuarioPorUsuario = "Select us.usuario \"usuarioReporte\", COUNT(cc.num_cert) cantidad, SUM(2.00) total FROM "
            + SchemasConfig.APP1 + ".cat_certificado_avaluo cc INNER JOIN " + SchemasConfig.APP1 + ".acl_user us ON us.usuario = cc.usuario "
            + "WHERE us.usuario=?1 AND cc.num_cert IS NOT NULL AND  CAST(cc.fecha AS DATE) BETWEEN CAST(?2 AS DATE) AND CAST(?3 AS DATE) AND cc.estado = TRUE GROUP BY us.usuario";

    public static String findPredioFromPropietario = "Select pp.predio from CatPredioPropietario pp where pp.ciuCedRuc= :documento and pp.estado=:estado";

    public static String getHipotecaByPredio = "Select fp from FinanPrestamoPredio fp  where fp.predio = :objeto";

    public static String NOMBRE_USUARIO_ROL = "select trim(concat(coalesce(en.apellidos,''),' ',coalesce(en.nombres,''))) nombre\n"
            + "from sgm_app.acl_rol r \n"
            + "inner join sgm_app.acl_user_has_rol ru ON ru.acl_rol = r.id\n"
            + "inner join sgm_app.acl_user us on us.id = ru.acl_user\n"
            + "inner join sgm_app.cat_ente en on en.id = us.ente\n"
            + "where r.nombre = ?1 and r.estado and us.sis_enabled\n"
            + "order by us.id desc limit 1";
}
