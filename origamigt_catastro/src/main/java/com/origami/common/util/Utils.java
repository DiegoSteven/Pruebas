package com.origami.common.util;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.*;
import com.lowagie.text.pdf.PdfReader;
import com.lowagie.text.pdf.RandomAccessFileOrArray;
import com.origami.app.config.SisVars;
import com.origami.catastro.extras.procesos.ventanilla.models.ReporteFormato;
import com.origami.censocat.restful.JsonUtils;
import com.origami.sgm.entities.*;
import jakarta.faces.context.FacesContext;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.commons.text.RandomStringGenerator;
import org.apache.http.HttpResponse;
import org.apache.http.auth.AuthScope;
import org.apache.http.auth.UsernamePasswordCredentials;
import org.apache.http.client.CredentialsProvider;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.BasicCredentialsProvider;
import org.apache.http.impl.client.HttpClientBuilder;
import org.jboss.marshalling.cloner.ClonerConfiguration;
import org.jboss.marshalling.cloner.ObjectCloner;
import org.jboss.marshalling.cloner.ObjectClonerFactory;
import org.jboss.marshalling.cloner.ObjectCloners;
import org.primefaces.PrimeFaces;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.text.Normalizer;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.List;
import java.util.concurrent.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @author User
 */
public class Utils {

    private static final int[] PATTERN = {2, 1, 2, 1, 2, 1, 2, 1, 2};
    private static final int[] CASO_9 = {4, 3, 2, 7, 6, 5, 4, 3, 2};
    private static final int[] CASO_6 = {3, 2, 7, 6, 5, 4, 3, 2};
    private static final String NUMERIC_REGEX = "^[0-9]+$";
    private static final String DECIMAL_REGEX = "^[+]?\\d+([.]\\d+)?$";
    private static final String EMAIL_REGEX = "^[\\w-]+(\\.[\\w-]+)*@[\\w-]+(\\.[\\w-]+)*(\\.[A-Za-z]{1,})$";
    private static String[] nombreMunicipio = null;

    //public static final String ilustreMunicipio = "ILUSTRE MUNICIPALIDAD CANTON LOMAS DE SARGENTILLO";

    /**
     * @param inNumber
     * @return
     */
    public static BigDecimal bigdecimalTo2Decimals(BigDecimal inNumber) {
        String temp = inNumber.toString();
        BigDecimal outNumber;
        int indice = temp.indexOf('.');
        if (((inNumber.toString().length() - 1) - indice) > 2) {
            String tempNew = temp.substring(0, indice + 3);
            outNumber = new BigDecimal(tempNew);
            if (((temp.length()) - (indice + 1)) >= 3) {
                if (Integer.parseInt(temp.substring(tempNew.length(), tempNew.length() + 1)) >= 5) {
                    outNumber = outNumber.add(new BigDecimal("0.01"));
                }
            }
        } else {
            outNumber = inNumber;
        }
        return outNumber;
    }

    /**
     * @param correos
     * @return
     */
    public static List<String> separadorComas(String correos) {
        List<String> correosResulList = new ArrayList<>();
        String temp = correos;
        int indice = temp.indexOf(',');
        if (indice > 0) {
            do {
                String correo1 = temp.substring(0, indice);
                correosResulList.add(correo1);
                String correoRestante = temp.substring(indice + 1, temp.length());
                temp = correoRestante;
                indice = temp.indexOf(',');

            } while (indice > 0);
            correosResulList.add(temp);
        } else {
            correosResulList.add(correos);
        }
        return correosResulList;
    }

    /**
     * @param val
     * @param nuevo
     * @return
     */
    public static Boolean isRepetido(Collection<String> val, Object nuevo) {
        boolean i = false;
        for (String x : val) {
            if (x.equals(nuevo)) {
                i = true;
                return i;
            }
        }
        return i;
    }

    /**
     * @param email
     * @return
     */
    public static synchronized boolean validarEmailConExpresion(String email) {
        return validatePattern(EMAIL_REGEX, email);
    }

