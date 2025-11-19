/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.modulo.catastro.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.*;
import com.modulo.catastro.models.GuardarModel;
import com.modulo.catastro.models.RespuestaWs;
import com.modulo.catastro.models.session.Token;
import com.modulo.catastro.services.interfaces.RestService;
import com.modulo.catastro.session.UserSession;
import com.modulo.catastro.utils.JsonDateDeserializer;
import com.modulo.catastro.utils.SisVars;
import com.modulo.catastro.utils.Utils;
import jakarta.ejb.Singleton;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.faces.context.ExternalContext;
import jakarta.inject.Inject;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpSession;
import org.apache.hc.client5.http.classic.HttpClient;
import org.apache.hc.client5.http.classic.methods.HttpPost;
import org.apache.hc.client5.http.classic.methods.HttpPut;
import org.apache.hc.client5.http.config.RequestConfig;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClientBuilder;
import org.apache.hc.client5.http.impl.io.PoolingHttpClientConnectionManager;
import org.apache.hc.core5.http.ContentType;
import org.apache.hc.core5.http.io.entity.ByteArrayEntity;
import org.apache.hc.core5.http.io.entity.StringEntity;
import org.apache.hc.core5.util.Timeout;
import org.springframework.http.*;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.*;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;


@Singleton(name = "ejbCatastro")
@ApplicationScoped
public class RestEjb implements RestService, Serializable {
    private static final long serialVersionUID = 1L;

    @Inject
    private UserSession us;
    protected Gson gson;
    protected GsonBuilder builder;

    private static final DateTimeFormatter FMT_LDT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private static final DateTimeFormatter FMT_LD = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter FMT_LT = DateTimeFormatter.ofPattern("HH:mm:ss");


    protected RestTemplate createOptimizedRestTemplate() {
        PoolingHttpClientConnectionManager connectionManager =
                new PoolingHttpClientConnectionManager();
        connectionManager.setMaxTotal(100);
        connectionManager.setDefaultMaxPerRoute(20);

        RequestConfig requestConfig = RequestConfig.custom()
                .setConnectTimeout(Timeout.ofSeconds(20))
                .setResponseTimeout(Timeout.ofSeconds(120))
                .setConnectionRequestTimeout(Timeout.ofSeconds(20))
                .build();

        HttpClient httpClient = HttpClientBuilder.create()
                .setConnectionManager(connectionManager)
                .setDefaultRequestConfig(requestConfig)
                .build();

        HttpComponentsClientHttpRequestFactory factory =
                new HttpComponentsClientHttpRequestFactory(httpClient);

        return new RestTemplate(factory);
    }

    public RestEjb() {
        builder = new GsonBuilder()
                .setDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz")
                .registerTypeAdapter(Date.class, new JsonDateDeserializer())
                .disableHtmlEscaping();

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

        gson = builder.create();
    }

    private HttpHeaders setHttpHeaders() {
        return Utils.setHttpHeaders(us);
    }

    @Override
    public Object methodGET(String url, Class resultClazz) {
        try {
            System.out.println("url: " + url);
            RestTemplate restTemplate = createOptimizedRestTemplate();
            restTemplate.getMessageConverters().add(0, new MappingJackson2HttpMessageConverter(mapperDate()));
            HttpHeaders headers = setHttpHeaders();
            URI uri = new URI(url);
            HttpEntity<String> entity = new HttpEntity<>(headers);
            ResponseEntity<Object> response = restTemplate.exchange(uri, HttpMethod.GET, entity, resultClazz);
            if (response != null) {
                return response.getBody();
            }
            return null;
        } catch (URISyntaxException | RestClientException e) {
            System.out.println(e);
        } catch (Exception ex) {
            System.out.println("Error " + ex.getMessage());
        }
        return null;
    }


