/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.origami.common.service;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;
import com.origami.common.models.commons.Token;
import com.origami.common.service.interfaces.RestService;
import com.origami.common.util.JsonDateDeserializer;
import com.origami.app.config.SisVars;
import com.origami.session.UserSession;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpPut;
import org.apache.http.entity.ByteArrayEntity;
import org.apache.http.entity.ContentType;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.HttpClientBuilder;
import org.springframework.http.*;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.*;

import jakarta.ejb.Stateless;
import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;
import jakarta.servlet.http.Cookie;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.concurrent.*;

/**
 * @author anava
 */
@Stateless
@Dependent
public class RestServiceEjb implements RestService {

    @Inject
    private UserSession us;
    protected Gson gson;
    protected GsonBuilder builder;

    public RestServiceEjb() {
        builder = new GsonBuilder().setDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz")
                .registerTypeAdapter(Date.class, new JsonDateDeserializer()).disableHtmlEscaping();
        gson = builder.create();
    }

    @Override
    public Object methodGET(String url, Class resultClazz) {
        try {
            System.out.println("methodGET url: " + url);

            RestTemplate restTemplate = new RestTemplate();
            restTemplate.getMessageConverters().add(0, new MappingJackson2HttpMessageConverter(mapperDate()));
            HttpHeaders headers = new HttpHeaders();
//            headers.set("Authorization", "Bearer " + us.getToken()); //accessToken can be the secret key you generate.
            headers.set("user", us.getName_user()); //username
            headers.set("ip", us.getIpClient()); //ipclient
//            headers.set("mac", us.getMacClient()); //macclient
//            headers.set("os", us.getOsClient()); //oscliente
            headers.setContentType(MediaType.APPLICATION_JSON_UTF8);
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
    public List methodListGET(String url, Class resultClazz) {
        try {
            System.out.println("url: " + url);
            RestTemplate restTemplate = new RestTemplate();
            HttpHeaders headers = new HttpHeaders();
//            headers.set("Authorization", "Bearer " + us.getToken()); //accessToken can be the secret key you generate.
            headers.set("user", us.getName_user()); //username
            headers.set("ip", us.getIpClient()); //ipclient
//            headers.set("mac", us.getMacClient()); //macclient
//            headers.set("os", us.getOsClient()); //oscliente
            headers.setContentType(MediaType.APPLICATION_JSON_UTF8);
            URI uri = new URI(url);
            HttpEntity<String> entity = new HttpEntity<>(headers);
            ResponseEntity<Object[]> response = restTemplate.exchange(uri, HttpMethod.GET, entity, resultClazz);
            if (response != null) {
                return Arrays.asList(response.getBody());
            } else {
                return null;
            }
        } catch (URISyntaxException | RestClientException e) {
            e.printStackTrace();
        } catch (Exception ex) {
            System.out.println("Error " + ex.getMessage());
        }
        return null;
    }

    @Override
    public Object methodPOST(Object data, String url, Class resultClass) {
        System.out.println("url: " + url);
        try {
            ObjectMapper mapper = mapperDate();
            String json = mapper.writeValueAsString(data);
            System.out.println("gson.toJson(data): " + json);
        } catch (Exception ex) {
            System.out.println("JsonSyntaxException methodPOST: " + ex.getMessage());
        }
        try {
            RestTemplate restTemplate = new RestTemplate();
            restTemplate.getMessageConverters().add(0, new MappingJackson2HttpMessageConverter(mapperDate()));
            HttpHeaders headers = new HttpHeaders();
            headers.set("user", us.getName_user()); //username
            headers.set("ip", us.getIpClient()); //ipclient
            headers.setContentType(MediaType.APPLICATION_JSON_UTF8);
            URI uri = new URI(url);
            HttpEntity<Object> entity = new HttpEntity<>(data, headers);
            ResponseEntity<Object> response = restTemplate.exchange(uri, HttpMethod.POST, entity, resultClass);
            if (response != null) {
                return response.getBody();
            }
            return null;
        } catch (URISyntaxException | RestClientException e) {
            e.printStackTrace();
        } catch (Exception ex) {
            System.out.println("Error " + ex.getMessage());
        }
        return null;
    }

    @Override
    public List methodListPOST(List data, String url, Class resultClass) {
        System.out.println("url: " + url);
        try {
            RestTemplate restTemplate = new RestTemplate();
            restTemplate.getMessageConverters().add(0, new MappingJackson2HttpMessageConverter(mapperDate()));
            HttpHeaders headers = new HttpHeaders();
//            headers.set("Authorization", "Bearer " + us.getToken()); //accessToken can be the secret key you generate.
            headers.set("user", us.getName_user()); //username
            headers.set("ip", us.getIpClient()); //ipclient
//            headers.set("mac", us.getMacClient()); //macclient
//            headers.set("os", us.getOsClient()); //oscliente
            headers.setContentType(MediaType.APPLICATION_JSON_UTF8);
            URI uri = new URI(url);
            HttpEntity<Object> entity = new HttpEntity<>(data, headers);
            ResponseEntity<Object[]> response = restTemplate.exchange(uri, HttpMethod.POST, entity, resultClass);
            if (response != null) {
                return Arrays.asList(response.getBody());
            } else {
                return null;
            }
        } catch (URISyntaxException | RestClientException e) {
            e.printStackTrace();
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
            HttpHeaders headers = new HttpHeaders();
//            headers.set("Authorization", "Bearer " + us.getToken()); //accessToken can be the secret key you generate.
            headers.set("user", us.getName_user()); //username
            headers.set("ip", us.getIpClient()); //ipclient
//            headers.set("mac", us.getMacClient()); //macclient
//            headers.set("os", us.getOsClient()); //oscliente
            headers.setContentType(MediaType.APPLICATION_JSON_UTF8);
            URI uri = new URI(url);
            HttpEntity<Object> entity = new HttpEntity<>(data, headers);
            ResponseEntity<Object[]> response = restTemplate.exchange(uri, HttpMethod.POST, entity, resultClass);
            if (response != null) {
                if (response.getBody() != null) {
                    return new ArrayList<>(Arrays.asList(response.getBody()));
                } else {
                    return null;
                }
            } else {
                return null;
            }
        } catch (URISyntaxException | RestClientException e) {
            e.printStackTrace();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
    }

    @Override
    public Object methodPUT(Object data, String url, Class resultClass) {
        System.out.println("url: " + url);
        try {
            RestTemplate restTemplate = new RestTemplate();
            restTemplate.getMessageConverters().add(0, new MappingJackson2HttpMessageConverter(mapperDate()));
            HttpHeaders headers = new HttpHeaders();
//            headers.set("Authorization", "Bearer " + us.getToken()); //accessToken can be the secret key you generate.
            headers.set("user", us.getName_user()); //username
            headers.set("ip", us.getIpClient()); //ipclient
//            headers.set("mac", us.getMacClient()); //macclient
//            headers.set("os", us.getOsClient()); //oscliente
            headers.setContentType(MediaType.APPLICATION_JSON_UTF8);
            URI uri = new URI(url);
            HttpEntity<Object> entity = new HttpEntity<>(data, headers);
            ResponseEntity<Object> response = restTemplate.exchange(uri, HttpMethod.PUT, entity, resultClass);
            if (response != null) {
                return response.getBody();
            }
            return null;
        } catch (URISyntaxException | RestClientException e) {
            e.printStackTrace();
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
            HttpHeaders headers = new HttpHeaders();
//            headers.set("Authorization", "Bearer " + us.getToken()); //accessToken can be the secret key you generate.
            headers.set("user", us.getName_user()); //username
            headers.set("ip", us.getIpClient()); //ipclient
//            headers.set("mac", us.getMacClient()); //macclient
//            headers.set("os", us.getOsClient()); //oscliente
            headers.setContentType(MediaType.APPLICATION_JSON_UTF8);
            URI uri = new URI(url);
            HttpEntity<Object> entity = new HttpEntity<>(data, headers);
            ResponseEntity<Object[]> response = restTemplate.exchange(uri, HttpMethod.PUT, entity, resultClass);
            if (response != null) {
                return Arrays.asList(response.getBody());
            } else {
                return null;
            }
        } catch (URISyntaxException | RestClientException e) {
            e.printStackTrace();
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
//            headers.set("Authorization", "Bearer " + us.getToken()); //accessToken can be the secret key you generate.
            headers.set("user", us.getName_user()); //username
            headers.set("ip", us.getIpClient()); //ipclient
//            headers.set("mac", us.getMacClient()); //macclient
//            headers.set("os", us.getOsClient()); //oscliente
            headers.setContentType(MediaType.APPLICATION_JSON_UTF8);
            URI uri = new URI(url);
            HttpEntity<String> entity = new HttpEntity<>(headers);
            ResponseEntity<Object> response = restTemplate.exchange(uri, HttpMethod.POST, entity, resultClass);
            if (response != null) {
                return response.getBody();
            }
            return null;
        } catch (URISyntaxException | RestClientException e) {
            e.printStackTrace();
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
            HttpHeaders headers = new HttpHeaders();
//            headers.set("Authorization", "Bearer " + us.getToken()); //accessToken can be the secret key you generate.
            headers.set("user", us.getName_user()); //username
            headers.set("ip", us.getIpClient()); //ipclient
//            headers.set("mac", us.getMacClient()); //macclient
//            headers.set("os", us.getOsClient()); //oscliente
            headers.setContentType(MediaType.APPLICATION_JSON_UTF8);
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
            e.printStackTrace();
        } catch (Exception ex) {
            System.out.println("Error " + ex.getMessage());
        }
        return null;
    }

    @Override
    public Token autenticate(String user, String pass) {

        HttpClient httpClient = HttpClientBuilder.create().build();
        HttpPost httpPost = new HttpPost(SisVars.wsZull + "/autenticar");
        httpPost.setEntity(new StringEntity("{\"username\" : \"" + user + "\", \"password\" : \"" + pass + "\" }", "UTF-8"));
        httpPost.setHeader("Content-type", "application/json; charset=utf-8");
        httpPost.setHeader("user", user);//username
        httpPost.setHeader("ip", us.getIpClient()); //ipclient
//        httpPost.setHeader("mac", us.getMacClient());//macclient
//        httpPost.setHeader("os", us.getOsClient());//oscliente

        ExecutorService executorService = Executors.newSingleThreadExecutor();
        Future<HttpResponse> futureResponse = executorService.submit(() -> httpClient.execute(httpPost));
        try {
            HttpResponse httpResponse = futureResponse.get(60, TimeUnit.SECONDS);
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
                    Token t = gson.fromJson(sb.toString(), Token.class);
                    return t;
                } catch (JsonSyntaxException e) {
                    e.printStackTrace();
                    return null;
                }
            } else {
                return null;
            }
        } catch (InterruptedException | ExecutionException | TimeoutException | IOException ex) {
            ex.printStackTrace();
        } catch (Exception ex) {
            System.out.println("Error " + ex.getMessage());
        }
        return null;
    }

    @Override
    public Token autenticateActiveDirectory(String user, String pass) {
        HttpClient httpClient = HttpClientBuilder.create().build();
        HttpPost httpPost = new HttpPost(SisVars.wsZull + "/autenticarAD");
        httpPost.setEntity(new StringEntity("{\"username\" : \"" + user + "\", \"password\" : \"" + pass + "\" }", "UTF-8"));
        httpPost.setHeader("Content-type", "application/json; charset=utf-8");
        httpPost.setHeader("user", user);//username
        httpPost.setHeader("ip", us.getIpClient()); //ipclient
//        httpPost.setHeader("mac", us.getMacClient());//macclient
//        httpPost.setHeader("os", us.getOsClient());//oscliente

        ExecutorService executorService = Executors.newSingleThreadExecutor();
        Future<HttpResponse> futureResponse = executorService.submit(() -> httpClient.execute(httpPost));
        try {
            HttpResponse httpResponse = futureResponse.get(60, TimeUnit.SECONDS);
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
                    Token t = gson.fromJson(sb.toString(), Token.class);
                    return t;
                } catch (JsonSyntaxException e) {
                    e.printStackTrace();
                    return null;
                }
            } else {
                return null;
            }
        } catch (InterruptedException | ExecutionException | TimeoutException | IOException ex) {
            ex.printStackTrace();
        } catch (Exception ex) {
            System.out.println("Error " + ex.getMessage());
        }
        return null;
    }

    @Override
    public Object methodPOSTwithouAuth(Object data, String url, Class resultClass) {
        System.out.println("url: " + url);
        try {
            RestTemplate restTemplate = new RestTemplate();
            restTemplate.getMessageConverters().add(0, new MappingJackson2HttpMessageConverter(mapperDate()));
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON_UTF8);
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
            ex.printStackTrace();
        } catch (Exception ex) {
            System.out.println("Error " + ex.getMessage());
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
            headers.setContentType(MediaType.APPLICATION_JSON_UTF8);
            URI uri = new URI(url);
            HttpEntity<String> entity = new HttpEntity<>(headers);
            //ResponseEntity<Object> response = restTemplate.getForEntity(uri, resultClazz);
            ResponseEntity<Object> response = restTemplate.exchange(uri, HttpMethod.GET, entity, resultClazz);
            if (response != null) {
                return response.getBody();
            }
            return null;
        } catch (URISyntaxException | RestClientException e) {
            e.printStackTrace();
        } catch (Exception ex) {
            System.out.println("Error " + ex.getMessage());
        }
        return null;
    }

    @Override
    public Object methodPUTwithouAuth(Object data, String url, Class resultClass) {
        System.out.println("url: " + url);

        //String auth = "Basic " + Base64.getEncoder().encodeToString(creds.getBytes());
        HttpClient httpClient = HttpClientBuilder.create().build();
        HttpPut httpPut = new HttpPut(url);
        httpPut.setEntity(new ByteArrayEntity(gson.toJson(data).getBytes(Charset.defaultCharset()), ContentType.APPLICATION_JSON));
        httpPut.setHeader("Content-type", "application/json; charset=utf-8");

        ExecutorService executorService = Executors.newSingleThreadExecutor();
        Future<HttpResponse> futureResponse = executorService.submit(() -> httpClient.execute(httpPut));
        try {
            HttpResponse httpResponse = futureResponse.get(60, TimeUnit.SECONDS);
            if (httpResponse != null) {
                StringBuilder sb;
                try (BufferedReader in = new BufferedReader(
                        new InputStreamReader(httpResponse.getEntity().getContent()))) {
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
        } catch (InterruptedException | ExecutionException | TimeoutException | IOException ex) {
            ex.printStackTrace();
        } catch (Exception ex) {
            System.out.println("Error " + ex.getMessage());
        }
        return null;
    }

    @Override
    public Object methodUploadFile(Object data, Object indice, String formato, String filename, byte[] file, String url, Class resultClass) {
        String nombreArchivo = filename;
        try {
            nombreArchivo = new String(filename
                    .getBytes(Charset.defaultCharset()), "UTF-8");
        } catch (UnsupportedEncodingException ex) {
            ex.printStackTrace();
            nombreArchivo = filename;
        }
        //nombreArchivo = StringUtils.stripAccents(nombreArchivo);
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        headers.add("Accept", MediaType.APPLICATION_JSON_VALUE);
//        headers.set("Authorization", "Bearer " + us.getToken());
        headers.set("user", us.getName_user()); //username
        headers.set("ip", us.getIpClient()); //ipclient
//        headers.set("mac", us.getMacClient()); //macclient
//        headers.set("os", us.getOsClient()); //oscliente
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);

        // This nested HttpEntiy is important to create the correct
        // Content-Disposition entry with metadata "name" and "filename"
        MultiValueMap<String, String> fileMap = new LinkedMultiValueMap<>();
        ContentDisposition contentDisposition = ContentDisposition
                .builder("form-data")
                .name("document")
                .filename(nombreArchivo)
                .build();
        fileMap.add(HttpHeaders.CONTENT_DISPOSITION, contentDisposition.toString());
        HttpEntity<byte[]> fileEntity = new HttpEntity<>(file, fileMap);

        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
        body.add("document", fileEntity);
        body.add("usuario", gson.toJson(data));
        body.add("formato", formato);
        body.add("indexacion", gson.toJson(indice));

        HttpEntity<MultiValueMap<String, Object>> requestEntity
                = new HttpEntity<>(body, headers);
        try {
            ResponseEntity<Object> response = restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    requestEntity,
                    resultClass);
            if (response != null) {
                return response.getBody();
            }
            return null;
        } catch (HttpClientErrorException e) {
            e.printStackTrace();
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
            headers.set("ip", us.getIpClient()); //ipclient
            headers.setContentType(MediaType.APPLICATION_JSON_UTF8);
            URI uri = new URI(url);
            HttpEntity<String> entity = new HttpEntity<>(headers);
            ResponseEntity<Object> response = restTemplate.exchange(uri, HttpMethod.POST, entity, resultClass);
            if (response != null) {
                return response.getBody();
            }
            return null;
        } catch (URISyntaxException | RestClientException e) {
            e.printStackTrace();
        } catch (Exception ex) {
            System.out.println("Error " + ex.getMessage());
        }
        return null;
    }

    @Override
    public Object methodPOSTJs(String data, String url, Class resultClass) {
        System.out.println("url: " + url);
        System.out.println("gson.toJson(data): " + data);
        try {
            RestTemplate restTemplate = new RestTemplate();
            restTemplate.getMessageConverters().add(0, new MappingJackson2HttpMessageConverter(mapperDate()));
            HttpHeaders headers = new HttpHeaders();
            if (us != null) {
//                headers.set("Authorization", "Bearer " + us.getToken()); //accessToken can be the secret key you generate.
                headers.set("user", us.getName_user()); //username
                headers.set("ip", us.getIpClient()); //ipclient
//                headers.set("mac", us.getMacClient()); //macclient
//                headers.set("os", us.getOsClient()); //oscliente
            }
            headers.setContentType(MediaType.APPLICATION_JSON_UTF8);
            URI uri = new URI(url);
            HttpEntity<String> entity = new HttpEntity<>(data, headers);
            ResponseEntity<Object> response = restTemplate.exchange(uri, HttpMethod.POST, entity, resultClass);
            if (response != null) {
                return response.getBody();
            }
            return null;
        } catch (HttpClientErrorException.Unauthorized e) {
            System.out.println("No tiene autorizacion " + e.getMessage());
            return null;
        } catch (URISyntaxException | RestClientException e) {
            e.printStackTrace();
        } catch (Exception ex) {
            System.out.println("Error " + ex.getMessage());
        }
        return null;
    }

    public ObjectMapper mapperDate() {
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.setDateFormat(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"));
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        return objectMapper;
    }

    @Override
    public Token autenticateToken(Cookie appKey) {
        try {
            HttpClient httpClient = HttpClientBuilder.create().build();
            HttpPost httpPost = new HttpPost(SisVars.wsZull + "/validarToken");
            httpPost.setEntity(new StringEntity("{\"token\" : \"" + appKey.getValue() + "\" }", "UTF-8"));
            httpPost.setHeader("Content-type", "application/json; charset=utf-8");
            httpPost.setHeader("ip", us.getIpClient()); //ipclient
//            httpPost.setHeader("mac", us.getMacClient());//macclient
//            httpPost.setHeader("os", us.getOsClient());//oscliente

            ExecutorService executorService = Executors.newSingleThreadExecutor();
            Future<HttpResponse> futureResponse = executorService.submit(() -> httpClient.execute(httpPost));
            try {
                HttpResponse httpResponse = futureResponse.get(60, TimeUnit.SECONDS);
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
                        Token t = gson.fromJson(sb.toString(), Token.class);
                        return t;
                    } catch (JsonSyntaxException e) {
                        e.printStackTrace();
                        return null;
                    }
                } else {
                    return null;
                }
            } catch (HttpServerErrorException.InternalServerError ex) {
                System.out.println("Error " + ex.getMessage());
                return null;
            } catch (InterruptedException | ExecutionException | TimeoutException | IOException ex) {
                ex.printStackTrace();
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
    }

    @Override
    public Object methodDelete(Object data, String url, Class resultClass) {
        System.out.println("url: " + url);
        System.out.println("gson.toJson(data): " + gson.toJson(data));
        try {
            RestTemplate restTemplate = new RestTemplate();
            restTemplate.getMessageConverters().add(0, new MappingJackson2HttpMessageConverter(mapperDate()));
            HttpHeaders headers = new HttpHeaders();
//            headers.set("Authorization", "Bearer " + us.getToken()); //accessToken can be the secret key you generate.
            headers.set("user", us.getName_user()); //username
            headers.set("ip", us.getIpClient()); //ipclient
//            headers.set("mac", us.getMacClient()); //macclient
//            headers.set("os", us.getOsClient()); //oscliente
            headers.setContentType(MediaType.APPLICATION_JSON_UTF8);
            URI uri = new URI(url);
            //HttpEntity<String> entity = new HttpEntity<>(gson.toJson(data), headers);
            HttpEntity<Object> entity = new HttpEntity<>(data, headers);
            ResponseEntity<Object> response = restTemplate.exchange(uri, HttpMethod.DELETE, entity, resultClass);
            if (response != null) {
                return response.getBody();
            }
            return null;
        } catch (URISyntaxException | RestClientException e) {
            e.printStackTrace();
        } catch (Exception ex) {
            System.out.println("Error " + ex.getMessage());
        }
        return null;
    }
}