    /**
     * @param fechaActual
     * @param fechaIngreso
     * @return
     */
    public static Long restarFechas(Date fechaActual, Date fechaIngreso) {
        Calendar cal1 = Calendar.getInstance();
        Calendar cal2 = Calendar.getInstance();
        cal1.setTime(fechaActual);
        cal2.setTime(fechaIngreso);
        long milis1 = cal1.getTimeInMillis();
        long milis2 = cal2.getTimeInMillis();
        long diff = milis2 - milis1;
        long diffDays = diff / (24 * 60 * 60 * 1000);
        long diffHour = diff / (60 * 60 * 1000);
        diffHour = diffHour - (diffDays * 24);
        if (diffHour > 0) {
            diffDays++;
        }
        return diffDays;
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

    /**
     * @param valor
     * @return
     */
    public static synchronized boolean validateNumberPattern(final String valor) {
        return validatePattern(NUMERIC_REGEX, valor);
    }

    /**
     * @param valor
     * @return
     */
    public static synchronized boolean validateDecimalPattern(final String valor) {
        return validatePattern(DECIMAL_REGEX, valor);
    }

    /**
     * @param patron
     * @param valor
     * @return
     */
    public static synchronized boolean validatePattern(final String patron, final String valor) {
        final Pattern patter = Pattern.compile(patron);
        final Matcher matcher = patter.matcher(valor);
        return matcher.matches();
    }

    /**
     * @param is
     * @param ruta
     * @param nombreArchivo
     * @param tipoArchivo
     * @return
     * @throws IOException
     */
    public static Archivo crearDocumentoArchivo(InputStream is, String ruta, String nombreArchivo, String tipoArchivo) throws IOException {
        File file = new File(ruta);
        try (OutputStream out = new FileOutputStream(file)) {
            byte buf[] = new byte[1024];
            int len;
            while ((len = is.read(buf)) > 0) {
                out.write(buf, 0, len);
            }
            is.close();
        }
        Archivo documento = new Archivo();
        documento.setNombre(nombreArchivo);
        documento.setTipo(tipoArchivo);
        documento.setRuta(ruta);
        return documento;
    }

    /**
     * @param fecha
     * @param dias
     * @return
     */
    public static Date sumarRestarDiasFecha(Date fecha, int dias) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(fecha);
        calendar.add(Calendar.DAY_OF_YEAR, dias);
        return calendar.getTime();
    }

    /**
     * @param cadena
     * @return
     * @throws UnsupportedEncodingException
     */
    public static String pasarUtf(String cadena) throws UnsupportedEncodingException {
        if (cadena != null) {
            byte[] bytes = cadena.getBytes("ISO-8859-1");
            cadena = new String(bytes, "UTF-8");
        }
        return cadena;
    }