    @Override
    public Object methodPOST(Object data, String url, Class resultClass) {
        System.out.println("url: " + url);
        System.out.println("gson.toJson(data): " + gson.toJson(data));
        try {
            RestTemplate restTemplate = createOptimizedRestTemplate();
            restTemplate.getMessageConverters().add(0, new MappingJackson2HttpMessageConverter(mapperDate()));
            HttpHeaders headers = setHttpHeaders();
            URI uri = new URI(url);
            HttpEntity<Object> entity = new HttpEntity<>(data, headers);
            ResponseEntity<Object> response = restTemplate.exchange(uri, HttpMethod.POST, entity, resultClass);
            if (response != null) {
                return response.getBody();
            }
            return null;
        } catch (URISyntaxException | RestClientException e) {
            if (!url.startsWith(SisVars.wsLogs)) {
                Logger.getLogger(RestEjb.class.getName()).log(Level.SEVERE, "{0}", e);
            }
        } catch (Exception ex) {
            System.out.println("Error " + ex.getMessage());
        }
        return null;
    }

    @Override
    public List methodListPOST(List data, String url, Class resultClass) {
        System.out.println("url: " + url);
        try {
            RestTemplate restTemplate = createOptimizedRestTemplate();
            restTemplate.getMessageConverters().add(0, new MappingJackson2HttpMessageConverter(mapperDate()));
            HttpHeaders headers = setHttpHeaders();
            URI uri = new URI(url);
            HttpEntity<Object> entity = new HttpEntity<>(data, headers);
            ResponseEntity<Object[]> response = restTemplate.exchange(uri, HttpMethod.POST, entity, resultClass);
            if (response != null) {
                return Arrays.asList(response.getBody());
            } else {
                return null;
            }
        } catch (URISyntaxException | RestClientException e) {
            if (!url.startsWith(SisVars.wsLogs)) {
                Logger.getLogger(RestEjb.class.getName()).log(Level.SEVERE, "{0}", e);
            }
        } catch (Exception ex) {
            System.out.println("Error " + ex.getMessage());
        }
        return null;
    }

    @Override
    public List methodListPOST(Object data, String url, Class resultClass) {
        String jsData = gson.toJson(data);
        System.out.println("url: " + url + " gson.toJson data " + jsData);
        try {
            RestTemplate restTemplate = new RestTemplate();
            restTemplate.getMessageConverters().add(0, new MappingJackson2HttpMessageConverter(mapperDate()));
            HttpHeaders headers = setHttpHeaders();
            URI uri = new URI(url);
            HttpEntity<Object> entity = new HttpEntity<>(data, headers);
            ResponseEntity<Object[]> response = restTemplate.exchange(uri, HttpMethod.POST, entity, resultClass);
            if (response != null) {
                if (response.getBody() != null) {
                    return Arrays.asList(response.getBody());
                } else {
                    return null;
                }
            } else {
                return null;
            }
        } catch (URISyntaxException | RestClientException e) {
            if (!url.startsWith(SisVars.wsLogs)) {
                Logger.getLogger(RestEjb.class.getName()).log(Level.SEVERE, "{0}", e);
            }
        } catch (Exception ex) {
            Logger.getLogger(RestEjb.class.getName()).log(Level.SEVERE, ex.getMessage(), ex);
        }
        return null;
    }

    @Override
    public Object methodPUT(Object data, String url, Class resultClass) {
        System.out.println("url: " + url);
        try {
            RestTemplate restTemplate = new RestTemplate();
            restTemplate.getMessageConverters().add(0, new MappingJackson2HttpMessageConverter(mapperDate()));
            HttpHeaders headers = setHttpHeaders();
            URI uri = new URI(url);
            HttpEntity<Object> entity = new HttpEntity<>(data, headers);
            ResponseEntity<Object> response = restTemplate.exchange(uri, HttpMethod.PUT, entity, resultClass);
            if (response != null) {
                return response.getBody();
            }
            return null;
        } catch (URISyntaxException | RestClientException e) {
            if (!url.startsWith(SisVars.wsLogs)) {
                Logger.getLogger(RestEjb.class.getName()).log(Level.SEVERE, "{0}", e);
            }
        } catch (Exception ex) {
            System.out.println("Error " + ex.getMessage());
        }
        return null;
    }

