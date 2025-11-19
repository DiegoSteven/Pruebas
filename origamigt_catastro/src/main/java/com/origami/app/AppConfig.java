/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.app;

import com.origami.app.config.MainConfig;
import com.origami.app.config.SisVars;
import com.origami.common.util.JsfUtil;
import com.origami.sgm.entities.CatPredio;
import com.origami.sgm.entities.models.EstadosPredio;
import com.origami.sgm.models.ModelLock;
import com.origami.sgm.models.ModelLockPredio;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.PhaseId;
import jakarta.inject.Named;
import org.primefaces.model.DefaultStreamedContent;
import org.primefaces.model.StreamedContent;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.Map.Entry;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author Fernando
 */
@Named
@ApplicationScoped
public class AppConfig {

    private Map<String, ModelLockPredio> prediosedicion = new HashMap<>();
    Map<String, String> camposficha = new HashMap<>();
    Map<String, String> catalogosGen = new HashMap<>();
    private Map<String, ModelLock> locked = new HashMap<>();
    private MainConfig mainConfig = new MainConfig();
    private CatPredio temp;

    /**
     *
     */
    public AppConfig() {
    }

    /**
     *
     */
    @PostConstruct
    public void init() {
        catalogosGen.put("U", "URBANO");
        catalogosGen.put("R", "RURAL");
        catalogosGen.put(EstadosPredio.ACTIVO, "ACTIVO");
        catalogosGen.put(EstadosPredio.HISTORICO, "HISTORICO");
        catalogosGen.put(EstadosPredio.INACTIVO, "INACTIVO");
        catalogosGen.put(EstadosPredio.PENDIENTE, "PENDIENTE");
        catalogosGen.put(EstadosPredio.TEMPORAL, "TEMPORAL");
    }

    /**
     * Envia a bloquear el predio.
     *
     * @param tipo    el tipo
     * @param usuario Usuario para permitir el bloqueo del usuario.
     * @param id      Id del objeto a bloquear
     */
    public void lockObj(String tipo, String usuario, Long id) {
        ModelLock lock = new ModelLock(id, usuario, new Date());
        this.locked.put(tipo, lock);
    }

    /**
     * @return
     */
    public String getSystemLogo() {
        return SisVars.sisLogo;
    }

    /**
     * @return
     */
    public String getUrlbase() {
        return SisVars.urlbase;
    }

    /**
     * @return
     */
    public String getFacesUrl() {
        return SisVars.facesUrl;
    }

    /**
     * @return
     */
    public String getUrlbaseFaces() {
        return SisVars.urlbaseFaces;
    }

    /**
     * @return
     */
    public String getGeoserverUrl() {
        return SisVars.geoserverUrl;
    }

    /**
     * @return
     */
    public String getGeoserverProxyUrl() {
        return SisVars.geoserverProxyUrl;
    }

    /**
     * @return
     */
    public String getFormatoArchivos() {
        return SisVars.formatoArchivos;
    }

    /**
     * @return
     */
    public String getBackgroundVar() {
        return SisVars.varbackground;
    }

    /**
     * @return
     */
    public String getNombreMunicipio() {
        return SisVars.NOMBREMUNICIPIO;
    }

    /**
     * @return
     */
    public String getGadMunicipio() {
        return SisVars.GADMUNICIPIO;
    }

    /**
     * @return
     */
    public Map<String, ModelLockPredio> getPrediosedicion() {
        return prediosedicion;
    }

    /**
     * @param prediosedicion
     */
    public void setPrediosedicion(Map<String, ModelLockPredio> prediosedicion) {
        this.prediosedicion = prediosedicion;
    }

    /**
     * @return
     */
    public MainConfig getMainConfig() {
        return mainConfig;
    }

    /**
     * @param mainConfig
     */
    public void setMainConfig(MainConfig mainConfig) {
        this.mainConfig = mainConfig;
    }

    /**
     * @return
     */
    public CatPredio getTemp() {
        return temp;
    }

    /**
     * @param temp
     */
    public void setTemp(CatPredio temp) {
        this.temp = temp;
    }

