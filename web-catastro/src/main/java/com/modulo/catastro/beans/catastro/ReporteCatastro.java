package com.modulo.catastro.beans.catastro;

import com.modulo.catastro.entities.AclUser;
import com.modulo.catastro.entities.CatParroquia;
import com.modulo.catastro.entities.CatPredio;
import com.modulo.catastro.session.ServletSession;
import com.modulo.catastro.utils.JsfUtil;
import com.modulo.catastro.utils.SisVars;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import jakarta.annotation.PostConstruct;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.IOException;
import java.io.Serializable;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

@Named
@ViewScoped
public class ReporteCatastro implements Serializable {

    private Integer tipoReporte;
    private AclUser user;
    private CatPredio p;
    private Date fecha;
    private Date fecha_hasta;
    private List<AclUser> usuarios;
    private CatParroquia parroquia;
    @Inject
    private ServletSession ss;
    @Inject
    private CatastroServices catastroServices;

    @PostConstruct
    public void init() {
        if (!JsfUtil.isAjaxRequest()){

            p = new CatPredio();
            fecha = new Date();
            fecha_hasta = new Date();
            try{
                usuarios = catastroServices.getUserActivos();
            } catch (Exception e) {
                e.printStackTrace();
            }
            parroquia = new CatParroquia();

        }
    }


    /**
     * @param excel
     * @throws IOException
     * @throws SQLException
     */
    public void generarReportePredios(Boolean excel) throws IOException, SQLException {
        if (p != null) {
            ss.borrarDatos();
            ss.instanciarParametros();
            ss.setTieneDatasource(Boolean.TRUE);
            String path = FacesContext.getCurrentInstance().getExternalContext().getRealPath("/");
            List<Short> codParroquiaList = new ArrayList<>();
            if (parroquia == null) {
                for (CatParroquia codParroquia : this.getParroquias()) {
                    codParroquiaList.add(codParroquia.getCodigoParroquia().shortValue());
                }
                ss.agregarParametro("PARROQUIACOLL", codParroquiaList);
            } else {
                if (parroquia.getCodigoParroquia() == null) {
                    codParroquiaList.add(parroquia.getCodNac());
                    ss.agregarParametro("PARROQUIACOLL", codParroquiaList);
                } else {
                    codParroquiaList.add(parroquia.getCodigoParroquia().shortValue());
                    ss.agregarParametro("PARROQUIACOLL", codParroquiaList);
                }
            }
            ss.agregarParametro("LOGO", path + SisVars.logoReportes);
            ss.agregarParametro("LOGO2", path + SisVars.sisLogo1);
            ss.agregarParametro("SUBREPORT_DIR_TITLE", path + "reportes/");
            ss.setNombreReporte("informePredios");
            if (excel) {
                JsfUtil.redirectNewTab(SisVars.urlbase + "DocumentoExcel");
            } else {
                JsfUtil.redirectNewTab(SisVars.urlbase + "Documento");
            }
        }
    }
    public List<CatParroquia> getParroquias() {
        return catastroServices.getParroquias(null);
    }