    @Override
    public List methodListPUT(List data, String url, Class resultClass) {
        System.out.println("url: " + url);
        try {
            RestTemplate restTemplate = new RestTemplate();
            HttpHeaders headers = setHttpHeaders();
            URI uri = new URI(url);
            HttpEntity<Object> entity = new HttpEntity<>(data, headers);
            ResponseEntity<Object[]> response = restTemplate.exchange(uri, HttpMethod.PUT, entity, resultClass);
            if (response != null) {
                return Arrays.asList(response.getBody());
            } else {
                return null;
            }
        } catch (URISyntaxException | RestClientException e) {
            if (!url.startsWith(SisVars.wsLogs)) {
                Logger.getLogger(RestEjb.class.getName()).log(Level.SEVERE, "{0}", e);
            }
        } catch (Exception ex) {
            System.out.println("Error " + ex.getMessage());
        }
        return null;
    }

    @Override
    public Object methodPOST(String url, Class resultClass) {
        System.out.println("url: " + url);
        try {
            RestTemplate restTemplate = new RestTemplate();
            restTemplate.getMessageConverters().add(0, new MappingJackson2HttpMessageConverter(mapperDate()));
            HttpHeaders headers = new HttpHeaders();
            headers.set("Authorization", "Bearer " + us.getToken());
            headers.set("user", us.getNameUser());
            return setHeader(url, resultClass, restTemplate, headers);
        } catch (URISyntaxException | RestClientException e) {
            if (!url.startsWith(SisVars.wsLogs)) {
                Logger.getLogger(RestEjb.class.getName()).log(Level.SEVERE, "{0}", e);
            }
        } catch (Exception ex) {
            System.out.println("Error " + ex.getMessage());
        }
        return null;
    }

    @Override
    public List methodListPOST(String url, Class resultClass) {
        System.out.println("url: " + url);
        try {
            RestTemplate restTemplate = new RestTemplate();
            restTemplate.getMessageConverters().add(0, new MappingJackson2HttpMessageConverter(mapperDate()));
            HttpHeaders headers = setHttpHeaders();
            URI uri = new URI(url);
            HttpEntity<String> entity = new HttpEntity<>(headers);
            ResponseEntity<Object[]> response = restTemplate.exchange(uri, HttpMethod.POST, entity, resultClass);
            if (response != null) {
                return Arrays.asList(response.getBody());
            } else {
                return null;
            }
        } catch (HttpServerErrorException.InternalServerError i) {
            System.out.println("Error interno en el bakend " + i.getResponseBodyAsString());
        } catch (URISyntaxException | RestClientException e) {
            if (!url.startsWith(SisVars.wsLogs)) {
                Logger.getLogger(RestEjb.class.getName()).log(Level.SEVERE, "{0}", e);
            }
        } catch (Exception ex) {
            System.out.println("Error " + ex.getMessage());
        }
        return null;
    }

    @Override
    public Token autenticate(String user, String pass) {

        CloseableHttpClient httpClient = HttpClientBuilder.create().build();
        HttpPost httpPost = getHttpPost("/autenticar", user, pass);

        try {
            org.apache.hc.core5.http.HttpEntity httpEntity = httpClient.execute(httpPost).getEntity();
            if (httpEntity != null) {
                StringBuilder sb;
                try (BufferedReader in = new BufferedReader(new InputStreamReader(httpEntity.getContent(), "UTF-8"))) {
                    String inputLine;
                    sb = new StringBuilder();
                    while ((inputLine = in.readLine()) != null) {
                        sb.append(inputLine);
                    }
                }
                try {
                    Token t = gson.fromJson(sb.toString(), Token.class);
                    return t;
                } catch (JsonSyntaxException e) {
                    Logger.getLogger(RestEjb.class.getName()).log(Level.SEVERE, null, e);
                    return null;
                }
            } else {
                return null;
            }
        } catch (Exception ex) {
            System.out.println("Error " + ex.getMessage());
        }
        return null;
    }

    @Override
    public Token autenticateActiveDirectory(String user, String pass) {
        CloseableHttpClient httpClient = HttpClientBuilder.create().build();
        HttpPost httpPost = getHttpPost("/autenticarAD", user, pass);

        try {
            org.apache.hc.core5.http.HttpEntity httpEntity = httpClient.execute(httpPost).getEntity();
            if (httpEntity != null) {
                StringBuilder sb;
                try (BufferedReader in = new BufferedReader(new InputStreamReader(httpEntity.getContent(), "UTF-8"))) {
                    String inputLine;
                    sb = new StringBuilder();
                    while ((inputLine = in.readLine()) != null) {
                        sb.append(inputLine);
                    }
                }
                try {
                    Token t = gson.fromJson(sb.toString(), Token.class);
                    return t;
                } catch (JsonSyntaxException e) {
                    Logger.getLogger(RestEjb.class.getName()).log(Level.SEVERE, null, e);
                    return null;
                }
            } else {
                return null;
            }
        } catch (Exception ex) {
            System.out.println("Error " + ex.getMessage());
        }
        return null;
    }