    /**
     * Envia a bloquear el predio.
     *
     * @param user     Ip:Usuario para permitir el bloqueo del usuario.
     * @param idPredio Id del Predio a bloquear
     */
    public void lockPredio(String user, Long idPredio) {
        ModelLockPredio lock = new ModelLockPredio();
        lock.setFechaBloqueo(new Date());
        lock.setIdpredio(idPredio);
        this.prediosedicion.put(user, lock);
    }

    /**
     * Devuelve <code>True</code> si esta bloqueado, caso contrario
     * <code>False</code>
     *
     * @param user     Ip:Usuario para permitir ver si el predio esta bloqueado por
     *                 edicion.
     * @param idPredio Id del predio a verificar
     * @return True si esta bloqueado, caso contrario false.
     */
    public boolean isLocked(String user, Long idPredio) {
        ModelLockPredio lock = new ModelLockPredio();
        lock.setFechaBloqueo(new Date());
        lock.setIdpredio(idPredio);
        ModelLockPredio get = this.prediosedicion.get(user);
        if (get != null) {
            if (get.equals(lock)) {
                this.lockPredio(user, idPredio);
                return false;
            }
        }

        return this.prediosedicion.containsValue(lock);
    }

    /**
     * Devuelve <code>True</code> si esta bloqueado, caso contrario
     * <code>False</code>
     *
     * @param tipo    el tipo
     * @param usuario Usuario para permitir el bloqueo del usuario.
     * @param id      Id del objeto a verificar
     * @return True si esta bloqueado, caso contrario false.
     */
    public boolean isLocked(String tipo, String usuario, Long id) {
        return false;
//        try { //SE QUITA ESTA VALIDACION PARA EVITART INCONVENIENTES CON LOS USUARIOS BY ANDY
//            ModelLock lock = new ModelLock(id, usuario, new Date());
//            ModelLock get = this.locked.get(tipo);
//            if (get != null) {
//                if (Objects.equals(get.getId(), id)) {
//                    System.out.println("Objects.equals(get.getId(), id)");
//                    // if (!us.getName_user().equals(usuario)) {
//                    //this.lockObj(tipo, usuario, id);
//                    return true;
//                    //}
//                } else {
//                    return false;
//                }
//            }
//            System.out.println("this.locked.containsValue(lock): " + this.locked.containsValue(lock));
//            return this.locked.containsValue(lock);
//        } catch (Exception e) {
//            return true;
//        }
    }

    public boolean unLock(String tipo, String usuario, Long id) {
        ModelLock lock = new ModelLock(id, usuario, new Date());
        return locked.remove(tipo, lock);
    }


    /**
     * Devuelve <code>True</code> si esta bloqueado, caso contrario
     * <code>False</code>
     *
     * @param user     Ip:Usuario para permitir ver si el predio esta bloqueado por
     *                 edicion.
     * @param idPredio Id del predio a verificar
     * @return True si esta bloqueado, caso contrario false.
     */
    public boolean unLocked(String user, Long idPredio) {
        System.out.println("Removido predio en eidicion " + this.prediosedicion.containsKey(user));
        ModelLockPredio get = this.prediosedicion.remove(user);
        return true;
    }

    /**
     * @return
     */
    public List<Entry<String, ModelLockPredio>> getEntrys() {
        return new ArrayList<>(prediosedicion.entrySet());
    }

