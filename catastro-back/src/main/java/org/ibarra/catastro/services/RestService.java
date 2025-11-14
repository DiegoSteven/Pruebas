package org.ibarra.catastro.services;

import org.apache.commons.codec.binary.Base64;
import org.ibarra.catastro.config.AppProps;
import org.ibarra.catastro.dto.RespuestaWs;
import org.ibarra.catastro.dto.documental.ArchivoDocs;
import org.ibarra.catastro.dto.documental.ArchivoIndexDto;
import org.ibarra.catastro.dto.documental.UsuarioDocs;
import org.ibarra.catastro.util.Utils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.*;

import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * The type Rest service.
 */
@Service
public class RestService {
    private static final Logger logger = Logger.getLogger(RestService.class.getName());

    @Autowired
    private AppProps appProps;

    @Autowired
    private RestTemplate restTemplate;

    /**
     * Rest post object.
     *
     * @param url         the url
     * @param token       the token
     * @param object      the object
     * @param resultClazz the result clazz
     * @return the object
     */
    public Object restPOST(String url, String token, Object object, Class resultClazz) {
        try {
            logger.info(url);
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            if (token != null) {
                headers.setBearerAuth(token);
            }
            HttpEntity<Object> requestEntity = new HttpEntity<>(object, headers);
            ResponseEntity<Object> response = restTemplate.exchange(url, HttpMethod.POST, requestEntity, resultClazz);
            return response.getBody();
        } catch (HttpMessageNotReadableException e) {
            System.out.println("Executando metodo Post Url: " + url /*+ " Data: " + object*/);
            System.out.println("Error " + e.getMessage());
        } catch (ResourceAccessException e) {
            System.out.println("Tiempo de respuesta Excedido " + url + " data: " + object);
        } catch (Exception e) {
            logger.log(Level.SEVERE, "restPOST url: " + url + " data: " + object, e);
        }
        return null;
    }

    public ResponseEntity<Object> restEntityPOST(String url, String token, Object object, Class resultClazz) {
        ResponseEntity<Object> response = null;
        try {
            logger.info(url);
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            if (token != null) {
                headers.setBearerAuth(token.replace("Bearer ", ""));
            }
            HttpEntity<Object> requestEntity = new HttpEntity<>(object, headers);
            response = restTemplate.exchange(url, HttpMethod.POST, requestEntity, resultClazz);
        } catch (HttpMessageNotReadableException e) {
            System.out.println("Executando metodo Post Url: " + url /*+ " Data: " + object*/);
            System.out.println("Error " + e.getMessage());
        } catch (ResourceAccessException e) {
            System.out.println("Tiempo de respuesta Excedido " + url + " data: " + object);
        } catch (Exception e) {
            logger.log(Level.SEVERE, "restPOST url: " + url + " data: " + object, e);
        }
        return response;
    }

    public Object restPOST(String url, Object object, Class resultClazz) {
        return restPOST(url, null, object, resultClazz);
    }

    public <T> T restGET(String url, Class resultClazz) {
        return restGET(url, null, resultClazz);
    }