    private HttpPost getHttpPost(String x, String user, String pass) {
        HttpPost httpPost = new HttpPost(SisVars.wsZull + x);
        httpPost.setEntity(new StringEntity("{\"username\" : \"" + user + "\", \"password\" : \"" + pass + "\" }", Charset.forName("UTF-8")));
        httpPost.setHeader("Content-type", "application/json; charset=utf-8");
        httpPost.setHeader("user", user);
        httpPost.setHeader("ip", us.getIpClient());
        httpPost.setHeader("mac", us.getMacClient());
        httpPost.setHeader("os", us.getOsClient());
        return httpPost;
    }

    @Override
    public Object methodPOSTwithouAuth(Object data, String url, Class resultClass) {
        System.out.println("url: " + url);
        try {
            RestTemplate restTemplate = new RestTemplate();
            restTemplate.getMessageConverters().add(0, new MappingJackson2HttpMessageConverter(mapperDate()));
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            URI uri = new URI(url);
            HttpEntity<Object> entity = new HttpEntity<>(data, headers);
            ResponseEntity<Object> response = restTemplate.exchange(uri, HttpMethod.POST, entity, resultClass);
            if (response != null) {
                return response.getBody();
            }
            return null;
        } catch (ResourceAccessException ce) {
            System.out.println(ce.getMessage());
            return null;
        } catch (URISyntaxException ex) {
            Logger.getLogger(RestEjb.class.getName()).log(Level.SEVERE, null, ex);
        } catch (Exception ex) {
            System.out.println("Error " + ex.getMessage());
        }
        return null;
    }

    @Override
    public Object methodPOSTwithouAuth(String url, Class resultClass) {
        System.out.println("url: " + url);
        try {
            RestTemplate restTemplate = new RestTemplate();
            restTemplate.getMessageConverters().add(0, new MappingJackson2HttpMessageConverter(mapperDate()));
            HttpHeaders headers = new HttpHeaders();
            return setHeader(url, resultClass, restTemplate, headers);
        } catch (URISyntaxException | RestClientException e) {
            if (!url.startsWith(SisVars.wsLogs)) {
                Logger.getLogger(RestEjb.class.getName()).log(Level.SEVERE, "{0}", e);
            }
        } catch (Exception ex) {
            System.out.println("Error " + ex.getMessage());
        }
        return null;
    }

    private Object setHeader(String url, Class resultClass, RestTemplate restTemplate, HttpHeaders headers) throws URISyntaxException {
        headers.set("ip", us.getIpClient());
        headers.set("mac", us.getMacClient());
        headers.set("os", us.getOsClient());
        headers.setContentType(MediaType.APPLICATION_JSON);
        URI uri = new URI(url);
        HttpEntity<String> entity = new HttpEntity<>(headers);
        ResponseEntity<Object> response = restTemplate.exchange(uri, HttpMethod.POST, entity, resultClass);
        if (response != null) {
            return response.getBody();
        }
        return null;
    }

    @Override
    public Object methodGETwithouAuth(String url, Class resultClazz) {
        try {
            System.out.println("url: " + url);
            //RestTemplate restTemplate = new RestTemplate(IrisUtil.getClientHttpRequestFactory(null, null));
            RestTemplate restTemplate = new RestTemplate();
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            URI uri = new URI(url);
            HttpEntity<String> entity = new HttpEntity<>(headers);
            ResponseEntity<Object> response = restTemplate.exchange(uri, HttpMethod.GET, entity, resultClazz);
            if (response != null) {
                return response.getBody();
            }
            return null;
        } catch (URISyntaxException | RestClientException e) {
            if (!url.startsWith(SisVars.wsLogs)) {
                Logger.getLogger(RestEjb.class.getName()).log(Level.SEVERE, "{0}", e);
            }
        } catch (Exception ex) {
            System.out.println("Error " + ex.getMessage());
        }
        return null;
    }