    /**
     * nombre de los campos y el respectivo label que se mostrara en el
     * historico
     */
    public void cargarCampos() {
        this.camposficha.put("provincia", "Provincia");
        this.camposficha.put("sector", "Sector");
        this.camposficha.put("canton", "Cantón");
        this.camposficha.put("parroquia", "Parroquia");
        this.camposficha.put("mz", "Manzana ");
        this.camposficha.put("solar", "Lote");
        this.camposficha.put("zona", "Zona");
        this.camposficha.put("nombre", "Nombre del espacio urbano / rural"); ///CTLLG ITEM REVISAR EN ESOS CASOS, no reflejo cambio propietario, areagráfica,frente1,fondo,estadoSolar no se cargan en el primer cambio
        this.camposficha.put("nombreEdificio", "Nombre del Predio o Edificacion");//no cambios en linderos,avaluoPlusmunicipal
        this.camposficha.put("tipoPredio", "Tipo de predio");
        this.camposficha.put("estado", "Estado Predio");
        this.camposficha.put("calle", "Calle Principal");
        this.camposficha.put("calleS", "Calle Secundaria");
        this.camposficha.put("numeroVivienda", "Placa Domiciliaria");
        this.camposficha.put("numDepartamento", "Descripcion (PH)");
        this.camposficha.put("coordx", "Coordenadas X (Latitud)");
        this.camposficha.put("coordy", "Coordenada Y (Longitud)");
        this.camposficha.put("urbMz", "Mz (Plano Aprobado)");
        this.camposficha.put("urbSolarnew", "Lote (Plano Aprobado)");
        this.camposficha.put("piso", "Planta (Piso PH)");
        this.camposficha.put("claveCat", "Clave Catastral");
        this.camposficha.put("usosList", "Uso del Predio");
        this.camposficha.put("formaAdquisicion", "Forma de Adquisición o Tenencia");
        this.camposficha.put("requierePerfeccionamiento", "Requiere Perfeccionamiento ");
        this.camposficha.put("aniosPosesion", "Años en Posesión");
        this.camposficha.put("nombrePuebloEtnia", "Nombre Pueblo/Etnia");
        this.camposficha.put("aniosSinPerfeccionamiento", "Años sin Perfeccionamiento");
        this.camposficha.put("tipoPoseedor", "Tipo de Poseedor");
        this.camposficha.put("catEscrituraCollection", "Escrituras");
        this.camposficha.put("areaGrafica", "Área Gráfica");
        this.camposficha.put("frente1", "Frente");
        this.camposficha.put("fondo1", "Fondo Relativo");
        this.camposficha.put("locManzana", "Localizacion en Mz");
        this.camposficha.put("estadoSolar", "Ocupacion ");
        this.camposficha.put("tipoSuelo", "Caract. Suelo");
        this.camposficha.put("clasificacionSuelo", "Clasificación del suelo");
        this.camposficha.put("topografiaSolar", "Topografia");
        this.camposficha.put("formaSolar", "Forma del predio");
        this.camposficha.put("constructividad", "Constructividad");
        this.camposficha.put("usoVia", "Uso de Vía");
        this.camposficha.put("tipovia", "Tipo de Vía");
        this.camposficha.put("abastAgua", "Agua Potable");
        this.camposficha.put("abastEnergia", "Energia Electrica");
        this.camposficha.put("rodadura", "Material de Rodadura");
        this.camposficha.put("tieneAguaPotable", "Medidor de Agua Potable");
        this.camposficha.put("medidorEe", "Medidor energia");
        this.camposficha.put("evacAguasServ", "Alcantarillado Sanitario");
        this.camposficha.put("numMedidoresAgua", "No. Medidor agua ");
        this.camposficha.put("numMedElect", "No. Medidor");
        this.camposficha.put("tpublico", "Transporte Público");
        this.camposficha.put("tieneTelfFijo", "Red Telefónica");
        this.camposficha.put("tieneInternet", "Internet");
        this.camposficha.put("recoleccionbasura", "Recolección Basura");
        this.camposficha.put("telefoniasatelital", "Telefonía Satelital");
        this.camposficha.put("tieneBordillo", "Bordillos");
        this.camposficha.put("alarmas_comunitarias", "Alarmas Comunitarias");
        this.camposficha.put("alumbrado", "Alumbrado Público");
        this.camposficha.put("aseoCalles", "Aseo calles");
        this.camposficha.put("tvPag", "Tv. Pagada");
        this.camposficha.put("tieneAceras", "Aceras");
        this.camposficha.put("catPredioCultivoCollection", "Cultivos");
        this.camposficha.put("catPredioBloqueCollection", "Bloques Constructivos");
        this.camposficha.put("catPredioEdificacionCollection", "Bloques Constructivos");
        this.camposficha.put("catPredioEdificacionPropCollection", "Caracteristicas del Bloques Constructivos");
        this.camposficha.put("catEdificacionPisosDetCollection", "Nivel del Bloques Constructivos");
        this.camposficha.put("catPredioPropietarioCollection", "Propietario");
        this.camposficha.put("areaDeclaradaConst", "Area Declarada Construccion");
        this.camposficha.put("catPredioObraInternaCollection", "Obras Internas o Complementarias");
        this.camposficha.put("clasificacionVivienda", "Clasificacion Vivienda");
        this.camposficha.put("condicionVivienda", "Condicion Vivienda");
        this.camposficha.put("tipoVivienda", "Tipo Vivienda");
        this.camposficha.put("tenenciaVivienda", "Tenencia de Vivienda");
        this.camposficha.put("numHabitaciones", "Numero de Habitaciones");
        this.camposficha.put("numDormitorios", "Numero de Dormitorios");
        this.camposficha.put("numEspaciosBanios", "Espacios Para Bañarse o Duchas");
        this.camposficha.put("habitantes", "Numero de Habitantes");
        this.camposficha.put("numHogares", "Numero de Hogares");
        this.camposficha.put("numCelulares", "Numero de Telefonos Celulares");
        this.camposficha.put("vivCencalPoseeTelfConvencional", "Posee Telefono Convencional");
        this.camposficha.put("vivCencalServInternet", "Servicio de Internet");
        this.camposficha.put("ciuHorizontal", "CI/RUC Jefe de Hogar");
        this.camposficha.put("ciuNombresHorizontal", "Nombres Completos Jefe de Hogar");
        this.camposficha.put("ciRucInformante", "CI/RUC INFORMANTE");
        this.camposficha.put("nombreInformante", "Nombre Informante");
        this.camposficha.put("apellidosInformante", "Apellidos Informante");
        this.camposficha.put("observaciones", "Observaciones");
        this.camposficha.put("ciuActualizador", "CI/RUC Actualizador");
        this.camposficha.put("ciuNombresActualizador", "Nombres Completos Actualizador");
        this.camposficha.put("ciuFiscalizador", "CI/RUC Fiscalizador");
        this.camposficha.put("ciuNombresFiscalizador", "Nombres Completos Fiscalizador");
        this.camposficha.put("numPredio", "Codigo Unico");
        this.camposficha.put("areaCultivos", "Area Cultivos");
        this.camposficha.put("areaSolar", "Area Terreno");
        this.camposficha.put("areaObras", "Area Obras Complementarias");
        this.camposficha.put("subsector", "Eje de Valor");
        this.camposficha.put("areaAccesoPriv", "Area de acceso privado");
        this.camposficha.put("riesgo", "Tipo de Riesgos");
        this.camposficha.put("disponiblidadRiego", "Disponibilidad de Riego");
        this.camposficha.put("metodoRiego", "Metodo de Riego");
        this.camposficha.put("vivCencalAcabadoPiso", "Acabado Piso");
        this.camposficha.put("vivCencalEstadoAcabadoPiso", "Estado Acabado Piso");
        this.camposficha.put("abastAguaRecibe", "Agua Recibe");
        this.camposficha.put("recolBasura", "Eliminacion de basura");
        this.camposficha.put("abasteElectrico", "Energia Elecrtica Proviene");
        this.camposficha.put("catPredioClasificRuralCollection", "Clasificacion de Suelo ");
        this.camposficha.put("avaluoSolar", "Avaluo Terreno ");
        this.camposficha.put("avaluoObraComplement", "Avaluo Obras Complementarias");
        this.camposficha.put("avaluoMunicipal", "Valor de la Propiedad");
        this.camposficha.put("avaluoConstruccion", "Avaluo Construcción");
        this.camposficha.put("avaluoCultivos", "Avaluo Cultivos ");
        this.camposficha.put("baseImponible", "Base Imponible");
        this.camposficha.put("avaluoPlussolar", "Avaluo Plsuvalia Terreno");
        this.camposficha.put("avaluoPluObraComplement", "Avaluo Plsuvalia Obras Complementarias");
        this.camposficha.put("avaluoPlusmunicipal", "Avaluo Plsuvalia Valor de la Propiedad");
        this.camposficha.put("avaluoPlusconstruccion", "Avaluo Plsuvalia Construccion");
        this.camposficha.put("avaluoPluscultivos", "Avaluo Plsuvalia Cultivos");
        this.camposficha.put("tipoConjunto", "Espacio Urbano / Rural");
        this.camposficha.put("propiedad", "Tenencia");
        this.camposficha.put("constructividad", "Constructividad");
        this.camposficha.put("nombreUrb", "Nombre del espacio urbano / rural");
        this.camposficha.put("predialant", "Clave Anterior");
        this.camposficha.put("fecEscritura", "Fecha Escritura (Fecha Protocolizacion)");
        this.camposficha.put("", "");

    }

