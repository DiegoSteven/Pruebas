package org.ibarra.catastro.util;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.google.common.reflect.TypeToken;
import com.google.gson.*;
import org.apache.http.ParseException;
import org.ibarra.catastro.entity.CatPredio;
import org.jboss.marshalling.cloner.ClonerConfiguration;
import org.jboss.marshalling.cloner.ObjectCloner;
import org.jboss.marshalling.cloner.ObjectClonerFactory;
import org.jboss.marshalling.cloner.ObjectCloners;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * The type Utils.
 */
public class Utils {
    private static final Logger LOG = Logger.getLogger(Utils.class.getName());

    public static Map<String, Object> getUrlsImagenesSolicitud(String rutaImagenes, String dominio) {
        Map<String, Object> map = new HashMap<>();
        map.put("HEADER_URL", rutaImagenes + "cabeceraIB.png");
        map.put("HEADER_URL_2", rutaImagenes + "logo_header.png");
        map.put("BACKGROUND", rutaImagenes + "marca_agua.png");
        map.put("FOOTER_URL", rutaImagenes + "pie_solicitud.png");
        map.put("URL_DOMINIO", dominio);
        map.put("TLP", rutaImagenes);
        return map;
    }

    /**
     * Codigo verificacion string.
     *
     * @param longitud the longitud
     * @return the string
     */
    public static String codigoVerificacion(Integer longitud) {
        Random aleatorio = new Random(System.currentTimeMillis());
        int rangoCodigo = 999999;
        return completarCadenaConCeros(String.valueOf(aleatorio.nextInt(rangoCodigo)), longitud + 1);
    }

    /**
     * Completar cadena con ceros string.
     *
     * @param cadena   the cadena
     * @param longitud the longitud
     * @return the string
     */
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

    public static int anioActual() {
        Calendar cal = Calendar.getInstance();
        return cal.get(Calendar.YEAR);
    }

    /**
     * Gets anio.
     *
     * @param fechaIngreso the fecha ingreso
     * @return the anio
     */
    public static Integer getAnio(Date fechaIngreso) {
        Calendar c = Calendar.getInstance();
        c.setTime(fechaIngreso);
        return c.get(Calendar.YEAR);
    }

    public static Integer getMes(Date fechaIngreso) {
        Calendar c = Calendar.getInstance();
        c.setTime(fechaIngreso);
        return c.get(Calendar.MONTH);
    }

    public static Integer getMeses(Date fechaFinal, Date fechaInicial) {
        try {
            Calendar inicio = new GregorianCalendar(Locale.forLanguageTag("ES"));
            Calendar fin = new GregorianCalendar(Locale.forLanguageTag("ES"));
            inicio.setTime(fechaInicial);
            fin.setTime(fechaFinal);
            int difA = fin.get(Calendar.YEAR) - inicio.get(Calendar.YEAR);
            int difM = difA * 12 + fin.get(Calendar.MONTH) - inicio.get(Calendar.MONTH);
            return difM;
        } catch (Exception ex) {
            Logger.getLogger(Utils.class.getName()).log(Level.SEVERE, "Clone", ex);
            return 0;
        }
    }


    public static Integer getDia(Date fechaIngreso) {
        Calendar c = Calendar.getInstance();
        c.setTime(fechaIngreso);
        return c.get(Calendar.DAY_OF_MONTH);
    }

    /**
     * Gets hour.
     *
     * @param fechaIngreso the fecha ingreso
     * @return the hour
     */
    public static Integer getHour(Date fechaIngreso) {
        Calendar c = Calendar.getInstance();
        c.setTime(fechaIngreso);
        return c.get(Calendar.HOUR);
    }

    /**
     * Gets minute.
     *
     * @param fechaIngreso the fecha ingreso
     * @return the minute
     */
    public static Integer getMinute(Date fechaIngreso) {
        Calendar c = Calendar.getInstance();
        c.setTime(fechaIngreso);
        return c.get(Calendar.MINUTE);
    }