    @Override
    public Object methodPUTwithouAuth(Object data, String url, Class resultClass) {
        System.out.println("url: " + url);

        //String auth = "Basic " + Base64.getEncoder().encodeToString(creds.getBytes());
        CloseableHttpClient httpClient = HttpClientBuilder.create().build();
        HttpPut httpPut = new HttpPut(url);
        httpPut.setEntity(new ByteArrayEntity(gson.toJson(data).getBytes(Charset.defaultCharset()), ContentType.APPLICATION_JSON));
        httpPut.setHeader("Content-type", "application/json; charset=utf-8");
        try {
            org.apache.hc.core5.http.HttpEntity httpEntity = httpClient.execute(httpPut).getEntity();
            if (httpEntity != null) {
                StringBuilder sb;
                try (BufferedReader in = new BufferedReader(new InputStreamReader(httpEntity.getContent()))) {
                    String inputLine;
                    sb = new StringBuilder();
                    while ((inputLine = in.readLine()) != null) {
                        sb.append(inputLine);
                    }
                }
                return gson.fromJson(sb.toString(), resultClass);
            } else {
                return null;
            }
        } catch (Exception ex) {
            if (!url.startsWith(SisVars.wsLogs)) {
                Logger.getLogger(RestEjb.class.getName()).log(Level.SEVERE, "{0}", ex);
            }
        }
        return null;
    }

    @Override
    public Object methodUploadFile(Object data, Object indice, String formato, String filename, byte[] file, String url, Class resultClass) {
        String nombreArchivo = filename;
        try {
            nombreArchivo = new String(filename.getBytes(Charset.defaultCharset()), "UTF-8");
        } catch (UnsupportedEncodingException ex) {
            Logger.getLogger(RestEjb.class.getName()).log(Level.SEVERE, null, ex);
            nombreArchivo = filename;
        }
        //nombreArchivo = StringUtils.stripAccents(nombreArchivo);
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        headers.add("Accept", MediaType.APPLICATION_JSON_VALUE);
        headers.set("Authorization", "Bearer " + us.getToken());
        headers.set("user", us.getNameUser());
        headers.set("ip", us.getIpClient());
        headers.set("mac", us.getMacClient());
        headers.set("os", us.getOsClient());
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);

        // This nested HttpEntiy is important to create the correct
        MultiValueMap<String, String> fileMap = new LinkedMultiValueMap<>();
        ContentDisposition contentDisposition = ContentDisposition.builder("form-data").name("document").filename(nombreArchivo).build();
        fileMap.add(HttpHeaders.CONTENT_DISPOSITION, contentDisposition.toString());
        HttpEntity<byte[]> fileEntity = new HttpEntity<>(file, fileMap);

        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
        body.add("document", fileEntity);
        body.add("usuario", gson.toJson(data));
        body.add("formato", formato);
        body.add("indexacion", gson.toJson(indice));

        HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(body, headers);
        try {
            ResponseEntity<Object> response = restTemplate.exchange(url, HttpMethod.POST, requestEntity, resultClass);
            if (response != null) {
                return response.getBody();
            }
            return null;
        } catch (HttpClientErrorException e) {
            if (!url.startsWith(SisVars.wsLogs)) {
                Logger.getLogger(RestEjb.class.getName()).log(Level.SEVERE, "{0}", e);
            }
        } catch (Exception ex) {
            System.out.println("Error " + ex.getMessage());
        }
        return null;
    }