    /**
     * @return
     */
    public static String randomNumericString() {
        int i = (int) (Math.random() * 100000);
        return String.valueOf(i);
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

    /**
     * @param formatValue
     * @param value
     * @return
     */
    public static Integer getDateValues(String formatValue, Date value) {
        Integer res = 0;
        SimpleDateFormat f = new SimpleDateFormat("dd/MM/yyyy");
        f.format(value);
        switch (formatValue.toUpperCase()) {
            case "Y":
                res = f.getCalendar().get(Calendar.YEAR);
                break;
            case "M":
                res = f.getCalendar().get(Calendar.MONTH);
                break;
            case "D":
                res = f.getCalendar().get(Calendar.DAY_OF_MONTH);
                break;
        }
        return res;
    }

    /**
     * @param cadena
     * @param longitud
     * @return
     */
    public static String completarCadenaConCeros(String cadena, Integer longitud) {
        if (cadena == null) {
            return null;
        }
        if (cadena.length() > longitud) {
            return cadena;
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

    /**
     * @param fechames
     * @return
     */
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

    /**
     * @param cadena
     * @return
     */
    public static String quitarSaltos(String cadena) {
        return cadena.replace("\r", "").replace("\n", "");
    }

    /**
     * @param bytes
     * @return
     */
    public static int getNumberOfPagesDocumento(byte[] bytes) {
        int ret = -2;
        try {
            RandomAccessFileOrArray pdfFile = new RandomAccessFileOrArray(bytes);
            PdfReader reader = new PdfReader(pdfFile, new byte[0]);
            ret = reader.getNumberOfPages();
            reader.close();
        } catch (IOException ex) {
            Logger.getLogger(Utils.class.getName()).log(Level.SEVERE, null, ex);
        }
        return ret;
    }

    /**
     * @param cad
     * @return
     */
    public static boolean isDecimal(String cad) {
        try {
            Double.parseDouble(cad);
        } catch (NumberFormatException nfe) {
            return false;
        }
        return true;
    }

    /**
     * @param l
     * @return
     */
    public static boolean isEmpty(List<?> l) {
        return l == null || l.isEmpty();
    }

    /**
     * @param l
     * @return
     */
    public static boolean isEmpty(Collection l) {
        return l == null || l.isEmpty();
    }

    /**
     * @param l
     * @return
     */
    public static boolean isNotEmpty(List<?> l) {
        return !Utils.isEmpty(l);
    }

    /**
     * @param l
     * @return
     */
    public static boolean isNotEmpty(Collection l) {
        return !Utils.isEmpty(l);
    }

    /**
     * @param l
     * @return
     */
    public static boolean isEmptyString(String l) {
        return l == null || l.isEmpty();
    }

    /**
     * @param l
     * @return
     */
    public static boolean isNotEmptyString(String l) {
        return !Utils.isEmptyString(l);
    }

    /**
     * Si el String es nulo returna vacio, caso contrario el mismo valor.
     *
     * @param nombres
     * @return
     */
    public static String isEmpty(String nombres) {
        if (nombres == null || nombres.trim().isEmpty()) {
            return "";
        }
        return nombres;
    }

    /**
     * Verifica que el valor numerico no sea nulo <code>value</code> y retorna
     * el mismo valor de <code>value</code> caso contrario retorna -1.
     *
     * @param <T>
     * @param value Valor a verificar.
     * @return si el valor de <code>value</code> es nulo retorna -1 caso
     * contrario el valor de <code>value</code>
     */
    public static <T> T isNull(T value) {
        if (value == null || value.toString().trim().length() < 0) {
            return (T) new BigInteger("-1");
        }
        return (T) value;
    }

    /**
     * Verifica si <code>value</code> es nulo y retorna <code>true</code>, caso
     * contrario retorna <code>false</code>.
     *
     * @param value Tipo de Dato Númerico de cualquier tipo primitivo o objecto.
     * @return True si el null caso contrario false.
     */
    public static Boolean isNumberNull(Number value) {
        if (value == null || value.longValue() < 0L) {
            return true;
        }
        return false;
    }

    /**
     * @param <T>
     * @param values
     * @param idx
     * @return
     */
    public static <T> T get(final List<T> values, int idx) {
        if (values.size() > idx) {
            return values.get(idx);
        }
        return null;
    }

    /**
     * @param <T>
     * @param values
     * @param idx
     * @return
     */
    public static <T> T get(final Collection<T> values, int idx) {
        if (values.size() > idx) {
            List<T> result = new ArrayList<>(values);
            return result.get(idx);
        }
        return null;
    }

    /**
     * @param <T>
     * @param values
     * @param obj
     * @return
     */
    public static <T> T get(final Collection<T> values, Object obj) {
        try {
            List<T> result = new ArrayList<>(values);
            int idx = result.indexOf(obj);
            return result.get(idx);
        } catch (Exception e) {
            System.out.println(e);
        }
        return null;
    }

    /**
     * Le da formato a la fecha con el pattern que se le pasa como parametro
     *
     * @param pattern  Formato que se desea obtener.
     * @param fechaFin Fecha a dar formato.
     * @return Fecha con el formato esperado.
     */
    public static String dateFormatPattern(String pattern, Date fechaFin) {
        if (pattern == null) {
            pattern = "yyyy-MM-dd";
        }
        if (fechaFin == null) {
            return null;
        }
        SimpleDateFormat sdf = new SimpleDateFormat(pattern);
        return sdf.format(fechaFin);
    }

    /**
     * @param format
     * @param fecha
     * @return
     */
    public static String dateFormatPattern(SimpleDateFormat format, Date fecha) {
        return format.format(fecha);
    }

    /**
     * @param nom
     * @return
     */
    public static boolean isNum(String nom) {
        try {
            Long.parseLong(nom);
        } catch (Exception ex) {
            return false;
        }
        return true;
    }

    /**
     * @return
     */
    public static Long idTemp() {
        return new Random(System.currentTimeMillis()).nextLong();
    }

    /**
     * @param fechaIngreso
     * @return
     */
    public static Integer getAnio(Date fechaIngreso) {
        if (fechaIngreso == null) {
            return null;
        }
        Calendar c = Calendar.getInstance();
        c.setTime(fechaIngreso);
        return c.get(Calendar.YEAR);
    }

    /**
     * @param fechaIngreso
     * @return
     */
    public static Integer getMes(Date fechaIngreso) {
        Calendar c = Calendar.getInstance();
        c.setTime(fechaIngreso);
        return c.get(Calendar.MONTH) + 1;
    }

    /**
     * @param fechaIngreso
     * @return
     */
    public static Integer getDia(Date fechaIngreso) {
        Calendar c = Calendar.getInstance();
        c.setTime(fechaIngreso);
        return c.get(Calendar.DAY_OF_MONTH);
    }

    /**
     * @param anio
     * @return
     */
    public static Date getPrimerDiaDelAnio(Integer anio) {
        Calendar fecha = Calendar.getInstance();
        fecha.set(anio, Calendar.JANUARY, 1, 0, 0, 0);
        return fecha.getTime();
    }

    /**
     * @param map
     * @return
     */
    public static HashMap sortByValues(HashMap map) {
        List list = new LinkedList(map.entrySet());
        Collections.sort(list, new Comparator() {
            @Override
            public int compare(Object o1, Object o2) {
                return ((Comparable) ((Map.Entry) (o1)).getValue())
                        .compareTo(((Map.Entry) (o2)).getValue());
            }
        });
        HashMap sortedHashMap = new LinkedHashMap();
        for (Iterator it = list.iterator(); it.hasNext(); ) {
            Map.Entry entry = (Map.Entry) it.next();
            sortedHashMap.put(entry.getKey(), entry.getValue());
        }
        return sortedHashMap;
    }

    /**
     * @param stringAEncriptar
     * @return
     */
    public static String encriptaEnMD5(String stringAEncriptar) {
        return DigestUtils.md5Hex(stringAEncriptar);
    }

    /**
     * @param dato
     * @return
     */
    public static String encriptSHAHex(String dato) {
        return DigestUtils.sha512Hex(dato);
    }

    /**
     * @param dato
     * @return
     */
    public static String encriptRAS(String dato) {
        try {
            Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            SecretKeySpec secretKey = new SecretKeySpec(dato.getBytes(), "RSA/ECB/PKCS1Padding");
            cipher.init(Cipher.ENCRYPT_MODE, secretKey);
            return DigestUtils.sha512Hex(dato);
        } catch (NoSuchAlgorithmException | NoSuchPaddingException | InvalidKeyException ex) {
            Logger.getLogger(Utils.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    /**
     * @param x
     * @return
     */
    public static int boolean2int(Boolean x) {
        if (x) {
            return 1;
        } else {
            return 0;
        }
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

    /**
     * Encode base64
     *
     * @param text
     * @return
     */
    public static String encode(String text) {
        try {
            return new String(Base64.encodeBase64(text.getBytes()));
        } catch (Exception e) {
        }
        return null;
    }

    /**
     * Decode base64
     *
     * @param text
     * @return
     */
    public static String decode(String text) {
        try {
            return new String(Base64.decodeBase64(text.getBytes()));
        } catch (Exception e) {
        }
        return null;
    }

    /**
     * @return
     */
    public static String getRandomUUID() {
        return UUID.randomUUID().toString();
    }

    /**
     * @return
     */
    public static String getMunicipio() {
        nombreMunicipio = SisVars.NOMBREMUNICIPIO.split("GOBIERNO AUTÓNOMO DESCENTRALIZADO MUNICIPAL DEL ");
        return nombreMunicipio[1].toString();
    }

    /**
     * @param asList
     * @return
     */
    public static List getList(List asList) {
        if (asList == null) {
            return new ArrayList<>();
        } else {
            return asList;
        }
    }

    /**
     * @param valor
     * @return
     */
    public static String retornarVacio(Object valor) {
        if (valor == null) {
            return "vacio";
        }
        if (valor.toString().isEmpty()) {
            return "vacio";
        }
        return valor.toString();
    }

    /**
     * @param subReporte
     * @return
     */
    public static String cargarUrlReporte(String subReporte) {
        if (subReporte == null) {
            return null;
        }
        try {
            String temp = subReporte.substring(subReporte.indexOf(SisVars.REPORTES), subReporte.length());
            temp = temp.replace("//", "/");
            temp = temp.replace("\\", "/");
            if (temp.endsWith("jasper")) {
                URL resource = Utils.class.getResource(temp);
                if (resource != null) {
                    registrarUrlReportes(resource);
                    return resource.getFile();
                } else {
                    System.out.println("No se hallo recurso: " + temp);
                    return null;
                }
            } else {
                if (temp.endsWith("//")) {
                    return SisVars.URL_REPORTES + temp.replace("//", "/");
                } else {
                    return SisVars.URL_REPORTES + temp;
                }
            }
        } catch (Exception e) {
            Logger.getLogger(Utils.class.getName()).log(Level.SEVERE, null, e);
        }
        return null;
    }

    /**
     * @param subReporte
     * @return
     */
    public static String cargarUrlImagenes(String subReporte) {
        if (subReporte == null) {
            return null;
        }
        try {// \/css/smb/logo.png
            String temp = null;
            if (subReporte.toLowerCase().endsWith("png") || subReporte.toLowerCase().endsWith("jpg")) {
                subReporte = subReporte.replace("//", "/");
                subReporte = subReporte.replace("\\", "/");
                if (subReporte.contains("/css")) {
                    temp = subReporte.substring(subReporte.indexOf("/css"), subReporte.length());
                } else if (subReporte.contains("/image")) {
                    temp = subReporte.substring(subReporte.indexOf("/image"), subReporte.length());
                } else if (subReporte.contains("/firmas")) {
                    temp = subReporte.substring(subReporte.indexOf("/firmas"), subReporte.length());
                } else if (subReporte.contains("/resources")) {
                    temp = subReporte.substring(subReporte.indexOf("/resources"), subReporte.length());
                } else if (subReporte.contains("/template")) {
                    temp = subReporte.substring(subReporte.indexOf("/template"), subReporte.length());
                }
                URL resource = Utils.class.getResource("/META-INF/resources" + temp);
                if (resource != null) {
                    return "jar:" + resource.getFile();
                } else {
                    System.out.println("No se hallo recurso: " + temp);
                    return null;
                }
            }
        } catch (Exception e) {
            Logger.getLogger(Utils.class.getName()).log(Level.SEVERE, null, e);
        }
        return null;
    }

    /**
     * @param paramt
     */
    public static void reemplazarRutaSubReportes(Map<String, Object> paramt) {
        try {
            registrarUrlReportes1(null);
            for (Map.Entry<String, Object> entry : paramt.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (key.equalsIgnoreCase("SUBREPORT_DIR")) {
                    if (value != null) {
                        paramt.replace(key, Utils.cargarUrlReporte(value.toString()));
                    }
                }
                if (key.equalsIgnoreCase("SUBREPORT_DIR_TITLE")) {
                    if (value != null) {
                        paramt.replace(key, Utils.cargarUrlReporte(value.toString()));
                    }
                }
                if (key.equalsIgnoreCase("SUBREPORT_TITLE")) {
                    if (value != null) {
                        paramt.replace(key, Utils.cargarUrlReporte(value.toString()));
                    }
                }
                if (key.equalsIgnoreCase("LOGO")) {
                    if (value != null) {
                        paramt.replace(key, Utils.cargarUrlImagenes(value.toString()));
                    }
                }
                if (key.equalsIgnoreCase("logo1")) {
                    if (value != null) {
                        paramt.replace(key, Utils.cargarUrlImagenes(value.toString()));
                    }
                }
                if (key.equalsIgnoreCase("LOGO2")) {
                    if (value != null) {
                        paramt.replace(key, Utils.cargarUrlImagenes(value.toString()));
                    }
                }
                if (key.equalsIgnoreCase("LOGO_FOOTER")) {
                    if (value != null) {
                        paramt.replace(key, Utils.cargarUrlImagenes(value.toString()));
                    }
                }
                if (value != null) {
                    if (value.toString().toUpperCase().endsWith(".PNG") || value.toString().toUpperCase().endsWith(".JPG")
                            || value.toString().toUpperCase().endsWith(".JPEG")) {
                        if (value != null) {
                            paramt.replace(key, Utils.cargarUrlImagenes(value.toString()));
                        }
                    }
                }

            }
        } catch (Exception e) {
            Logger.getLogger(Utils.class.getName()).log(Level.SEVERE, null, e);
        }
    }

    /**
     * @param resource
     */
    public static void registrarUrlReportes(URL resource) {
        try {
            if (resource != null) {
                String[] split = resource.getFile().split(SisVars.REPORTES + "/");
                if (split != null) {
                    if (SisVars.URL_REPORTES == null) {
                        SisVars.URL_REPORTES = "jar:" + split[0];
                    }
                }
            }
        } catch (Exception e) {
            Logger.getLogger(Utils.class.getName()).log(Level.SEVERE, null, e);
        }
    }

    /**
     * @param nombre
     */
    public static void registrarUrlReportes1(String nombre) {
        if (nombre == null) {
            registrarUrlReportes(Utils.class.getResource("/" + SisVars.REPORTES + "/titleReporte.jasper"));
        } else {
            registrarUrlReportes(Utils.class.getResource(nombre));
        }
    }

    /**
     * @param c
     * @param index
     * @return
     */
    public static Collection<CatEdificacionPisosDet> removerItemCollecion(Collection c, int index) {
        if (Utils.isEmpty(c)) {
            return null;
        }
        List l = (List) c;
        l.remove(index);
        return l;
    }

    /**
     * @param c
     * @param obj
     * @return
     */
    public static Collection setCollection(Collection c, Object obj) {
        List l = (List) c;
        l.set(l.indexOf(obj), obj);
        return l;
    }

    /**
     * esta incluido el mes de inicio y el mes de fin
     *
     * @param inicio
     * @param fin
     * @return
     */
    public static int getMonthDiff(Date inicio, Date fin) {

        Calendar start = Calendar.getInstance();
        start.setTime(inicio);

        Calendar end = Calendar.getInstance();
        end.setTime(fin);

        Integer difA = end.get(Calendar.YEAR) - start.get(Calendar.YEAR);
        return (difA * 12 + end.get(Calendar.MONTH) - start.get(Calendar.MONTH) + 1);

    }

    /**
     * @param fecha
     * @return
     */
    public static String convertirFechaLetra(Date fecha) {
        String mesLetra = Utils.convertirMesALetra(Utils.getMes(fecha));
        String fechaLetra = Utils.getDia(fecha).toString() + " de "
                + mesLetra.substring(0, 1).toUpperCase() + mesLetra.substring(1)
                + " del " + Utils.getAnio(fecha).toString();
        return fechaLetra;
    }

    /**
     * @param date
     * @param part 0 = dia, 1 = mes, 3 = anio
     * @return
     */
    public static int getPartDate(Date date, int part) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        switch (part) {
            case 1: {
                return calendar.get(Calendar.DAY_OF_MONTH);
            }
            case 2: {
                return calendar.get(Calendar.MONTH) + 1;
            }
            case 3: {
                return calendar.get(Calendar.YEAR);
            }
            default: {
                return 0;
            }
        }
    }

    /**
     * @param a
     * @param b
     * @return
     */
    public static int monthsBetween(Date a, Date b) {
        Calendar cal = Calendar.getInstance();
        if (a.before(b)) {
            cal.setTime(a);
        } else {
            cal.setTime(b);
            b = a;
        }
        int c = 0;
        while (cal.getTime().before(b)) {
            cal.add(Calendar.MONTH, 1);
            c++;
        }
        return c;
    }

    /**
     * Devuelve la fecha en texto ej: 25 de septiembre del 2017
     *
     * @param date
     * @return
     */
    public static String converterDateFormat(Date date) {
        SimpleDateFormat dateInstance = new SimpleDateFormat("d MMMMM yyyy");
        String format = dateInstance.format(date);
        String[] split = format.split(" ");
        return split[0].concat(" de ").concat(split[1].concat(" del ").concat(split[2]));
    }

    /**
     * @param date
     * @param formato
     * @return
     */
    public static String converterDateFormat(Date date, String formato) {
        SimpleDateFormat dateInstance = new SimpleDateFormat(formato);
        String format = dateInstance.format(date);
        return format;
    }

    /**
     * @param user
     * @param pass
     * @return
     */
    public static HttpComponentsClientHttpRequestFactory getClientHttpRequestFactory(String user, String pass) {
        HttpComponentsClientHttpRequestFactory clientHttpRequestFactory = new HttpComponentsClientHttpRequestFactory();
        clientHttpRequestFactory.setHttpClient(httpClient(user, pass));
        return clientHttpRequestFactory;
    }

    /**
     * @param user
     * @param pass
     * @return
     */
    public static HttpClient httpClient(String user, String pass) {
        CredentialsProvider credentialsProvider = new BasicCredentialsProvider();
        credentialsProvider.setCredentials(AuthScope.ANY, new UsernamePasswordCredentials(user, pass));
        HttpClient client1 = HttpClientBuilder.create().setDefaultCredentialsProvider(credentialsProvider).build();
        return client1;
    }

    public static <T> T httpConsumerServiceGet(String url, Class clazz) {
        try {
            RestTemplate restTemplate = new RestTemplate(Utils.getClientHttpRequestFactory(SisVars.SERVICE_USER, SisVars.SERVICE_PASS));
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

    public static List httpConsumerServiceGetList(String url, Class clazz) {
        try {
            RestTemplate restTemplate = new RestTemplate(Utils.getClientHttpRequestFactory(SisVars.SERVICE_USER, SisVars.SERVICE_PASS));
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

    /**
     * @param pageDlg
     * @param params
     */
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

    /**
     * @param pageDlg
     * @param width
     * @param height
     */
    public static void openDialog(String pageDlg, String width, String height) {
        Map<String, Object> options = new HashMap<>();
        options.put("resizable", false);
        options.put("draggable", false);
        options.put("modal", true);
        options.put("width", width);
        options.put("height", height);
        options.put("closable", true);
        options.put("contentWidth", "100%");
        options.put("contentHeight", "100%");
        PrimeFaces.current().dialog().openDynamic(pageDlg, options, null);
    }

    /**
     * @param pageDlg
     * @param width
     * @param height
     * @param params
     */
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

    /**
     * @param urlPage
     * @param params
     * @param height
     */
    public static void openDialog(String urlPage, Map<String, List<String>> params, String height) {
        Map<String, Object> options = new HashMap<>();
        options.put("resizable", false);
        options.put("draggable", false);
        options.put("modal", true);
        options.put("width", "70%");
        options.put("height", height);
        options.put("closable", true);
        options.put("contentWidth", "100%");
        options.put("contentHeight", "100%");
        PrimeFaces.current().dialog().openDynamic(urlPage, options, params);
    }

    /**
     * @param urlPage
     * @param params
     * @param height
     * @param widthPorcentaje
     */
    public static void openDialog(String urlPage, Map<String, List<String>> params, String height, String widthPorcentaje) {
        Map<String, Object> options = new HashMap<>();
        options.put("resizable", false);
        options.put("draggable", false);
        options.put("modal", true);
        options.put("width", widthPorcentaje + "%");
        options.put("height", height);
        options.put("closable", true);
        options.put("contentWidth", "100%");
        options.put("contentHeight", "100%");
        PrimeFaces.current().dialog().openDynamic(urlPage, options, params);
    }

    /**
     * @param str
     * @return
     */
    public static String removeLastChar(String str) {
        return removeLastChars(str, 1);
    }

    /**
     * @param str
     * @param chars
     * @return
     */
    public static String removeLastChars(String str, int chars) {
        return str.substring(0, str.length() - chars);
    }

    /**
     * @param theClass
     * @return
     */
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

    /**
     * TRANSFORMA LA PRIMERA LETRA EN MAYUSCULA
     *
     * @param text Texto a procesar.
     * @return Texto con la primera letra en mayucula y despues de cada _ la
     * pasa a mayucula
     */
    public static String transformUpperCase(String text) {
        if (text == null || text.isEmpty()) {
            return null;
        }
        String[] aux = text.split("_");
        if (aux.length <= 1) {
            return text;
        }
        String result = "";
        int count = 0;
        for (String string : aux) {
            if (count > 0) {
                result += string.substring(0, 1).toUpperCase().concat(string.substring(1));
            } else {
                result = string;
            }
            count++;
        }
        return result;
    }

    /**
     * @param <T>
     * @param source
     * @return
     */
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

    /**
     * @param size
     * @return
     */
    public static String humanReadableByteCountSI(Long size) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    /**
     * @param size
     * @return
     */
    public static String humanReadableByteCountSI(Integer size) {
        return "";
    }

    public static String claveCatastral(CatPredio px) {
        String clv = String.format(SisVars.formatoClaveAct, px.getProvincia(), px.getCanton(), px.getParroquia(),
                px.getZona(), px.getSector(), px.getMz(), px.getSolar(), px.getBloque(), px.getPiso(), px.getUnidad());
        return clv;
    }

    public static String claveCatastralMz(CatPredio px) {
        String clv = String.format(SisVars.formatoClaveMZ, px.getProvincia(), px.getCanton(), px.getParroquia(),
                px.getZona(), px.getSector(), px.getMz());
        return clv;
    }

    public static String getPredialant(CatPredio predio) {
        String clave = String.format(SisVars.formatoClaveAnt,
                predio.getProvincia(), predio.getCanton(), predio.getParroquia(),
                predio.getZona(), predio.getSector(), predio.getMz(), predio.getSolar(),
                predio.getBloque(), predio.getPiso(), predio.getUnidad());

        return clave;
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
        httpPost.setEntity(new StringEntity(gson.toJson(data), "UTF-8"));
        httpPost.setHeader("Content-type", "application/json; charset=utf-8");
        httpPost.setHeader("Authorization", auth);

        ExecutorService executorService = Executors.newSingleThreadExecutor();
        Future<HttpResponse> futureResponse = executorService.submit(() -> httpClient.execute(httpPost));
        try {
            HttpResponse httpResponse = futureResponse.get(30, TimeUnit.SECONDS);
            if (httpResponse != null) {
                StringBuilder sb;
                try (BufferedReader in = new BufferedReader(
                        new InputStreamReader(httpResponse.getEntity().getContent(), "UTF-8"))) {
                    String inputLine;
                    sb = new StringBuilder();
                    while ((inputLine = in.readLine()) != null) {
                        sb.append(inputLine);
                    }
                }
                try {
                    return gson.fromJson(sb.toString(), resultClass);
                } catch (JsonSyntaxException e) {
                    Logger.getLogger(Utils.class.getName()).log(Level.SEVERE, null, e);
                    return sb.toString();
                }
            } else {
                return null;
            }
        } catch (InterruptedException | ExecutionException | TimeoutException | IOException ex) {
            Logger.getLogger(Utils.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    public static BufferedImage resize(BufferedImage img, int newW, int newH) {
        Image tmp = img.getScaledInstance(newW, newH, Image.SCALE_SMOOTH);
        BufferedImage dimg = new BufferedImage(newW, newH, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = dimg.createGraphics();
        g2d.drawImage(tmp, 0, 0, null);
        g2d.dispose();
        return dimg;
    }

    public static String getPathApp() {
        HttpServletRequest req = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
        String url = req.getRequestURL().toString();
        String pathApp = url.substring(0, url.indexOf(SisVars.urlbase)) + SisVars.urlbase;
        return pathApp;
    }

    public static HttpEntity<String> headers(String token) {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + token);
        headers.setContentType(MediaType.APPLICATION_JSON_UTF8);
        HttpEntity<String> entity = new HttpEntity<>(headers);
        return entity;
    }

    public static boolean containsAny(List list, List itemsExists) {
        if (list != null && itemsExists != null) {
            return list.stream().anyMatch((e) -> itemsExists.contains(e));
        }
        return false;
    }

    public static String generarJson(Object predio) {
        if (predio != null) {
            if (predio instanceof CatPredio) {
                predioJs((CatPredio) predio);
            }
        }

        return new JsonUtils().generarJson(predio);
    }

    public static String generarJsonWithoutExpose(Object predio) {
        if (predio != null) {
            if (predio instanceof CatPredio) {
                predioJs((CatPredio) predio);
            }
        }

        return new JsonUtils().generarJsonWithoutExpose(predio);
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

    public static String corregirTextEditor(String value) {
        try {
            return value.replace("<em>", "<i>").replace("</em>", "</i>")
                    .replace("<strong>", "<b>").replace("</strong>", "</b>");
        } catch (Exception e) {
            System.out.println("e " + e.getMessage());
            return null;
        }
    }

    public static String getUrlDownloadFile(String archivo) {
        String[] tipo = archivo.split("\\.");
        String lastOne = tipo[tipo.length - 1];
        String ruta64 = java.util.Base64.getEncoder().encodeToString(archivo.getBytes());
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
            case "zip":
                ruta = SisVars.wsMedia + "resource/zip/" + ruta64;
                break;
            case "jpg":
                ruta = SisVars.wsMedia + "resource/descargarImage/" + ruta64;
                break;
            default:
                ruta = SisVars.wsMedia + "resource/image/" + ruta64;
                break;
        }
        System.out.println("//ruta con 64>>>" + ruta);
        return ruta;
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

    public static String toCamelCase(String nombre) {
        try {
            if (Utils.isEmptyString(nombre)) {
                return "";
            }
            String[] words = nombre.split("[\\W_]+");
            StringBuilder builder = new StringBuilder();
            for (int i = 0; i < words.length; i++) {
                String word = words[i];
                if (i == 0) {
                    word = word.isEmpty() ? word : word.toLowerCase();
                } else {
                    word = word.isEmpty() ? word : Character.toUpperCase(word.charAt(0)) + word.substring(1).toLowerCase();
                }
                builder.append(word);
            }
            return builder.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return nombre;
        }
    }

    public static String getFilterRuta(String ruta) {
//        char[] unidad = ruta.toCharArray();
//        char a = unidad[0];
//        if ((a + "").equals("C") || (a + "").equals("D") || (a + "").equals("F")) {
//            unidad[1] = '_';
//        }
//        ruta = new String(unidad).replace("\\", "-").replace("/", "-");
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

    public static String toJson(Object obj) {
        Map<String, Class> m = new HashMap<>();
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
                    if (field.getAnnotation(JsonIgnore.class) != null) {
                        return true;
                    }
                    return field.getDeclaredType().equals(finalParentClazz);
                }

                @Override
                public boolean shouldSkipClass(Class<?> clazz) {
                    this.clazz = clazz;
                    return false;
                }
            })/*.setPrettyPrinting()*/;
            Gson gson2 = builder.create();
            return gson2.toJson(obj);
        } catch (Exception e) {
            Logger.getLogger(Utils.class.getName()).log(Level.SEVERE, "Generar Json.", e);
        }
        return null;
    }

    public static Object gsonTransformDto(String data, Class clase) {
        GsonBuilder builder = new GsonBuilder().setDateFormat("yyyy-MM-dd HH:mm:ss").disableHtmlEscaping();
        Gson gson = builder.create();
        return gson.fromJson(data, clase);
    }

    public static String codigoVerificacion(Integer longitud) {
        char[][] pairs = {{'a', 'z'}, {'0', '9'}};
        RandomStringGenerator sg = new RandomStringGenerator.Builder().withinRange(pairs).build();
        return sg.generate(longitud);
    }

    public static Boolean isAjaxRequest() {
        FacesContext fc = FacesContext.getCurrentInstance();
        return fc.isPostback();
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

    public static String verificarContenido(String descripcion) {
        Charset utf8 = Charset.forName("UTF-8");
        String Buffer = new String(descripcion.getBytes(), utf8);
        return Buffer;
    }

    public static BigDecimal inicializarDecimal(BigDecimal avaluoPlussolar) {
        if (avaluoPlussolar == null) {
            avaluoPlussolar = BigDecimal.ZERO;
        }
        return avaluoPlussolar;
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

    public static String limpiarNombreArchivo(String nombreArchivoOriginal) {

        // Separar nombre y extensión
        String nombre = nombreArchivoOriginal;
        String extension = "";

        int index = nombreArchivoOriginal.lastIndexOf('.');
        if (index > 0 && index < nombreArchivoOriginal.length() - 1) {
            nombre = nombreArchivoOriginal.substring(0, index);
            extension = nombreArchivoOriginal.substring(index); // incluye el punto
        }

        // Normalizar (quita tildes y caracteres Unicode acentuados)
        nombre = Normalizer.normalize(nombre, Normalizer.Form.NFD);
        nombre = nombre.replaceAll("\\p{InCombiningDiacriticalMarks}+", "");

        // Reemplazar ñ/Ñ
        nombre = nombre.replace("ñ", "n").replace("Ñ", "n");

        // Reemplazar caracteres especiales por "_"
        nombre = nombre.replaceAll("[^a-zA-Z0-9._-]", "_"); // conserva letras, números, puntos, guiones y guiones bajos

        // Quitar múltiples "_" seguidos
        nombre = nombre.replaceAll("_+", "_");

        // Quitar "_" al inicio o al final
        nombre = nombre.replaceAll("^_+", "").replaceAll("_+$", "");

        // Limitar longitud del nombre base
        int maxLength = 100;
        if (nombre.length() > maxLength) {
            nombre = nombre.substring(0, maxLength);
        }

        return nombre + extension;
    }

    public static BigDecimal verificarBigDecimalNull(BigDecimal valor) {
        if (valor == null) {
            valor = BigDecimal.ZERO;
        }
        return valor;
    }

    public static ObjectMapper mapperDate() {
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.setDateFormat(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"));
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

//        objectMapper.registerModule(new JavaTimeModule());
//        objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

        return objectMapper;
    }
}
