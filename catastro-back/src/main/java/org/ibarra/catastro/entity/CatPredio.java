
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity;

import com.google.gson.annotations.Expose;
import com.origami.annotations.Report;
import com.origami.annotations.ReportField;
import com.origami.enums.FieldType;
import jakarta.persistence.*;
import org.hibernate.annotations.Formula;
import org.hibernate.annotations.JoinFormula;
import org.hibernate.annotations.Where;
import org.ibarra.catastro.entities.CatPredioExtras;
import org.ibarra.catastro.entity.avaluos.SectorValorizacion;
import org.ibarra.catastro.entity.ibarra.RestricionPredio;
import org.ibarra.catastro.util.EsquemaConfig;
import org.ibarra.catastro.util.SisVars;
import org.ibarra.catastro.util.Utils;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author AngelNavarro
 */
@Entity
@Table(name = "cat_predio", schema = EsquemaConfig.APP1, uniqueConstraints = {
        @UniqueConstraint(columnNames = {"num_predio"})})
@SequenceGenerator(name = "cat_predio_id_seq", sequenceName = EsquemaConfig.APP1 + ".cat_predio_id_seq", allocationSize = 1)
@Report(description = "Predios")
public class CatPredio implements Serializable {

    private static final long serialVersionUID = 8799656478674716638L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "cat_predio_id_seq")
    @Column(name = "id", nullable = false)
    @Expose
    @ReportField(description = "Identificador")
    private Long id;
    @Column(name = "provincia")
    @Expose
    @ReportField(description = "Provincia")
    private Short provincia = SisVars.PROVINCIA;
    @Column(name = "canton")
    @Expose
    @ReportField(description = "Canton")
    private Short canton = SisVars.CANTON;
    @Column(name = "parroquia")
    @Expose
    @ReportField(description = "Parroquia")
    private Short parroquia = Short.valueOf("0");
    @Column(name = "zona", nullable = false)
    @Expose
    @ReportField(description = "Zona")
    private Short zona = Short.valueOf("0");
    @Column(name = "sector", nullable = false)
    @Expose
    @ReportField(description = "Sector")
    private Short sector = Short.valueOf("0");
    @Column(name = "mz")
    @Expose
    @ReportField(description = "Manzana")
    private Short mz = Short.valueOf("0");
    @Column(name = "mzdiv")
    private Short mzdiv;
    @ReportField(description = "Lote")
    @Column(name = "lote")
    @Expose
    private Short solar = Short.valueOf("0");
    @Column(name = "bloque", nullable = false)
    @Expose
    @ReportField(description = "Bloque")
    private Short bloque;
    @Column(name = "piso", nullable = false)
    @Expose
    @ReportField(description = "Piso")
    private Short piso = Short.valueOf("0");
    @Column(name = "unidad", nullable = false)
    @Expose
    @ReportField(description = "Unidad")
    private Short unidad = Short.valueOf("0");
    @ReportField(description = "Clave Catastral")
    @Column(name = "clave_cat", length = 100)
    @Expose
    private String claveCat;
    @ReportField(description = "Clave Anterior 1")
    @Column(name = "predialant", length = 150)
    @Expose
    private String predialant;
    @ReportField(description = "Clave Anterior 2")
    @Column(name = "predialant_ant", length = 100)
    @Expose
    private String predialantAnt;
    @ReportField(description = "No. Predio/Código Único")
    @Column(name = "num_predio", columnDefinition = "bigint")
    @Expose
    private Long numPredio;

    @Column(name = "nombre_urb", length = 80)
    @Expose
    private String nombreUrb;
    @Column(name = "urb_sec")
    @Expose
    private Short urbSec;
    @Column(name = "num_habitaciones")
    @Expose
    @ReportField(description = "Numero de Habitaciones")
    private Short numHabitaciones;
    @Column(name = "num_dormitorios")
    @Expose
    @ReportField(description = "Numero de Dormitorios")
    private Short numDormitorios;
    @Column(name = "num_espacios_banios")
    @Expose
    @ReportField(description = "Espacios Para Bañarse o Duchas")
    private Short numEspaciosBanios;
    @Column(name = "habitantes")
    @Expose
    @ReportField(description = "Numero de Habitantes")
    private Integer habitantes;
    @Column(name = "num_hogares")
    @Expose
    @ReportField(description = "Numero de Hogares")
    private Short numHogares;
    @Column(name = "num_celulares")
    @Expose
    @ReportField(description = "Numero de Telefonos Celulares")
    private Short numCelulares;
    @Column(name = "viv_cencal_posee_telf_convencional")
    @Expose
    @ReportField(description = "Posee Telefono Convencional")
    private Boolean vivCencalPoseeTelfConvencional;
    @Column(name = "viv_cencal_serv_internet")
    @Expose
    @ReportField(description = "Servicio de Internet")
    private Boolean vivCencalServInternet;
    @Column(name = "utilidad_publica")
    @Expose
    @ReportField(description = "Es Utilidad Publica")
    private Boolean utilidadPublica;
    @Column(name = "soporta_hipoteca")
    @Expose
    private Boolean soportaHipoteca;
    @ReportField(description = "Mz (Plano Aprobado)")
    @Column(name = "urb_mz", length = 20)
    @Expose
    private String urbMz;
    @Column(name = "numero_ficha", columnDefinition = "bigint")
    @Expose
    private BigInteger numeroFicha;
    @ReportField(description = "Fecha de creación")
    @Column(name = "inst_creacion", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    @Expose(serialize = false, deserialize = false)
    private Date instCreacion;
    @ReportField(description = "Lote (Plano Aprobado)")
    @Column(name = "urb_solarnew", length = 100)
    @Expose
    private String urbSolarnew;
    @Column(name = "urb_secnew", length = 50)
    @Expose
    private String urbSecnew;
    @Column(name = "observaciones", length = 5000)
    @Expose
    @ReportField(description = "Observaciones")
    private String observaciones;
    @Column(name = "predial97", length = 150)
    private String predial97;

    @Column(name = "calle_av", length = 150)
    @Expose
    private String calleAv;

    @Column(name = "calle", length = 150)
    @Expose
    @ReportField(description = "Calle Principal")
    private String calle;

    @Column(name = "calle_s", length = 150)
    @Expose
    @ReportField(description = "Calle Sec.")
    private String calleS;
    @Column(name = "numero_vivienda", length = 150)
    @Expose
    @ReportField(description = "Placa Domiciliaria")
    private String numeroVivienda;

    @Column(name = "alicuota_util", precision = 12, scale = 4)
    @Expose
    private BigDecimal alicuotaUtil;

    @Column(name = "alicuota_const", precision = 12, scale = 4)
    @Expose
    @ReportField(description = "Alicuota construccion")
    private BigDecimal alicuotaConst;
    @Column(name = "area_aumento_cons", precision = 12, scale = 2)
    @Expose
    @ReportField(description = "Area Aumento const.")
    private BigDecimal areaAumentoCons;
    @Column(name = "alicuota_terreno", precision = 12, scale = 2)
    @Expose
    @ReportField(description = "Alicuota terreno(%)")
    private BigDecimal alicuotaTerreno;
    @Column(name = "area_terreno_alicuota", precision = 12, scale = 2)
    @Expose
    @ReportField(description = "Area Terreno de Alicuota(m2)")
    private BigDecimal areaTerrenoAlicuota;
    @ReportField(description = "Descripcion (PH)")
    @Column(name = "num_departamento", length = 150)
    @Expose
    private String numDepartamento;
    @ReportField(description = "Nombre del Predio o Edificacion")
    @Column(name = "nombre_edificio", length = 150)
    @Expose
    private String nombreEdificio;
    @Column(name = "nom_comp_pago", length = 200)
    @Expose
    private String nomCompPago;
    @ReportField(description = "Es Ph")
    @Column(name = "propiedad_horizontal")
    @Expose
    private Boolean propiedadHorizontal = Boolean.FALSE;
    @Column(name = "predio_raiz", columnDefinition = "bigint")
    @Expose
    private BigInteger predioRaiz;
    @ReportField(description = "Estado Predio", filter = "A")
    @Column(name = "estado", length = 1)
    @Expose
    private String estado;
    @ReportField(description = "Tipo de Predio")
    @Column(name = "tipo_predio", length = 10)
    @Expose
    private String tipoPredio;
    @ReportField(description = "Avalúo Terreno")
    @Column(name = "avaluo_solar", precision = 15, scale = 4)
    @Expose
    private BigDecimal avaluoSolar;
    @ReportField(description = "Avalúo Construcción")
    @Column(name = "avaluo_construccion", precision = 15, scale = 4)
    @Expose
    private BigDecimal avaluoConstruccion;
    @ReportField(description = "Avalúo Obras Complementarias")
    @Column(name = "avaluo_Obra_Complement", precision = 15, scale = 4)
    @Expose
    private BigDecimal avaluoObraComplement;
    @ReportField(description = "Base Imponible")
    @Column(name = "base_imponible", precision = 15, scale = 4)
    @Expose
    private BigDecimal baseImponible;
    @ReportField(description = "Avalúo Valor de la Propiedad")
    @Column(name = "avaluo_municipal", precision = 15, scale = 4)
    @Expose
    private BigDecimal avaluoMunicipal;
    @Transient
    private BigDecimal avaluoMunicipalProporcional;
    @ReportField(description = "Avalúo Cultivos")
    @Column(name = "avaluo_cultivos", precision = 15, scale = 4)
    @Expose
    private BigDecimal avaluoCultivos;
    @Column(name = "uso_ph")
    @Expose
    private String usoPh;
    @Column(name = "division_urb", length = 200)
    @Expose
    private String divisionUrb;
    @ReportField(description = "Planta (Piso PH)")
    @Column(name = "num_pisos", columnDefinition = "bigint")
    @Expose
    private BigInteger numPisos;
    @ReportField(description = "Coordenadas X (Latitud)")
    @Column(name = "coordx", precision = 14, scale = 4)
    @Expose
    private BigDecimal coordx;
    @ReportField(description = "Coordenada Y (Longitud)")
    @Column(name = "coordy", precision = 14, scale = 4)
    @Expose
    private BigDecimal coordy;
    @ReportField(description = "Fecha de Modificación")
    @Column(name = "fec_mod")
    @Temporal(TemporalType.TIMESTAMP)
    @Expose(serialize = true, deserialize = false)
    private Date fecMod;
    @Column(name = "usr_mod", length = 50)
    private String usrMod;
    @Column(name = "revisado")
    @Expose
    private Boolean revisado;
    @Column(name = "procesados")
    @Expose
    private Boolean procesados;
    @Column(name = "nuevo")
    @Expose
    private Boolean nuevo;
    @Column(name = "tipo_vivienda_horizontal")
    @Expose
    private Boolean tipoViviendaHorizontal;
    @Column(name = "ocupacion_viv_horizontal")
    @Expose
    private Boolean ocupacionViviendaHorizontal;
    @OneToOne(mappedBy = "predio", fetch = FetchType.LAZY)
    @Expose
    @ReportField(description = "Caracteristicas", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CatPredioS4 catPredioS4;
    @OneToOne(mappedBy = "predio", fetch = FetchType.LAZY)
    @Expose
    @ReportField(description = "Servicios", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CatPredioS6 catPredioS6;
    @ReportField(description = "Espacio Urbano / Rural", type = FieldType.COLLECTION_ONE_TO_ONE)
    @JoinColumn(name = "tipo_conjunto", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    private CatTipoConjunto tipoConjunto;
    @JoinColumn(name = "responsable_actualizador_predial", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    private CatEnte responsableActualizadorPredial;
    @JoinColumn(name = "responsable_fiscalizador_predial", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    private CatEnte responsableFiscalizadorPredial;
    @JoinColumn(name = "ente_horizontal", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    private CatEnte enteHorizontal;
    @JoinColumn(name = "tenencia", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    private CatTenenciaItem tenencia;
    @JoinColumn(name = "propiedad", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    @ReportField(description = "Tenencia", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CatPropiedadItem propiedad;
    @ReportField(description = "Nombre del espacio urbano / rural", type = FieldType.COLLECTION_ONE_TO_ONE)
    @JoinColumn(name = "ciudadela", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    private CatCiudadela ciudadela;
    @ReportField(description = "Usuario Creador", type = FieldType.COLLECTION_ONE_TO_ONE)
    @JoinColumn(name = "usuario_creador", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private AclUser usuarioCreador;
    @ReportField(description = "Área Terreno")
    @Column(name = "area_solar", precision = 12, scale = 5)
    @Expose
    private BigDecimal areaSolar;
    @ReportField(description = "Área Obras Complementarias")
    @Column(name = "area_obras", precision = 12, scale = 2)
    @Expose
    private BigDecimal areaObras;
    @ReportField(description = "Área Cultivos")
    @Column(name = "area_cultivos", precision = 12, scale = 2)
    @Expose
    private BigDecimal areaCultivos;
    @ReportField(description = "Área Construcción")
    @Column(name = "area_declarada_const", precision = 12, scale = 2)
    @Expose
    private BigDecimal areaDeclaradaConst = BigDecimal.ZERO;
    @Column(name = "amri", precision = 12, scale = 2)
    @Expose
    private BigDecimal amri;
    @Column(name = "zona_pu")
    @Expose
    private String zonaPu;
    @JoinColumn(name = "forma_solar", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    @ReportField(description = "Forma del predio", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem formaSolar;
    @Column(name = "cod_categoria", length = 6)
    @Expose
    private String codCategoria;
    @JoinColumn(name = "topografia_solar", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    @ReportField(description = "Topografia", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem topografiaSolar;

    @JoinColumn(name = "tipo_via", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    @ReportField(description = "Tipo de Vía", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem tipovia;

    @JoinColumn(name = "otro_tipo_via", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    private CtlgItem otroTipovia;
    @JoinColumn(name = "unidad_medida", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    private CtlgItem unidadMedida;
    @JoinColumn(name = "clasif_horizontal", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    private CtlgItem clasificacionViviendaHorizontal;
    @JoinColumn(name = "tipo_suelo", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    @ReportField(description = "Caract. Suelo", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem tipoSuelo;
    @JoinColumn(name = "tenencia_vivienda", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    @ReportField(description = "Tenencia de Vivienda", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem tenenciaVivienda;
    @JoinColumn(name = "uso_solar", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose(serialize = true, deserialize = true)
    private CtlgItem usoSolar;
    @JoinColumn(name = "constructividad", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    @ReportField(description = "Constructividad", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem constructividad;

    @JoinColumn(name = "subsector", referencedColumnName = "sector")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    private SectorValorizacion subsector;

    @Column(name = "area_const_ph", precision = 12, scale = 2)
    @Expose
    private BigDecimal areaConstPh;
    @ReportField(description = "Requiere Perfeccionamiento")
    @Column(name = "requiere_perfeccionamiento")
    @Expose
    private Boolean requierePerfeccionamiento = false;
    @Column(name = "anios_sin_perfeccionamiento")
    @Expose
    @ReportField(description = "Años sin Perfeccionamiento")
    private Integer aniosSinPerfeccionamiento;
    @Column(name = "anios_posesion")
    @Expose
    @ReportField(description = "Años en Posesión")
    private Integer aniosPosesion;
    @JoinColumn(name = "tipo_poseedor", referencedColumnName = "id")
    @Expose
    @ManyToOne(fetch = FetchType.LAZY)
    @ReportField(description = "Tipo de Poseedor", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem tipoPoseedor;
    @Column(name = "nombre_pueblo_etnia")
    @Expose
    @ReportField(description = "Nombre Pueblo/Etnia")
    private String nombrePuebloEtnia;
    @JoinColumn(name = "clasificacion_suelo", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    @ReportField(description = "Clasificación del suelo", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem clasificacionSuelo;

    @Transient
    private Boolean crear;
    @Transient
    private CatPredioEdificacion edificacion;
    @Transient
    @Expose
    private CatEscritura escrituraLinderos;

    @JoinColumn(name = "informante", referencedColumnName = "id")
    @Expose
    @ManyToOne(fetch = FetchType.LAZY)
    private CatEnte informante;
    @ReportField(description = "Es Ficha Madre")
    @Expose
    @Column(name = "ficha_madre")
    private Boolean fichaMadre = Boolean.FALSE;

    @Column(name = "admin_nombres_apellidos", length = 500)
    @Expose
    private String adminFullName;

    @Column(name = "admin_cedula", length = 20)
    @Expose
    private String adminCedula;
    @Column(name = "admin_telefono", length = 50)
    @Expose
    private String adminTelefono;
    @Column(name = "admin_celular", length = 50)
    @Expose
    private String adminCelular;
    @Column(name = "cant_alicuotas")
    @Expose
    private Integer cantAlicuotas;

    @Expose
    @Column(name = "tiene_escritura")
    private Boolean tieneEscritura;

    @Transient
    private CatEscritura escritura;
    // version de ibarra
    @Column(name = "avaluo_plussolar", precision = 15, scale = 4)
    @Expose
    private BigDecimal avaluoPlussolar;
    @Column(name = "avaluo_plusconstruccion", precision = 15, scale = 4)
    @Expose
    private BigDecimal avaluoPlusconstruccion;
    @Column(name = "avaluo_plusmunicipal", precision = 15, scale = 4)
    @Expose
    private BigDecimal avaluoPlusmunicipal;
    @Column(name = "avaluo_pluscultivos", precision = 15, scale = 4)
    @Expose
    private BigDecimal avaluoPluscultivos;
    @Column(name = "avaluo_Plu_Obra_Complement", precision = 15, scale = 4)
    @Expose
    private BigDecimal avaluoPluObraComplement;
    @JoinColumn(name = "uso_via", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    @ReportField(description = "Uso de Vía", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem usoVia;
    @JoinColumn(name = "forma_adquisicion", referencedColumnName = "id")
    @Expose
    @ManyToOne
    @ReportField(description = "Forma de Adquisición o Tenencia", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem formaAdquisicion;

    @JoinColumn(name = "uso_predio", referencedColumnName = "id")
    @Expose
    @ManyToOne
    private CtlgItem usoPredio;

    @JoinColumn(name = "viv_cencal_acabado_piso", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    @ReportField(description = "Acabado Piso - Pisos", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem vivCencalAcabadoPiso;
    @JoinColumn(name = "viv_cencal_estado_acabado_piso", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    @ReportField(description = "Estado Acabado Piso", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem vivCencalEstadoAcabadoPiso;
    @Column(name = "prop_anterior_predio")
    @Expose
    @ReportField(description = "Nombres (Propietario Anterior)")
    private String propAnteriorPredio;
    @Column(name = "cedula_prop_anterior")
    @Expose
    @ReportField(description = "Número de Identificación (Propietario Anterior)")
    private String cedulaPropAnterior;
    @Column(name = "area_total_cons", precision = 12, scale = 2)
    @Expose
    private BigDecimal areaTotalCons;
    @Column(name = "ci_ruc_informante")
    @Expose
    @ReportField(description = "CI/RUC (INFORMANTE)")
    private String ciRucInformante;
    @Column(name = "nombre_informante")
    @Expose
    @ReportField(description = "Nombres (INFORMANTE)")
    private String nombreInformante;
    @Column(name = "apellidos_informante")
    @Expose
    @ReportField(description = "Apellidos (INFORMANTE)")
    private String apellidosInformante;

    @Expose
    @Column(name = "ciu_actualizador")
    @ReportField(description = "CI/RUC (LEVANTADO POR)")
    private String ciuActualizador;
    @Expose
    @Column(name = "ciu_nombre_actualizador")
    @ReportField(description = "Nombres Completos (LEVANTADO POR)")
    private String ciuNombresActualizador;
    @Expose
    @Column(name = "ciu_fiscalizador")
    @ReportField(description = "CI/RUC (REVISADO POR)")
    private String ciuFiscalizador;
    @Expose
    @Column(name = "ciu_nombre_fiscalizador")
    @ReportField(description = "Nombres Completos (REVISADO POR)")
    private String ciuNombresFiscalizador;
    @Expose
    @Column(name = "ciu_informante")
    private String ciuInformante;
    @Expose
    @Column(name = "ciu_nombre_informante")
    private String ciuNombresInformante;

    @Column(name = "cambio_nombre")
    @Expose
    private Boolean cambioNombreTitulo;
    @Column(name = "nombre_cambiado", length = 4000)
    @Expose
    private String nombreCambiado;
    @JoinColumn(name = "clasificacion_vivienda", referencedColumnName = "id")
    @Expose
    @ManyToOne
    @ReportField(description = "Clasificacion Vivienda", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem clasificacionVivienda;
    @JoinColumn(name = "tipo_vivienda", referencedColumnName = "id")
    @Expose
    @ManyToOne
    @ReportField(description = "Tipo Vivienda", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem tipoVivienda;
    @JoinColumn(name = "condicion_vivienda", referencedColumnName = "id")
    @Expose
    @ManyToOne
    @ReportField(description = "Condicion Vivienda", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem condicionVivienda;
    @Column(name = "ciu_horizontal")
    @Expose
    @ReportField(description = "CI/RUC (JEFE DEL HOGAR)")
    private String ciuHorizontal;
    @Column(name = "ciu_nombre_Horizontal")
    @Expose
    @ReportField(description = "Nombres Completos (JEFE DEL HOGAR)")
    private String ciuNombresHorizontal;
    @Column(name = "area_terreno_comunal")
    private BigDecimal areaTerrenoComunal;
    @Column(name = "area_const_bien_comunal")
    private BigDecimal areaConsBienComunal;
    @Column(name = "area_cubierta_terreno")
    private BigDecimal areaCubiertaTerreno;
    @Column(name = "area_cubierta_terreno_comunal")
    private BigDecimal areeaCubiertaTerrenoComunal;
    @Column(name = "area_cubierta_terreno_total")
    private BigDecimal areaCubiertaTerrenoTotal;
    @Column(name = "area_cubierta_constr")
    private BigDecimal areaCubiertaConstr;
    @Column(name = "area_cubierta_constr_comunal")
    private BigDecimal areaCubiertaConstrComunal;
    @Column(name = "alicuota_terreno_comunal")
    private BigDecimal alicuotaTerrenoComunal;
    @Column(name = "alicuota_const_comunal")
    private BigDecimal alicuotaConstComunal;
    @Column(name = "area_cubierta_constr_total")
    private BigDecimal areaCubiertaConstTotal;
    @Column(name = "tiene_planimetria")
    private Boolean tienePlanimetria;
    @JoinColumn(name = "ficha_mercado", referencedColumnName = "id")
    @ManyToOne
    private FichaMercado fichaMercado;

    @OneToMany(fetch = FetchType.LAZY)
    @JoinColumn(name = "cod_catastral_predio", referencedColumnName = "clave_cat")
    @Where(clause = "estado = 'A'")
    private List<RestricionPredio> restricciones;

    @Formula(value = "(select count(*) from sgm_app.historico_tramite_det hd \n" +
            " inner join sgm_app.historico_tramites h on h.id_tramite = hd.tramite \n" +
            " where hd.predio = id and h.ESTADO = 'Finalizado') > 0")
    private Boolean estaTarea;
    @JoinFormula(value = "(SELECT p.id FROM sgm_app.cat_parroquia p INNER JOIN sgm_app.cat_canton c ON c.id = p.id_canton "
            + " INNER JOIN sgm_app.cat_provincia pv ON pv.id = c.id_provincia WHERE p.cod_nac = parroquia AND c.cod_nac = canton AND pv.cod_nac = provincia)")
    @ManyToOne(fetch = FetchType.LAZY)
    private CatParroquia catParroquia;
    @Transient
    @Expose
    private List<String> restricionPredio;

    @Transient
    @ReportField(description = "Tipo de Obra o Inst. Especiales (Obras internas o complementarias)", type = FieldType.COLLECTION_ONE_TO_MANY)
    private List<CatPredioObraInterna> catPredioObraInternaCollection;
    @Transient
    @ReportField(description = "Clasificación del suelo rural", type = FieldType.COLLECTION_ONE_TO_MANY)
    private List<CatPredioClasificRural> catPredioClasificRuralCollection;
    @Transient
    private List<CatPredioAlicuotaComponente> alicuotaComponentes;
    @Transient
    @Expose
    @ReportField(description = "Colindantes", type = FieldType.COLLECTION_ONE_TO_MANY)
    private List<CatPredioLinderos> predioCollection;
    @Expose
    @Transient
    @ReportField(description = "Cultivos", type = FieldType.COLLECTION_ONE_TO_MANY)
    private List<CatPredioCultivo> catPredioCultivoCollection;
    @Transient
    @Expose
    @ReportField(description = "Escrituras", type = FieldType.COLLECTION_ONE_TO_MANY)
    private List<CatEscritura> catEscrituraCollection;
    @Transient
    @Expose
    @ReportField(description = "Propietarios", type = FieldType.COLLECTION_ONE_TO_MANY)
    private List<CatPredioPropietario> catPredioPropietarioCollection;
    @Transient
    @Expose
    @ReportField(description = "Caracteristicas de la construccion/Bloques", type = FieldType.COLLECTION_ONE_TO_MANY)
    private List<CatPredioEdificacion> catPredioEdificacionCollection;
    @Transient
    private List<CatPredioLinderos> catPredioLinderosCollection;
    @Transient
    private List<FotoPredio> fotoPredios;
    @Transient
    /**
     *
     */
    @Embedded
    @Expose
    protected CatPredioExtras extras;
    @Expose
    @Transient
    private List<String> fotos;

    @Transient
    private String nombrePropietarios;
    @Transient
    private CatEnte propietario;
    @Transient
    private Integer anioCatastro;
    @Transient
    private Boolean esMunicipal;
    @Transient
    private Integer anioCatastroMatriz;
    @Transient
    private Integer anio;


    /**
     * @return
     */
    public String getUsoPh() {
        return usoPh;
    }

    /**
     * @param usoPh
     */
    public void setUsoPh(String usoPh) {
        this.usoPh = usoPh;
    }

    /**
     * @return
     */
    public String getDivisionUrb() {
        return divisionUrb;
    }

    /**
     * @param divisionUrb
     */
    public void setDivisionUrb(String divisionUrb) {
        this.divisionUrb = divisionUrb;
    }

    /**
     * @return
     */
    public BigInteger getNumPisos() {
        return numPisos;
    }

    /**
     * @param numPisos
     */
    public void setNumPisos(BigInteger numPisos) {
        this.numPisos = numPisos;
    }

    /**
     * @return
     */
    public BigDecimal getCoordx() {
        return coordx;
    }

    /**
     * @param coordx
     */
    public void setCoordx(BigDecimal coordx) {
        this.coordx = coordx;
    }

    /**
     * @return
     */
    public BigDecimal getCoordy() {
        return coordy;
    }

    /**
     * @param coordy
     */
    public void setCoordy(BigDecimal coordy) {
        this.coordy = coordy;
    }

    /**
     * @return
     */
    public Date getFecMod() {
        return fecMod;
    }

    /**
     * @param fecMod
     */
    public void setFecMod(Date fecMod) {
        this.fecMod = fecMod;
    }

    /**
     * @return
     */
    public String getUsrMod() {
        return usrMod;
    }

    /**
     * @param usrMod
     */
    public void setUsrMod(String usrMod) {
        this.usrMod = usrMod;
    }

    /**
     * @return
     */
    public Boolean getRevisado() {
        return revisado;
    }

    /**
     * @param revisado
     */
    public void setRevisado(Boolean revisado) {
        this.revisado = revisado;
    }

    /**
     * @return
     */
    public Boolean getProcesados() {
        return procesados;
    }

    /**
     * @param procesados
     */
    public void setProcesados(Boolean procesados) {
        this.procesados = procesados;
    }

    /**
     * @return
     */
    public Integer getHabitantes() {
        return habitantes;
    }

    /**
     * @param habitantes
     */
    public void setHabitantes(Integer habitantes) {
        this.habitantes = habitantes;
    }

    /**
     * @return
     */
    public Boolean getNuevo() {
        return nuevo;
    }

    /**
     * @param nuevo
     */
    public void setNuevo(Boolean nuevo) {
        this.nuevo = nuevo;
    }

    @Transient
    private String propietarios;

    @Transient
    private Boolean tienePermiso = false;

    /**
     *
     */
    public CatPredio() {

    }

    /**
     * @param id
     */
    public CatPredio(Long id) {
        this.id = id;
    }

    /**
     * @param id
     * @param sector
     * @param mz
     * @param mzdiv
     * @param solar
     * @param div1
     * @param div2
     * @param div3
     * @param div4
     * @param div5
     * @param div6
     * @param div7
     * @param div8
     * @param div9
     * @param phv
     * @param phh
     * @param instCreacion
     * @param cdla
     */
    public CatPredio(Long id, Short sector, Short mz, Short mzdiv, Short solar, Short div1, Short div2, Short div3, Short div4, Short div5, Short div6, Short div7, Short div8, Short div9, Short phv, Short phh, Date instCreacion, Short cdla) {
        this.id = id;
        this.sector = sector;
        this.mz = mz;
        this.mzdiv = mzdiv;
        this.solar = solar;
        this.instCreacion = instCreacion;
    }

    /**
     * @return
     */
    public String getCodigoPredial() {
        return Utils.claveCatastral(this);
    }

    /**
     * @return
     */
    public String getCodigoPredialCompleto() {
        return this.claveCat;
    }

    /**
     * @return
     */
    public String getCodigoPredialCompletoFormatoG() {
        return this.claveCat;
    }

    /**
     * @return
     */
    public String getCodigoPredialCompletoFormatoP() {
        return this.claveCat;
    }

    /**
     * @return
     */
    public String getCodigoPredialCompletoSinFormato() {
        return this.claveCat;
    }

    /**
     * @param codigoPredial
     */
    public void setCodigoPredialCompleto(String codigoPredial) {

    }

    /**
     * @return
     */
    public String getIdentificacionPropietarios() {
        String identificaciones = "";
        StringBuilder sb = new StringBuilder();

        if (this.catPredioPropietarioCollection != null && !this.catPredioPropietarioCollection.isEmpty()) {
            for (CatPredioPropietario cpp : catPredioPropietarioCollection) {
                if (cpp.getExtras().getCiudadano() != null) {
                    identificaciones = cpp.getExtras().getCiudadano().getCiuCedRuc();
                    sb.append(identificaciones).append(" - ");
                } else {
                    sb.append(" - ");
                }
            }
        }
        if (sb.length() >= 3) {
            sb.setLength(sb.length() - 3);
        }
        return sb.toString();
    }

    public String getNombrePropietarios() {
        if (nombrePropietarios == null || "".equalsIgnoreCase(nombrePropietarios)) {
            String nombres = "";
            StringBuilder sb = new StringBuilder();

            if (Objects.equals(cambioNombreTitulo, Boolean.TRUE)) {
                if (nombreCambiado != null) {
                    if (!nombreCambiado.equals("")) {
                        nombres = nombreCambiado;
                        return nombres.toUpperCase();
                    }
                }
            }
            if (this.catPredioPropietarioCollection != null && !this.catPredioPropietarioCollection.isEmpty()) {
                for (CatPredioPropietario cpp : catPredioPropietarioCollection) {
                    if (cpp.getExtras().getCiudadano() != null) {
                        nombres = cpp.getExtras().getCiudadano().getCiuNombreCompleto();
                        sb.append(nombres).append(" - ");
                    } else {
                        sb.append(" - ");
                    }
                }
            }
            if (sb.length() >= 3) {
                sb.setLength(sb.length() - 3);
            }
            nombrePropietarios = sb.toString().toUpperCase();
        }
        return nombrePropietarios;
    }

    // Ordena primero titulares y luego accionistas
    public List<CatPredioPropietario> getPropietariosOrdenandos() {
        List<CatPredioPropietario> propietarios = new ArrayList<>(catPredioPropietarioCollection);

        propietarios.sort((p1, p2) -> {

            String tipo1 = p1.getTipo().getValor();
            String tipo2 = p2.getTipo().getValor();

            if ("TITULAR".equalsIgnoreCase(tipo1) && !"TITULAR".equalsIgnoreCase(tipo2)) {
                return -1;
            } else if (!"TITULAR".equalsIgnoreCase(tipo1) && "TITULAR".equalsIgnoreCase(tipo2)) {
                return 1;
            }
            return tipo1.compareToIgnoreCase(tipo2);
        });

        return propietarios;
    }


    /**
     * @return
     */
    public String getPropietarios() {
        return propietarios;
    }

    /**
     * @param propietarios
     */
    public void setPropietarios(String propietarios) {
        this.propietarios = propietarios;
    }

    /**
     * @return
     */
    public Long getId() {
        return id;
    }

    /**
     * @param id
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * @return
     */
    public String getNumDepartamento() {
        return numDepartamento;
    }

    /**
     * @param numDepartamento
     */
    public void setNumDepartamento(String numDepartamento) {
        this.numDepartamento = numDepartamento;
    }

    /**
     * @return
     */
    public String getNombreEdificio() {
        return nombreEdificio;
    }

    /**
     * @param nombreEdificio
     */
    public void setNombreEdificio(String nombreEdificio) {
        this.nombreEdificio = nombreEdificio;
    }

    /**
     * @return
     */
    public String getNombreUrb() {
        return nombreUrb;
    }

    /**
     * @param nombreUrb
     */
    public void setNombreUrb(String nombreUrb) {
        this.nombreUrb = nombreUrb;
    }

    /**
     * @return
     */
    public Short getUrbSec() {
        return urbSec;
    }

    /**
     * @param urbSec
     */
    public void setUrbSec(Short urbSec) {
        this.urbSec = urbSec;
    }

    /**
     * @return
     */
    public Long getNumPredio() {
        return numPredio;
    }

    /**
     * @param numPredio
     */
    public void setNumPredio(Long numPredio) {
        this.numPredio = numPredio;
    }

    /**
     * @return
     */
    public SectorValorizacion getSubsector() {
        return subsector;
    }

    /**
     * @param subsector
     */
    public void setSubsector(SectorValorizacion subsector) {
        this.subsector = subsector;
    }

    /**
     * @return
     */
    public String getClaveCat() {
        return claveCat;
    }

    /**
     * @param claveCat
     */
    public void setClaveCat(String claveCat) {
        this.claveCat = claveCat;
    }

    /**
     * @return
     */
    public Boolean getSoportaHipoteca() {
        return soportaHipoteca;
    }

    /**
     * @param soportaHipoteca
     */
    public void setSoportaHipoteca(Boolean soportaHipoteca) {
        this.soportaHipoteca = soportaHipoteca;
    }

    /**
     * @return
     */
    public String getUrbMz() {
        return urbMz;
    }

    /**
     * @param urbMz
     */
    public void setUrbMz(String urbMz) {
        this.urbMz = urbMz;
    }

    /**
     * @return
     */
    public BigInteger getNumeroFicha() {
        return numeroFicha;
    }

    /**
     * @param numeroFicha
     */
    public void setNumeroFicha(BigInteger numeroFicha) {
        this.numeroFicha = numeroFicha;
    }

    /**
     * @return
     */
    public Date getInstCreacion() {
        return instCreacion;
    }

    /**
     * @param instCreacion
     */
    public void setInstCreacion(Date instCreacion) {
        this.instCreacion = instCreacion;
    }

    /**
     * @return
     */
    public String getUrbSolarnew() {
        return urbSolarnew;
    }

    /**
     * @param urbSolarnew
     */
    public void setUrbSolarnew(String urbSolarnew) {
        this.urbSolarnew = urbSolarnew;
    }

    /**
     * @return
     */
    public String getUrbSecnew() {
        return urbSecnew;
    }

    /**
     * @param urbSecnew
     */
    public void setUrbSecnew(String urbSecnew) {
        this.urbSecnew = urbSecnew;
    }

    /**
     * @return
     */
    public String getObservaciones() {
        return observaciones;
    }

    /**
     * @param observaciones
     */
    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    /**
     * @return
     */
    public String getPredial97() {
        return predial97;
    }

    /**
     * @param predial97
     */
    public void setPredial97(String predial97) {
        this.predial97 = predial97;
    }

    /**
     * @return
     */
    public String getCalleAv() {
        return calleAv;
    }

    /**
     * @param calleAv
     */
    public void setCalleAv(String calleAv) {
        this.calleAv = calleAv;
    }

    /**
     * @return
     */
    public String getPredialant() {
        if (predialant == null || predialant == "") {
            predialant = Utils.claveCatastral(this);
        }
        return predialant;
    }

    /**
     * @param predialant
     */
    public void setPredialant(String predialant) {
        this.predialant = predialant;
    }

    /**
     * @return
     */
    public String getNomCompPago() {
        return nomCompPago;
    }

    /**
     * @param nomCompPago
     */
    public void setNomCompPago(String nomCompPago) {
        this.nomCompPago = nomCompPago;
    }

    /**
     * @return
     */
    public Boolean getPropiedadHorizontal() {
        return propiedadHorizontal;
    }

    /**
     * @param propiedadHorizontal
     */
    public void setPropiedadHorizontal(Boolean propiedadHorizontal) {
        this.propiedadHorizontal = propiedadHorizontal;
    }

    /**
     * @return
     */
    public BigInteger getPredioRaiz() {
        return predioRaiz;
    }

    /**
     * @param predioRaiz
     */
    public void setPredioRaiz(BigInteger predioRaiz) {
        this.predioRaiz = predioRaiz;
    }

    /**
     * @return
     */
    public String getEstado() {
        return estado;
    }

    /**
     * @param estado
     */
    public void setEstado(String estado) {
        this.estado = estado;
    }

    /**
     * @return
     */
    public String getTipoPredio() {
        return tipoPredio;
    }

    /**
     * @param tipoPredio
     */
    public void setTipoPredio(String tipoPredio) {
        this.tipoPredio = tipoPredio;
    }

    /**
     * @return
     */
    public BigDecimal getAvaluoSolar() {
        return avaluoSolar;
    }

    /**
     * @param avaluoSolar
     */
    public void setAvaluoSolar(BigDecimal avaluoSolar) {
        this.avaluoSolar = avaluoSolar;
    }

    /**
     * @return
     */
    public BigDecimal getAvaluoConstruccion() {
        return avaluoConstruccion;
    }

    /**
     * @param avaluoConstruccion
     */
    public void setAvaluoConstruccion(BigDecimal avaluoConstruccion) {
        this.avaluoConstruccion = avaluoConstruccion;
    }

    /**
     * @return
     */
    public BigDecimal getAvaluoMunicipal() {
        return avaluoMunicipal;
    }

    /**
     * @param avaluoMunicipal
     */
    public void setAvaluoMunicipal(BigDecimal avaluoMunicipal) {
        this.avaluoMunicipal = avaluoMunicipal;
    }

    /**
     * @return
     */
    public BigDecimal getAvaluoCultivos() {
        return avaluoCultivos;
    }

    /**
     * @param avaluoCultivos
     */
    public void setAvaluoCultivos(BigDecimal avaluoCultivos) {
        this.avaluoCultivos = avaluoCultivos;
    }

    /**
     * @return
     */
    public List<CatEscritura> getCatEscrituraCollection() {
        return catEscrituraCollection;
    }

    /**
     * @param catEscrituraCollection
     */
    public void setCatEscrituraCollection(List<CatEscritura> catEscrituraCollection) {
        this.catEscrituraCollection = catEscrituraCollection;
    }

    /**
     * @return
     */
    public CatPredioS4 getCatPredioS4() {
        return catPredioS4;
    }

    /**
     * @param catPredioS4
     */
    public void setCatPredioS4(CatPredioS4 catPredioS4) {
        this.catPredioS4 = catPredioS4;
    }

    /**
     * @return
     */
    public CatPredioS6 getCatPredioS6() {
        return catPredioS6;
    }

    /**
     * @param catPredioS6
     */
    public void setCatPredioS6(CatPredioS6 catPredioS6) {
        this.catPredioS6 = catPredioS6;
    }

    /**
     * @return
     */
    public List<CatPredioPropietario> getCatPredioPropietarioCollection() {
        return catPredioPropietarioCollection;
    }

    /**
     * @param catPredioPropietarioCollection
     */
    public void setCatPredioPropietarioCollection(List<CatPredioPropietario> catPredioPropietarioCollection) {
        this.catPredioPropietarioCollection = catPredioPropietarioCollection;
    }

    /**
     * @return
     */
    public CatTipoConjunto getTipoConjunto() {
        return tipoConjunto;
    }

    /**
     * @param tipoConjunto
     */
    public void setTipoConjunto(CatTipoConjunto tipoConjunto) {
        this.tipoConjunto = tipoConjunto;
    }

    /**
     * @return
     */
    public CatTenenciaItem getTenencia() {
        return tenencia;
    }

    /**
     * @param tenencia
     */
    public void setTenencia(CatTenenciaItem tenencia) {
        this.tenencia = tenencia;
    }

    /**
     * @return
     */
    public CatPropiedadItem getPropiedad() {
        return propiedad;
    }

    /**
     * @param propiedad
     */
    public void setPropiedad(CatPropiedadItem propiedad) {
        this.propiedad = propiedad;
    }

    /**
     * @return
     */
    public CatCiudadela getCiudadela() {
        return ciudadela;
    }

    /**
     * @param ciudadela
     */
    public void setCiudadela(CatCiudadela ciudadela) {
        this.ciudadela = ciudadela;
    }

    /**
     * @return
     */
    public AclUser getUsuarioCreador() {
        return usuarioCreador;
    }

    /**
     * @param usuarioCreador
     */
    public void setUsuarioCreador(AclUser usuarioCreador) {
        this.usuarioCreador = usuarioCreador;
    }

    /**
     * @return
     */
    public List<CatPredioEdificacion> getCatPredioEdificacionCollection() {
        return catPredioEdificacionCollection;
    }

    /**
     * @param catPredioEdificacionCollection
     */
    public void setCatPredioEdificacionCollection(List<CatPredioEdificacion> catPredioEdificacionCollection) {
        this.catPredioEdificacionCollection = catPredioEdificacionCollection;
    }

    /**
     * @return
     */
    public String getCalle() {
        return calle;
    }

    /**
     * @param calle
     */
    public void setCalle(String calle) {
        this.calle = calle;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        //  : Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CatPredio other)) {
            return false;
        }
        return Objects.equals(this.id, other.id);
    }

    @Override
    public String toString() {
        return "CatPredio " + id;
    }

    /**
     * @return
     */
    public BigDecimal getAreaSolar() {
        return areaSolar;
    }

    /**
     * @param areaSolar
     */
    public void setAreaSolar(BigDecimal areaSolar) {
        this.areaSolar = areaSolar;
    }

    /**
     * @return
     */
    public BigDecimal getAreaObras() {
        return areaObras;
    }

    /**
     * @param areaObras
     */
    public void setAreaObras(BigDecimal areaObras) {
        this.areaObras = areaObras;
    }

    /**
     * @return
     */
    public BigDecimal getAreaCultivos() {
        return areaCultivos;
    }

    /**
     * @param areaCultivos
     */
    public void setAreaCultivos(BigDecimal areaCultivos) {
        this.areaCultivos = areaCultivos;
    }

    /**
     * @return
     */
    public BigDecimal getAreaDeclaradaConst() {
        if (Objects.isNull(areaDeclaradaConst)) {
            return BigDecimal.ZERO;
        }

        return areaDeclaradaConst;
    }

    /**
     * @param areaDeclaradaConst
     */
    public void setAreaDeclaradaConst(BigDecimal areaDeclaradaConst) {
        this.areaDeclaradaConst = areaDeclaradaConst;
    }

    /**
     * @return
     */
    public BigDecimal getAmri() {
        return amri;
    }

    /**
     * @param amri
     */
    public void setAmri(BigDecimal amri) {
        this.amri = amri;
    }

    /**
     * @return
     */
    public String getZonaPu() {
        return zonaPu;
    }

    /**
     * @param zonaPu
     */
    public void setZonaPu(String zonaPu) {
        this.zonaPu = zonaPu;
    }

    /**
     * @return
     */
    public CtlgItem getFormaSolar() {
        return formaSolar;
    }

    /**
     * @param formaSolar
     */
    public void setFormaSolar(CtlgItem formaSolar) {
        this.formaSolar = formaSolar;
    }

    /**
     * @return
     */
    public String getCodCategoria() {
        return codCategoria;
    }

    /**
     * @param codCategoria
     */
    public void setCodCategoria(String codCategoria) {
        this.codCategoria = codCategoria;
    }

    /**
     * @return
     */
    public CtlgItem getTopografiaSolar() {
        return topografiaSolar;
    }

    /**
     * @param topografiaSolar
     */
    public void setTopografiaSolar(CtlgItem topografiaSolar) {
        this.topografiaSolar = topografiaSolar;
    }

    /**
     * @return
     */
    public CtlgItem getTipovia() {
        return tipovia;
    }

    /**
     * @param tipovia
     */
    public void setTipovia(CtlgItem tipovia) {
        this.tipovia = tipovia;
    }

    /**
     * @return
     */
    public CtlgItem getTipoSuelo() {
        return tipoSuelo;
    }

    /**
     * @param tipoSuelo
     */
    public void setTipoSuelo(CtlgItem tipoSuelo) {
        this.tipoSuelo = tipoSuelo;
    }

    /**
     * @return
     */
    public Boolean getTienePermiso() {
        return tienePermiso;
    }

    /**
     * @param tienePermiso
     */
    public void setTienePermiso(Boolean tienePermiso) {
        this.tienePermiso = tienePermiso;
    }

    /**
     * @return
     */
    public String getCalleS() {
        return calleS;
    }

    /**
     * @param calleS
     */
    public void setCalleS(String calleS) {
        this.calleS = calleS;
    }

    /**
     * @return
     */
    public String getNumeroVivienda() {
        return numeroVivienda;
    }

    /**
     * @param numeroVivienda
     */
    public void setNumeroVivienda(String numeroVivienda) {
        this.numeroVivienda = numeroVivienda;
    }

    /**
     * @return
     */
    public BigDecimal getAlicuotaUtil() {
        return alicuotaUtil;
    }

    /**
     * @param alicuotaUtil
     */
    public void setAlicuotaUtil(BigDecimal alicuotaUtil) {
        this.alicuotaUtil = alicuotaUtil;
    }

    /**
     * @return
     */
    public BigDecimal getAlicuotaConst() {
        return alicuotaConst;
    }

    /**
     * @param alicuotaConst
     */
    public void setAlicuotaConst(BigDecimal alicuotaConst) {
        this.alicuotaConst = alicuotaConst;
    }

    /**
     * @return
     */
    public CtlgItem getUsoSolar() {
        return usoSolar;
    }

    /**
     * @param usoSolar
     */
    public void setUsoSolar(CtlgItem usoSolar) {
        this.usoSolar = usoSolar;
    }

    /**
     * @return
     */
    public CtlgItem getConstructividad() {
        return constructividad;
    }

    /**
     * @param constructividad
     */
    public void setConstructividad(CtlgItem constructividad) {
        this.constructividad = constructividad;
    }

    /**
     * @return
     */
    public Short getZona() {
        return zona;
    }

    /**
     * @param zona
     */
    public void setZona(Short zona) {
        this.zona = zona;
    }

    /**
     * @return
     */
    public Short getLote() {
        return solar;
    }

    /**
     * @param lote
     */
    public void setLote(Short lote) {
        this.solar = lote;
    }

    /**
     * @return
     */
    public Short getBloque() {
        if (bloque == null) {
            bloque = Short.valueOf("0");
        }
        return bloque;
    }

    /**
     * @param bloque
     */
    public void setBloque(Short bloque) {
        this.bloque = bloque;
    }

    /**
     * @return
     */
    public Short getPiso() {
        return piso;
    }

    /**
     * @param piso
     */
    public void setPiso(Short piso) {
        this.piso = piso;
    }

    /**
     * @return
     */
    public Short getUnidad() {
        return unidad;
    }

    /**
     * @param unidad
     */
    public void setUnidad(Short unidad) {
        this.unidad = unidad;
    }

    /**
     * @return
     */
    public BigDecimal getAreaConstPh() {
        return areaConstPh;
    }

    /**
     * @param areaConstPh
     */
    public void setAreaConstPh(BigDecimal areaConstPh) {
        this.areaConstPh = areaConstPh;
    }

    /**
     * @return
     */
    public Short getSector() {
        return sector;
    }

    /**
     * @param sector
     */
    public void setSector(Short sector) {
        this.sector = sector;
    }

    /**
     * @return
     */
    public Short getProvincia() {
        return provincia;
    }

    /**
     * @param provincia
     */
    public void setProvincia(Short provincia) {
        this.provincia = provincia;
    }

    /**
     * @return
     */
    public Short getCanton() {
        return canton;
    }

    /**
     * @param canton
     */
    public void setCanton(Short canton) {
        this.canton = canton;
    }

    /**
     * @return
     */
    public Short getParroquia() {
        return parroquia;
    }

    /**
     * @param parroquia
     */
    public void setParroquia(Short parroquia) {
        this.parroquia = parroquia;
    }

    /**
     * @return
     */
    public Short getMz() {
        return mz;
    }

    /**
     * @param mz
     */
    public void setMz(Short mz) {
        this.mz = mz;
    }

    /**
     * @return
     */
    public Short getMzdiv() {
        return mzdiv;
    }

    /**
     * @param mzdiv
     */
    public void setMzdiv(Short mzdiv) {
        this.mzdiv = mzdiv;
    }

    /**
     * @return
     */
    public Short getSolar() {
        return solar;
    }

    /**
     * @param solar
     */
    public void setSolar(Short solar) {
        this.solar = solar;
    }

    /**
     * @return
     */
    public Boolean getCrear() {
        return crear;
    }

    /**
     * @param crear
     */
    public void setCrear(Boolean crear) {
        this.crear = crear;
    }

    /**
     * @return
     */
    public CtlgItem getOtroTipovia() {
        return otroTipovia;
    }

    /**
     * @param otroTipovia
     */
    public void setOtroTipovia(CtlgItem otroTipovia) {
        this.otroTipovia = otroTipovia;
    }

    /**
     * @return
     */
    public CatEnte getResponsableActualizadorPredial() {
        return responsableActualizadorPredial;
    }

    /**
     * @param responsableActualizadorPredial
     */
    public void setResponsableActualizadorPredial(CatEnte responsableActualizadorPredial) {
        this.responsableActualizadorPredial = responsableActualizadorPredial;
    }

    /**
     * @return
     */
    public CatEnte getResponsableFiscalizadorPredial() {
        return responsableFiscalizadorPredial;
    }

    /**
     * @param responsableFiscalizadorPredial
     */
    public void setResponsableFiscalizadorPredial(CatEnte responsableFiscalizadorPredial) {
        this.responsableFiscalizadorPredial = responsableFiscalizadorPredial;
    }

    /**
     * @return
     */
    public CtlgItem getUnidadMedida() {
        return unidadMedida;
    }

    /**
     * @param unidadMedida
     */
    public void setUnidadMedida(CtlgItem unidadMedida) {
        this.unidadMedida = unidadMedida;
    }

    /**
     * @return
     */
    public Boolean getTipoViviendaHorizontal() {
        return tipoViviendaHorizontal;
    }

    /**
     * @param tipoViviendaHorizontal
     */
    public void setTipoViviendaHorizontal(Boolean tipoViviendaHorizontal) {
        this.tipoViviendaHorizontal = tipoViviendaHorizontal;
    }

    /**
     * @return
     */
    public Boolean getOcupacionViviendaHorizontal() {
        return ocupacionViviendaHorizontal;
    }

    /**
     * @param ocupacionViviendaHorizontal
     */
    public void setOcupacionViviendaHorizontal(Boolean ocupacionViviendaHorizontal) {
        this.ocupacionViviendaHorizontal = ocupacionViviendaHorizontal;
    }

    /**
     * @return
     */
    public CatEnte getEnteHorizontal() {
        return enteHorizontal;
    }

    /**
     * @param enteHorizontal
     */
    public void setEnteHorizontal(CatEnte enteHorizontal) {
        this.enteHorizontal = enteHorizontal;
    }

    /**
     * @return
     */
    public CtlgItem getClasificacionViviendaHorizontal() {
        return clasificacionViviendaHorizontal;
    }

    /**
     * @param clasificacionViviendaHorizontal
     */
    public void setClasificacionViviendaHorizontal(CtlgItem clasificacionViviendaHorizontal) {
        this.clasificacionViviendaHorizontal = clasificacionViviendaHorizontal;
    }

    /**
     * @return
     */
    public Short getNumHogares() {
        return numHogares;
    }

    /**
     * @param numHogares
     */
    public void setNumHogares(Short numHogares) {
        this.numHogares = numHogares;
    }

    /**
     * @return
     */
    public Short getNumHabitaciones() {
        return numHabitaciones;
    }

    /**
     * @param numHabitaciones
     */
    public void setNumHabitaciones(Short numHabitaciones) {
        this.numHabitaciones = numHabitaciones;
    }

    /**
     * @return
     */
    public Short getNumDormitorios() {
        return numDormitorios;
    }

    /**
     * @param numDormitorios
     */
    public void setNumDormitorios(Short numDormitorios) {
        this.numDormitorios = numDormitorios;
    }

    /**
     * @return
     */
    public Short getNumEspaciosBanios() {
        return numEspaciosBanios;
    }

    /**
     * @param numEspaciosBanios
     */
    public void setNumEspaciosBanios(Short numEspaciosBanios) {
        this.numEspaciosBanios = numEspaciosBanios;
    }

    /**
     * @return
     */
    public Short getNumCelulares() {
        return numCelulares;
    }

    /**
     * @param numCelulares
     */
    public void setNumCelulares(Short numCelulares) {
        this.numCelulares = numCelulares;
    }

    /**
     * @return
     */
    public Boolean getRequierePerfeccionamiento() {
        return requierePerfeccionamiento;
    }

    /**
     * @param requierePerfeccionamiento
     */
    public void setRequierePerfeccionamiento(Boolean requierePerfeccionamiento) {
        this.requierePerfeccionamiento = requierePerfeccionamiento;
    }

    /**
     * @return
     */
    public Integer getAniosSinPerfeccionamiento() {
        return aniosSinPerfeccionamiento;
    }

    /**
     * @param aniosSinPerfeccionamiento
     */
    public void setAniosSinPerfeccionamiento(Integer aniosSinPerfeccionamiento) {
        this.aniosSinPerfeccionamiento = aniosSinPerfeccionamiento;
    }

    /**
     * @return
     */
    public Integer getAniosPosesion() {
        return aniosPosesion;
    }

    /**
     * @param aniosPosesion
     */
    public void setAniosPosesion(Integer aniosPosesion) {
        this.aniosPosesion = aniosPosesion;
    }

    /**
     * @return
     */
    public String getNombrePuebloEtnia() {
        return nombrePuebloEtnia;
    }

    /**
     * @param nombrePuebloEtnia
     */
    public void setNombrePuebloEtnia(String nombrePuebloEtnia) {
        this.nombrePuebloEtnia = nombrePuebloEtnia;
    }

    /**
     * @return
     */
    public CtlgItem getTenenciaVivienda() {
        return tenenciaVivienda;
    }

    /**
     * @param tenenciaVivienda
     */
    public void setTenenciaVivienda(CtlgItem tenenciaVivienda) {
        this.tenenciaVivienda = tenenciaVivienda;
    }

    /**
     * @return
     */
    public CtlgItem getClasificacionSuelo() {
        return clasificacionSuelo;
    }

    /**
     * @param clasificacionSuelo
     */
    public void setClasificacionSuelo(CtlgItem clasificacionSuelo) {
        this.clasificacionSuelo = clasificacionSuelo;
    }

    /**
     * @return
     */
    public CatEscritura getEscrituraLinderos() {
        return escrituraLinderos;
    }

    /**
     * @param escrituraLinderos
     */
    public void setEscrituraLinderos(CatEscritura escrituraLinderos) {
        this.escrituraLinderos = escrituraLinderos;
    }

    /**
     * @return
     */
    public CtlgItem getTipoPoseedor() {
        return tipoPoseedor;
    }

    /**
     * @param tipoPoseedor
     */
    public void setTipoPoseedor(CtlgItem tipoPoseedor) {
        this.tipoPoseedor = tipoPoseedor;
    }

    /**
     * @return
     */
    public CatEnte getInformante() {
        return informante;
    }

    /**
     * @param informante
     */
    public void setInformante(CatEnte informante) {
        this.informante = informante;
    }

    /**
     * @return
     */
    public String getDireccion() {

        return (this.ciudadela == null ? "" : this.ciudadela.getNombre())
                + (calle == null ? "" : " Calle principal: " + calle)
                + (calleS == null ? "" : " Calle Secudaria: " + calleS);
    }

    /**
     * @return
     */
    public Boolean getFichaMadre() {
        return fichaMadre;
    }

    /**
     * @param fichaMadre
     */
    public void setFichaMadre(Boolean fichaMadre) {
        this.fichaMadre = fichaMadre;
    }

    /**
     * @return
     */
    public String getAdminFullName() {
        return adminFullName;
    }

    /**
     * @param adminFullName
     */
    public void setAdminFullName(String adminFullName) {
        this.adminFullName = adminFullName;
    }

    /**
     * @return
     */
    public String getAdminCedula() {
        return adminCedula;
    }

    /**
     * @param adminCedula
     */
    public void setAdminCedula(String adminCedula) {
        this.adminCedula = adminCedula;
    }

    /**
     * @return
     */
    public String getAdminTelefono() {
        return adminTelefono;
    }

    /**
     * @param adminTelefono
     */
    public void setAdminTelefono(String adminTelefono) {
        this.adminTelefono = adminTelefono;
    }

    /**
     * @return
     */
    public String getAdminCelular() {
        return adminCelular;
    }

    /**
     * @param adminCelular
     */
    public void setAdminCelular(String adminCelular) {
        this.adminCelular = adminCelular;
    }

    /**
     * @return
     */
    public CatEscritura getEscritura() {
        return escritura;
    }

    /**
     * @param escritura
     */
    public void setEscritura(CatEscritura escritura) {
        this.escritura = escritura;
    }

    /**
     * @return
     */
    public Boolean getTieneEscritura() {
        return tieneEscritura;
    }

    /**
     * @param tieneEscritura
     */
    public void setTieneEscritura(Boolean tieneEscritura) {
        this.tieneEscritura = tieneEscritura;
    }

    /**
     * @return
     */
    public Integer getCantAlicuotas() {
        return cantAlicuotas;
    }

    /**
     * @param cantAlicuotas
     */
    public void setCantAlicuotas(Integer cantAlicuotas) {
        this.cantAlicuotas = cantAlicuotas;
    }

    /**
     * @return
     */
    public List<CatPredioAlicuotaComponente> getAlicuotaComponentes() {
        return alicuotaComponentes;
    }

    /**
     * @param alicuotaComponentes
     */
    public void setAlicuotaComponentes(List<CatPredioAlicuotaComponente> alicuotaComponentes) {
        this.alicuotaComponentes = alicuotaComponentes;
    }

    /**
     * @return
     */
    public List<CatPredioLinderos> getCatPredioLinderosCollection() {
        return catPredioLinderosCollection;
    }

    /**
     * @param catPredioLinderosCollection
     */
    public void setCatPredioLinderosCollection(List<CatPredioLinderos> catPredioLinderosCollection) {
        this.catPredioLinderosCollection = catPredioLinderosCollection;
    }

    /**
     * @return
     */
    public List<CatPredioLinderos> getPredioCollection() {
        return predioCollection;
    }

    /**
     * @param predioCollection
     */
    public void setPredioCollection(List<CatPredioLinderos> predioCollection) {
        this.predioCollection = predioCollection;
    }

    /**
     * @return
     */
    public CtlgItem getClasificacionVivienda() {
        return clasificacionVivienda;
    }

    /**
     * @param clasificacionVivienda
     */
    public void setClasificacionVivienda(CtlgItem clasificacionVivienda) {
        this.clasificacionVivienda = clasificacionVivienda;
    }

    /**
     * @return
     */
    public CtlgItem getTipoVivienda() {
        return tipoVivienda;
    }

    /**
     * @param tipoVivienda
     */
    public void setTipoVivienda(CtlgItem tipoVivienda) {
        this.tipoVivienda = tipoVivienda;
    }

    /**
     * @return
     */
    public CtlgItem getCondicionVivienda() {
        return condicionVivienda;
    }

    /**
     * @param condicionVivienda
     */
    public void setCondicionVivienda(CtlgItem condicionVivienda) {
        this.condicionVivienda = condicionVivienda;
    }

    /**
     * @return
     */
    public BigDecimal getAvaluoObraComplement() {
        return avaluoObraComplement;
    }

    /**
     * @param avaluoObraComplement
     */
    public void setAvaluoObraComplement(BigDecimal avaluoObraComplement) {
        this.avaluoObraComplement = avaluoObraComplement;
    }

    /**
     * @return
     */
    public BigDecimal getAvaluoPlussolar() {
        return avaluoPlussolar;
    }

    /**
     * @param avaluoPlussolar
     */
    public void setAvaluoPlussolar(BigDecimal avaluoPlussolar) {
        this.avaluoPlussolar = avaluoPlussolar;
    }

    /**
     * @return
     */
    public BigDecimal getAvaluoPlusconstruccion() {
        return avaluoPlusconstruccion;
    }

    /**
     * @param avaluoPlusconstruccion
     */
    public void setAvaluoPlusconstruccion(BigDecimal avaluoPlusconstruccion) {
        this.avaluoPlusconstruccion = avaluoPlusconstruccion;
    }

    /**
     * @return
     */
    public BigDecimal getAvaluoPlusmunicipal() {
        return avaluoPlusmunicipal;
    }

    /**
     * @param avaluoPlusmunicipal
     */
    public void setAvaluoPlusmunicipal(BigDecimal avaluoPlusmunicipal) {
        this.avaluoPlusmunicipal = avaluoPlusmunicipal;
    }

    /**
     * @return
     */
    public BigDecimal getAvaluoPluscultivos() {
        return avaluoPluscultivos;
    }

    /**
     * @param avaluoPluscultivos
     */
    public void setAvaluoPluscultivos(BigDecimal avaluoPluscultivos) {
        this.avaluoPluscultivos = avaluoPluscultivos;
    }

    /**
     * @return
     */
    public BigDecimal getAvaluoPluObraComplement() {
        return avaluoPluObraComplement;
    }

    /**
     * @param avaluoPluObraComplement
     */
    public void setAvaluoPluObraComplement(BigDecimal avaluoPluObraComplement) {
        this.avaluoPluObraComplement = avaluoPluObraComplement;
    }

    /**
     * @return
     */
    public BigDecimal getBaseImponible() {
        return baseImponible;
    }

    /**
     * @param baseImponible
     */
    public void setBaseImponible(BigDecimal baseImponible) {
        this.baseImponible = baseImponible;
    }

    /**
     * @return
     */
    public CtlgItem getUsoVia() {
        return usoVia;
    }

    /**
     * @param usoVia
     */
    public void setUsoVia(CtlgItem usoVia) {
        this.usoVia = usoVia;
    }

    /**
     * @return
     */
    public CtlgItem getFormaAdquisicion() {
        return formaAdquisicion;
    }

    /**
     * @param formaAdquisicion
     */
    public void setFormaAdquisicion(CtlgItem formaAdquisicion) {
        this.formaAdquisicion = formaAdquisicion;
    }

    /**
     * @return
     */
    public CtlgItem getVivCencalAcabadoPiso() {
        return vivCencalAcabadoPiso;
    }

    /**
     * @param vivCencalAcabadoPiso
     */
    public void setVivCencalAcabadoPiso(CtlgItem vivCencalAcabadoPiso) {
        this.vivCencalAcabadoPiso = vivCencalAcabadoPiso;
    }

    /**
     * @return
     */
    public CtlgItem getVivCencalEstadoAcabadoPiso() {
        return vivCencalEstadoAcabadoPiso;
    }

    /**
     * @param vivCencalEstadoAcabadoPiso
     */
    public void setVivCencalEstadoAcabadoPiso(CtlgItem vivCencalEstadoAcabadoPiso) {
        this.vivCencalEstadoAcabadoPiso = vivCencalEstadoAcabadoPiso;
    }

    /**
     * @return
     */
    public Boolean getVivCencalPoseeTelfConvencional() {
        return vivCencalPoseeTelfConvencional;
    }

    /**
     * @param vivCencalPoseeTelfConvencional
     */
    public void setVivCencalPoseeTelfConvencional(Boolean vivCencalPoseeTelfConvencional) {
        this.vivCencalPoseeTelfConvencional = vivCencalPoseeTelfConvencional;
    }

    /**
     * @return
     */
    public Boolean getVivCencalServInternet() {
        return vivCencalServInternet;
    }

    /**
     * @param vivCencalServInternet
     */
    public void setVivCencalServInternet(Boolean vivCencalServInternet) {
        this.vivCencalServInternet = vivCencalServInternet;
    }

    /**
     * @return
     */
    public String getPropAnteriorPredio() {
        return propAnteriorPredio;
    }

    /**
     * @param propAnteriorPredio
     */
    public void setPropAnteriorPredio(String propAnteriorPredio) {
        this.propAnteriorPredio = propAnteriorPredio;
    }

    /**
     * @return
     */
    public String getCedulaPropAnterior() {
        return cedulaPropAnterior;
    }

    /**
     * @param cedulaPropAnterior
     */
    public void setCedulaPropAnterior(String cedulaPropAnterior) {
        this.cedulaPropAnterior = cedulaPropAnterior;
    }

    /**
     * @return
     */
    public BigDecimal getAreaTerrenoAlicuota() {
        return areaTerrenoAlicuota;
    }

    /**
     * @param areaTerrenoAlicuota
     */
    public void setAreaTerrenoAlicuota(BigDecimal areaTerrenoAlicuota) {
        this.areaTerrenoAlicuota = areaTerrenoAlicuota;
    }

    /**
     * @return
     */
    public BigDecimal getAreaAumentoCons() {
        if (Objects.isNull(areaAumentoCons)) {
            return BigDecimal.ZERO;
        }

        return areaAumentoCons;
    }

    /**
     * @param areaAumentoCons
     */
    public void setAreaAumentoCons(BigDecimal areaAumentoCons) {
        this.areaAumentoCons = areaAumentoCons;
    }

    /**
     * @return
     */
    public BigDecimal getAreaTotalCons() {
        return areaTotalCons;
    }

    /**
     * @param areaTotalCons
     */
    public void setAreaTotalCons(BigDecimal areaTotalCons) {
        this.areaTotalCons = areaTotalCons;
    }

    /**
     * @return
     */
    public BigDecimal getAlicuotaTerreno() {
        return alicuotaTerreno;
    }

    /**
     * @param alicuotaTerreno
     */
    public void setAlicuotaTerreno(BigDecimal alicuotaTerreno) {
        this.alicuotaTerreno = alicuotaTerreno;
    }

    /**
     * @return
     */
    public List<CatPredioCultivo> getCatPredioCultivoCollection() {
        return catPredioCultivoCollection;
    }

    /**
     * @param catPredioCultivoCollection
     */
    public void setCatPredioCultivoCollection(List<CatPredioCultivo> catPredioCultivoCollection) {
        this.catPredioCultivoCollection = catPredioCultivoCollection;
    }

    /**
     * @return
     */
    public String getCiRucInformante() {
        return ciRucInformante;
    }

    /**
     * @param ciRucInformante
     */
    public void setCiRucInformante(String ciRucInformante) {
        this.ciRucInformante = ciRucInformante;
    }

    /**
     * @return
     */
    public String getNombreInformante() {
        return nombreInformante;
    }

    /**
     * @param nombreInformante
     */
    public void setNombreInformante(String nombreInformante) {
        this.nombreInformante = nombreInformante;
    }

    /**
     * @return
     */
    public String getApellidosInformante() {
        return apellidosInformante;
    }

    /**
     * @param apellidosInformante
     */
    public void setApellidosInformante(String apellidosInformante) {
        this.apellidosInformante = apellidosInformante;
    }

    /**
     * @return
     */
    public String getCiuActualizador() {
        return ciuActualizador;
    }

    /**
     * @param ciuActualizador
     */
    public void setCiuActualizador(String ciuActualizador) {
        this.ciuActualizador = ciuActualizador;
    }

    /**
     * @return
     */
    public String getCiuFiscalizador() {
        return ciuFiscalizador;
    }

    /**
     * @param ciuFiscalizador
     */
    public void setCiuFiscalizador(String ciuFiscalizador) {
        this.ciuFiscalizador = ciuFiscalizador;
    }

    /**
     * @return
     */
    public String getCiuNombresActualizador() {
        return ciuNombresActualizador;
    }

    /**
     * @param ciuNombresActualizador
     */
    public void setCiuNombresActualizador(String ciuNombresActualizador) {
        this.ciuNombresActualizador = ciuNombresActualizador;
    }

    /**
     * @return
     */
    public String getCiuNombresFiscalizador() {
        return ciuNombresFiscalizador;
    }

    /**
     * @param ciuNombresFiscalizador
     */
    public void setCiuNombresFiscalizador(String ciuNombresFiscalizador) {
        this.ciuNombresFiscalizador = ciuNombresFiscalizador;
    }

    /**
     * @return
     */
    public String getCiuInformante() {
        return ciuInformante;
    }

    /**
     * @param ciuInformante
     */
    public void setCiuInformante(String ciuInformante) {
        this.ciuInformante = ciuInformante;
    }

    /**
     * @return
     */
    public String getCiuNombresInformante() {
        return ciuNombresInformante;
    }

    /**
     * @param ciuNombresInformante
     */
    public void setCiuNombresInformante(String ciuNombresInformante) {
        this.ciuNombresInformante = ciuNombresInformante;
    }

    /**
     * @return
     */
    public String getCiuHorizontal() {
        return ciuHorizontal;
    }

    /**
     * @param ciuHorizontal
     */
    public void setCiuHorizontal(String ciuHorizontal) {
        this.ciuHorizontal = ciuHorizontal;
    }

    /**
     * @return
     */
    public String getCiuNombresHorizontal() {
        return ciuNombresHorizontal;
    }

    /**
     * @param ciuNombresHorizontal
     */
    public void setCiuNombresHorizontal(String ciuNombresHorizontal) {
        this.ciuNombresHorizontal = ciuNombresHorizontal;
    }

    /**
     * @return
     */
    public List<CatPredioObraInterna> getCatPredioObraInternaCollection() {
        return catPredioObraInternaCollection;
    }

    /**
     * @param catPredioObraInternaCollection
     */
    public void setCatPredioObraInternaCollection(List<CatPredioObraInterna> catPredioObraInternaCollection) {
        this.catPredioObraInternaCollection = catPredioObraInternaCollection;
    }

    /**
     * @return
     */
    public List<CatPredioClasificRural> getCatPredioClasificRuralCollection() {
        return catPredioClasificRuralCollection;
    }

    /**
     * @param catPredioClasificRuralCollection
     */
    public void setCatPredioClasificRuralCollection(List<CatPredioClasificRural> catPredioClasificRuralCollection) {
        this.catPredioClasificRuralCollection = catPredioClasificRuralCollection;
    }

    /**
     * @return
     */
    public String getPredialantAnt() {
        return predialantAnt;
    }

    /**
     * @param predialantAnt
     */
    public void setPredialantAnt(String predialantAnt) {
        this.predialantAnt = predialantAnt;
    }

    /**
     * @return
     */
    public List<CatPredioPropietario> propietarios() {

        if (this.catPredioPropietarioCollection != null) {
            return (ArrayList<CatPredioPropietario>) catPredioPropietarioCollection;
        }

        return new ArrayList<>();
    }

    /**
     * @return
     */
    public CatPredioExtras getExtras() {
        if (extras == null) {
            try {
                extras = new CatPredioExtras();
            } catch (Exception e) {
                System.out.println("Error al iniciar CatPredioExtras " + e.getMessage());
            }
        }
        return extras;
    }

    /**
     * @param extras
     */
    public void setExtras(CatPredioExtras extras) {
        this.extras = extras;
    }

    /**
     * @return
     */
    public CatParroquia getCatParroquia() {
        if (catParroquia == null) {
            Map<String, Object> pm = new HashMap<>();
            pm.put("codNac", parroquia);
//            pm.put("idCanton", EjbsCaller.getTransactionManager().find(Querys.getParroquiasByCanton,
//                    new String[]{"codigoNacional", "codNac"}, new Object[]{canton, provincia}));
//            catParroquia = EjbsCaller.getTransactionManager().findObjectByParameter(CatParroquia.class, pm);
        }

        return catParroquia;
    }

    /**
     * @param catParroquia
     */
    public void setCatParroquia(CatParroquia catParroquia) {
        this.catParroquia = catParroquia;
    }

    /**
     * @return
     */
    public List<String> getFotos() {
        return fotos;
    }

    /**
     * @return
     */
    public Boolean getCambioNombreTitulo() {
        return cambioNombreTitulo;
    }

    /**
     * @param fotos
     */
    public void setFotos(List<String> fotos) {
        this.fotos = fotos;
    }

    /**
     * @param cambioNombreTitulo
     */
    public void setCambioNombreTitulo(Boolean cambioNombreTitulo) {
        this.cambioNombreTitulo = cambioNombreTitulo;
    }

    /**
     * @return
     */
    public String getNombreCambiado() {
        return nombreCambiado;
    }

    /**
     * @param nombreCambiado
     */
    public void setNombreCambiado(String nombreCambiado) {
        this.nombreCambiado = nombreCambiado;
    }

    /**
     * @return
     */
    public CatPredioEdificacion getEdificacion() {
        return edificacion;
    }

    /**
     * @param edificacion
     */
    public void setEdificacion(CatPredioEdificacion edificacion) {
        this.edificacion = edificacion;
    }

    /**
     * Calle principal y calle secundaria
     *
     * @return
     */
    public String getDireccionPredio() {
        return Utils.isEmptyString(getCalle()) + (getCalleS() == null ? "" : " y " + Utils.isEmptyString(getCalleS()));
    }


    /**
     * @return
     */
    public CatEnte getPropietario() {
        return propietario;
    }

    /**
     * @param propietario
     */
    public void setPropietario(CatEnte propietario) {
        this.propietario = propietario;
    }

    /**
     * Genera la clave catastral hasta la manzana considerando la clave de 24
     * digitos
     *
     * @return Clave catastral hasta la manzana
     */
    public String getCodigoManzana() {
        return Utils.claveCatastralMz(this);
    }

    /**
     * Genera la clave catastral hasta la manzana considerando la clave de 18
     * digitos
     *
     * @return Clave catastral hasta la manzana
     */
    public String getCodigoManzanaAnt() {
        return Utils.getPredialantMz(this);
    }

    public Boolean getEstaTarea() {
        return estaTarea;
    }

    public void setEstaTarea(Boolean estaTarea) {
        this.estaTarea = estaTarea;
    }

    public List<String> getRestricionPredio() {
        if(Utils.isNotEmpty(restricciones)) {
            restricionPredio=  restricciones.stream()
                    .map(rp -> String.format("Tipo de Restricción %s, %s",
                            rp.getRestricciones().getDescripcionRestriccion(),
                            Optional.ofNullable(rp.getComentario()).orElse("")))
                    .map(String::toUpperCase)
                    .collect(Collectors.toList());
        }
        return restricionPredio;
    }

    public void setRestricionPredio(List<String> restricionPredio) {
        this.restricionPredio = restricionPredio;
    }

    public BigDecimal getValorM2Calculado() {
        if (areaSolar == null) {
            return BigDecimal.ZERO;
        }
        if (avaluoMunicipal == null) {
            return BigDecimal.ZERO;
        }
        return this.avaluoMunicipal.divide(areaSolar, MathContext.DECIMAL32).setScale(2, RoundingMode.HALF_UP);
    }

    public Boolean getTienePlanimetria() {
        return tienePlanimetria;
    }

    public void setTienePlanimetria(Boolean tienePlanimetria) {
        this.tienePlanimetria = tienePlanimetria;
    }

    public BigDecimal getAreaTerrenoComunal() {
        return areaTerrenoComunal;
    }

    public void setAreaTerrenoComunal(BigDecimal areaTerrenoComunal) {
        this.areaTerrenoComunal = areaTerrenoComunal;
    }

    public BigDecimal getAreaConsBienComunal() {
        return areaConsBienComunal;
    }

    public void setAreaConsBienComunal(BigDecimal areaConsBienComunal) {
        this.areaConsBienComunal = areaConsBienComunal;
    }

    public BigDecimal getAreaCubiertaTerreno() {
        return areaCubiertaTerreno;
    }

    public void setAreaCubiertaTerreno(BigDecimal areaCubiertaTerreno) {
        this.areaCubiertaTerreno = areaCubiertaTerreno;
    }

    public BigDecimal getAreeaCubiertaTerrenoComunal() {
        return areeaCubiertaTerrenoComunal;
    }

    public void setAreeaCubiertaTerrenoComunal(BigDecimal areeaCubiertaTerrenoComunal) {
        this.areeaCubiertaTerrenoComunal = areeaCubiertaTerrenoComunal;
    }

    public BigDecimal getAreaCubiertaTerrenoTotal() {
        return areaCubiertaTerrenoTotal;
    }

    public void setAreaCubiertaTerrenoTotal(BigDecimal areaCubiertaTerrenoTotal) {
        this.areaCubiertaTerrenoTotal = areaCubiertaTerrenoTotal;
    }

    public BigDecimal getAreaCubiertaConstr() {
        return areaCubiertaConstr;
    }

    public void setAreaCubiertaConstr(BigDecimal areaCubiertaConstr) {
        this.areaCubiertaConstr = areaCubiertaConstr;
    }

    public BigDecimal getAreaCubiertaConstrComunal() {
        return areaCubiertaConstrComunal;
    }

    public void setAreaCubiertaConstrComunal(BigDecimal areaCubiertaConstrComunal) {
        this.areaCubiertaConstrComunal = areaCubiertaConstrComunal;
    }

    public BigDecimal getAlicuotaTerrenoComunal() {
        return alicuotaTerrenoComunal;
    }

    public void setAlicuotaTerrenoComunal(BigDecimal alicuotaTerrenoComunal) {
        this.alicuotaTerrenoComunal = alicuotaTerrenoComunal;
    }

    public BigDecimal getAlicuotaConstComunal() {
        return alicuotaConstComunal;
    }

    public void setAlicuotaConstComunal(BigDecimal alicuotaConstComunal) {
        this.alicuotaConstComunal = alicuotaConstComunal;
    }

    public BigDecimal getAreaCubiertaConstTotal() {
        return areaCubiertaConstTotal;
    }

    public void setAreaCubiertaConstTotal(BigDecimal areaCubiertaConstTotal) {
        this.areaCubiertaConstTotal = areaCubiertaConstTotal;
    }

    public CtlgItem getUsoPredio() {
        return usoPredio;
    }

    public void setUsoPredio(CtlgItem usoPredio) {
        this.usoPredio = usoPredio;
    }

    public FichaMercado getFichaMercado() {
        return fichaMercado;
    }

    public void setFichaMercado(FichaMercado fichaMercado) {
        this.fichaMercado = fichaMercado;
    }

    public Integer getAnioCatastro() {
        return anioCatastro;
    }

    public void setAnioCatastro(Integer anioCatastro) {
        this.anioCatastro = anioCatastro;
    }

    public Boolean getEsMunicipal() {
        return esMunicipal;
    }

    public void setEsMunicipal(Boolean esMunicipal) {
        this.esMunicipal = esMunicipal;
    }

    public Integer getAnioCatastroMatriz() {
        return anioCatastroMatriz;
    }

    public void setAnioCatastroMatriz(Integer anioCatastroMatriz) {
        this.anioCatastroMatriz = anioCatastroMatriz;
    }

    public Integer getAnio() {
        return anio;
    }

    public void setAnio(Integer anio) {
        this.anio = anio;
    }

    public Boolean getUtilidadPublica() {
        return utilidadPublica;
    }

    public void setUtilidadPublica(Boolean utilidadPublica) {
        this.utilidadPublica = utilidadPublica;
    }

    public BigDecimal getAvaluoMunicipalProporcional() {
        return avaluoMunicipalProporcional;
    }

    public void setAvaluoMunicipalProporcional(BigDecimal avaluoMunicipalProporcional) {
        this.avaluoMunicipalProporcional = avaluoMunicipalProporcional;
    }

    public List<RestricionPredio> getRestricciones() {
        return restricciones;
    }

    public void setRestricciones(List<RestricionPredio> restricciones) {
        this.restricciones = restricciones;
    }

    public List<FotoPredio> getFotoPredios() {
        return fotoPredios;
    }

    public void setFotoPredios(List<FotoPredio> fotoPredios) {
        this.fotoPredios = fotoPredios;
    }
}