    /**
     * @param campo
     * @return
     */
    public String retornarNombreCampo(String campo) {
        String nombre;
        this.cargarCampos();
        nombre = this.camposficha.get(campo);
        if (nombre == null) {
            return campo;
        }

        return nombre;
    }

    /**
     * Para el caso de Tipo Predio si Ingresa U retorn Urbano
     *
     * @param cadena Key a buscar el {@link Map} <code>catalogosGen</code>
     * @return
     */
    public String retornarValor(String cadena) {
        if (cadena == null) {
            return "";
        }
        return catalogosGen.get(cadena.toUpperCase());
    }

    /**
     * @return
     */
    public String getSystemLogoPage() {
        if (SisVars.sisLogo.startsWith("/")) {
            return SisVars.sisLogo.substring(1);
        } else {
            return SisVars.sisLogo;
        }
    }

    public String formatUrlPredio(String codigo, Boolean esPh) {
        return String.format(SisVars.URLPLANOIMAGENPREDIO, codigo, esPh);
    }

    public String formatUrlMercado(String codigo, String dist) {
        if (dist == null) {
            dist = "110";
        }
        if (dist.trim() == "") {
            dist = "110";
        }
        return SisVars.getPathGeoApi().concat("predio/mercado/codigo/" + codigo + "/distancia/" + dist);
    }