    /**
     *
     */
    public void reporteModificacionesxUsuario() {

        try {
            if (p != null) {
                ss.borrarDatos();
                ss.instanciarParametros();
                String path = FacesContext.getCurrentInstance().getExternalContext().getRealPath("/");
                if (user == null) {
                    ss.agregarParametro("USUARIO", 0);
                } else {
                    ss.agregarParametro("USUARIO", Integer.parseInt(user.getId().toString()));
                }
                ss.setNombreReporte("informePrediosxUsuario");
                ss.agregarParametro("DESDE", fecha);
                ss.agregarParametro("HASTA", fecha_hasta);

                ss.agregarParametro("LOGO", JsfUtil.getRealPath(SisVars.logoReportes));
                ss.agregarParametro("LOGO2", JsfUtil.getRealPath(SisVars.sisLogo1));
                ss.agregarParametro("SUBREPORT_DIR_TITLE", path + "reportes/");
                ss.agregarParametro("SUBREPORT_DIR", path + "reportes/");

            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
    }

    /**
     *
     */
    public void reporteModificacionesxFecha() {
        try {
            if (p != null) {
                ss.instanciarParametros();
                String path = FacesContext.getCurrentInstance().getExternalContext().getRealPath("/");
                if (user == null) {
                    ss.agregarParametro("USUARIO", 0);
                } else {
                    ss.agregarParametro("USUARIO", Integer.parseInt(user.getId().toString()));
                }
                ss.agregarParametro("DESDE", fecha);
                ss.agregarParametro("HASTA", fecha_hasta);
                ss.agregarParametro("LOGO", JsfUtil.getRealPath(SisVars.sisLogo));
                ss.agregarParametro("LOGO2", JsfUtil.getRealPath(SisVars.sisLogo1));
                ss.agregarParametro("SUBREPORT_DIR_TITLE", path + "reportes/");
                ss.setNombreReporte("informeModificacionesxFecha");
                ss.setAgregarReporte(Boolean.FALSE);
                JsfUtil.redirectNewTab(SisVars.urlbase + "Documento");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     *
     */
    public void imprimirReporte() {
        switch (this.tipoReporte) {
            case 1:
                this.reportePredioUsuario();
                break;
            case 2:
                this.reporteModificacionesxUsuario();
                break;
            case 3:
                this.reporteModificacionesxFecha();
                break;
            case 4:
                this.reporteModificacionesxFecha();
                break;
        }
    }

    /**
     *
     */
    public void reportePredioUsuario() {
        if (tipoReporte == null) {
            JsfUtil.addErrorMessage("Error", "Debe seleccionar el tipo de reporte a generar.");
            return;
        }
        switch (tipoReporte) {
            case 1:
                try {
                    if (p != null) {
                        ss.borrarDatos();
                        ss.instanciarParametros();
                        ss.setNombreSubCarpeta("catastro//Ibarra");
                        String path = FacesContext.getCurrentInstance().getExternalContext().getRealPath("/");
                        if (user == null) {
                            ss.agregarParametro("USUARIO", 0);
                        } else {
                            ss.agregarParametro("USUARIO", Integer.parseInt(user.getId().toString()));
                        }
                        ss.agregarParametro("DESDE", fecha);
                        ss.agregarParametro("LOGO", JsfUtil.getRealPath(SisVars.sisLogo));
                        ss.agregarParametro("LOGO2", JsfUtil.getRealPath(SisVars.sisLogo1));
                        ss.setNombreReporte("informePrediosporUsuario");
                        ss.setAgregarReporte(Boolean.FALSE);
                        ss.agregarParametro("SUBREPORT_DIR_TITLE", path + "reportes//");
                        ss.setTieneDatasource(true);
                        JsfUtil.redirectNewTab(SisVars.urlbase + "DocumentoExcel");
                    }
                } catch (NumberFormatException e) {
                    e.printStackTrace();
                }
                break;
            default:
                this.imprimirReporte(tipoReporte);
                break;
        }

    }

    /**
     * @param url
     */
    public void descargarDocumento(String url) {
        try {
            if (url != null && url.trim().length() > 0) {
                JsfUtil.redirectNewTab(SisVars.urlbase + "DescargarDocsRepositorio?idDoc=" + url + "&type=pdf");
            } else {
                JsfUtil.addWarningMessage("No Existen Documentos para el Predio Seleccionado", "");
            }
        } catch (Exception e) {
            Logger.getLogger(GestionPredios.class.getName()).log(Level.SEVERE, null, e);
        }
    }

    /**
     * @param opcion
     */
    public void imprimirReporte(int opcion) {
        switch (opcion) {
            case 1:
                this.reportePredioUsuario();
                break;
            case 2:
                this.reporteModificacionesxUsuario();
                break;
            case 3:
                this.reporteModificacionesxFecha();
                break;
            default:
                this.reporteModificacionesxFecha();
        }
    }


    public Integer getTipoReporte() {
        return tipoReporte;
    }

    public void setTipoReporte(Integer tipoReporte) {
        this.tipoReporte = tipoReporte;
    }

    public AclUser getUser() {
        return user;
    }

    public void setUser(AclUser user) {
        this.user = user;
    }

    public CatPredio getP() {
        return p;
    }

    public void setP(CatPredio p) {
        this.p = p;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Date getFecha_hasta() {
        return fecha_hasta;
    }

    public void setFecha_hasta(Date fecha_hasta) {
        this.fecha_hasta = fecha_hasta;
    }

    public List<AclUser> getUsuarios() {
        return usuarios;
    }

    public void setUsuarios(List<AclUser> usuarios) {
        this.usuarios = usuarios;
    }

    public CatParroquia getParroquia() {
        return parroquia;
    }

    public void setParroquia(CatParroquia parroquia) {
        this.parroquia = parroquia;
    }
}
