package org.ibarra.catastro.util;

/**
 * The type Valores codigo.
 */
public class ValoresCodigo {

    public static String recaudacion = "RECAUDACION";

    public static String SECUENCIA_TURNO_CAJERO = "SECUENCIA_TURNO_CAJERO";
    public static String SECUENCIA_CARTERA_GESTION = "SECUENCIA_CARTERA_GESTION";
    public static String SECUENCIA_TRASPASO_DOMINO = "SECUENCIA_TRASPASO_DOMINO";
    public static String SECUENCIA_OFICIO_MEDIDA_CAUTELAR = "SECUENCIA_OFICIO_MEDIDA_CAUTELAR";
    public static String SECUENCIA_PAGO_VOLUNTARIO = "SECUENCIA_PAGO_VOLUNTARIO";
    public static String SECUENCIA_PAGO_INMEDIATO = "SECUENCIA_PAGO_INMEDIATO";
    public static String SECUENCIA_TITULO_CREDITO = "SECUENCIA_TITULO_CREDITO";
    public static String SECUENCIA_GESTOR_CARTERA = "SECUENCIA_GESTOR_CARTERA";
    public static String SECUENCIA_COACTIVA = "SECUENCIA_COACTIVA";
    public static String SECUENCIA_OFICIO_DESBLOQUEO = "SECUENCIA_OFICIO_DESBLOQUEO";
    public static String SECUENCIA_NOTIFICACION_DEUDA = "SECUENCIA_NOTIFICACION_DEUDA";
    public static String SECUENCIA_RAZON_CITACION = "SECUENCIA_RAZON_CITACION";
    public static String SECUENCIA_NOTIFICACION_TERMINAL_TERRESTRE = "SECUENCIA_NOTIFICACION_TERMINAL_TERRESTRE";
    public static String SECUENCIA_CONVENIO = "SECUENCIA_CONVENIO";
    public final static String SECUENCIA_ORDEN_PAGO_WEB = "SECUENCIA_ORDEN_PAGO_WEB";
    public static String SECUENCIA_RODAJE = "SECUENCIA_RODAJE";
    public static String SECUENCIA_PROFORMA = "SECUENCIA_PROFORMA";


    public static String PREFIJO_TURNO_CAJERO = "PREFIJO_TURNO_CAJERO";
    public static String PREFIJO_TITULO_CREDITO = "PREFIJO_TITULO_CREDITO";
    public static String PREFIJO_GESTOR_CARTERA = "GESTOR_CARTERA";
    public static String PREFIJO_CARTERA_GESTION = "CARTERA_GESTION";
    public static String PREFIJO_NOTIFICACION_DEUDA = "NOTIFICACION_DEUDA";
    public static String PREFIJO_CONVENIO = "CONVENIO_PAGO";
    public static String PREFIJO_COACTIVA = "COACTIVA_CODIGO";

    public static String PREFIJO_CAMBIO_PROPIETARIO_VEHICULO = "CAMBIO_PROPIETARIO";
    public static String PREFIJO_DESVINCULACION_PLACA = "DESVINCULACION_PLACA";
    public static final String INFORME_GESTION_CARTERA = "INFORME_GESTION_CARTERA";
    public static final String INFORME_GESTION_INDIVIDUAL_CARTERA = "INFORME_GESTION_INDIVIDUAL_CARTERA";
    public static final String INFORME_TITULOS_EMITIDOS = "INFORME_TITULOS_EMITIDOS";
    public static final String INFORME_FIRMA_TITULOS_EMITIDOS = "INFORME_FIRMA_TITULOS_EMITIDOS";

    public static String CERTIFICADO_NO_ADEUDAR = "CERTIFICADO_NO_ADEUDAR";
    public static String CERTIFICADO_DIGITAL = "CERTIFICADO_DIGITAL";

    public static String CERTIFICADO_NO_PERTENECE = "CERTIFICADO_NO_PERTENECE";


    public static String firmaEstadoPendiente = "FIRMA_ESTADO_PENDIENTE";
    public static String firmaEstadoFinalizada = "FIRMA_ESTADO_FINALIZADA";
    public static String firmaTituloCredito = "FIRMA_TITULO_CREDITO";
    public static String firmaNotificacionDeuda = "FIRMA_NOTIFICACION_DEUDA";
    public static String firmaInformeGestor = "FIRMA_INFORME_GESTOR";
    public static String firmaInformeGestion = "FIRMA_INFORME_GESTION";
    public static String firmaCoactivaNotificacion = "FIRMA_COACTIVA_NOTIFICACION";
    public static String firmaCambioPropietarioVehiculo = "FIRMA_CAMBIO_PROPIETARIO_VEHICULO";
    public static String firmaMedidaCautelar = "FIRMA_MEDIDA_CAUTELAR";
    public static String firmaMedidaCautelarLevantamiento = "FIRMA_MEDIDA_CAUTELAR_LEVANTAMIENTO";
    public static String firmaCoactivaDesbloqueoCuenta = "FIRMA_COACTIVA_DESBLOQUEO_CUENTA";
    public static String firmaConvenioPago = "FIRMA_CONVENIO_PAGO";
    public static String notificacionFisica = "NOTIFICACION_FISICA";

