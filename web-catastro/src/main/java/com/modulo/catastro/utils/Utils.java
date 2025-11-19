package com.modulo.catastro.utils;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateSerializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import com.google.gson.*;
import com.modulo.catastro.entities.*;
import com.modulo.catastro.session.UserSession;
import com.modulo.catastro.utils.enums.GsonExcludeField;
import com.origami.catastro.extras.procesos.ventanilla.models.ReporteFormato;
import com.origami.censocat.restful.JsonUtils;
import jakarta.faces.context.ExternalContext;
import jakarta.faces.context.FacesContext;
import migrarprops.JsonUtil;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.commons.text.RandomStringGenerator;
import org.apache.hc.client5.http.classic.HttpClient;
import org.apache.hc.client5.http.classic.methods.HttpPost;
import org.apache.hc.client5.http.impl.classic.HttpClientBuilder;
import org.apache.hc.core5.http.HttpResponse;
import org.apache.hc.core5.http.io.entity.StringEntity;
import org.primefaces.PrimeFaces;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.math.BigDecimal;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.DateFormat;
import java.text.Normalizer;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


/**
 * Angel Navarro
 */

public class Utils {

    private static final String EMAIL_REGEX = "^[\\w-]+(\\.[\\w-]+)*@[\\w-]+(\\.[\\w-]+)*(\\.[A-Za-z]{1,})$";
    private static final String NUMERIC_REGEX = "^[0-9]+$";

    private static final int[] PATTERN = {2, 1, 2, 1, 2, 1, 2, 1, 2};
    private static final int[] CASO_9 = {4, 3, 2, 7, 6, 5, 4, 3, 2};
    private static final int[] CASO_6 = {3, 2, 7, 6, 5, 4, 3, 2};

    private static final DateTimeFormatter FMT_LDT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private static final DateTimeFormatter FMT_LD = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter FMT_LT = DateTimeFormatter.ofPattern("HH:mm:ss");


    public static <T> T get(final Collection<T> values, int idx) {
        if (values.size() > idx) {
            List<T> result = new ArrayList<>(values);
            return result.get(idx);
        }
        return null;
    }

    public static int anioActual() {
        Calendar cal = Calendar.getInstance();
        return cal.get(Calendar.YEAR);
    }

    public static Date asDate(LocalDate localDate) {
        return Date.from(localDate.atStartOfDay().atZone(ZoneId.systemDefault()).toInstant());
    }