    /**
     * Gets second.
     *
     * @param fechaIngreso the fecha ingreso
     * @return the second
     */
    public static Integer getSecond(Date fechaIngreso) {
        Calendar c = Calendar.getInstance();
        c.setTime(fechaIngreso);
        return c.get(Calendar.SECOND);
    }

    /**
     * To json string.
     *
     * @param obj the obj
     * @return the string
     */
    public static String toJson(Object obj) {
        try {
            if (obj == null) {
                return null;
            }
            Class parentClazz = obj.getClass();
            if (parentClazz.equals(Collection.class) || parentClazz.equals(ArrayList.class)) {
                List c = (List) obj;
                if (c.size() == 0) {
                    return null;
                }
                parentClazz = c.get(0).getClass();
            }
            GsonBuilder builder = new GsonBuilder();
            Class finalParentClazz = parentClazz;
            builder.enableComplexMapKeySerialization().setDateFormat("yyyy-MM-dd HH:mm:ss").excludeFieldsWithModifiers(Modifier.STATIC).setExclusionStrategies(new ExclusionStrategy() {
                private Class clazz;

                @Override
                public boolean shouldSkipField(FieldAttributes field) {
                    return field.getDeclaredType().equals(finalParentClazz);
                }

                @Override
                public boolean shouldSkipClass(Class<?> clazz) {
                    this.clazz = clazz;
                    return false;
                }
            })
            /*.setPrettyPrinting()*/;
            builder.registerTypeAdapterFactory(HibernateProxyTypeAdapter.FACTORY);
            Gson gson2 = builder.create();
            return gson2.toJson(obj);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Generar Json.", e);
        }
        return null;
    }

    public static String toJson(Object obj, List<String> ignoreFields, List<Class> ignoreClass) {
        Map<String, Class> m = new HashMap<>();
        try {
            if (obj == null) {
                return null;
            }
            if (ignoreFields == null) {
                ignoreFields = new ArrayList<>();
            }
            if (ignoreClass == null) {
                ignoreClass = new ArrayList<>();
            }
            Class<?> parentClazz = obj.getClass();
            if (obj instanceof Collection<?> collection) {
                if (collection == null || collection.isEmpty()) {
                    return null;
                }
                try {
                    parentClazz = collection.iterator().next().getClass();
                } catch (Exception e) {
                    if (Utils.isNotEmpty(ignoreClass)) {
                        parentClazz = ignoreClass.get(0);
                    }
                }
            }
            GsonBuilder builder = new GsonBuilder();
            Class finalParentClazz = parentClazz;
            List<String> finalIgnoreFields = ignoreFields;
            List<Class> finalIgnoreClass = ignoreClass;
            builder.enableComplexMapKeySerialization().setDateFormat("yyyy-MM-dd HH:mm:ss").excludeFieldsWithModifiers(Modifier.STATIC, Modifier.ABSTRACT, Modifier.VOLATILE, Modifier.NATIVE, Modifier.FINAL).setExclusionStrategies(new ExclusionStrategy() {
                private Class clazz;

                @Override
                public boolean shouldSkipField(FieldAttributes field) {
                    if (field.getAnnotation(JsonIgnore.class) != null) {
                        return true;
                    }
                    if (finalIgnoreFields.contains(field.getName())) {
                        return true;
                    }
                    return field.getDeclaredType().equals(finalParentClazz);
                }

                @Override
                public boolean shouldSkipClass(Class<?> clazz) {
                    this.clazz = clazz;
                    return finalIgnoreClass.contains(clazz);
                }
            });
            builder.registerTypeAdapterFactory(HibernateProxyTypeAdapter.FACTORY);
            Gson gson2 = builder.create();
            return gson2.toJson(obj);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Generar Json.", e);
        }
        return null;
    }