    /**
     * Variables reporte
     */
    public static String reporteTituloCredito = "/tesoreria/tituloCreditoAnt";
    public static String reporteTituloCreditoResumen = "/tesoreria/tituloCreditoResumen";
    public static String reporteCoactivaNotificacion = "/coactiva/coactivaPagoVoluntario";
    public static String reporteCoactivaMedidaCautelar = "/coactiva/MedidasCautelares";
    public static String reporteCoactivaPagoInmediato = "/coactiva/NotificacionPagoInmediato";
    public static String reporteCoactivaMedidaCautelarLevantamiento = "/coactiva/MedidasCautelaresLevantamiento";
    public static String reporteCoactivaMedidaCautelarArchivoCausa = "/coactiva/MedidaCautelarArchivoCausa";
    public static String reportenotificacionPago = "/cartera/notificacionPago";
    public static String reporteRazonCitacion = "/cartera/razonCitacion";
    public static String reportenotificacionPagoInmediato = "/cartera/segundaNotificacionPago";
    public static String reporteSeguimientoGestor = "/cartera/informeGestor";
    public static String reporteInformeGestion = "/cartera/informeGestion";
    public static String reporteInformeRiesgo = "/cartera/informeRiesgo";
    public static String reporteSeguimientoGestorReasignar = "cartera/seguimientoCarteraXgestorXreasignar";
    public static String reporteNotificacionTT = "cartera/notificacionTT";
    public static String reporteTituloCreditoAnalista = "/tesoreria/tituloCreditoResumenAnalista";
    public static String reporteContratoConvenioResolucion = "/convenio/contratoConvenioResolucion";
    public static String reporteRecaudacionComprobanteDigital = "catastro/comprobanteDigital";
    public static String reporteRecaudacionCertifNoAdeEnlinea = "catastro/certifNoAdeEnlinea";

    public static String reportenotificacionFisica = "cartera/notificacionFisica";

    /**
     * Codigos de la base documental
     */
    public static final String indexTituloCredito = "TITULO_CREDITO";
    public static final String indexCoactiva = "PROCESO_COACTIVA";
    public static final String indexNotificacionDeuda = "NOTIFICACION_DEUDA";
    public static final String indexInformeCartera = "INFORME_CARTERA";
    public static final String indexComprobantesPago = "INFORME_CARTERA";

    public static String SECUENCIA_NOTA_CREDITO = "SECUENCIA_NOTA_CREDITO";
    public static String SECUENCIA_REVERSO_TESORERIA = "SECUENCIA_REVERSO_TESORERIA";
    public static String SECUENCIA_REVERSO_RECAUDACION = "SECUENCIA_REVERSO_RECAUDACION";
    public static String SECUENCIA_CAMBIO_PROPIETARIO = "SECUENCIA_CAMBIO_PROPIETARIO";
    public static String SECUENCIA_DESVINCULACION_PLACA = "SECUENCIA_DESVINCULACION_PLACA";
    public static String SECUENCIA_TRASPASO_DOMINIO = "SECUENCIA_TRASPASO_DOMINIO";
    public static String SECUENCIA_CONVENIO_PAGO_CUOTA = "SECUENCIA_CONVENIO_PAGO_CUOTA";
    public static String SECUENCIA_CONVENIO_PAGO_CUOTA_INICIAL = "SECUENCIA_CONVENIO_PAGO_CUOTA_INICIAL";
    public static String SECUENCIA_LIQUIDACION_CERTIFICADO = "SECUENCIA_LIQUIDACION_CERTIFICADO";
    public static String SECUENCIA_LIQUIDACION_TSA = "SECUENCIA_LIQUIDACION_TSA";

    public static String SECUENCIA_INFORME_GESTION_CARTERA = "SECUENCIA_INFORME_GESTION_CARTERA";
    public static String SECUENCIA_INFORME_GESTION_INDIVIDUAL_CARTERA = "SECUENCIA_INFORME_GESTION_INDIVIDUAL_CARTERA";
    public static String SECUENCIA_INFORME_TITULOS_EMITIDOS = "SECUENCIA_INFORME_TITULOS_EMITIDOS";
    public static String SECUENCIA_INFORME_FIRMA_TITULOS_EMITIDOS = "SECUENCIA_INFORME_FIRMA_TITULOS_EMITIDOS";

    /**
     * CODIGOS REFERENCIA RUBROS
     */
    public static Long rubroPagoInicialConvenio = 144L;
    public static Long rubroPagoCuotaConvenio = 145L;

    //FACTURACION ELECTRONICA
    public static String cajeroRTV = "001";
    public static String cajeroParqueo = "001";
    public static String comprobanteFactura = "01";
    public static String tarifaIva = "2";
    public static String tarifaIva15 = "4";
    public static String tarifaIva0 = "0";
    public static String tarifaNoIva = "6";
    public static String formaPagoEfectivo = "01";

    public static String formaPagoOtroConUtilizacionSistemaFinanciero = "20";
    public static String tipoRTV = "RTV";
    public static String tipoTransaccionParqueo = "TRANSACCION_PARQUEO";
    public static String correoPrueba = "facturacionerp@emov.gob.ec";
    public static String INDEX_CAMBIO_PROPIETARIO_VEHICULO = "IDX_CAMBIO_PROPIETRIO_VEHICULO";
    public static String tipoCambioPropietarioVehiculo = "CAMBIO_PROPIETARIO";
    public static String tipoTraspasoDominio = "TRASPASO_DOMINIO";
    public static String seps = "SEGUROS SUPERINTENDENCIA DE ECONOMIA POPULAR Y SOLIDARIA";
    public static String superbancos = "SUPERINTENDENCIA DE BANCOS";

    public static String reporteOficioDesbloqueCuentaBancariaNatura = "/coactiva/oficioDesbloqueoCuenta";
    public static String reporteOficioDesbloqueCuentaBancariaJuridica = "/coactiva/oficioDesbloqueoPersonaJ";

    public static String firmaCoactivaDesbloqueCuenta = "FIRMA_COACTIVA_DESBLOQUEO_CUENTA";


}