//    @Override
//    public Object methodPOSTJs(String data, String url, Class resultClass) {
//        System.out.println("url: " + url);
//        System.out.println("gson.toJson(data): " + data);
//        try {
//            RestTemplate restTemplate = new RestTemplate();
//            restTemplate.getMessageConverters().add(0, new MappingJackson2HttpMessageConverter(mapperDate()));
//            HttpHeaders headers = new HttpHeaders();
//            if (us != null) {
//                headers.set("Authorization", "Bearer " + us.getToken()); 
//                headers.set("user", us.getNameUser()); 
//                headers.set("ip", us.getIpClient()); 
//                headers.set("mac", us.getMacClient()); 
//                headers.set("os", us.getOsClient()); 
//            }
//            headers.setContentType(MediaType.APPLICATION_JSON);
//            URI uri = new URI(url);
//            HttpEntity<String> entity = new HttpEntity<>(data, headers);
//            ResponseEntity<Object> response = restTemplate.exchange(uri, HttpMethod.POST, entity, resultClass);
//            if (response != null) {
//                return response.getBody();
//            }
//            return null;
//        } catch (HttpClientErrorException.Unauthorized e) {
//            System.out.println("No tiene autorizacion " + e.getMessage());
//            return null;
//        } catch (URISyntaxException | RestClientException e) {
//            if (!url.startsWith(SisVars.wsLogs)) {
//                Logger.getLogger(EmovEjb.class.getName()).log(Level.SEVERE, "{0}", e);
//            }
//        } catch (Exception ex) {
//            System.out.println("Error " + ex.getMessage());
//        }
//        return null;
//    }

    public ObjectMapper mapperDate() {
        return Utils.mapperDate();
    }

    @Override
    public Token autenticateToken(Cookie appKey) {
        try {
            CloseableHttpClient httpClient = HttpClientBuilder.create().build();
            HttpPost httpPost = new HttpPost(SisVars.wsZull + "/validarToken");
            httpPost.setEntity(new StringEntity("{\"token\" : \"" + appKey.getValue() + "\" }", ContentType.parse("UTF-8")));
            httpPost.setHeader("Content-type", "application/json; charset=utf-8");
            httpPost.setHeader("ip", us.getIpClient());
            httpPost.setHeader("mac", us.getMacClient());
            httpPost.setHeader("os", us.getOsClient());

            try {
                org.apache.hc.core5.http.HttpEntity httpEntity = httpClient.execute(httpPost).getEntity();
                if (httpEntity != null) {
                    StringBuilder sb;
                    try (BufferedReader in = new BufferedReader(new InputStreamReader(httpEntity.getContent(), "UTF-8"))) {
                        String inputLine;
                        sb = new StringBuilder();
                        while ((inputLine = in.readLine()) != null) {
                            sb.append(inputLine);
                        }
                    }
                    try {
                        Token t = gson.fromJson(sb.toString(), Token.class);
                        return t;
                    } catch (JsonSyntaxException e) {
                        Logger.getLogger(RestEjb.class.getName()).log(Level.SEVERE, null, e);
                        return null;
                    }
                } else {
                    return null;
                }
            } catch (HttpServerErrorException.InternalServerError ex) {
                System.out.println("Error " + ex.getMessage());
                return null;
            } catch (Exception ex) {
                Logger.getLogger(RestEjb.class.getName()).log(Level.SEVERE, "{0}", ex);
            }
        } catch (Exception ex) {
            Logger.getLogger(RestEjb.class.getName()).log(Level.SEVERE, "{0}", ex);
        }
        return null;
    }
