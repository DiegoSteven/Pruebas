package com.modulo.catastro.session;

import com.modulo.catastro.config.AppCache;
import com.modulo.catastro.services.RestEjb;
import com.modulo.catastro.utils.SisVars;
import com.modulo.catastro.utils.Utils;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.springframework.http.*;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;
import java.util.Base64;
import java.util.logging.Level;
import java.util.logging.Logger;

@Named("applicationVars")
@ApplicationScoped
public class ApplicationVars {

    @Inject
    private AppCache cache;

    private byte[] logoHeader;
    private byte[] logoFooter;
    private byte[] logoOrigami;
    private byte[] logoLogin;
    private static final byte[] BLANK_PNG = Base64.getDecoder().decode(
            "iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR4nGNgYAAAAAMAASsJTYQAAAAASUVORK5CYII="
    );


    private Object methodGETwithouAuth(String url, Class resultClazz) {
        try {
            System.out.println("applicationVars url: " + url);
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

    @PostConstruct
    public void init() {
        // Carga temprana y cache; si falla, queda imagen en blanco válida
        logoHeader = loadOrBlank("logoHeader.png");
        logoFooter = loadOrBlank("logoFooter.png");
        logoOrigami = loadOrBlank("logoOrigami.png");
        logoLogin = loadOrBlank("logoLogin.png");
    }

    public byte[] getLogoHeader() {
        if (logoHeader == null) {
            logoHeader = loadOrBlank("logoHeader.png");
        }
        return logoHeader;
    }

    public byte[] getLogoFooter() {
        if (logoFooter == null) {
            logoFooter = loadOrBlank("logoFooter.png");
        }
        return logoFooter;
    }

    public byte[] getLogoOrigami() {
        if (logoOrigami == null) {
            logoOrigami = loadOrBlank("logoOrigami.png");
        }
        return logoOrigami;
    }

    public byte[] getLogoLogin() {
        if (logoLogin == null) {
            logoLogin = loadOrBlank("logoLogin.png");
        }
        return logoLogin;
    }

    // Helper: intenta descargar; si falla, devuelve PNG transparente
    private byte[] loadOrBlank(String fileName) {
        try {
            return cache.getOrLoad("LOGO_APP", fileName, () -> {
                String url = SisVars.wsMedia + "resource/image/" +
                        Utils.encodeBase64(SisVars.rutaRepositorioVentanilla + fileName);
                byte[] imageData = (byte[]) methodGETwithouAuth(url, byte[].class);
                return imageData == null ? BLANK_PNG : imageData;
            }, Duration.ofDays(30));
        } catch (Exception e) {
            return cache.getOrLoad("LOGO_APP", fileName, () -> {
                return BLANK_PNG;
            }, Duration.ofDays(30));

        }
    }


}
