/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.modulo.catastro.config;

import jakarta.servlet.ServletContext;
import org.ocpsoft.rewrite.annotation.RewriteConfiguration;
import org.ocpsoft.rewrite.config.Configuration;
import org.ocpsoft.rewrite.config.ConfigurationBuilder;
import org.ocpsoft.rewrite.servlet.config.HttpConfigurationProvider;
import org.ocpsoft.rewrite.servlet.config.rule.Join;

import java.util.logging.Logger;

/**
 * @author ANGEL NAVARRO
 */
@RewriteConfiguration
public class UrlConfigurationProvider extends HttpConfigurationProvider {

    private static final Logger LOG = Logger.getLogger(UrlConfigurationProvider.class.getName());

    @Override
    public Configuration getConfiguration(ServletContext context) {
        ConfigurationBuilder begin = ConfigurationBuilder.begin();
//        try {
//            List<PubGuiMenu> menus = consultarMenus();
//            if (Utils.isNotEmpty(menus)) {
//                for (PubGuiMenu menu : menus) {
//                    if (menu != null) {
//                        if (menu.getPrettyPattern() != null && menu.getPrettyPattern().trim().length() > 0) {
//                            if (!menu.getPrettyPattern().startsWith("/")) {
//                                menu.setPrettyPattern("/" + menu.getPrettyPattern());
//                            }
//                            if (menu.getUrl() != null && !menu.getUrl().startsWith("/")) {
//                                menu.setUrl("/" + menu.getUrl().trim());
//                            }
//                            if (menu.getUrl() != null && menu.getUrl().trim().length() > 0) {
//                                begin.addRule(Join.path(menu.getPrettyPattern()).to(menu.getUrl()).withInboundCorrection()).withId(menu.getId().toString());
//                            }
//                        }
//                    }
//                }
//            }
//        } catch (Exception e) {
//            LOG.log(Level.SEVERE, "", e);
//        }
        begin.addRule(Join.path("/404").to("404.xhtml"));
        begin.addRule(Join.path("/expired-page").to("expired.xhtml"));
        begin.addRule(Join.path("/page").to("error.xhtml"));
        begin.addRule(Join.path("/general").to("empty.xhtml"));
        begin.addRule(Join.path("/general").to("empty.xhtml"));
        begin.addRule(Join.path("/procesos/bienvenida").to("/pages/bienvenida.xhtml"));
        begin.addRule(Join.path("/iniciarSesion").to("/iniciarSesion.xhtml"));
        return begin;
    }

    @Override
    public int priority() {
        return 100;
    }

//    public List<PubGuiMenu> consultarMenus() {
//        try {
//            RestTemplate restTemplate = new RestTemplate();
//            HttpHeaders headers = new HttpHeaders();
//            headers.setContentType(MediaType.APPLICATION_JSON_UTF8);
//            System.out.println("//MENU FINDALL " + SisVars.ws + "menu/findAll");
//            URI uri = new URI(SisVars.ws + "menu/findAll");
//            HttpEntity<String> entity = new HttpEntity<>(headers);
//            ResponseEntity<PubGuiMenu[]> response = restTemplate.exchange(uri, HttpMethod.POST, entity, PubGuiMenu[].class);
//            //Object[] obj = (Object[]) restTemplate.getForObject(new URI(url), resultClazz);
//            if (response != null) {
//                // System.out.println("consultarMenus");
//                if (response.hasBody()) {
//                    return Arrays.asList(response.getBody());
//                }
//            } else {
//                return null;
//            }
//        } catch (HttpClientErrorException.BadRequest e) {
//            System.out.println("BadRequest " + e.getMessage());
//        } catch (HttpServerErrorException e) {
//            System.out.println("Error " + e.getMessage());
//            return null;
//        } catch (URISyntaxException | RestClientException e) {
//            LOG.log(Level.SEVERE, null, e);
//        }
//        return null;
//    }

}