    public String formatUrlPredioGid(String gid, Boolean esPh) {
        return String.format(SisVars.URLPLANOIMAGENPREDIO.replace("predio/codigo", "predio/gid"), gid, esPh);
    }

    public StreamedContent getImagePredio() {
        FacesContext context = FacesContext.getCurrentInstance();
        if (context.getCurrentPhaseId() == PhaseId.RENDER_RESPONSE) {
            return new DefaultStreamedContent();
        } else {
            String codigo = context.getExternalContext().getRequestParameterMap().get("codigoCat");
            String esPh = context.getExternalContext().getRequestParameterMap().get("esPh");
            String idPredioTx = context.getExternalContext().getRequestParameterMap().get("idPredioTx");
            String imgPredio = "";
            if (idPredioTx != null && idPredioTx.length() > 0) {
                if (Boolean.valueOf(esPh)) {
                    imgPredio = formatUrlPredio(codigo, Boolean.valueOf(esPh));
                } else {
                    imgPredio = formatUrlPredioGid(idPredioTx, Boolean.valueOf(esPh));
                }
            } else {
                imgPredio = formatUrlPredio(codigo, Boolean.valueOf(esPh));
            }
            try {
                URL url = new URL(imgPredio);
                Logger.getLogger(AppConfig.class.getName()).info(url.toString());
                InputStream is = url.openConnection().getInputStream();
                if (is != null) {
                    return DefaultStreamedContent.builder().contentType("image/jpg").stream(() -> is).build();
                }
            } catch (IOException ex) {
                System.out.println("Url predio " + imgPredio);
                try {
                    Logger.getLogger(AppConfig.class.getName()).log(Level.SEVERE, null, ex.getMessage());
                    InputStream is = new FileInputStream(JsfUtil.getRealPath("/resources/images/background.jpg"));
                    return DefaultStreamedContent.builder().contentType("image/jpg").stream(() -> is).build();
                } catch (FileNotFoundException ex1) {
                    System.out.println("Url predio " + imgPredio);
                    Logger.getLogger(AppConfig.class.getName()).log(Level.SEVERE, formatUrlPredio(codigo, Boolean.valueOf(esPh)) + " " + ex1);
                    return null;
                }
            }
        }
        return new DefaultStreamedContent();
    }