    public static String toJsonJackson(Object obj) {
        try {
            if (obj == null) {
                return null;
            }
            DateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            ObjectWriter ow = new ObjectMapper().configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false).setDateFormat(df).writer();
            return ow.writeValueAsString(obj);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Generar Json.", e);
        }
        return null;
    }

    /**
     * To json string.
     *
     * @param obj the obj
     * @return the string
     */
    public static String toJsonSerializeNull(Object obj) {
        try {
            GsonBuilder builder = new GsonBuilder();
            builder.enableComplexMapKeySerialization().setDateFormat("yyyy-MM-dd HH:mm:ss").excludeFieldsWithModifiers(Modifier.STATIC).setExclusionStrategies(new ExclusionStrategy() {
                private Class clazz;

                @Override
                public boolean shouldSkipField(FieldAttributes field) {
                    return field.getDeclaringClass().equals(clazz);
                }

                @Override
                public boolean shouldSkipClass(Class<?> clazz) {
                    this.clazz = clazz;
                    return false;
                }
            })/*.setPrettyPrinting()*/;
            builder.registerTypeAdapterFactory(HibernateProxyTypeAdapter.FACTORY);
            builder.serializeNulls();
            Gson gson2 = builder.create();
            return gson2.toJson(obj);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Generar Json.", e);
        }
        return null;
    }

    public static Object toObjectFromJson(Object json, Class clazz) {
        if (json == null) {
            return null;
        }
        try {
            GsonBuilder builder = new GsonBuilder();
            builder.enableComplexMapKeySerialization().setDateFormat("yyyy-MM-dd HH:mm:ss").excludeFieldsWithModifiers(Modifier.STATIC).setObjectToNumberStrategy(ToNumberPolicy.LAZILY_PARSED_NUMBER).setPrettyPrinting();
            Gson gson2 = builder.create();
            return gson2.fromJson(json.toString(), clazz);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Transformar json a objeto.", e);
            return null;
        }
    }

    public static Object toObjecttoHashMap(Object json) {
        if (json == null) {
            return null;
        }
        try {
            GsonBuilder builder = new GsonBuilder();
            Class finalParentClazz = null;
            Type typeOfHashMap = null;
            if (json instanceof Collection || json instanceof List || json instanceof ArrayList) {
                finalParentClazz = ((List) json).get(0).getClass();
                typeOfHashMap = new TypeToken<List<Map<String, Object>>>() {
                }.getType();
            } else {
                typeOfHashMap = new TypeToken<Map<String, Object>>() {
                }.getType();
                finalParentClazz = json.getClass();
            }
            System.out.println("-> " + finalParentClazz);
            Class finalParentClazz1 = finalParentClazz;
            builder.enableComplexMapKeySerialization().setDateFormat("yyyy-MM-dd HH:mm:ss").excludeFieldsWithModifiers(Modifier.STATIC).setObjectToNumberStrategy(ToNumberPolicy.LAZILY_PARSED_NUMBER).registerTypeAdapterFactory(HibernateProxyTypeAdapter.FACTORY).setExclusionStrategies(new ExclusionStrategy() {
                private Class clazz;

                @Override
                public boolean shouldSkipField(FieldAttributes field) {
                    return field.getDeclaredClass().equals(finalParentClazz1);
                }

                @Override
                public boolean shouldSkipClass(Class<?> clazz) {
                    this.clazz = clazz;
                    return false;
                }
            });
            Gson gson2 = builder.create();
            String js = gson2.toJson(json);
            return gson2.fromJson(js, typeOfHashMap);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Transformar json a objeto.", e);
            return null;
        }
    }

    public static Object toObjecttoHashMap(Object json, List<String> ignoreFields, List<Class> ignoreClass) {
        if (json == null) {
            return null;
        }
        try {
            if (ignoreFields == null) {
                ignoreFields = new ArrayList<>();
            }
            if (ignoreClass == null) {
                ignoreClass = new ArrayList<>();
            }
            GsonBuilder builder = new GsonBuilder();
            Class finalParentClazz = null;
            Type typeOfHashMap = null;
            if (json instanceof Collection || json instanceof List || json instanceof ArrayList) {
                if (Utils.isNotEmpty((List) json)) {
                    finalParentClazz = ((List) json).get(0).getClass();
                    typeOfHashMap = new TypeToken<List<Map<String, Object>>>() {
                    }.getType();
                } else {
                    typeOfHashMap = new TypeToken<List<Map<String, Object>>>() {
                    }.getType();
                }
            } else {
                typeOfHashMap = new TypeToken<Map<String, Object>>() {
                }.getType();
                finalParentClazz = json.getClass();
            }
            System.out.println("-> " + finalParentClazz);
            Class finalParentClazz1 = finalParentClazz;
            List<String> finalIgnoreFields = ignoreFields;
            List<Class> finalIgnoreClass = ignoreClass;
            builder.enableComplexMapKeySerialization().setDateFormat("yyyy-MM-dd HH:mm:ss").excludeFieldsWithModifiers(Modifier.STATIC).setObjectToNumberStrategy(ToNumberPolicy.LAZILY_PARSED_NUMBER).registerTypeAdapterFactory(HibernateProxyTypeAdapter.FACTORY).setExclusionStrategies(new ExclusionStrategy() {
                private Class clazz;

                @Override
                public boolean shouldSkipField(FieldAttributes field) {
                    if (field.getAnnotation(JsonIgnore.class) != null) {
                        return true;
                    }
                    if (finalIgnoreFields.contains(field.getName())) {
                        return true;
                    }
                    return field.getDeclaredClass().equals(finalParentClazz1);
                }

                @Override
                public boolean shouldSkipClass(Class<?> clazz) {
                    this.clazz = clazz;
                    return finalIgnoreClass.contains(clazz);
                }
            });
            Gson gson2 = builder.create();
            String js = gson2.toJson(json);
            return gson2.fromJson(js, typeOfHashMap);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Transformar json a objeto.", e);
            return null;
        }
    }

    public static String getUltimaPosicion(String key, String regex) {
        try {
            String[] sp = key.split(regex);
            return sp[sp.length - 1];
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Obtener ultima posición desde un string.", e);
            return null;
        }
    }

    @SuppressWarnings("rawtypes")
    public static boolean isEmpty(Collection l) {
        if (l == null) {
            return true;
        } else return l.size() == 0;
    }

    @SuppressWarnings("rawtypes")
    public static boolean isNotEmpty(Collection l) {
        return !Utils.isEmpty(l);
    }

    public static boolean isEmptyString(String l) {
        return l == null || l.isEmpty();
    }

    public static boolean isNotEmptyString(String l) {
        return !Utils.isEmptyString(l);
    }

    public static Map<String, Object> getUrlsImagenes(String rutaImagenes) {
        Map<String, Object> map = new HashMap<>();
        map.put("HEADER_URL", rutaImagenes + "cabeceraIB.png");
        map.put("LOGO_HEADER", rutaImagenes + "logo_header.png");
        map.put("WATERMARK_URL", rutaImagenes + "marca_agua.png");
        map.put("BACKGROUND", rutaImagenes + "marca_agua.png");
        map.put("FOOTER_URL", rutaImagenes + "pie_pagina.png");
        map.put("FOOTER_SOLICITUD", rutaImagenes + "pie_solicitud.png");
        map.put("TLP", rutaImagenes);
        map.put("FOOTER_PERMISO", rutaImagenes + "pie_solicitud.png");
        map.put("IMG_REPORT", rutaImagenes + "escudo_ibarra.png");
        //FIRMAS PNG FORMULARIO 107
        map.put("FIRMA_GERENTE", rutaImagenes + "firmagerente.jpg");
        map.put("FIRMA_CONTADOR", rutaImagenes + "firmacontador.jpg");
        map.put("LOGOSRI", rutaImagenes + "SRI-IMG.png");
        return map;
    }

    public static String gsonTransform(Object data) {
        GsonBuilder builder = new GsonBuilder().setDateFormat("yyyy-MM-dd HH:mm:ss").disableHtmlEscaping();
        Gson gson = builder.create();
        return gson.toJson(data);
    }

    public static Object gsonTransformDto(String data, Class clase) {
        GsonBuilder builder = new GsonBuilder().setDateFormat("yyyy-MM-dd HH:mm:ss").disableHtmlEscaping();
        Gson gson = builder.create();
        if (clase.isArray()) {
            Object[] d = (Object[]) gson.fromJson(data, clase);
            return new ArrayList<>(Arrays.asList(d));
        } else {
            return gson.fromJson(data, clase);
        }
    }

    public static Long restarFechas(Date fechaMenor, Date fechaMayor) {
        Calendar cal1 = Calendar.getInstance();
        Calendar cal2 = Calendar.getInstance();
        cal1.setTime(fechaMenor);
        cal2.setTime(fechaMayor);
        long milis1 = cal1.getTimeInMillis();
        long milis2 = cal2.getTimeInMillis();
        long diff = milis2 - milis1;
        long diffDays = diff / (24 * 60 * 60 * 1000);
        /*
        long diffHour = diff / (60 * 60 * 1000);
        diffHour = diffHour - (diffDays * 24);
        if (diffHour > 0) {
            diffDays++;
        }
         */
        return diffDays;
    }

    public static String armarRutaJasper(String rutaReporte, String nombre) {
        return rutaReporte + nombre + ".jasper";
    }

    public static double redondearDosDecimales(double valor) {
        return Math.round(valor * Math.pow(10, 2)) / Math.pow(10, 2);
    }

    public static double redondearDecimales(double valor, Integer decimales) {
        return Math.round(valor * Math.pow(10, decimales)) / Math.pow(10, decimales);
    }

    public static <T> T clone(Object source) {
        final ObjectClonerFactory clonerFactory = ObjectCloners.getSerializingObjectClonerFactory();
        final ClonerConfiguration configuration = new ClonerConfiguration();
        final ObjectCloner cloner = clonerFactory.createCloner(configuration);
        Object result = null;
        try {
            result = cloner.clone(source);
        } catch (IOException | ClassNotFoundException e) {
            Logger.getLogger(Utils.class.getName()).log(Level.SEVERE, "Clone", e);
        }
        return (T) result;
    }

    public static Date convertirFecha(String fecha, String formato) {
        try {
            if (fecha == null) {
                return null;
            }
            fecha = fecha.replaceAll("[a-zA-Z]", "");
            if (formato.startsWith("yyyyMMdd")) {
                fecha = fecha.replaceAll("-", ":");
            }
            fecha = fecha.trim();
            if (fecha.length() <= 1) {
                return null;
            }
            if (fecha.startsWith("000")) {
                return null;
            }
            if (fecha.length() < formato.length()) {
                formato = formato.substring(0, fecha.length());
            }
            if (fecha.contains("00:00:00")) {
                fecha.replace("00:00:00", "01:01:01");
            }
            if (fecha.contains(".")) {
                fecha = fecha.replace(".", ":");
            }
            SimpleDateFormat format = new SimpleDateFormat(formato, new Locale("es", "ES"));
            Date date = format.parse(fecha);
            if (getAnio(date) < 10) {
                date = null;
            }
            return date;
        } catch (Exception e) {
            e.printStackTrace();
            return new Date();
        }
    }

    public static Date stringToDate(String fecha, String pattern) throws ParseException, java.text.ParseException {
        if (fecha == null || fecha.isEmpty()) {
            return null;

        }
        DateFormat formatter = new SimpleDateFormat(pattern);
        Date date = formatter.parse(fecha);
        String formattedDate = formatter.format(date);
        date = formatter.parse(formattedDate);
        return date;
    }

    public static String completarCadenaLeft(String cadena, int longitud, String addCadena) {
        if (cadena == null) {
            return "";
        }
        if (cadena.length() > longitud) {
            return cadena.substring(0, longitud);
        }
        String temp = addCadena;
        for (int i = 0; i < longitud; i++) {
            addCadena = addCadena + temp;
        }
        int tamanio = cadena.length();
        addCadena = addCadena.substring(0, longitud - tamanio);
        cadena = addCadena + cadena;
        return cadena;
    }

    public static String completarCadenaRight(String cadena, int longitud, String addCadena) {
        if (cadena == null) {
            return "";
        }
        if (cadena.length() > longitud) {
            return cadena.substring(0, longitud);
        }
        String temp = addCadena;
        for (int i = 0; i < longitud; i++) {
            addCadena = addCadena + temp;
        }
        int tamanio = cadena.length();
        addCadena = addCadena.substring(0, longitud - tamanio);
        cadena = cadena + addCadena;
        return cadena;
    }

    public static Date sumarDiasAFecha(Date fecha, int dias) {
        if (fecha == null) {
            return null;
        }
        if (dias == 0) return fecha;
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(fecha);
        calendar.add(Calendar.DAY_OF_YEAR, dias);
        return calendar.getTime();
    }

    public static Date sumarAnioAFecha(Date fecha, int anios) {
        if (fecha == null) {
            return null;
        }
        if (anios == 0) return fecha;
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(fecha);
        calendar.add(Calendar.YEAR, anios);
        return calendar.getTime();
    }

    public static Date obtenerDiaMes(Date fecha, int dia) {
        if (fecha == null) {
            return null;
        }
        if (dia == 0) return fecha;
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(fecha);
        calendar.set(Calendar.DAY_OF_MONTH, dia);
        return calendar.getTime();
    }

    /**
     * Le da formato a la fecha con el pattern que se le pasa como parametro
     *
     * @param pattern  Formato que se desea obtener.
     * @param fechaFin Fecha a dar formato.
     * @return Fecha con el formato esperado.
     */
    public static Date convertirFecha(String pattern, Date fechaFin) {
        try {
            String format = new SimpleDateFormat(pattern, new Locale("es", "ES")).format(fechaFin);
            return convertirFecha(format, pattern);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Indica la diferencia de años entre un dia concreto y la fecha actual
     * Hecho con Calendar
     *
     * @param fecha
     * @return
     */
    public static int calcularAnios(Date fecha) {
        int dia = getDia(fecha);
        int mes = getMes(fecha);
        int anio = getAnio(fecha);
        // Seteamos el dia mes y año
        Calendar inicio = Calendar.getInstance();
        inicio.set(anio, mes - 1, dia);

        // Dia actual
        Calendar actual = Calendar.getInstance();

        // Calcula la diferencia de años
        int diferencia = actual.get(Calendar.YEAR) - inicio.get(Calendar.YEAR);

        // Si la diferencia de años es 0, no hay que restar nada
        // Si el año del dia de la fecha que yo paso es mayor que la actual, resto uno
        if (diferencia != 0 && inicio.get(Calendar.DAY_OF_YEAR) > actual.get(Calendar.DAY_OF_YEAR)) {
            diferencia--;
        }

        return diferencia;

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

    public static File writeByteToFile(byte[] bytes, String nameFile) {
        String FILEPATH = nameFile;
        File file = new File(FILEPATH);

        try {
            file = new File(FILEPATH);
            FileOutputStream fos = new FileOutputStream(file);
            fos.write(bytes);
            fos.close();
        } catch (Exception e) {
            e.printStackTrace();
            file = null;
        }
        return file;
    }

    public static Date sumarDiasFecha(Date fecha, int dias) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(fecha);
        int hoy;
        do {
            cal.add(Calendar.DAY_OF_YEAR, 1);
            hoy = cal.get(Calendar.DAY_OF_WEEK);
            dias--;
        } while (dias > 0);
        return cal.getTime();
    }

    public static Date primerDiaAnio(Date actual) {
        Calendar c = Calendar.getInstance();
        Calendar fechaHoy = Calendar.getInstance();
        fechaHoy.setTime(actual);
        c.set(Calendar.YEAR, fechaHoy.get(Calendar.YEAR));
        c.set(Calendar.DAY_OF_YEAR, 1);
        return c.getTime();
    }

    public static Date convertirStringToDate(String fecha, String formato) {
        try {
            SimpleDateFormat format = new SimpleDateFormat(formato);
            return format.parse(fecha);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Date obtenerElPrimerDiaDelMes(int mes, int anio) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.YEAR, anio);
        calendar.set(Calendar.MONTH, mes - 1);
        calendar.set(Calendar.DAY_OF_MONTH, 1);
        return calendar.getTime();
    }

    public static Date obtenerElUltimoDiaDelMes(int mes, int anio) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(anio, mes - 1, 1);
        calendar.add(Calendar.MONTH, 1);
        calendar.add(Calendar.DATE, -1);
        return calendar.getTime();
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
        return mesString.toUpperCase();
    }

    public static BigDecimal parseBigDecimal(String s) {
        try {
            if (s == null) {
                return null;
            }
            return new BigDecimal(s);
        } catch (Exception e) {
            return BigDecimal.ZERO;
        }
    }

    public static String[] sepeararNombres(String nombreCompletos) {
        try {
            if (nombreCompletos == null) return null;
            String nombreCompleto = (nombreCompletos).trim().toUpperCase();
            String[] palabras = nombreCompleto.split(" ");
            StringBuilder apellidos = new StringBuilder();
            StringBuilder nombres = new StringBuilder();

            Set<String> palabrasIgnorar = new HashSet<>(Arrays.asList("DE", "DEL", "LA", "LAS", "LOS", "EL"));
            int apellidosEncontrados = 0;
            for (String palabra : palabras) {
                if (!palabrasIgnorar.contains(palabra)) {
                    if (apellidosEncontrados < 2) {
                        if (apellidos.length() > 0) apellidos.append(" ");
                        apellidos.append(palabra);
                        apellidosEncontrados++;
                    } else {
                        if (nombres.length() > 0) nombres.append(" ");
                        nombres.append(palabra);
                    }
                } else {
                    if (apellidosEncontrados < 2) {
                        if (apellidos.length() > 0) apellidos.append(" ");
                        apellidos.append(palabra);
                    } else {
                        if (nombres.length() > 0) nombres.append(" ");
                        nombres.append(palabra);
                    }
                }
            }
            return new String[]{nombres.toString(), apellidos.toString()};
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public static <T> List<T> convertirJsonALista(String json, Class<T> clazz) throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        objectMapper.setDateFormat(dateFormat);
        return objectMapper.readValue(json, objectMapper.getTypeFactory().constructCollectionType(List.class, clazz));
    }

    public static String secuenciaAleatoria(Integer longitud) {
        Random aleatorio = new Random(System.currentTimeMillis());
        int rangoCodigo = 999999999;
        return String.valueOf(aleatorio.nextInt(rangoCodigo));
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

    public static Date sumarDias(Date fecha, int dias) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(fecha);
        calendar.add(Calendar.DAY_OF_YEAR, dias);
        return calendar.getTime();
    }

    public static Object cloneJs(Object object, Class classDestino, List<String> ignoreFields) {
        try {
            if (classDestino == null) {
                classDestino = object.getClass();
            }
            String json = Utils.toJson(object, Arrays.asList("declaredAttributes", "declaringType"), null);
            return toObjectFromJson(json, classDestino);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Transformar json a objeto.", e);
        }
        return null;
    }

    public static String claveCatastral(CatPredio catPredio) {
        return "";
    }

    public static String claveCatastralMz(CatPredio catPredio) {
        return "";
    }

    public static String getPredialantMz(CatPredio catPredio) {
        return "";
    }
}
