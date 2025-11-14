package org.ibarra.catastro.config;

import org.ibarra.catastro.dto.Usuario;
import org.ibarra.catastro.entity.configuracion.DiaFestivo;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.List;

@Component
public class AppProps {


    @Value("${spring.profiles.active}")
    private String activeProfile;
    @Value("${app.imagenes}")
    private String imagenes;
    @Value("${app.reportes}")
    private String reportes;
    private final BigDecimal iva = new BigDecimal("15");
    private Usuario tesorero;
    private final String archivos = "C:\\archivos\\comprobantes\\";

    @Value("${app.urlDominio}")
    private String urlDominio;
    @Value("${app.urlDocumental}")
    private String urlDocumental;
    @Value("${app.urlAdministrativo}")
    private String urlAdministrativo;
    private List<DiaFestivo> diaFestivosList;


    public AppProps() {
    }

    public String getUrlDominioCodigoValidacion() {
        return urlDominio + "/#/validarDocumentos?codigo=";
    }

    public String getImagenes() {
        return imagenes;
    }

    public String getReportes() {
        return reportes;
    }

    public String getUrlDominio() {
        return urlDominio;
    }

    public String getUrlDocumental() {
        return urlDocumental;
    }

    public String getActiveProfile() {
        return activeProfile;
    }

    public String getUrlAdministrativo() {
        return urlAdministrativo;
    }

    public BigDecimal getIva() {
        return iva;
    }

    public BigDecimal getIvaPorcentaje() {
        return iva.divide(new BigDecimal(100), MathContext.DECIMAL32)
                .setScale(6, RoundingMode.HALF_UP);
    }

    public List<DiaFestivo> getDiaFestivosList() {
        return diaFestivosList;
    }

    public void setDiaFestivosList(List<DiaFestivo> diaFestivosList) {
        this.diaFestivosList = diaFestivosList;
    }

    public Usuario getTesorero() {
        return tesorero;
    }

    public void setTesorero(Usuario tesorero) {
        this.tesorero = tesorero;
    }

    public String getArchivos() {
        return archivos;
    }
}