    public static Date sumarDias(Date fecha, int dias) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(fecha);
        calendar.add(Calendar.DAY_OF_YEAR, dias);
        return calendar.getTime();
    }

    public static String claveCatastralMz(CatPredio px) {
        String clv = String.format(SisVars.formatoClaveMZ, px.getProvincia(), px.getCanton(), px.getParroquia(),
                px.getZona(), px.getSector(), px.getMz());
        return clv;
    }


    public static String getPredialantMz(CatPredio predio) {
        String clave = String.format(SisVars.formatoClaveAntMZ,
                predio.getProvincia(), predio.getCanton(), predio.getParroquia(),
                predio.getZona(), predio.getSector(), predio.getMz());

        return clave;
    }

    public static String getPredialantMz(String parraquia, String zona, String sector, String manzana) {
        if (SisVars.PROVINCIA == null) {
            SisVars.PROVINCIA = 10;
        }
        if (SisVars.CANTON == null) {
            SisVars.CANTON = 01;
        }
        if (zona == null) {
            zona = "0";
        }
        if (sector == null) {
            sector = "0";
        }
        if (manzana == null) {
            manzana = "0";
        }
        System.out.println("SisVars.formatoClaveAntMZ " + SisVars.formatoClaveAntMZ + " >> " + SisVars.PROVINCIA + ":" + SisVars.CANTON + ":" + parraquia + ":" + zona + ":" + sector + ":" + manzana);
        return String.format(SisVars.formatoClaveAntMZ, SisVars.PROVINCIA, SisVars.CANTON, Short.valueOf(parraquia), Short.valueOf(zona), Short.valueOf(sector), Short.valueOf(manzana));
    }


    public static ObjectMapper mapperDate() {
        ObjectMapper objectMapper = new ObjectMapper();
//        objectMapper.setDateFormat(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"));
        objectMapper.setDateFormat(new SafeMultiDateFormat());
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        objectMapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
        objectMapper.registerModule(new JavaTimeModule());

        // Configuraciones de deserialización
        objectMapper.configure(DeserializationFeature.READ_UNKNOWN_ENUM_VALUES_AS_NULL, true);
        objectMapper.configure(DeserializationFeature.ACCEPT_EMPTY_STRING_AS_NULL_OBJECT, true);
        objectMapper.configure(DeserializationFeature.ADJUST_DATES_TO_CONTEXT_TIME_ZONE, false);

        // Configuraciones de serialización
        objectMapper.configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false);
        objectMapper.configure(SerializationFeature.WRITE_ENUMS_USING_TO_STRING, true);

        JavaTimeModule javaTimeModule = new JavaTimeModule();

        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        javaTimeModule.addDeserializer(LocalDate.class, new LocalDateDeserializer(dateFormatter));
        javaTimeModule.addDeserializer(LocalDateTime.class, new LocalDateTimeDeserializer(dateTimeFormatter));
        javaTimeModule.addSerializer(LocalDate.class, new LocalDateSerializer(dateFormatter));
        javaTimeModule.addSerializer(LocalDateTime.class, new LocalDateTimeSerializer(dateTimeFormatter));

        objectMapper.registerModule(javaTimeModule);

        return objectMapper;
    }

    public static HttpHeaders setHttpHeaders(UserSession us) {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + us.getToken());
        headers.set("user", us.getNameUser());
        headers.set("ip", us.getIpClient());
        headers.set("mac", us.getMacClient());
        headers.set("os", us.getOsClient());
        headers.setContentType(MediaType.APPLICATION_JSON);
        return headers;
    }

    public static <T> T getCampo(T e, String campo) {
        try {
            Field campoAsoc = e.getClass().getDeclaredField(campo);
            campoAsoc.setAccessible(true);
            Object l = campoAsoc.get(e);
            if (l != null) {
                return (T) l;
            }
        } catch (IllegalArgumentException | IllegalAccessException | NoSuchFieldException ex) {
            Logger.getLogger(Utils.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    public static Boolean isAjaxRequest() {
        FacesContext fc = FacesContext.getCurrentInstance();
        return fc.isPostback();
    }

    public static boolean isEmpty(Collection l) {
        return l == null || l.isEmpty();
    }

    public static boolean isNotEmpty(Collection l) {
        return !Utils.isEmpty(l);
    }

    public static boolean isEmptyString(String l) {
        return l == null || l.isEmpty();
    }

    public static String isEmpty(String l) {
        if (isEmptyString(l)) {
            return "";
        }
        return l;
    }

    public static boolean isNotEmptyString(String l) {
        return !Utils.isEmptyString(l);
    }

    public static String dateFormatPattern(String pattern, Date fechaFin) {
        if (fechaFin == null) {
            return null;
        }
        SimpleDateFormat sdf = new SimpleDateFormat(pattern, new Locale("es", "ES"));
        return sdf.format(fechaFin);
    }

    public static Date devolverFecha(String fecha, String formato) {
        try {
            SimpleDateFormat sf = new SimpleDateFormat(formato);
            Date date = sf.parse(fecha);
            return date;
        } catch (ParseException e) {
            e.printStackTrace();
            return new Date();
        }
    }

    public static String getDate(Date fecha) {
        DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
        return dateFormat.format(fecha);
    }

    public static Integer getAnio(Date fechaIngreso) {
        Calendar c = Calendar.getInstance();
        c.setTime(fechaIngreso);
        return c.get(Calendar.YEAR);
    }

    /**
     * @param fechaIngreso Fecha
     * @return El mes iniciando desde 0 hasta el 11
     */
    public static Integer getMes(Date fechaIngreso) {
        if (fechaIngreso == null) {
            return null;
        }
        Calendar c = Calendar.getInstance();
        c.setTime(fechaIngreso);
        return c.get(Calendar.MONTH);
    }

    public static String getMes(Integer mes) {
        String mesString;
        switch (mes) {
            case 1:
                mesString = "Enero";
                break;
            case 2:
                mesString = "Febrero";
                break;
            case 3:
                mesString = "Marzo";
                break;
            case 4:
                mesString = "Abril";
                break;
            case 5:
                mesString = "Mayo";
                break;
            case 6:
                mesString = "Junio";
                break;
            case 7:
                mesString = "Julio";
                break;
            case 8:
                mesString = "Agosto";
                break;
            case 9:
                mesString = "Septiembre";
                break;
            case 10:
                mesString = "Octubre";
                break;
            case 11:
                mesString = "Noviembre";
                break;
            case 12:
                mesString = "Diciembre";
                break;
            default:
                mesString = "Invalid month";
                break;
        }
        return mesString;
    }

    public static Integer getDia(Date fechaIngreso) {
        Calendar c = Calendar.getInstance();
        c.setTime(fechaIngreso);
        return c.get(Calendar.DAY_OF_MONTH);
    }

    public static String quitarTildes(String cadena) {
        if (cadena == null) {
            return "";
        } else {
            cadena = Normalizer.normalize(cadena, Normalizer.Form.NFD);
            cadena = cadena.replaceAll("[^\\p{ASCII}(N\u0303)(n\u0303)(\u00A1)(\u00BF)(\u00B0)(U\u0308)(u\u0308)]", "");
            return cadena;
        }

    }

    public static Object gsonTransformDto(String data, Class clase) {
        GsonBuilder builder = new GsonBuilder().setDateFormat("yyyy-MM-dd HH:mm:ss").disableHtmlEscaping();
        // LocalDateTime
        builder.registerTypeAdapter(LocalDateTime.class, (JsonSerializer<LocalDateTime>) (src, typeOfSrc, context) ->
                src == null ? JsonNull.INSTANCE : new JsonPrimitive(src.format(FMT_LDT)));
        builder.registerTypeAdapter(LocalDateTime.class, (JsonDeserializer<LocalDateTime>) (json, typeOfT, context) -> {
            if (json == null || json.isJsonNull()) return null;
            String v = json.getAsString();
            return (v == null || v.isBlank()) ? null : LocalDateTime.parse(v, FMT_LDT);
        });

        // LocalDate
        builder.registerTypeAdapter(LocalDate.class, (JsonSerializer<LocalDate>) (src, typeOfSrc, context) ->
                src == null ? JsonNull.INSTANCE : new JsonPrimitive(src.format(FMT_LD)));
        builder.registerTypeAdapter(LocalDate.class, (JsonDeserializer<LocalDate>) (json, typeOfT, context) -> {
            if (json == null || json.isJsonNull()) return null;
            String v = json.getAsString();
            return (v == null || v.isBlank()) ? null : LocalDate.parse(v, FMT_LD);
        });

        // LocalTime
        builder.registerTypeAdapter(LocalTime.class, (JsonSerializer<LocalTime>) (src, typeOfSrc, context) ->
                src == null ? JsonNull.INSTANCE : new JsonPrimitive(src.format(FMT_LT)));
        builder.registerTypeAdapter(LocalTime.class, (JsonDeserializer<LocalTime>) (json, typeOfT, context) -> {
            if (json == null || json.isJsonNull()) return null;
            String v = json.getAsString();
            return (v == null || v.isBlank()) ? null : LocalTime.parse(v, FMT_LT);
        });

        Gson gson = builder.create();
        return gson.fromJson(data, clase);
    }

    public static String toJsonObjectMapper(Object value) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            mapper.disable(SerializationFeature.FAIL_ON_EMPTY_BEANS);
            mapper.setDateFormat(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"));

            mapper.registerModule(new JavaTimeModule());
            mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
            return mapper.writeValueAsString(value);
        } catch (Exception e) {
            Logger.getLogger(Utils.class.getName()).log(Level.SEVERE, null, e);
        }
        return null;
    }

    public static String toJson(Object value) {
        try {
            return toJsonObjectMapper(value);
        } catch (Exception e) {
            Logger.getLogger(Utils.class.getName()).log(Level.SEVERE, null, e);
        }
        return null;
    }

    public static int obtenerDistanciaMeses(Date fechaInicio, Date fechaFin) {

        Calendar startCalendar = Calendar.getInstance();
        startCalendar.setTime(fechaInicio);
        //Fecha finalización en objeto Calendar
        Calendar endCalendar = Calendar.getInstance();
        endCalendar.setTime(fechaFin);
        //Cálculo de meses para las fechas de inicio y finalización
        int startMes = (startCalendar.get(Calendar.YEAR) * 12) + startCalendar.get(Calendar.MONTH);
        int endMes = (endCalendar.get(Calendar.YEAR) * 12) + endCalendar.get(Calendar.MONTH);
        //Diferencia en meses entre las dos fechas
        int diffMonth = endMes - startMes;
        System.out.println("diffMonth " + diffMonth + 2);
        return diffMonth + 2;

    }

    public static Object toObjectFromJson(Object data, Class clazz) {
        if (data == null) {
            return null;
        }
        try {
            GsonBuilder builder = new GsonBuilder();
            builder.enableComplexMapKeySerialization().setDateFormat("yyyy-MM-dd HH:mm:ss").excludeFieldsWithModifiers(Modifier.STATIC)
                    .setObjectToNumberStrategy(ToNumberPolicy.LAZILY_PARSED_NUMBER).setPrettyPrinting();

            // LocalDateTime
            builder.registerTypeAdapter(LocalDateTime.class, (JsonSerializer<LocalDateTime>) (src, typeOfSrc, context) ->
                    src == null ? JsonNull.INSTANCE : new JsonPrimitive(src.format(FMT_LDT)));
            builder.registerTypeAdapter(LocalDateTime.class, (JsonDeserializer<LocalDateTime>) (json, typeOfT, context) -> {
                if (json == null || json.isJsonNull()) return null;
                String v = json.getAsString();
                return (v == null || v.isBlank()) ? null : LocalDateTime.parse(v, FMT_LDT);
            });

            // LocalDate
            builder.registerTypeAdapter(LocalDate.class, (JsonSerializer<LocalDate>) (src, typeOfSrc, context) ->
                    src == null ? JsonNull.INSTANCE : new JsonPrimitive(src.format(FMT_LD)));
            builder.registerTypeAdapter(LocalDate.class, (JsonDeserializer<LocalDate>) (json, typeOfT, context) -> {
                if (json == null || json.isJsonNull()) return null;
                String v = json.getAsString();
                return (v == null || v.isBlank()) ? null : LocalDate.parse(v, FMT_LD);
            });

            // LocalTime
            builder.registerTypeAdapter(LocalTime.class, (JsonSerializer<LocalTime>) (src, typeOfSrc, context) ->
                    src == null ? JsonNull.INSTANCE : new JsonPrimitive(src.format(FMT_LT)));
            builder.registerTypeAdapter(LocalTime.class, (JsonDeserializer<LocalTime>) (json, typeOfT, context) -> {
                if (json == null || json.isJsonNull()) return null;
                String v = json.getAsString();
                return (v == null || v.isBlank()) ? null : LocalTime.parse(v, FMT_LT);
            });

            Gson gson2 = builder.create();
            if (clazz.isArray()) {
                Object[] oj = (Object[]) gson2.fromJson(data.toString(), clazz);
                return Arrays.asList(oj);
            } else {
                return gson2.fromJson(data.toString(), clazz);
            }
        } catch (Exception e) {
            Logger.getLogger(Utils.class.getName()).log(Level.SEVERE, null, "Transformar json a objeto. " + e);
            return null;
        }
    }

    public static Object fromJsonObjectMapper(String val, Class className) throws IOException {
        if (val == null) {
            return null;
        }
        if (className == null) {
            return null;
        }
        if (val.startsWith("[") && className.isArray() == false) {
            System.out.println("Data " + val + " class " + className.getName() + " is not array");
            return null;
        }
        ObjectMapper mapper = new ObjectMapper();
        mapper.disable(SerializationFeature.FAIL_ON_EMPTY_BEANS);
        mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        mapper.setDateFormat(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"));

        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        return mapper.readValue(val, className);
    }

    public static String armarUrlCamposObj(Object obj, Class clazz, String startIndex) {
        try {
            if (obj != null) {

                String urlParametros = startIndex == null ? "?" : "";
                List<Field> fields = Utils.getPrivateFields(clazz);
                Object value;
                for (Field field : fields) {
                    field.setAccessible(true);
                    value = field.get(obj);
                    if (!field.getType().equals(List.class)) {
                        if (value != null) {
                            if (field.getType().getPackage().getName().startsWith("java.lang")) {
                                if (startIndex == null) {
                                    urlParametros = urlParametros + field.getName() + "=" + value + "&";
                                } else {
                                    urlParametros = urlParametros + (startIndex + "." + field.getName()) + "=" + value + "&";
                                }
                            } else {//ES UN OBJECTO
                                urlParametros = urlParametros + armarUrlCamposObj(value, value.getClass(), (startIndex == null ? "" : (startIndex + ".")) + field.getName());
                            }
                        }
                    }
                }
                if (urlParametros.length() > 1) {//SIGNIFICA QUE NINGUN CAMPO ES NULO
                    if (urlParametros.substring(0, urlParametros.length() - 1).contains("&") && startIndex == null) {
                        urlParametros = Utils.removeLastChar(urlParametros).replace(" ", "%20");//ELIMINA EL ULTIMO & DE LA URL =o

                    }
                    return urlParametros;
                }
            }
        } catch (IllegalArgumentException | IllegalAccessException ex) {
            Logger.getLogger(Utils.class.getName()).log(Level.SEVERE, null, ex);
        }
        return "";
    }

    public static List<Field> getPrivateFields(Class<?> theClass) {
        List<Field> privateFields = new ArrayList<>();

        Field[] fields = theClass.getDeclaredFields();

        for (Field field : fields) {
            if (Modifier.isPrivate(field.getModifiers())) {
                privateFields.add(field);
            }
        }
        return privateFields;
    }

    public static String removeLastChars(String str, int chars) {
        return str.substring(0, str.length() - chars);
    }

    public static String removeLastChar(String str) {
        return removeLastChars(str, 1);
    }

    public static String encodeBase64(String text) {
        if (text == null) {
            return null;
        }
        return Base64.getEncoder().encodeToString(text.getBytes());
    }

    public static String completarCadenaConCeros(String cadena, Integer longitud) {
        if (cadena == null) {
            return "";
        }
        if (cadena.length() > longitud) {
            return cadena.substring(0, longitud);
        }
        String ceros = "";
        for (int i = 0; i < longitud; i++) {
            ceros = ceros + "0";
        }
        int tamanio = cadena.length();
        ceros = ceros.substring(0, longitud - tamanio);
        cadena = ceros + cadena;
        return cadena;
    }

    public static <T> T cloneClass(T source) {
        if (source == null) return null;
        String js = toJsonObjectMapper(source);
        try {
            @SuppressWarnings("unchecked")
            T copy = (T) toObjectFromJson(js, source.getClass());
            return copy;
        } catch (Exception ex) {
            Logger.getLogger(Utils.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    public static String verificarContenido(String descripcion) {
        Charset utf8 = Charset.forName("UTF-8");
        String Buffer = new String(descripcion.getBytes(), utf8);
        return Buffer;
    }


    /**
     * @param identificacion
     * @return
     */
    public static synchronized boolean validateCCRuc(final String identificacion) {
        if (identificacion == null) {
            return false;
        }
        if (identificacion.trim().isEmpty()) {
            return false;
        }
        if (!validateNumberPattern(identificacion)) {
            return false;
        }
        if (identificacion.length() != 10 & identificacion.length() != 13) {
            return false;
        }
        int[] coeficientes = null;
        int indiceDigitoVerificador = 9;
        int modulo = 11;

        if ((identificacion.length() == 13) && !identificacion.substring(10, 13).equals("001")) {
            return false;
        }
        if (identificacion.charAt(2) == '9') {
            coeficientes = CASO_9;
        } else if (identificacion.charAt(2) == '6') {
            coeficientes = CASO_6;
            indiceDigitoVerificador = 8;
        } else if (identificacion.charAt(2) < '6') {
            coeficientes = PATTERN;
            modulo = 10;
        }
        return verify(identificacion.toCharArray(), coeficientes, indiceDigitoVerificador, modulo);
    }

    private static boolean verify(final char[] array, final int[] coeficientes,
                                  final int indiceDigitoVerificador, final int modulo) {
        if (coeficientes == null) {
            return false;
        }
        int sum = 0;
        int aux;
        for (int i = 0; i < coeficientes.length; i++) {
            aux = Integer.valueOf(String.valueOf(array[i])) * coeficientes[i];
            if ((modulo == 10) && (aux > 9)) {
                aux -= 9;
            }
            sum += aux;
        }
        int mod = sum % modulo;
        mod = mod == 0 ? modulo : mod;
        final int res = (modulo - mod);
        Integer valorVerificar = null;
        if (array.length == 13) {
            valorVerificar = Integer.valueOf(String.valueOf(array[array.length - (13 - indiceDigitoVerificador)]));
        } else if (array.length == 10) {
            valorVerificar = Integer.valueOf(String.valueOf(array[array.length - (10 - indiceDigitoVerificador)]));
        }
        return res == valorVerificar;
    }


    public static HttpEntity<String> headers(String token) {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + token);
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<String> entity = new HttpEntity<>(headers);
        return entity;
    }

    public static String getUrlDownloadFile(String archivo) {
        String[] tipo = archivo.split("\\.");
        String lastOne = tipo[tipo.length - 1];
        String ruta64 = Base64.getEncoder().encodeToString(archivo.getBytes());
        System.out.println("lastOne " + lastOne);
        String ruta = "";
        switch (lastOne) {
            case "pdf":
                ruta = SisVars.wsMedia + "resource/pdf/" + ruta64 + "/descarga/" + SisVars.DOWNLOAD_DOC;
                break;
            case "xlsx":
            case "xls":
                ruta = SisVars.wsMedia + "resource/xlxs/" + ruta64;
                break;
            case "docs":
            case "docx":
            case "doc":
            case "txt":
            case "csv":
            case "rar":
                ruta = SisVars.wsMedia + "resource/docs/" + ruta64 + "/descarga/" + SisVars.DOWNLOAD_DOC;
                break;

            case "tiff":
            case "bmp":
            case "wmf":
            case "dib":
            case "gif":
            case "jpg":
                ruta = SisVars.wsMedia + "resource/descargarImage/" + ruta64;
                break;
            default:
                ruta = SisVars.wsMedia + "resource/image/" + ruta64;
                break;
        }
        System.out.println("ruta>>>" + ruta);
        return ruta;
    }

    public static Integer numberRandom(boolean positivo) {
        Random random = new Random();
        int nextInt = random.nextInt(0xffffff + 1);
        if (positivo) {
            return nextInt;
        } else {
            if (nextInt > 0) {
                return nextInt * -1;
            } else {
                return nextInt;
            }
        }
    }

    public static void openDialog(String pageDlg, String width, String height, Map<String, List<String>> params) {
        Map<String, Object> options = new HashMap<>();
        options.put("resizable", false);
        options.put("draggable", false);
        options.put("modal", true);
        options.put("width", width);
        options.put("height", height);
        options.put("closable", true);
        options.put("contentWidth", "100%");
        options.put("contentHeight", "100%");
        PrimeFaces.current().dialog().openDynamic(pageDlg, options, params);
    }

    public static void openDialog(String pageDlg, Map<String, List<String>> params, String width, String height) {
        openDialog(pageDlg, width, height, params);
    }


    public static void openDialog(String pageDlg, Map<String, List<String>> params, String width) {
        openDialog(pageDlg, width, "60", params);
    }

    public static String convertirMesALetra(Integer fechames) {
        String mes;
        switch (fechames) {
            case 1:
                mes = "ENERO";
                break;
            case 2:
                mes = "FEBRERO";
                break;
            case 3:
                mes = "MARZO";
                break;
            case 4:
                mes = "ABRIL";
                break;
            case 5:
                mes = "MAYO";
                break;
            case 6:
                mes = "JUNIO";
                break;
            case 7:
                mes = "JULIO";
                break;
            case 8:
                mes = "AGOSTO";
                break;
            case 9:
                mes = "SEPTIEMBRE";
                break;
            case 10:
                mes = "OCTUBRE";
                break;
            case 11:
                mes = "NOVIEMBRE";
                break;
            default:
                mes = "DICIEMBRE";
        }
        return mes;
    }

    public static String convertirFechayHoraLetra(Date fecha) {
        String mesLetra = convertirMesALetra(getMes(fecha));
        String fechaLetra = getDia(fecha).toString() + " de "
                + mesLetra.substring(0, 1).toUpperCase() + mesLetra.substring(1)
                + " del " + Utils.getAnio(fecha).toString() + " a las "
                + completarCadenaConCeros(getHourDay(fecha).toString(), 2)
                + "h" + completarCadenaConCeros(getMinute(fecha).toString(), 2);
        return fechaLetra;
    }

    public static Integer getHourDay(Date fechaIngreso) {
        Calendar c = Calendar.getInstance();
        c.setTime(fechaIngreso);
        return c.get(Calendar.HOUR_OF_DAY);
    }

    /**
     * @param stringAEncriptar
     * @return
     */
    public static String encriptaEnMD5(String stringAEncriptar) {
        return DigestUtils.md5Hex(stringAEncriptar);
    }

    public static Integer getMinute(Date fechaIngreso) {
        Calendar c = Calendar.getInstance();
        c.setTime(fechaIngreso);
        return c.get(Calendar.MINUTE);
    }

    public static synchronized boolean validarEmailConExpresion(String email) {
        final Pattern patter = Pattern.compile(EMAIL_REGEX);
        final Matcher matcher = patter.matcher(email);
        return matcher.matches();
    }

    public static Date obtenerElPrimerDiaDelMes(int mes, int anio) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.YEAR, anio);
        calendar.set(Calendar.MONTH, mes - 1);
        calendar.set(Calendar.DAY_OF_MONTH, 1);
        return calendar.getTime();
    }

    public static String generarJson(Object predio) {
        if (predio != null) {
            if (predio instanceof CatPredio) {
                predioJs((CatPredio) predio);
            }
        }

        return new JsonUtils().generarJson(predio);
    }


    /**
     * @param <T>
     * @param object         Lista de objecto principal
     * @param previousValues lista a retornar
     * @param duplicateArray Lista a comparar si estan repetidos.
     * @param compare        0 para realizar comparacion en binario, para hacer la
     *                       comparacion como texto 1
     * @return List
     */
    public static <T> List<T> verificarRepetidos(final List<T> object, final List<T> previousValues, final List<T> duplicateArray, final int compare) {
        Iterator<T> iterator = object.iterator();
        while (iterator.hasNext()) {
            T next = iterator.next();
            int count = 0;
            for (T t : duplicateArray) {
                if (compare == 0) {
                    if (next.equals(t)) {
                        count++;
                    }
                } else {
                    if (String.valueOf(next).equalsIgnoreCase(String.valueOf(t))) {
                        count++;
                    }
                }
            }
            if (count == 0 && !previousValues.contains(next)) {
                previousValues.add(next);
            }

        }

        return previousValues;
    }


    private static void predioJs(CatPredio p) {
        List<CatPredioPropietario> pps = new LinkedList<>();
        if (Utils.isNotEmpty(p.getCatPredioPropietarioCollection())) {
            p.getCatPredioPropietarioCollection().stream().map((pp) -> {
                if (pp.getEnte() != null) {
                    pp.setEnte(null);
                }
                return pp;
            }).forEachOrdered((pp) -> {
                pps.add(pp);
            });
        }

        p.setCatPredioPropietarioCollection(pps);
        List<CatPredioEdificacion> edfs = new ArrayList<>();
        if (Utils.isNotEmpty(p.getCatPredioEdificacionCollection())) {
            p.getCatPredioEdificacionCollection().stream().map((pp) -> {
                if (Utils.isNotEmpty(pp.getCatPredioEdificacionPropCollection())) {
                    pp.getCatPredioEdificacionPropCollection().stream().filter((cpEdfp) -> (cpEdfp.getProp().getCategoria() != null)).forEachOrdered((cpEdfp) -> {
                        cpEdfp.setIdCategoria(cpEdfp.getProp().getCategoria().getId());
                    });
                }
                return pp;
            }).forEachOrdered((pp) -> {
                edfs.add(pp);
            });
        }
        p.setCatPredioEdificacionCollection(edfs);
        List<CatPredioCultivo> cults = new ArrayList<>();

        if (Utils.isNotEmpty(p.getCatPredioCultivoCollection())) {
            p.getCatPredioCultivoCollection().stream().filter((cc) -> (cc.getTipo() != null && cc.getTipo().getHijo() != null)).forEachOrdered((cc) -> {
                cults.add(cc);
            });
        }
        p.setCatPredioCultivoCollection(cults);
    }

    public static void openDialog(String pageDlg, Map<String, List<String>> params) {
        Map<String, Object> options = new HashMap<>();
        options.put("resizable", false);
        options.put("draggable", false);
        options.put("modal", true);
        options.put("width", "70%");
        options.put("height", "75%");
        options.put("closable", true);
        options.put("contentWidth", "100%");
        options.put("contentHeight", "100%");
        PrimeFaces.current().dialog().openDynamic(pageDlg, options, params);
    }


    public static String encriptSHAHex(String dato) {
        return DigestUtils.sha512Hex(dato);
    }

    public static String limpiarNombreArchivo(String nombreArchivoOriginal) {

        String nombre = nombreArchivoOriginal;
        String extension = "";

        int index = nombreArchivoOriginal.lastIndexOf('.');
        if (index > 0 && index < nombreArchivoOriginal.length() - 1) {
            nombre = nombreArchivoOriginal.substring(0, index);
            extension = nombreArchivoOriginal.substring(index); // incluye el punto
        }

        nombre = Normalizer.normalize(nombre, Normalizer.Form.NFD);
        nombre = nombre.replaceAll("\\p{InCombiningDiacriticalMarks}+", "");

        nombre = nombre.replace("ñ", "n").replace("Ñ", "n");

        nombre = nombre.replaceAll("[^a-zA-Z0-9._-]", "_"); // conserva letras, números, puntos, guiones y guiones bajos

        nombre = nombre.replaceAll("_+", "_");

        nombre = nombre.replaceAll("^_+", "").replaceAll("_+$", "");

        int maxLength = 100;
        if (nombre.length() > maxLength) {
            nombre = nombre.substring(0, maxLength);
        }

        return nombre + extension;
    }

    public static BigDecimal inicializarDecimal(BigDecimal avaluoPlussolar) {
        if (avaluoPlussolar == null) {
            avaluoPlussolar = BigDecimal.ZERO;
        }
        return avaluoPlussolar;
    }

    public static Collection setCollection(Collection c, Object obj) {
        List l = (List) c;
        l.set(l.indexOf(obj), obj);
        return l;
    }

    public static Collection<CatEdificacionPisosDet> removerItemCollecion(Collection c, int index) {
        if (Utils.isEmpty(c)) {
            return null;
        }
        List l = (List) c;
        l.remove(index);
        return l;
    }

    public static String ordenarDirectioFecha(String directorio) {
        try {
            Date fechaActual = new Date();
            if (directorio.endsWith("/")) {
                directorio = directorio + getAnio(fechaActual) + "/" + (getMes(fechaActual) + 1) + "/" + getDia(fechaActual) + "/";
            } else {
                directorio = directorio + "/" + getAnio(fechaActual) + "/" + (getMes(fechaActual) + 1) + "/" + getDia(fechaActual) + "/";
            }
            if (directorio != null) {
                Path path = Paths.get(directorio.endsWith("/") ? directorio : directorio.concat("/"));
                Path parent = path.getParent();
                if (parent != null) {
                    if (parent.toFile().exists()) {
                        if (!path.toFile().exists()) {
                            Files.createDirectory(path);
                            directorio = path.toFile().getAbsolutePath();
                        } else {
                            directorio = path.toFile().getAbsolutePath();
                        }
                    } else {
                        Files.createDirectories(path);
                    }
                } else {
                    Files.createDirectories(path);
                }
            }
        } catch (IOException ex) {
            Logger.getLogger(Utils.class.getName()).log(Level.INFO, "No se pudo crear el directorio: {0}", ex.getMessage());
        }
        if (!directorio.endsWith(FileSystems.getDefault().getSeparator())) {
            directorio = directorio + FileSystems.getDefault().getSeparator();
        }
        System.out.println("Exists directorio " + directorio);
        return directorio;
    }

    public static Date sumarRestarDiasFecha(Date fecha, int dias) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(fecha);
        calendar.add(Calendar.DAY_OF_YEAR, dias);
        return calendar.getTime();
    }

    public static String codigoVerificacion(Integer longitud) {
        char[][] pairs = {{'a', 'z'}, {'0', '9'}};
        RandomStringGenerator sg = new RandomStringGenerator.Builder().withinRange(pairs).build();
        return sg.generate(longitud);
    }

    public static boolean validacionCorreos(String email) {
        Pattern pattern = Pattern
                .compile("^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@"
                        + "[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$");
        Matcher mather = pattern.matcher(email);
        return mather.find();
    }

    public static ReporteFormato getExtension(String archivo) {
        String[] tipo = archivo.split("\\.");
        String lastOne = tipo[tipo.length - 1];

        switch (lastOne) {
            case "pdf":
                return ReporteFormato.PDF;
            case "xlsx":
            case "xls":
                return ReporteFormato.EXCEL;
            case "docs":
            case "docx":
            case "doc":
                return ReporteFormato.WORD;
            case "zip":
                return ReporteFormato.ZIP;
            case "rar":
                return ReporteFormato.RAR;
            case "jpg":
                return ReporteFormato.JPG;
            case "png":
                return ReporteFormato.PNG;
            default:
                return ReporteFormato.ALL;
        }
    }

    public static Object httpConsumerServicePost(Object data, String url, Class resultClass) {
        System.out.println("url: " + url);
        String pasw = "ULdI1c8qukgxcjANqIwh";
        String user = "9G4u8q0GnXBkNY7LCBuF";
        String creds = String.format("%s:%s", user, pasw);
        GsonBuilder builder = new GsonBuilder().setDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz")
                .registerTypeAdapter(Date.class, new JsonDateDeserializer());
        Gson gson = builder.create();
        String auth = "Basic " + java.util.Base64.getEncoder().encodeToString(creds.getBytes());

        HttpClient httpClient = HttpClientBuilder.create().build();
        HttpPost httpPost = new HttpPost(url);
        httpPost.setEntity(new StringEntity(gson.toJson(data), Charset.forName("UTF-8")));
        httpPost.setHeader("Content-type", "application/json; charset=utf-8");
        httpPost.setHeader("Authorization", auth);

        ExecutorService executorService = Executors.newSingleThreadExecutor();
        Future<HttpResponse> futureResponse = executorService.submit(() -> httpClient.execute(httpPost));
        try {
            HttpResponse httpResponse = futureResponse.get(30, TimeUnit.SECONDS);
            if (httpResponse != null) {
                StringBuilder sb = new StringBuilder();
//                try (BufferedReader in = new BufferedReader(
//                        new InputStreamReader(httpResponse.getEntity().getContent(), "UTF-8"))) {
//                    String inputLine;
//                    sb = new StringBuilder();
//                    while ((inputLine = in.readLine()) != null) {
//                        sb.append(inputLine);
//                    }
//                }
                try {
                    return gson.fromJson(sb.toString(), resultClass);
                } catch (JsonSyntaxException e) {
                    Logger.getLogger(Utils.class.getName()).log(Level.SEVERE, null, e);
                    return sb.toString();
                }
            } else {
                return null;
            }
        } catch (InterruptedException | ExecutionException | TimeoutException ex) {
            Logger.getLogger(Utils.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    public static List httpConsumerServiceGetList(String url, Class clazz) {
        try {
            RestTemplate restTemplate = new RestTemplate(Utils.getClientHttpRequestFactory(null, null));
            URI uri = new URI(url);
            System.out.println("////Get service " + uri.toURL());
            ResponseEntity result = restTemplate.getForEntity(uri, clazz);
            if (result.getBody() != null) {
                Object ar[] = (Object[]) result.getBody();
                return new ArrayList(Arrays.asList(ar));
            } else {
                return null;
            }
        } catch (ResourceAccessException rae) {
            JsfUtil.addErrorMessage("Geoapi service", "No se puede conectar a los servicios del Geoapi.");
            return null;
        } catch (MalformedURLException | URISyntaxException | RestClientException e) {
            Logger.getLogger(Utils.class.getName()).log(Level.SEVERE, url, e);
            return null;
        }
    }

    public static <T> T httpConsumerServiceGet(String url, Class clazz) {
        try {
            RestTemplate restTemplate = new RestTemplate(Utils.getClientHttpRequestFactory(null, null));
            URI uri = new URI(url);
            System.out.println("////Get service " + uri.toURL());
            ResponseEntity result = restTemplate.getForEntity(uri, clazz);
            if (result.getBody() != null) {
                return (T) result.getBody();
            } else {
                return null;
            }
        } catch (MalformedURLException | URISyntaxException | RestClientException e) {
            Logger.getLogger(Utils.class.getName()).log(Level.SEVERE, url + " >> " + e.getMessage(), e.getLocalizedMessage());
            return null;
        }
    }

    public static HttpComponentsClientHttpRequestFactory getClientHttpRequestFactory(String user, String pass) {
        HttpComponentsClientHttpRequestFactory clientHttpRequestFactory = new HttpComponentsClientHttpRequestFactory();
//        clientHttpRequestFactory.setHttpClient(httpClient(user, pass));
        return clientHttpRequestFactory;
    }

//    public static HttpClient httpClient(String user, String pass) {
//        CredentialsProvider credentialsProvider = new BasicCredentialsProvider();
//        credentialsProvider.setCredentials(AuthScope.ANY, new UsernamePasswordCredentials(user, pass));
//        HttpClient client1 = HttpClientBuilder.create().setDefaultCredentialsProvider(credentialsProvider).build();
//        return client1;
//    }

    public static String obtenerExtensionDoc(String archivo) {
        String lastOne = "";
        try {
            String[] tipo = archivo.split("\\.");
            System.out.println("// tipo[tipo.length - 1] " + tipo[tipo.length - 1]);
            lastOne = tipo[tipo.length - 1];
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ".".concat(lastOne);
    }

    public static List<Field> getFields(Class aClass) {
        try {
            return Arrays.asList(aClass.getDeclaredFields());
        } catch (Exception e) {
            return null;
        }
    }

    public static boolean containsAny(List list, List itemsExists) {
        if (list != null && itemsExists != null) {
            return list.stream().anyMatch((e) -> itemsExists.contains(e));
        }
        return false;
    }

    public static boolean verificarSectorPublico(String cedl) {
        try {
            if (cedl == null || cedl.length() != 13) {
                return false;
            }

            int[] coeficiente = {3, 2, 7, 6, 5, 4, 3, 2};
            int aux = 0;
            int verifi;

            // Validar que todos los caracteres sean dígitos
            if (!cedl.matches("\\d{13}")) {
                return false;
            }

            // Verificar que los últimos 4 dígitos (posición 10 a 13) no sean ceros
            int sumaUltimos4 = Integer.parseInt(cedl.substring(9, 13));
            if (sumaUltimos4 <= 0) {
                return false;
            }

            // Calcular producto de coeficientes
            for (int i = 0; i < 8; i++) {
                int digito = Character.getNumericValue(cedl.charAt(i));
                aux += digito * coeficiente[i];
            }

            int residuo = aux % 11;
            if (residuo == 0) {
                verifi = 0;
            } else if (residuo == 1) {
                return false;
            } else {
                verifi = 11 - residuo;
            }

            int digitoVerificador = Character.getNumericValue(cedl.charAt(8));
            return verifi == digitoVerificador;

        } catch (Exception e) {
            System.out.println("Error al validar RUC público: " + cedl);
            return false;
        }
    }

    public static void redirectNewTab(String url) {
//        RequestContext context = RequestContext.getCurrentInstance();
        PrimeFaces.current().executeScript("window.open('" + url + "', '_blank', 'replace=false');");
        FacesContext.getCurrentInstance().renderResponse();
    }

    public static String getContextPath() {
        ExternalContext ec = FacesContext.getCurrentInstance().getExternalContext();
        try {
            return ec.getRequestContextPath();
        } catch (Exception ex) {
            Logger.getLogger(Utils.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    /**
     * *
     * Usar asi: FerFaces.redirectFaces("/admin/acl/usuarioEdit.xhtml?id="
     * + usuario.getId() ); dependiendo del uso, reemplazar el
     * requestcontextpath con el sisVar del contexto
     *
     * @param url
     */
    public static void redirectFaces(String url) {
        ExternalContext ec = FacesContext.getCurrentInstance().getExternalContext();
        try {
            ec.redirect(ec.getRequestContextPath() + url);
        } catch (IOException ex) {
            Logger.getLogger(Utils.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public static String claveCatastral(CatPredio px) {
        String clv = String.format(SisVars.formatoClaveAct, px.getProvincia(), px.getCanton(), px.getParroquia(),
                px.getZona(), px.getSector(), px.getMz(), px.getSolar(), px.getBloque(), px.getPiso(), px.getUnidad());
        return clv;
    }

    public static void executeJS(String js) {
        PrimeFaces.current().executeScript(js);
//        RequestContext rc = RequestContext.getCurrentInstance();
//        rc.execute(js);
    }

    public static void update(String target) {
//        RequestContext rc = RequestContext.getCurrentInstance();
        PrimeFaces.current().ajax().update(target);
    }


    /**
     * @param jsonVal
     * @param className
     * @return
     * @throws IOException
     */
    public static Object fromJson(String jsonVal, Class className) throws IOException {
        try {
            GsonBuilder builder = new GsonBuilder();
            builder.setDateFormat("yyyy-MM-dd")
                    .setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES)
                    .setLongSerializationPolicy(LongSerializationPolicy.DEFAULT)
                    .excludeFieldsWithModifiers(Modifier.STATIC)
                    .setPrettyPrinting();
            Gson gson2 = builder.create();
            return gson2.fromJson(jsonVal, className);
        } catch (JsonSyntaxException e) {
            Logger.getLogger(Utils.class.getName()).log(Level.SEVERE, "Json to Object", e);
        }
        return null;
    }


    public static synchronized boolean validateNumberPattern(final String valor) {
        return validatePattern(NUMERIC_REGEX, valor);
    }

    public static synchronized boolean validatePattern(final String patron, final String valor) {
        final Pattern patter = Pattern.compile(patron);
        final Matcher matcher = patter.matcher(valor);
        return matcher.matches();
    }

    public static BigDecimal verificarBigDecimalNull(BigDecimal valor) {
        if (valor == null) {
            valor = BigDecimal.ZERO;
        }
        return valor;
    }

    public static String retornarVacio(Object valor) {
        if (valor == null) {
            return "vacio";
        }
        if (valor.toString().isEmpty()) {
            return "vacio";
        }
        return valor.toString();
    }

    public static List getList(List asList) {
        if (asList == null) {
            return new ArrayList<>();
        } else {
            return asList;
        }
    }

    public static String decode(String text) {
        try {
            return new String(org.apache.commons.codec.binary.Base64.decodeBase64(text.getBytes()));
        } catch (Exception e) {
        }
        return null;
    }

    public static String toJsonNotSerializeNulls(Object value) {
        try {
            if (value == null) {
                return null;
            }
            GsonBuilder builder = new GsonBuilder();
            builder.excludeFieldsWithModifiers(Modifier.STATIC, Modifier.FINAL, Modifier.TRANSIENT);
            builder.setExclusionStrategies(new ExclusionStrategy() {
                        @Override
                        public boolean shouldSkipField(FieldAttributes f) {
                            if (f.getAnnotation(GsonExcludeField.class) != null) {
                                return true;
                            } else {
                                return f.getDeclaredType().equals(value.getClass());
                            }
                        }

                        @Override
                        public boolean shouldSkipClass(Class<?> clazz) {
                            return false;
//                    return clazz.equals(value.getClass());
                        }
                    }).disableInnerClassSerialization()
                    .setPrettyPrinting().
                    setDateFormat("yyyy-MM-dd HH:mm:ss");
            Gson gson = builder.create();
            return gson.toJson(value);
        } catch (Exception e) {
            Logger.getLogger(JsonUtil.class.getName()).log(Level.SEVERE, "toJsonNotSerializeNulls", e);
        }
        return null;
    }

    public static String getFilterRuta(String ruta) {

        ruta = ruta.replace("\\", "/");
        if (ruta.startsWith(SisVars.rutaRepositorioFirmado)) {
            ruta = ruta.replace(SisVars.rutaRepositorioFirmado, "fd_");
        } else if (ruta.startsWith(SisVars.rutaFirmasElectronicas)) {
            ruta = ruta.replace(SisVars.rutaFirmasElectronicas, "fe_");
        } else if (ruta.startsWith(SisVars.rutaRepositorioArchivo)) {
            ruta = ruta.replace(SisVars.rutaRepositorioArchivo, "ar_");
        } else if (ruta.startsWith(SisVars.rutaRepositorioDocumental)) {
            ruta = ruta.replace(SisVars.rutaRepositorioDocumental, "doc_");
        } else if (ruta.startsWith(SisVars.rutaRepositorioNotas)) {
            ruta = ruta.replace(SisVars.rutaRepositorioNotas, "not_");
        }
        return ruta;
    }

    public static String claveCatastralMz(String provincia, String canton, String parroquia, String zona, String sector, String mz) {
        if (provincia == null) {
            provincia = "10";
        }
        if (canton == null) {
            canton = "01";
        }
        if (parroquia == null) {
            parroquia = "0";
        }
        if (zona == null) {
            zona = "0";
        }
        if (sector == null) {
            sector = "0";
        }
        if (mz == null) {
            mz = "0";
        }
        return String.format(SisVars.formatoClaveMZ, Short.valueOf(provincia), Short.valueOf(canton), Short.valueOf(parroquia), Short.valueOf(zona), Short.valueOf(sector), Short.valueOf(mz));
    }


    public static <T> List<T> toList(String json, Class<T> clazz) {
        try {
            ObjectMapper mapper = mapperDate();
            com.fasterxml.jackson.databind.type.CollectionType listType = mapper.getTypeFactory().constructCollectionType(ArrayList.class, clazz);
            return mapper.readValue(json, listType);
        } catch (Exception e) {
            Logger.getLogger(Utils.class.getName()).log(Level.SEVERE, "Error converting JSON to List", e);
            return new ArrayList<>();
        }
    }
}
