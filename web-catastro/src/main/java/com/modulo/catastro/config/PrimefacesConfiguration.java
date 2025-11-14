package com.modulo.catastro.config;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.faces.annotation.FacesConfig;

@FacesConfig
@ApplicationScoped
public class PrimefacesConfiguration {

    public PrimefacesConfiguration() {
        // Puedes inicializar configuraciones o beans personalizados para PrimeFaces si es necesario.
        System.out.println("Configuración de PrimeFaces cargada.");
    }

    public void configurePrimefaces() {
        // Por ejemplo, puedes habilitar la validación de los formularios en PrimeFaces
//        PrimeFacesContext.getCurrentInstance().getApplicationContext().setConfigParameter("primefaces.FONT_AWESOME", "true");

        // Otras configuraciones específicas, como personalización de temas o parámetros adicionales
//        PrimeFacesContext.getCurrentInstance().getApplicationContext().setConfigParameter("primefaces.THEME", "freya-purple-light");
    }


}
