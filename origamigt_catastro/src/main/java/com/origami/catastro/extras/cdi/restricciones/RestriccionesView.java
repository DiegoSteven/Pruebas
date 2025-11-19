/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.cdi.restricciones;

import com.origami.catastro.services.impl.ServiceDataBaseIb;
import com.origami.catastro.extras.entities.ibarra.Restricciones;
import com.origami.catastro.extras.entities.ibarra.RestricionPredio;
import com.origami.common.util.JsfUtil;
import com.origami.common.util.Utils;
import com.origami.session.UserSession;
import com.origami.sgm.entities.CatPredio;
import com.origami.sgm.lazymodels.BaseLazyDataModel;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import com.origami.entitymanager.Entitymanager;

import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import jakarta.annotation.PostConstruct;
import jakarta.faces.context.ExternalContext;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.*;

import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.streaming.SXSSFCell;
import org.apache.poi.xssf.streaming.SXSSFRow;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.event.SelectEvent;
import org.primefaces.model.file.UploadedFile;

/**
 * Controlador muestra el listado del catalogo de las restriciones y el listado
 * de restriciones de predios.
 *
 * @author Angel Navarro
 */
@Named
@ViewScoped
public class RestriccionesView implements Serializable {

    private static final Logger LOG = Logger.getLogger(RestriccionesView.class.getName());

    @Inject
    private Entitymanager manager;
    @Inject
    private CatastroServices catastroServices;
    @Inject
    private UserSession session;
    @Inject
    private ServiceDataBaseIb service;

    private Boolean ver = false;
    private BaseLazyDataModel<Restricciones> restriccionesLazy;
    private BaseLazyDataModel<RestricionPredio> restricionPredios;
    private String url;

    private Boolean inactivar = false;
    private UploadedFile uploadedFile;
    private List<RestricionPredio> errores;
    private List<RestricionPredio> aciertos;

    /**
     * Inicializa los datos de la vista
     */
    @PostConstruct
    public void load() {
        try {
            if (!JsfUtil.isAjaxRequest()) {
                restriccionesLazy = new BaseLazyDataModel<>(Restricciones.class);
                restriccionesLazy.addSorted("codigoRestriccion", "DESC");
                restricionPredios = new BaseLazyDataModel<>(RestricionPredio.class, "numeroTramite");
                restricionPredios.addSorted("fechaIngreso", "DESC");
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Init View", e);
        }
    }

    /**
     * habre el dialog framework para la creacion, edicion, o vista del catalogo
     * restriccion
     *
     * @param cd Restricciones
     */
    public void nuevo(Restricciones cd) {
        Map<String, List<String>> params = null;
        List<String> p = null;
        if (cd != null) {
            params = new HashMap<>();
            p = new ArrayList<>();
            p.add(cd.getCodigoRestriccion().toString());
            params.put("idRestriccion", p);
            if (ver) {
                p = new ArrayList<>();
                p.add(ver.toString());
                params.put("ver", p);
                ver = false;
            }
        }
        Utils.openDialog("/restricciones/restriccion", params, "350", "55");
    }

    public void eliminar(RestricionPredio cd) {
        try {
            manager.delete(cd);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "procesar ciudadano", e);
        }
    }

    /**
     * habre el dialog framework para la creacion, edicion, o vista de una
     * RestriccionPredio
     *
     * @param cd RestricionPredio
     */
    public void nuevaRestriccion(RestricionPredio cd) {
        Map<String, List<String>> params = null;
        List<String> p = null;
        if (cd != null) {
            params = new HashMap<>();
            p = new ArrayList<>();
            p.add(cd.getId() + "");
            params.put("idRestriccion", p);
            if (ver) {
                p = new ArrayList<>();
                p.add(ver.toString());
                params.put("ver", p);
                ver = false;
            }
            if (cd.getEstado() == null) {
                cd.setEstado("A");
            }
            if (("I".equals(cd.getEstado()))) {
                JsfUtil.addErrorMessage("Mensaje", "La restricción está inactiva.");
            } else {
                Utils.openDialog("/restricciones/restriccionPredio", params, "500", "75");
            }

        } else {
            Utils.openDialog("/restricciones/restriccionPredio", params, "500", "50");
        }

    }

    public void openAdjuntos(RestricionPredio cd) {
        Map<String, List<String>> params = null;
        List<String> p = null;
        if (cd != null) {
            params = new HashMap<>();
            p = new ArrayList<>();
            p.add(cd.getId() + "");
            params.put("idRestriccion", p);
            if (ver) {
                p = new ArrayList<>();
                p.add(ver.toString());
                params.put("ver", p);
                ver = false;
            }
        } else {

        }

        Utils.openDialog("/restricciones/adjuntos", params, "500", "50");
    }