//
//    @Override
//    public Object methodDelete(Object data, String url, Class resultClass) {
//        System.out.println("url: " + url);
//        System.out.println("gson.toJson(data): " + gson.toJson(data));
//        try {
//            RestTemplate restTemplate = new RestTemplate();
//            restTemplate.getMessageConverters().add(0, new MappingJackson2HttpMessageConverter(mapperDate()));
//            HttpHeaders headers = new HttpHeaders();
//            headers.set("Authorization", "Bearer " + us.getToken()); 
//            headers.set("user", us.getNameUser()); 
//            headers.set("ip", us.getIpClient()); 
//            headers.set("mac", us.getMacClient()); 
//            headers.set("os", us.getOsClient()); 
//            headers.setContentType(MediaType.APPLICATION_JSON);
//            URI uri = new URI(url);
//            //HttpEntity<String> entity = new HttpEntity<>(gson.toJson(data), headers);
//            HttpEntity<Object> entity = new HttpEntity<>(data, headers);
//            ResponseEntity<Object> response = restTemplate.exchange(uri, HttpMethod.DELETE, entity, resultClass);
//            if (response != null) {
//                return response.getBody();
//            }
//            return null;
//        } catch (URISyntaxException | RestClientException e) {
//            if (!url.startsWith(SisVars.wsLogs)) {
//                Logger.getLogger(EmovEjb.class.getName()).log(Level.SEVERE, "{0}", e);
//            }
//        } catch (Exception ex) {
//            System.out.println("Error " + ex.getMessage());
//        }
//        return null;
//    }

    public Object methodPOST(Object data, String url, Class resultClass, ExternalContext ec) {
        System.out.println("url: " + url);
        try {

            HttpSession session = (HttpSession) ec.getSession(false);

            RestTemplate restTemplate = new RestTemplate();
            restTemplate.getMessageConverters().add(0, new MappingJackson2HttpMessageConverter(mapperDate()));
            HttpHeaders headers = new HttpHeaders();
            if (session != null) {
                String token = (String) session.getAttribute("token");
                String username = (String) session.getAttribute("username");
                System.out.println("Username: " + username + " Token: " + token);
                if (token != null) {
                    headers.set("Authorization", "Bearer " + token);
                } else {
                    headers.set("Authorization", "Bearer " + us.getToken());
                }
                if (username != null) {
                    headers.set("user", username);
                } else {
                    headers.set("user", us.getNameUser());
                }
            } else {
                headers.set("Authorization", "Bearer " + us.getToken());
                headers.set("user", us.getNameUser());
            }
            headers.setContentType(MediaType.APPLICATION_JSON_UTF8);

            URI uri = new URI(url);

            return getObject(data, resultClass, restTemplate, headers, uri);
        } catch (HttpServerErrorException.InternalServerError ex) {
            System.out.println("Error " + ex.getMessage());
            return null;
        } catch (URISyntaxException | RestClientException e) {
            if (!url.startsWith(SisVars.wsLogs)) {
                Logger.getLogger(RestEjb.class.getName()).log(Level.SEVERE, "{0}", e);
            }
        } catch (Exception ex) {
            System.out.println("Error " + ex.getMessage());
        }
        return null;
    }

    private Object getObject(Object data, Class resultClass, RestTemplate restTemplate, HttpHeaders headers, URI uri) {
        try {
            HttpEntity<Object> entity = new HttpEntity<>(data, headers);
            ResponseEntity<Object> response = restTemplate.exchange(uri, HttpMethod.POST, entity, resultClass);
            if (response != null) {
                return response.getBody();
            }
        } catch (HttpServerErrorException.InternalServerError ex) {
            System.out.println("Error " + ex.getMessage());
            return null;
        }
        return null;
    }

    @Override
    public RespuestaWs guardarEntity(GuardarModel md) {
        try {
            return (RespuestaWs) methodPOST(md, SisVars.wsRecaudacion + "busquedas/save/entiti", RespuestaWs.class);
        } catch (Exception e) {
            e.printStackTrace();
            return new RespuestaWs(Boolean.TRUE, e.getMessage());
        }
    }

    @Override
    public List methodListGET(String url, Class resultClazz) {
        try {
            System.out.println("url: " + url);
            RestTemplate restTemplate = new RestTemplate();
            restTemplate.getMessageConverters().add(0, new MappingJackson2HttpMessageConverter(mapperDate()));
            HttpHeaders headers = new HttpHeaders();
            headers.set("Authorization", "Bearer " + us.getToken()); //accessToken can be the secret key you generate.
            headers.set("user", us.getName()); //username
            headers.set("ip", us.getIpClient()); //ipclient
            headers.set("mac", us.getMacClient()); //macclient
            headers.set("os", us.getOsClient()); //oscliente
            headers.setContentType(MediaType.APPLICATION_JSON_UTF8);
            URI uri = new URI(url);
            HttpEntity<String> entity = new HttpEntity<>(headers);
            ResponseEntity<Object[]> response = restTemplate.exchange(uri, HttpMethod.GET, entity, resultClazz);
            if (response != null) {
                return Arrays.asList(response.getBody());
            } else {
                return null;
            }
        } catch (HttpServerErrorException.InternalServerError ex) {
            System.out.println("Error " + ex.getMessage());
            return null;
        } catch (URISyntaxException | RestClientException e) {
            if (!url.startsWith(SisVars.wsLogs)) {
                Logger.getLogger(RestEjb.class.getName()).log(Level.SEVERE, "{0}", e);
            }
        } catch (Exception ex) {
            System.out.println("Error " + ex.getMessage());
        }
        return null;
    }

}