    public StreamedContent getImageMercado() {
        FacesContext context = FacesContext.getCurrentInstance();
        if (context.getCurrentPhaseId() == PhaseId.RENDER_RESPONSE) {
            return new DefaultStreamedContent();
        } else {
            String codigo = context.getExternalContext().getRequestParameterMap().get("codigoCat");
            String dist = context.getExternalContext().getRequestParameterMap().get("distancia");
            String imgPredio = formatUrlMercado(codigo, dist);
            try {
                URL url = new URL(imgPredio);
                Logger.getLogger(AppConfig.class.getName()).info(url.toString());
                InputStream is = url.openConnection().getInputStream();
                if (is != null) {
                    return DefaultStreamedContent.builder().contentType("image/jpg").stream(() -> is).build();
                }
            } catch (IOException ex) {
                System.out.println("Url predio " + imgPredio);
                try {
                    Logger.getLogger(AppConfig.class.getName()).log(Level.SEVERE, null, ex.getMessage());
                    InputStream is = new FileInputStream(JsfUtil.getRealPath("/resources/images/background.jpg"));
                    return DefaultStreamedContent.builder().contentType("image/jpg").stream(() -> is).build();
                } catch (FileNotFoundException ex1) {
                    System.out.println("Url predio " + imgPredio);
                    Logger.getLogger(AppConfig.class.getName()).log(Level.SEVERE, formatUrlMercado(codigo, dist) + " " + ex1);
                    return null;
                }
            }
        }
        return new DefaultStreamedContent();
    }

    public String formatUrlPredioColindates(String codigo) {
        return String.format(SisVars.URLPLANOIMAGENPREDIO_COL, codigo);
    }

    public String formatUrlPredioColindatesGid(String gid) {
        return String.format(SisVars.URLPLANOIMAGENPREDIO_COL.replace("colindantes/", "colindantes/gid/"), gid);
    }

    public StreamedContent getImagePredioCol() {
        FacesContext context = FacesContext.getCurrentInstance();
        if (context.getCurrentPhaseId() == PhaseId.RENDER_RESPONSE) {
            return new DefaultStreamedContent();
        } else {
            try {
                String codigo = context.getExternalContext().getRequestParameterMap().get("codigoc");
                String idPredioTx = context.getExternalContext().getRequestParameterMap().get("idPredioTxc");
//                System.out.println("Codigo " + codigo + " idPredioTx " + idPredioTx);
                URL url = null;
                if (idPredioTx.trim().length() < 1) {
                    url = new URL(formatUrlPredioColindates(codigo));
                } else {
                    url = new URL(formatUrlPredioColindatesGid(idPredioTx));
                }
                Logger.getLogger(AppConfig.class.getName()).info(url.toString());
                InputStream is = url.openConnection().getInputStream();
                if (is != null) {
                    return DefaultStreamedContent.builder().contentType("image/jpg").stream(() -> is).build();
                }
            } catch (IOException ex) {
                Logger.getLogger(AppConfig.class.getName()).log(Level.SEVERE, ex.getMessage());
            }
        }
        return new DefaultStreamedContent();
    }

    public Boolean getRenderedNombreTemp() {
        try {
            Date d = new Date();
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");
            if ("2023-07-11".equalsIgnoreCase(df.format(d))
                    || "2023-07-12".equalsIgnoreCase(df.format(d))) {
                return false;
            }
        } catch (Exception e) {
            return true;
        }
        return true;
    }

    public StreamedContent getImageCementerio() {
        FacesContext context = FacesContext.getCurrentInstance();
        if (context.getCurrentPhaseId() == PhaseId.RENDER_RESPONSE) {
            return new DefaultStreamedContent();
        } else {
            String codigo = context.getExternalContext().getRequestParameterMap().get("codigo");
            String imgPredio = "";
            try {
                URL url = new URL(imgPredio);
                Logger.getLogger(AppConfig.class.getName()).info(url.toString());
                InputStream is = url.openConnection().getInputStream();
                if (is != null) {
                    return DefaultStreamedContent.builder().contentType("image/jpg").stream(() -> is).build();
                }
            } catch (IOException ex) {
                System.out.println("Url predio " + imgPredio);
                try {
                    Logger.getLogger(AppConfig.class.getName()).log(Level.SEVERE, null, ex.getMessage());
                    InputStream is = new FileInputStream(JsfUtil.getRealPath("/resources/images/background.jpg"));
                    return DefaultStreamedContent.builder().contentType("image/jpg").stream(() -> is).build();
                } catch (FileNotFoundException ex1) {
                    System.out.println("Url predio " + imgPredio);
                    //Logger.getLogger(AppConfig.class.getName()).log(Level.SEVERE, formatUrlPredio(codigo, Boolean.valueOf(esPh)) + " " + ex1);
                    return null;
                }
            }
        }
        return new DefaultStreamedContent();
    }

    public Map<String, ModelLock> getLocked() {
        return locked;
    }

    public void setLocked(Map<String, ModelLock> locked) {
        this.locked = locked;
    }
}