    public void inactivarRestriccion(RestricionPredio cd) {

        Map<String, List<String>> params = null;
        List<String> p = null;
        if (cd != null) {
            params = new HashMap<>();
            p = new ArrayList<>();
            p.add(cd.getId() + "");
            params.put("idRestriccion", p);
            if (inactivar) {
                p = new ArrayList<>();
                p.add(inactivar.toString());
                params.put("inactivar", p);
                inactivar = false;
            }
        }

        if (("I".equals(new String(cd.getEstado())))) {
            JsfUtil.addErrorMessage("Mensaje", "La restricción está inactiva.");
        } else {
            Utils.openDialog("/restricciones/inactivarRestriccion", params, "500", "50");
        }

    }

    /**
     * Metodo que recibe el request cuando se cierra el dialog framework de
     * cualquiera de los dialog de arriba
     *
     * @param event Evento de primefaces
     */
    public void procesarReturnDialog(SelectEvent event) {
        try {

            if (event.getObject() instanceof Restricciones) {
                if (event.getObject() != null) {
                    System.out.println("Procesando >> Restricciones " + ((Restricciones) event.getObject()).getCodigoRestriccion());
                } else {
                    System.out.println("Procesando >> Restricciones ");
                }
            } else {
                if (event.getObject() != null) {
                    System.out.println("Procesando >> RestricionPredio " + ((RestricionPredio) event.getObject()).getId());
                } else {
                    System.out.println("Procesando >> RestricionPredio ");
                }
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "procesar ciudadano", e);
        }
    }

    public void generarFormatoRest() {
        try {
            org.apache.poi.xssf.streaming.SXSSFWorkbook workbook = new SXSSFWorkbook(100);
            SXSSFSheet sheet = workbook.createSheet("ClavesCatastralRestringir");
            sheet.setAutobreaks(true);
            sheet.setAutoFilter(new CellRangeAddress(0, 0, 0, 4));
//            sheet.autoSizeColumn(0);
            sheet.setFitToPage(true);
            // Creamos un nuevo ROW para el header
            SXSSFRow header = sheet.createRow(0);
            // Creamos una nueva celda para cada una de las celdas
            SXSSFCell cellHeader = header.createCell(0, CellType.NUMERIC);
            cellHeader.setCellValue("CodigoRestriccion");
            SXSSFCell cellHeader1 = header.createCell(1, CellType.STRING);
            cellHeader1.setCellValue("ClaveCatastral");
            SXSSFCell cellHeader2 = header.createCell(2, CellType.STRING);
            cellHeader2.setCellValue("NumeroTramite");
            SXSSFCell cellHeader3 = header.createCell(3, CellType.NUMERIC);
            cellHeader3.setCellValue("CodigoExonerado");
            SXSSFCell cellHeader4 = header.createCell(4, CellType.STRING);
            cellHeader4.setCellValue("Comentario");
            ExternalContext ec = FacesContext.getCurrentInstance().getExternalContext();
            HttpServletResponse response = (HttpServletResponse) ec.getResponse();
            response.setHeader("Content-Disposition", "attachment;filename=FormatoRestricciones.xlsx");
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            OutputStream out = ec.getResponseOutputStream();
            workbook.write(out);
            out.flush();
            FacesContext.getCurrentInstance().responseComplete();
        } catch (Exception c) {
            JsfUtil.addErrorMessage("Mensaje", c.getMessage());
            LOG.log(Level.SEVERE, "Error al descargar formato de archivo", c);
        }
    }