    public <T> T restGET(String url, String token, Class resultClazz) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            if (token != null) {
                headers.setBearerAuth(token);
            }
            HttpEntity<Object> requestEntity = new HttpEntity<>(headers);
            ResponseEntity<T> response = restTemplate.exchange(url, HttpMethod.GET, requestEntity, resultClazz);
            if (response.hasBody()) {
                return response.getBody();
            } else {
                return null;
            }
        } catch (HttpServerErrorException.InternalServerError e) {
            System.out.println("Tiempo de respuesta Excedido " + url + " data: " + e.getMessage());
            return null;
        } catch (Exception e) {
            logger.log(Level.SEVERE, "restPOST {" + url + "}", e);
            return null;
        }
    }


    public List methodListGET(String url, String token, Class resultClazz) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);


            if (token != null) {
                headers.setBearerAuth(token);
            }

            HttpEntity<String> entity = new HttpEntity<>(headers);
            ResponseEntity<Object[]> response = restTemplate.exchange(url, HttpMethod.GET, entity, resultClazz);
            if (response != null) {
                if (response.getBody() == null) {
                    return null;
                } else {
                    return Arrays.asList(response.getBody());
                }
            } else {
                return null;
            }
        } catch (Exception e) {
            logger.log(Level.SEVERE, "restPOST {" + url + "}", e);
            return null;
        }
    }

    public Object methodPostBasicAuth(Object data, String url, String user, String pass, Class resultClass) {

        try {
            logger.info(url);
            byte[] bytesEncoded = Base64.encodeBase64((user + ":" + pass).getBytes());
            RestTemplate restTemplate = new RestTemplate();
            //restTemplate.getMessageConverters().add(0, new MappingJackson2HttpMessageConverter(mapperDate()));
            HttpHeaders headers = new HttpHeaders();
            headers.set("Authorization", "Basic " + new String(bytesEncoded));
            headers.setContentType(MediaType.APPLICATION_JSON_UTF8);
            URI uri = new URI(url);
            try {
                HttpEntity<Object> entity;
                if (data != null) {
                    entity = new HttpEntity<>(data, headers);
                } else {
                    entity = new HttpEntity<>(headers);
                }

                ResponseEntity<Object> response = restTemplate.exchange(uri, HttpMethod.POST, entity, resultClass);
                if (response != null) {
                    if (response.getBody() == null) {
                        return null;
                    }
                    if (resultClass.isArray()) {
                        Object[] array = (Object[]) response.getBody();
                        return Arrays.asList(array);
                    } else {
                        return response.getBody();
                    }
                }
            } catch (ResourceAccessException e) {
                System.out.println("ResourceAccessException " + e.getMessage() + " " + data);
                return null;
            } catch (HttpServerErrorException.InternalServerError ex) {
                System.out.println("InternalServerError " + ex.getMessage() + " " + data);
                return null;
            }
        } catch (HttpServerErrorException.InternalServerError ex) {
            System.out.println("InternalServerError " + ex.getMessage() + " " + data);
            return null;
        } catch (URISyntaxException | RestClientException e) {
            System.out.println("URISyntaxException " + e.getMessage() + " " + data);
            e.printStackTrace();
        } catch (Exception ex) {
            System.out.println("Exception " + ex.getMessage() + " " + data);
        }
        return null;
    }

    public List restPOSTList(String url, String token, Object object, Class resultClazz) {
        try {
            //logger.info(url);
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            if (token != null) {
                headers.setBearerAuth(token);
            }
            HttpEntity<Object> requestEntity = new HttpEntity<>(object, headers);
            ResponseEntity<Object[]> response = restTemplate.exchange(url, HttpMethod.POST, requestEntity, resultClazz);
            if (response != null) {
                if (response.getBody() == null) {
                    return null;
                } else {
                    return Arrays.asList(response.getBody());
                }
            } else {
                return null;
            }
        } catch (HttpMessageNotReadableException e) {
            System.out.println("Executando metodo Post Url: " + url /*+ " Data: " + object*/);
            System.out.println("Error " + e.getMessage());
        } catch (ResourceAccessException e) {
            System.out.println("Tiempo de respuesta Excedido " + url + " data: " + object);
        } catch (Exception e) {
            logger.log(Level.SEVERE, "restPOST url: " + url + " data: " + object, e);
        }
        return null;
    }

    public List restListPOST(String url, String token, Object object, Class resultClazz) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            if (token != null) {
                headers.setBearerAuth(token);
            }
            HttpEntity<Object> requestEntity = new HttpEntity<>(object, headers);
            ResponseEntity<Object[]> response = restTemplate.exchange(url, HttpMethod.POST, requestEntity, resultClazz);
            if (response != null) {
                if (response.getBody() == null) {
                    return null;
                } else {
                    return Arrays.asList(response.getBody());
                }
            }
        } catch (RestClientException e) {
            logger.log(Level.SEVERE, "restPOST", e);
        }
        return null;
    }

    public ArchivoDocs guardarArchivo(UsuarioDocs usuario, String contentType, String nameFile, byte[] content, ArchivoIndexDto archivoIndex) {
        String nombreArchivo;
        nombreArchivo = new String(nameFile.getBytes(Charset.defaultCharset()), StandardCharsets.UTF_8);
        HttpHeaders headers = new HttpHeaders();
        headers.add("Accept", MediaType.APPLICATION_JSON_VALUE);
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);

        MultiValueMap<String, String> fileMap = new LinkedMultiValueMap<>();
        ContentDisposition contentDisposition = ContentDisposition.builder("form-data").name("document").filename(nombreArchivo).build();
        fileMap.add(HttpHeaders.CONTENT_DISPOSITION, contentDisposition.toString());
        HttpEntity<byte[]> fileEntity = new HttpEntity<>(content, fileMap);

        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
        body.add("document", fileEntity);
        body.add("usuario", Utils.gsonTransform(usuario));
        body.add("formato", contentType);
        body.add("indexacion", Utils.gsonTransform(archivoIndex));

        HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(body, headers);
        try {
            ResponseEntity<ArchivoDocs> response = restTemplate.exchange(appProps.getUrlDocumental() + "archivo/cargarDocumento", HttpMethod.POST, requestEntity, ArchivoDocs.class);
            if (response != null) {
                return response.getBody();
            }
            return null;
        } catch (HttpClientErrorException e) {
            logger.log(Level.SEVERE, "guardarArchivo", e);
        }
        return null;
    }


    public String secuenciaCodigo(String codigo, Integer anio) {
        RespuestaWs secuencia = (RespuestaWs) restPOST(appProps.getUrlAdministrativo() + "configuraciones/secuencia/generar/codigo/" + codigo + "/periodo/" + anio, null, RespuestaWs.class);
        if (secuencia != null && secuencia.getEstado()) {
            if (Utils.isNotEmptyString(secuencia.getMensaje())) {
                return secuencia.getMensaje();
            } else {
                return Utils.secuenciaAleatoria(15); //se agrega para cuando administrativo se reinicie entonces generar una secuencia random
            }
        } else {
            return Utils.secuenciaAleatoria(15); //se agrega para cuando administrativo se reinicie entonces generar una secuencia random
        }
    }

    public String secuencia(String codigo) {
        RespuestaWs secuencia = (RespuestaWs) restPOST(appProps.getUrlAdministrativo() + "configuraciones/secuencia/generarSecuencia", null, new RespuestaWs(codigo), RespuestaWs.class);
        if (secuencia != null && secuencia.getEstado()) {
            if (Utils.isNotEmptyString(secuencia.getMensaje())) {
                return secuencia.getMensaje();
            } else {
                return Utils.secuenciaAleatoria(10);
            }
        } else {
            return Utils.secuenciaAleatoria(10);
        }
    }
}