    public void subirArchivo(FileUploadEvent event) {
        try {
            uploadedFile = event.getFile();
            InputStream archivo = uploadedFile.getInputStream();
            if (uploadedFile != null) {
                Workbook wb = null;
                try {
                    wb = WorkbookFactory.create(archivo);
                } catch (Exception ex) {
                    JsfUtil.addErrorMessage("Mensaje", "Error al subir el archivo");
                }
                /*El sheet en excel es */
                Sheet sheet = wb.getSheetAt(0);
                int rowsCoun = 0;
                aciertos = new ArrayList<>();
                errores = new ArrayList<>();
                for (Row row : sheet) {
                    if (row != null && rowsCoun > 0) {
                        Cell CodigoRestriccion = row.getCell(0); // NUMERICO
                        Cell ClaveCatastral = row.getCell(1);
                        Cell NumeroTramite = row.getCell(2, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
                        Cell CodigoExonerado = row.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK); // NUMERICO
                        Cell Comentario = row.getCell(4, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
                        if (CodigoRestriccion == null) {
                            continue;
                        }
                        if (ClaveCatastral == null) {
                            continue;
                        }
                        System.out.println("CodigoRestriccion: " + CodigoRestriccion.getStringCellValue()
                                + " ClaveCatastral: " + ClaveCatastral.getStringCellValue()
                                + " NumeroTramite: " + NumeroTramite.getStringCellValue()
                                + " CodigoExonerado: " + CodigoExonerado.getStringCellValue()
                                + " Comentario: " + Comentario.getStringCellValue());
                        RestricionPredio newRestPred1 = this.service.findRestricciones(ClaveCatastral.getStringCellValue(), Integer.valueOf(CodigoRestriccion.getStringCellValue()));
                        RestricionPredio newRestPred = new RestricionPredio();
                        Restricciones r = this.service.findRestricciones(Integer.valueOf(CodigoRestriccion.getStringCellValue()));
                        newRestPred.setRestricciones(r);
                        newRestPred.setCodigoRestriccion(r.getCodigoRestriccion());
                        newRestPred.setEstado("A");
                        newRestPred.setUsuarioIngreso(this.session.getNameUser());
                        newRestPred.setFechaIngreso(new Date());
                        newRestPred.setCodCatastralPredio(ClaveCatastral.getStringCellValue());
                        CatPredio p = this.catastroServices.getPredioByClaveCat(ClaveCatastral.getStringCellValue(), "A");
                        if (p != null) {
                            newRestPred.setPredio(BigInteger.valueOf(p.getId()));
                        }
                        newRestPred.setNumeroTramite(NumeroTramite.getStringCellValue());
                        try {
                            newRestPred.setExonerado(Integer.valueOf(CodigoExonerado.getStringCellValue()));
                        } catch (NumberFormatException x) {

                        }
                        newRestPred.setComentario(Comentario.getStringCellValue());
                        if (newRestPred1 != null) {
                            newRestPred.setComentario("Existe restricción agregada del mismo tipo -->" + Comentario.getStringCellValue());
                            errores.add(newRestPred);
                            continue;
                        }
                        try {
                            manager.persist(newRestPred);
                            aciertos.add(newRestPred);
                        } catch (Exception v) {
                            newRestPred.setComentario("Error inesperado al agregar restriccion -->" + Comentario.getStringCellValue());
                            errores.add(newRestPred);
                            continue;
                        }
                    }
                    rowsCoun++;
                }
                JsfUtil.addInformationMessage("Restricción de predios", "Se procesarón " + rowsCoun + " registros");
            }


        } catch (Exception ex) {
            JsfUtil.addErrorMessage("Mensaje", "Intente nuevamente");
            LOG.log(Level.SEVERE, "Error al descargar formato de archivo", ex);
        }
    }

    public void cerrarDlgRestMasiv() {
        uploadedFile = null;
        errores = null;
        aciertos = null;
    }


    /**
     * Busca el registro del predio en la base de datos por la clave primaria
     *
     * @param idPredio
     * @return
     */
    public CatPredio getPredio(BigInteger idPredio) {
        if (idPredio != null) {
            return catastroServices.getPredioId(idPredio.longValue());
        }
        return null;
    }

    public Boolean getVer() {
        return ver;
    }

    public void setVer(Boolean ver) {
        this.ver = ver;
    }

    public BaseLazyDataModel<Restricciones> getRestriccionesLazy() {
        return restriccionesLazy;
    }

    public void setRestriccionesLazy(BaseLazyDataModel<Restricciones> restriccionesLazy) {
        this.restriccionesLazy = restriccionesLazy;
    }

    public BaseLazyDataModel<RestricionPredio> getRestricionPredios() {
        return restricionPredios;
    }

    public void setRestricionPredios(BaseLazyDataModel<RestricionPredio> restricionPredios) {
        this.restricionPredios = restricionPredios;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public Boolean getInactivar() {
        return inactivar;
    }

    public void setInactivar(Boolean inactivar) {
        this.inactivar = inactivar;
    }

    public List<RestricionPredio> getErrores() {
        return errores;
    }

    public void setErrores(List<RestricionPredio> errores) {
        this.errores = errores;
    }

    public List<RestricionPredio> getAciertos() {
        return aciertos;
    }

    public void setAciertos(List<RestricionPredio> aciertos) {
        this.aciertos = aciertos;
    }
}
