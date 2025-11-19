/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.origami.sgm.bpm.managedbeans.catastro;

import com.origami.catastro.services.impl.ServiceDataBaseIb;
import com.origami.catastro.extras.entities.ibarra.CiuCiudadano;
import com.origami.common.lazy.LazyModel;
import com.origami.common.util.FilesUtil;
import com.origami.common.util.JsfUtil;
import com.origami.common.util.Utils;
import com.origami.app.config.SisVars;
import com.origami.session.ServletSession;
import com.origami.session.UserSession;
import com.origami.sgm.database.Querys;
import com.origami.sgm.entities.CatPredio;
import com.origami.sgm.entities.CatPredioEdificacion;
import com.origami.sgm.entities.CatPredioPropietario;
import com.origami.sgm.entities.CatPredioS6;
import com.origami.sgm.entities.CatalogoItemInquilinato;
import com.origami.sgm.entities.CtlgItem;
import com.origami.sgm.entities.FotoPredio;
import com.origami.sgm.entities.GeDocumentos;
import com.origami.sgm.entities.InquilinatoCabecera;
import com.origami.sgm.entities.InquilinatoDetalle;
import com.origami.sgm.entities.InquilinatoHistorico;
import com.origami.sgm.services.ejbs.censocat.OmegaUploader;
import com.origami.sgm.services.ejbs.censocat.UploadDocumento;
import com.origami.sgm.services.ejbs.censocat.UploadFotoBean;
import com.origami.sgm.services.ejbs.inquilinato.CatalogoItemInquilinatoService;
import com.origami.sgm.services.ejbs.inquilinato.InquilinatoDetalleService;
import com.origami.sgm.services.ejbs.inquilinato.InquilinatoServices;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import static com.origami.tramite.beans.BpmnBaseRoot.LOG;
import com.origami.entitymanager.Entitymanager;
import java.io.IOException;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.stream.Collectors;
import jakarta.annotation.PostConstruct;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.primefaces.event.FileUploadEvent;

/**
 *
 * @author ORIGAMIEC
 */
@Named(value = "Inquilinato")
@ViewScoped
public class Inquilinato implements Serializable {

    @Inject
    private InquilinatoServices inquilinatoService;
    @Inject
    private InquilinatoDetalleService inquilinatoDetalleService;
    @Inject
    private InquilinatoServices inquilinatoCabeceraService;
    @Inject
    protected ServiceDataBaseIb dataBaseIb;
    @Inject
    private CatalogoItemInquilinatoService catalogoItemService;
    @Inject
    protected ServletSession ss;
    @Inject
    protected UserSession sess;
    @Inject
    protected OmegaUploader fserv;
    @Inject
    protected UploadDocumento documentoBean;
    @Inject
    protected CatastroServices catas;
    @jakarta.inject.Inject
    private Entitymanager em;
    @Inject
    protected OmegaUploader omegaUploader;

    private List<InquilinatoDetalle> inquilinos;
    private List<InquilinatoDetalle> inquilinosReporte;
    private int crieterioFiltro = 2;
    private String campoBuscar;
    private List<String> nombresInquilinos;
    private CatPredio predioSeleccionado;
    private String claveBuscar;
    private InquilinatoDetalle inquilinoDetalle;
    private InquilinatoDetalle inquilinoDetalleSeleccionado;
    private InquilinatoCabecera inquilinoCabecera;
    private List<CatPredioPropietario> propietarios;
    private List<CatalogoItemInquilinato> condicionArrendamientoList;
    private List<CatalogoItemInquilinato> espacioArrendadoList;
    private List<CatalogoItemInquilinato> tipoOcupacionList;
    private List<CatalogoItemInquilinato> ocupacionTerrenoList;
    private List<CatalogoItemInquilinato> ocupacionConstruccionList;
    private List<CatalogoItemInquilinato> condicionArrendamientoListSelect;
    private List<CatalogoItemInquilinato> espacioArrendadoListSelect;
    private List<CatalogoItemInquilinato> tipoOcupacionListSelect;
    private List<CatalogoItemInquilinato> ocupacionTerrenoListSelect;
    private List<CatalogoItemInquilinato> ocupacionConstruccionListSelect;
    private Short numeroBloque;
    private CatPredioS6 s6 = new CatPredioS6();
    private GeDocumentos documento;
    private LazyModel<GeDocumentos> documentos;
    private LazyModel<GeDocumentos> fotos;
    private String tipoDoc;
    private String observacionHistorico;
    private CatPredioEdificacion bloqueSelect;
    private List<CtlgItem> niveles;
    private CtlgItem nivelSelect;
    private String nombreCompleto = "";
    private List<CatPredioPropietario> propietariosBuscar;
    private List<String> nombresPropietariosActivos;
    private Boolean bandera = false;
    private int periodo = 0;
    private Date fecha;
    private Date fechaHasta;
    private Integer estadoInquilino = 0;
    @Inject
    protected UploadFotoBean fotoBean;
    private List<FotoPredio> fotosPredios;

    @PostConstruct
    protected void load() {
        inquilinoDetalleSeleccionado = new InquilinatoDetalle();
        periodo = 2023;
        ss.instanciarParametros();
        nombresPropietariosActivos = inquilinatoService.nombresPropietarios();
        propietariosBuscar = new ArrayList<>();
        nombreCompleto = "";
        nivelSelect = new CtlgItem();
        niveles = new ArrayList<>();
        bloqueSelect = new CatPredioEdificacion();
        documento = new GeDocumentos();
        inquilinosReporte = new ArrayList<>();
        condicionArrendamientoList = inquilinatoService.traerCatalogoCategorias("cond_arrend");
        espacioArrendadoList = inquilinatoService.traerCatalogoCategorias("esp_arrend");
        tipoOcupacionList = inquilinatoService.traerCatalogoCategorias("tipo_ocupacion");
        ocupacionTerrenoList = inquilinatoService.traerCatalogoCategorias("ocupacion_terreno");
        ocupacionConstruccionList = inquilinatoService.traerCatalogoCategorias("ocupacion_construccion");
        condicionArrendamientoListSelect = new ArrayList<>();
        espacioArrendadoListSelect = new ArrayList<>();
        tipoOcupacionListSelect = new ArrayList<>();
        ocupacionTerrenoListSelect = new ArrayList<>();
        ocupacionConstruccionListSelect = new ArrayList<>();
        propietarios = new ArrayList<>();
        inquilinoDetalle = new InquilinatoDetalle();
        inquilinoCabecera = new InquilinatoCabecera();
        predioSeleccionado = new CatPredio();
        nombresInquilinos = inquilinatoService.nombresInquilinos();
        inquilinos = inquilinatoService.listaInquilinosActivos();
        fecha = new Date();
        fechaHasta = new Date();
        fotosPredios = new ArrayList<>();
    }

    public void generarEmision(InquilinatoCabecera inquilinatoCabecera) {
        try {
            Integer resultado = inquilinatoService.generarEmisionInquilinato(inquilinatoCabecera, sess.getNameUser());
            if (resultado < 0) {
                JsfUtil.addWarningMessage("", "Error al generar la emision del inquilinato ");
            } else {
                JsfUtil.addInformationMessage("", "resultado: " + resultado);
            }
        } catch (Exception ex) {
            System.out.println("Error al emitir el inquilinato: " + inquilinatoCabecera + "error: " + ex.getMessage());
        }
    }

    public void handleFileDocumentBySave(FileUploadEvent event) {
        try {
            Long documentoId = fserv.uploadFile(FilesUtil.copyFileServer1(event), event.getFile().getFileName(), event.getFile().getContentType());
            if (documentoId != null) {
                documentoBean.setFechaCreacion(new Date());
                documentoBean.setNombre(event.getFile().getFileName());
                documentoBean.setRaiz(inquilinoDetalle.getInquilinatoCabecera().getPredio().getId());
                documentoBean.setInquilino(inquilinoDetalle.getId());
                documentoBean.setContentType(event.getFile().getContentType());
                documentoBean.setDocumentoId(documentoId);
                documentoBean.setIdentificacion("INQUILINATO-DOCUMENTO");
                if (this.documento != null) {
                    System.out.println("documento.getIdentDocum()_ " + documento.getIdentDocum());
                    documentoBean.setIdentDocum(documento.getIdentDocum());
                }
                this.setDocumento(documentoBean.saveDocumentoInquilinato());
                cargarDatos();
                JsfUtil.update("dlgAdjDoc");
                JsfUtil.addInformationMessage(event.getFile().getFileName(), "Archivo cargado Satisfactoriamente");
            } else {
                JsfUtil.addErrorMessage("Archivo", "Ocurrio un error al cargar archivo: " + event.getFile().getFileName());
            }
        } catch (IOException e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    public void handleFileDocumentBySaveFOTO(FileUploadEvent event) {
        try {
            Long fileId = fserv.uploadFile(FilesUtil.copyFileServer1(event), event.getFile().getFileName(), event.getFile().getContentType());
            if (fileId != null) {
                fotoBean.setNombre(event.getFile().getFileName());
                fotoBean.setPredioId(null);
                fotoBean.setIdPredio(null);
                fotoBean.setInquilino(BigInteger.valueOf(inquilinoDetalleSeleccionado.getId()));
                fotoBean.setContentType(event.getFile().getContentType());
                fotoBean.setFileId(fileId);
                fotoBean.saveFotoInquilinato();
                System.out.println("Foto Guardada... " + "Foto: " + event.getFile().getFileName() + " oid " + fileId);
                cargarFotos();
                JsfUtil.addInformationMessage("Nota1", "Foto guardada satisfactoriamente");
            } else {
                JsfUtil.addErrorMessage("Archivo", "Ocurrio un error al cargar archivo: " + event.getFile().getFileName());
            }
        } catch (IOException e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    public void cargarFotos() {
        if (inquilinoDetalleSeleccionado == null) {
            return;
        }
        fotosPredios = em.findAll(Querys.getFotosInquilinato, new String[]{"idinquilino"}, new Object[]{BigInteger.valueOf(inquilinoDetalleSeleccionado.getId())});
        System.out.println("fotosPredios.size();: " + fotosPredios.size());
        try {
            if (fotos == null) {
                fotosPredios = new ArrayList<>();
            }
            List<FotoPredio> ftsb = em.findAll(Querys.getFotosInquilinato, new String[]{"idinquilino"}, new Object[]{BigInteger.valueOf(inquilinoDetalleSeleccionado.getId())});
            if (ftsb != null) {
                fotosPredios.addAll(ftsb);
            }
        } catch (Exception r) {
            LOG.log(Level.SEVERE, "", r);
        }
    }

    public void buscarCiudadano() {
        System.out.println("inquilinoDetalle.getCedulaInquilino(): " + inquilinoDetalle.getCedulaInquilino());
        CiuCiudadano item = inquilinatoService.buscarCiudadano(inquilinoDetalle.getCedulaInquilino());
        if (item != null) {
            inquilinoDetalle.setNombreInquilino(item.getCiuNombreCompleto());
            inquilinoDetalle.setCedulaInquilino(item.getCiuCedRuc());
            JsfUtil.addInformationMessage("", "Ciudadano Encontrado");
        } else {
            JsfUtil.addErrorMessage("", "No se encontrarón datos");
        }

    }

    public void cargarDatos() {
        documentos = new LazyModel<>(GeDocumentos.class);
        documentos.addFilter("inquilino", BigInteger.valueOf(inquilinoDetalle.getId()));
        documentos.addFilter("identificacion", "INQUILINATO-DOCUMENTO");
        documentos.addSorted("fechaCreacion", "ASC");
        cargarFotos();
    }

    public void InquilinoSeleccionado() {
        inquilinoDetalle = inquilinoDetalleSeleccionado;
        cargarDatos();
        JsfUtil.update("dlgAdjDoc");
        JsfUtil.update("dlgAdjFotos");
    }

    public void InquilinoSeleccionadoElimnar() {
        inquilinoDetalle = inquilinoDetalleSeleccionado;
    }

    public List<CatPredioPropietario> getCiudadano(List<CatPredioPropietario> propietariosTemp) {
        List<CatPredioPropietario> props = new ArrayList<>();
        for (CatPredioPropietario cpp : propietariosTemp) {
            cpp.getExtras().setCiudadano((CiuCiudadano) this.dataBaseIb.getCiudadano(cpp.getCiuCedRuc()));
            props.add(cpp);
        }
        return props;

    }

    public List<String> completeText(String filtro) {
        return nombresInquilinos.stream().filter(t -> t.toUpperCase().contains(filtro.toUpperCase())).collect(Collectors.toList());
    }

    public List<String> completeTextProp(String filtro) {
        return nombresPropietariosActivos.stream().filter(t -> t.toUpperCase().contains(filtro.toUpperCase())).collect(Collectors.toList());
    }

    public void visualizar() {
        System.out.println("Visualizar: " + inquilinoDetalleSeleccionado);
        claveBuscar = inquilinoDetalleSeleccionado.getInquilinatoCabecera().getPredio().getClaveCat();
        bloqueSelect = inquilinatoDetalleService.buscarEdificacion(inquilinoDetalleSeleccionado.getNumeroBloque().longValue());
        niveles = inquilinatoDetalleService.cargarNivels(bloqueSelect);
        nivelSelect = inquilinatoDetalleService.cargarNivel(inquilinoDetalleSeleccionado.getNivelConstruccion().longValue());
        inquilinoDetalle = inquilinoDetalleSeleccionado;
        predioSeleccionado = inquilinatoService.buscarClaveCatastral(inquilinoDetalleSeleccionado.getInquilinatoCabecera().getPredio().getClaveCat());
        buscarPredio(predioSeleccionado);
        condicionArrendamientoListSelect = traerCatalogo(inquilinoDetalleSeleccionado.getCondicionArrendamiento());
        espacioArrendadoListSelect = traerCatalogo(inquilinoDetalleSeleccionado.getEspacioArrendamiento());
        tipoOcupacionListSelect = traerCatalogo(inquilinoDetalleSeleccionado.getTipoOcupacion());
        ocupacionTerrenoListSelect = traerCatalogo(inquilinoDetalleSeleccionado.getOcupacionTerreno());
        ocupacionConstruccionListSelect = traerCatalogo(inquilinoDetalleSeleccionado.getOcupacionConstruccion());
    }

    public void nuevoInquilino() {
        inquilinoDetalle = new InquilinatoDetalle();
        inquilinoCabecera = new InquilinatoCabecera();
        predioSeleccionado = new CatPredio();
        condicionArrendamientoListSelect = new ArrayList<>();
        espacioArrendadoListSelect = new ArrayList<>();
        tipoOcupacionListSelect = new ArrayList<>();
        ocupacionTerrenoListSelect = new ArrayList<>();
        ocupacionConstruccionListSelect = new ArrayList<>();
    }

    public void editarInquilino() {
        inquilinoDetalle = inquilinoDetalleSeleccionado;
        bloqueSelect = inquilinatoDetalleService.buscarEdificacion(inquilinoDetalle.getNumeroBloque().longValue());
        niveles = inquilinatoDetalleService.cargarNivels(bloqueSelect);
        nivelSelect = inquilinatoDetalleService.cargarNivel(inquilinoDetalle.getNivelConstruccion().longValue());
        s6 = inquilinoDetalle.getInquilinatoCabecera().getPredio().getCatPredioS6();
        predioSeleccionado = inquilinoDetalleSeleccionado.getInquilinatoCabecera().getPredio();
        propietarios = (List<CatPredioPropietario>) predioSeleccionado.getCatPredioPropietarioCollection();
        inquilinoCabecera = inquilinoDetalleSeleccionado.getInquilinatoCabecera();
        condicionArrendamientoListSelect = traerCatalogo(inquilinoDetalleSeleccionado.getCondicionArrendamiento());
        espacioArrendadoListSelect = traerCatalogo(inquilinoDetalleSeleccionado.getEspacioArrendamiento());
        tipoOcupacionListSelect = traerCatalogo(inquilinoDetalleSeleccionado.getTipoOcupacion());
        ocupacionTerrenoListSelect = traerCatalogo(inquilinoDetalleSeleccionado.getOcupacionTerreno());
        ocupacionConstruccionListSelect = traerCatalogo(inquilinoDetalleSeleccionado.getOcupacionConstruccion());
    }

    public void eliminarInquilino() {
        inquilinoDetalle.setEstado(Boolean.FALSE);
        inquilinatoDetalleService.edit(inquilinoDetalle);
        InquilinatoHistorico historico = new InquilinatoHistorico();
        historico.setInquilinato(inquilinoDetalle);
        historico.setPredio(inquilinoDetalle.getInquilinatoCabecera().getPredio());
        historico.setObservacion("ELIMINACION POR " + sess.getNombrePersonaLogeada() + ": " + observacionHistorico);
        historico.setFechaCambio(new Date());
        em.persist(historico);
        JsfUtil.addInformationMessage("", "SE ELIMINÓ  CON ÉXITO");
        load();
        JsfUtil.update("frmInquilinato");
    }

    public void guardarEdicion() {
        String texto = "";
        InquilinatoHistorico historico = new InquilinatoHistorico();
        historico.setInquilinato(inquilinoDetalle);
        historico.setPredio(inquilinoDetalle.getInquilinatoCabecera().getPredio());
        historico.setObservacion("EDICIÓN POR " + sess.getNombrePersonaLogeada() + ": " + observacionHistorico);
        historico.setFechaCambio(new Date());
        if (!condicionArrendamientoListSelect.isEmpty()) {
            for (CatalogoItemInquilinato item : condicionArrendamientoListSelect) {
                texto = texto + "," + item.getId().toString();
            }
        };
        inquilinoDetalle.setCondicionArrendamiento(texto);
        texto = "";
        if (!espacioArrendadoListSelect.isEmpty()) {
            for (CatalogoItemInquilinato item : espacioArrendadoListSelect) {
                texto = texto + "," + item.getId().toString();
            }
        };
        inquilinoDetalle.setEspacioArrendamiento(texto);
        texto = "";
        if (!tipoOcupacionListSelect.isEmpty()) {
            for (CatalogoItemInquilinato item : tipoOcupacionListSelect) {
                texto = texto + "," + item.getId().toString();
            }
        };
        inquilinoDetalle.setTipoOcupacion(texto);
        texto = "";
        if (!ocupacionTerrenoListSelect.isEmpty()) {
            for (CatalogoItemInquilinato item : ocupacionTerrenoListSelect) {
                texto = texto + "," + item.getId().toString();
            }
        };
        inquilinoDetalle.setOcupacionTerreno(texto);
        texto = "";
        if (!ocupacionConstruccionListSelect.isEmpty()) {
            for (CatalogoItemInquilinato item : ocupacionConstruccionListSelect) {
                texto = texto + "," + item.getId().toString();
            }
        };
        inquilinoDetalle.setOcupacionConstruccion(texto);
        texto = "";
        em.persist(inquilinoDetalle);
        em.persist(s6);
        em.persist(historico);
        JsfUtil.addInformationMessage("", "SE EDITÓ CON ÉXITO");
        JsfUtil.executeJS("PF('dlgNuevoInquilino').hide()");
    }

    public void certificado() {
        ss.instanciarParametros();
        ss.setNombreSubCarpeta("/inquilinato/");
        ss.setNombreReporte("certificado");
        ss.agregarParametro("id_inquilinato", inquilinoDetalleSeleccionado.getId());
        ss.agregarParametro("LOGO", JsfUtil.getRealPath(SisVars.sisLogo));
        ss.agregarParametro("TITULO", SisVars.NOMBREMUNICIPIO);
        ss.agregarParametro("LOGO_1", JsfUtil.getRealPath(SisVars.sisLogo1));
        ss.agregarParametro("SUBREPORT_DIR", JsfUtil.getRealPath(SisVars.REPORTES + "/"));
        ss.agregarParametro("FUNCIONARIO", sess.getNombrePersonaLogeada());
        ss.setImprimir(true);
        JsfUtil.redirectNewTab(SisVars.urlbase + "Documento");
    }

    public void generarHistorico() {
        ss.instanciarParametros();
        ss.setNombreSubCarpeta("/inquilinato/");
        ss.setNombreReporte("historicoInquilinato");
        ss.agregarParametro("id_inquilinato", inquilinoDetalleSeleccionado.getId());
        ss.agregarParametro("LOGO", JsfUtil.getRealPath(SisVars.sisLogo));
        ss.agregarParametro("TITULO", SisVars.NOMBREMUNICIPIO);
        ss.agregarParametro("LOGO_1", JsfUtil.getRealPath(SisVars.sisLogo1));
        ss.agregarParametro("SUBREPORT_DIR", JsfUtil.getRealPath(SisVars.REPORTES + "/"));
        ss.setImprimir(true);
        JsfUtil.redirectNewTab(SisVars.urlbase + "Documento");
    }

    public void generarHistoricoPredio(CatPredio predio) {
        ss.instanciarParametros();
        ss.setNombreSubCarpeta("/inquilinato/");
        ss.setNombreReporte("historicoInquilinatoPredio");
        ss.agregarParametro("predio", predio.getId());
        ss.agregarParametro("LOGO", JsfUtil.getRealPath(SisVars.sisLogo));
        ss.agregarParametro("TITULO", SisVars.NOMBREMUNICIPIO);
        ss.agregarParametro("LOGO_1", JsfUtil.getRealPath(SisVars.sisLogo1));
        ss.agregarParametro("SUBREPORT_DIR", JsfUtil.getRealPath(SisVars.REPORTES + "/"));
        ss.setImprimir(true);
        JsfUtil.redirectNewTab(SisVars.urlbase + "Documento");
    }

    public void generarHistoricoAnio() {
        System.out.println("estadoInquilino: " + estadoInquilino);
        System.out.println("desde: " + fecha);
        System.out.println("hasta: " + fechaHasta);
        ss.instanciarParametros();
        ss.setNombreSubCarpeta("/inquilinato/");
        ss.setNombreReporte("historicoInquilinatoAnio");
        ss.agregarParametro("desde", fecha);
        ss.agregarParametro("estado", estadoInquilino);
        ss.agregarParametro("hasta", fechaHasta);
        ss.agregarParametro("LOGO", JsfUtil.getRealPath(SisVars.sisLogo));
        ss.agregarParametro("TITULO", SisVars.NOMBREMUNICIPIO);
        ss.agregarParametro("LOGO_1", JsfUtil.getRealPath(SisVars.sisLogo1));
        ss.agregarParametro("SUBREPORT_DIR", JsfUtil.getRealPath(SisVars.REPORTES + "/"));
        ss.setImprimir(true);
        JsfUtil.redirectNewTab(SisVars.urlbase + "Documento");
    }

    public void generarReporteGrupalPredio(InquilinatoDetalle idInquilinatoDetalle) {
        List<FotoPredio> fotos = null;
        System.out.println("size: " + fotos);
        ss.instanciarParametros();
        String path = FacesContext.getCurrentInstance().getExternalContext().getRealPath("/");
        System.out.println("ENTRA AL METODO");
        Map<String, Object> temp = new HashMap<>();
        Map<String, Object> reporteadd = new HashMap<>();
        int contador = 0;
        inquilinosReporte = inquilinatoService.listaInquilinosActivosPredio(idInquilinatoDetalle.getInquilinatoCabecera().getPredio());
        if (!inquilinosReporte.isEmpty()) {
            for (InquilinatoDetalle item : inquilinosReporte) {
                fotos = em.findAll(Querys.getFotosInquilinato, new String[]{"idinquilino"}, new Object[]{BigInteger.valueOf(item.getId())});
                condicionArrendamientoListSelect = traerCatalogo(item.getCondicionArrendamiento());
                espacioArrendadoListSelect = traerCatalogo(item.getEspacioArrendamiento());
                tipoOcupacionListSelect = traerCatalogo(item.getTipoOcupacion());
                ocupacionTerrenoListSelect = traerCatalogo(item.getOcupacionTerreno());
                ocupacionConstruccionListSelect = traerCatalogo(item.getOcupacionConstruccion());

                System.out.println("CONTADOR: " + contador);
                System.out.println("aqui");
                if (contador == 0) {
                    ss.setAgregarReporte(true);
                    ss.setNombreSubCarpeta("/inquilinato/");
                    ss.setNombreReporte("fichaInquilinato");
                    ss.agregarParametro("LOGO", JsfUtil.getRealPath(SisVars.sisLogo));
                    ss.agregarParametro("TITULO", SisVars.NOMBREMUNICIPIO);
                    ss.agregarParametro("LOGO_1", JsfUtil.getRealPath(SisVars.sisLogo1));
                    if (!fotos.isEmpty()) {
                        ss.agregarParametro("fotoInquilinato", omegaUploader.streamFile(fotos.get(0).getFileOid()));
                    } else {
                        ss.agregarParametro("fotoInquilinato", null);
                    }

                    ss.agregarParametro("idDetalleInquilino", item.getId());
                    //CONDICION ARRENDAMIENTO
//                    System.out.println("adsad: " + condicionArrendamientoListSelect);
                    for (CatalogoItemInquilinato i : condicionArrendamientoListSelect) {
                        if (i.getCodigo().equals("subarrendamiento")) {
                            ss.agregarParametro("subarrendamiento", "X");
                        } else {
                            ss.agregarParametro("subarrendamiento", null);
                        }
                        if (i.getCodigo().equals("contrato")) {
                            ss.agregarParametro("contrato", "X");
                        } else {
                            ss.agregarParametro("contrato", null);
                        }
                    }
                    //ESPACIO ARRENDAMIENTO
                    for (CatalogoItemInquilinato i : espacioArrendadoListSelect) {
                        if (i.getCodigo().equals("terreno")) {
                            ss.agregarParametro("terreno", "X");
                        } else {
                            ss.agregarParametro("terreno", null);
                        }
                        if (i.getCodigo().equals("construccion")) {
                            ss.agregarParametro("construccion", "X");
                        } else {
                            ss.agregarParametro("construccion", null);
                        }
                    }
                    //TIPO OCUPACION
                    for (CatalogoItemInquilinato i : tipoOcupacionListSelect) {
                        if (i.getCodigo().equals("local_comer")) {
                            ss.agregarParametro("local", "X");
                        } else {
                            ss.agregarParametro("local", null);
                        }
                        if (i.getCodigo().equals("garaje")) {
                            ss.agregarParametro("garaje", "X");
                        } else {
                            ss.agregarParametro("garaje", null);
                        }
                        if (i.getCodigo().equals("agricola")) {
                            ss.agregarParametro("agricola", "X");
                        } else {
                            ss.agregarParametro("agricola", null);
                        }
                        if (i.getCodigo().equals("vivienda")) {
                            ss.agregarParametro("vivienda", "X");
                        } else {
                            ss.agregarParametro("vivienda", null);
                        }
                    }
                    //ocupacion terreno
                    for (CatalogoItemInquilinato i : ocupacionTerrenoListSelect) {
                        if (i.getCodigo().equals("total")) {
                            ss.agregarParametro("totalTe", "X");
                        } else {
                            ss.agregarParametro("totalTe", null);
                        }
                        if (i.getCodigo().equals("parcial")) {
                            ss.agregarParametro("parcialTe", "X");
                        } else {
                            ss.agregarParametro("parcialTe", null);
                        }
                    }
                    //ocupacionConstruccionListSelect
                    for (CatalogoItemInquilinato i : ocupacionConstruccionListSelect) {
                        if (i.getCodigo().equals("parcial")) {
                            ss.agregarParametro("parcialCo", "X");
                        } else {
                            ss.agregarParametro("parcialCo", null);
                        }
                        if (i.getCodigo().equals("total")) {
                            ss.agregarParametro("totalCo", "X");
                        } else {
                            ss.agregarParametro("totalCo", null);
                        }
                    }
                    ss.agregarParametro("SUBREPORT_DIR", JsfUtil.getRealPath(SisVars.REPORTES + "/"));
                    temp.putAll(ss.getParametros());
//                    ss.addParametrosReportes(temp);
                } else {
                    System.out.println("aqui 2");
                    reporteadd = new HashMap<>();
                    reporteadd.putAll(temp);
                    reporteadd.put("nombreSubCarpeta", "/inquilinato/");
                    reporteadd.put("nombreReporte", "fichaInquilinato");
                    if (!fotos.isEmpty()) {
                        reporteadd.put("fotoInquilinato", omegaUploader.streamFile(fotos.get(0).getFileOid()));
                    } else {
                        reporteadd.put("fotoInquilinato", null);
                    }
                    reporteadd.put("LOGO", JsfUtil.getRealPath(SisVars.sisLogo));
                    reporteadd.put("TITULO", SisVars.NOMBREMUNICIPIO);
                    reporteadd.put("LOGO_1", JsfUtil.getRealPath(SisVars.sisLogo1));
                    reporteadd.put("idDetalleInquilino", item.getId());
//                    System.out.println("adsad: " + condicionArrendamientoListSelect);
                    for (CatalogoItemInquilinato i : condicionArrendamientoListSelect) {
                        if (i.getCodigo().equals("subarrendamiento")) {
                            reporteadd.put("subarrendamiento", "X");
                        } else {
                            reporteadd.put("subarrendamiento", null);
                        }
                        if (i.getCodigo().equals("contrato")) {
                            reporteadd.put("contrato", "X");
                        } else {
                            reporteadd.put("contrato", null);
                        }
                    }
                    //ESPACIO ARRENDAMIENTO
                    for (CatalogoItemInquilinato i : espacioArrendadoListSelect) {
                        if (i.getCodigo().equals("terreno")) {
                            reporteadd.put("terreno", "X");
                        } else {
                            reporteadd.put("terreno", null);
                        }
                        if (i.getCodigo().equals("construccion")) {
                            reporteadd.put("construccion", "X");
                        } else {
                            reporteadd.put("construccion", null);
                        }
                    }
                    //TIPO OCUPACION
                    for (CatalogoItemInquilinato i : tipoOcupacionListSelect) {
                        if (i.getCodigo().equals("local_comer")) {
                            reporteadd.put("local", "X");
                        } else {
                            reporteadd.put("local", null);
                        }
                        if (i.getCodigo().equals("garaje")) {
                            reporteadd.put("garaje", "X");
                        } else {
                            reporteadd.put("garaje", null);
                        }
                        if (i.getCodigo().equals("agricola")) {
                            reporteadd.put("agricola", "X");
                        } else {
                            reporteadd.put("agricola", null);
                        }
                        if (i.getCodigo().equals("vivienda")) {
                            reporteadd.put("vivienda", "X");
                        } else {
                            reporteadd.put("vivienda", null);
                        }
                    }
                    //ocupacion terreno
                    for (CatalogoItemInquilinato i : ocupacionTerrenoListSelect) {
                        if (i.getCodigo().equals("total")) {
                            reporteadd.put("totalTe", "X");
                        } else {
                            reporteadd.put("totalTe", null);
                        }
                        if (i.getCodigo().equals("parcial")) {
                            reporteadd.put("parcialTe", "X");
                        } else {
                            reporteadd.put("parcialTe", null);
                        }
                    }
                    //ocupacionConstruccionListSelect
                    for (CatalogoItemInquilinato i : ocupacionConstruccionListSelect) {
                        if (i.getCodigo().equals("parcial")) {
                            reporteadd.put("parcialCo", "X");
                        } else {
                            reporteadd.put("parcialCo", null);
                        }
                        if (i.getCodigo().equals("total")) {
                            reporteadd.put("totalCo", "X");
                        } else {
                            reporteadd.put("totalCo", null);
                        }
                    }
//                    reporteadd.put("SUBREPORT_DIR_TITLE", path + "reportes/");
                    reporteadd.put("SUBREPORT_DIR", JsfUtil.getRealPath(SisVars.REPORTES + "/"));
                    ss.addParametrosReportes(reporteadd);
                }
                contador = contador + 1;
            }
            if (Utils.isNotEmpty(ss.getReportes())) {
                ss.setAgregarReporte(true);
            }
            JsfUtil.redirectNewTab(SisVars.urlbase + "Documento");
        } else {
            JsfUtil.addInformationMessage("", "NO HAY DATOS");
        }
    }

    public String showDocument1(String url, String type) {
        String cadena = "";
        if (url != null && url.trim().length() > 0) {
            cadena = SisVars.urlbase + "showDocuments?idDoc=" + url + "&type=" + type;
        } else {
            System.out.println("VACIO");
            cadena = null;
        }
        return cadena;
    }

    public void generarReporteIndividual() {
        ss.instanciarParametros();
        List<FotoPredio> fotos = null;
        System.out.println("inquilinoDetalleSeleccionado.getId()" + inquilinoDetalleSeleccionado.getId());
        fotos = em.findAll(Querys.getFotosInquilinato, new String[]{"idinquilino"}, new Object[]{BigInteger.valueOf(inquilinoDetalleSeleccionado.getId())});
        System.out.println("size: " + fotos);
//        String cadena = showDocument1(fotos.get(0).getTipoLegal().toString(), fotos.get(0).getDescripcion());

        ss.setNombreSubCarpeta("/inquilinato/");
//        System.out.println("omegaUploader.streamFile(fotos.get(0).getId()): " + omegaUploader.streamFile(fotos.get(0).getRaiz().longValue()));
//        System.out.println("CADEA: " + cadena);
        if (!fotos.isEmpty()) {
            ss.agregarParametro("fotoInquilinato", omegaUploader.streamFile(fotos.get(0).getFileOid()));
        } else {
            ss.agregarParametro("fotoInquilinato", null);
        }

        ss.setNombreReporte("fichaInquilinato");
        ss.setNombreDocumento("fichaInquilinato");
        ss.agregarParametro("LOGO", JsfUtil.getRealPath(SisVars.sisLogo));
        ss.agregarParametro("TITULO", SisVars.NOMBREMUNICIPIO);
        ss.agregarParametro("LOGO_1", JsfUtil.getRealPath(SisVars.sisLogo1));
        ss.agregarParametro("idDetalleInquilino", inquilinoDetalleSeleccionado.getId());
        ss.agregarParametro("condicionArrendamiento", traerCatalogoConttenado(inquilinoDetalleSeleccionado.getCondicionArrendamiento()));
        ss.agregarParametro("espacioArrendado", traerCatalogoConttenado(inquilinoDetalleSeleccionado.getEspacioArrendamiento()));
        ss.agregarParametro("tipoOcupacion", traerCatalogoConttenado(inquilinoDetalleSeleccionado.getTipoOcupacion()));
        ss.agregarParametro("ocupacionTerreno", traerCatalogoConttenado(inquilinoDetalleSeleccionado.getOcupacionTerreno()));
        ss.agregarParametro("ocupacionConstruccion", traerCatalogoConttenado(inquilinoDetalleSeleccionado.getOcupacionConstruccion()));
        ss.setImprimir(true);
        JsfUtil.redirectNewTab(SisVars.urlbase + "Documento");
    }

    public void validaMayorCero() {
        if (inquilinoDetalle != null) {
            if (inquilinoDetalle.getAreaConstruccionArrendada() != null) {
                if (inquilinoDetalle.getAreaConstruccionArrendada().doubleValue() > 0) {
                    bandera = Boolean.TRUE;
                } else {
                    bandera = Boolean.FALSE;
                }
            }
        }
    }

    public void guardarInquilino() {
        System.out.println("ENTRA AL METODO");
        System.out.println("ENTRA AL METODO: " + inquilinoDetalle.getAreaConstruccionArrendada().doubleValue());
        if (bandera == Boolean.TRUE) {
            if (predioSeleccionado != null) {
                inquilinoCabecera.setPredio(predioSeleccionado);
                inquilinoCabecera.setFecha(new Date());
                inquilinoCabecera.setEstado(Boolean.TRUE);
                System.out.println("inquilinoCabecera: " + inquilinoCabecera.getPredio());
                inquilinoCabecera = inquilinatoService.create(inquilinoCabecera);
                inquilinoDetalle.setInquilinatoCabecera(inquilinoCabecera);
                inquilinoDetalle.setEstado(Boolean.TRUE);
                inquilinoDetalle.getInquilinatoCabecera().getPredio().setCatPredioS6(s6);
                inquilinoDetalle.setOcupacionConstruccion(listaCatalogo(ocupacionConstruccionListSelect));
                inquilinoDetalle.setOcupacionTerreno(listaCatalogo(ocupacionTerrenoListSelect));
                inquilinoDetalle.setNivelConstruccion(nivelSelect != null ? BigInteger.valueOf(nivelSelect.getId()) : null);
                inquilinoDetalle.setTipoOcupacion(listaCatalogo(tipoOcupacionListSelect));
                inquilinoDetalle.setEspacioArrendamiento(listaCatalogo(espacioArrendadoListSelect));
                inquilinoDetalle.setCondicionArrendamiento(listaCatalogo(condicionArrendamientoListSelect));
                inquilinoDetalle.setNumeroBloque(bloqueSelect != null ? BigInteger.valueOf(bloqueSelect.getId()) : null);
                inquilinatoDetalleService.create(inquilinoDetalle);
                JsfUtil.addInformationMessage("", "Se registró con éxito");
                limpiarNuevoRegistro();
                inquilinos = inquilinatoService.listaInquilinosActivos();
                JsfUtil.executeJS("PF('dlgNuevoInquilino').hide()");
            } else {
                JsfUtil.addInformationMessage("", "Debe seleccionar un predio");
            }
        } else {
            JsfUtil.addInformationMessage("", "EL AREA CONSTRUCCIÒN ARRENDADA DEBE SER MAYOR A CERO");
        }
    }

    public String listaCatalogo(List<CatalogoItemInquilinato> listaCatalogo) {
        String cadena = "";
        int contador = 0;
        for (CatalogoItemInquilinato item : listaCatalogo) {
            if (contador == 0) {
                cadena = item.getId().toString();
            } else {
                cadena = cadena + "," + item.getId().toString();
            }
            contador = contador + 1;
        }
        return cadena;
    }

    public String traerCatalogoConttenado(String cadena) {
        int contador = 0;
        List<String> lista = new ArrayList();
        String textoConcatenado = "";
        String[] result = cadena.split(",");
        lista = Arrays.asList(result);
        for (String item : lista) {
            if (!item.isEmpty()) {
                CatalogoItemInquilinato catalogoItem = catalogoItemService.find(Long.parseLong(item));
                if (contador == 0) {
                    textoConcatenado = catalogoItem.getDescripcion();
                } else {
                    textoConcatenado = textoConcatenado + "," + catalogoItem.getDescripcion();
                }
                contador = contador + 1;
            }
        }
        return textoConcatenado;
    }

    public List<CatalogoItemInquilinato> traerCatalogo(String cadena) {
        List<String> lista = new ArrayList();
        List<CatalogoItemInquilinato> catalogo = new ArrayList();
        String[] result = cadena.split(",");
        lista = Arrays.asList(result);
        for (String item : lista) {
            if (!item.isEmpty()) {
                CatalogoItemInquilinato catalogoItem = catalogoItemService.find(Long.parseLong(item));
                if (catalogoItem.getEstado() == Boolean.TRUE) {
                    catalogo.add(catalogoItem);
                }
            }
        }
        return catalogo;
    }

    public void buscarPredioPropietarios() {
        if (claveBuscar != null && !claveBuscar.isEmpty()) {
            System.out.println("Buscar por identificacion");
            propietariosBuscar = inquilinatoDetalleService.listaPropietarios(claveBuscar);
            System.out.println("propietariosBuscar: " + propietariosBuscar.size());
        }
        if (nombreCompleto != null && !nombreCompleto.isEmpty()) {
            System.out.println("Buscar por nombre");
            propietariosBuscar = inquilinatoDetalleService.listaPropietariosNombre(nombreCompleto);
            System.out.println("propietariosBuscar: " + propietariosBuscar.size());
        }
    }

    public void buscarPredio(CatPredio pred) {
        predioSeleccionado = pred;
        s6 = predioSeleccionado.getCatPredioS6();
        System.out.println("propietarios: " + predioSeleccionado.getCatPredioS6());
        if (predioSeleccionado != null) {
            propietarios = this.getCiudadano((List<CatPredioPropietario>) predioSeleccionado.getCatPredioPropietarioCollection());
//            System.out.println("EDIFICACIONES: " + predioSeleccionado.getcon);
        } else {
            JsfUtil.addInformationMessage("", "NO SE ENCONTRARON DATOS");
        }
    }

    public void calcularOcupacionConstruccion() {
        if (predioSeleccionado.getCatPredioEdificacionCollection().size() == 1) {
            CatPredioEdificacion edificacion = new CatPredioEdificacion();
            for (CatPredioEdificacion item : predioSeleccionado.getCatPredioEdificacionCollection()) {
                System.out.println("item.getNoEdificacion(): " + item.getNoEdificacion());
                System.out.println("numeroBloque.intValue(): " + bloqueSelect.getNoEdificacion().intValue());
                if (item.getNoEdificacion().intValue() == bloqueSelect.getNoEdificacion().intValue()) {
                    edificacion = item;
                }
            }
            if (ocupacionConstruccionListSelect.get(0).getDescripcion().equals("TOTAL")) {
                inquilinoDetalle.setAreaConstruccionArrendada(edificacion.getAreaBloque());
            }
            if (ocupacionConstruccionListSelect.get(0).getDescripcion().equals("PARCIAL")) {
                inquilinoDetalle.setAreaConstruccionArrendada(BigDecimal.ZERO);
            }
        } else {
            inquilinoDetalle.setAreaConstruccionArrendada(BigDecimal.ZERO);
            JsfUtil.addWarningMessage("", "Debe seleccionar una opcion");
        }
    }

    public void calcularOcupacionTerreno() {
        if (ocupacionTerrenoListSelect.size() == 1) {
            BigDecimal totalAreaUsada = BigDecimal.ZERO;
            List<InquilinatoDetalle> inquilinatos = inquilinatoDetalleService.inquilinatosPredios(predioSeleccionado.getClaveCat());
            if (ocupacionTerrenoListSelect.get(0).getDescripcion().equals("TOTAL")) {
//                for (InquilinatoDetalle detalle : inquilinatos) {
//                    totalAreaUsada = totalAreaUsada.add(detalle.getAreaTerrenoArrendada());
//                }
//                System.out.println("AREA SOLAR: " + predioSeleccionado.getAreaSolar());
//                System.out.println("totalAreaUsada: " + totalAreaUsada);
//                if (predioSeleccionado.getAreaSolar().doubleValue() > totalAreaUsada.doubleValue()) {
//                    inquilinoDetalle.setAreaTerrenoArrendada(predioSeleccionado.getAreaSolar().subtract(totalAreaUsada));
//                    System.out.println("1");
//                }
//                if (predioSeleccionado.getAreaSolar().doubleValue() == totalAreaUsada.doubleValue()) {
//                    JsfUtil.addWarningMessage("", "TODA EL AREA SOLAR A SIDO USADA");
//                    inquilinoDetalle.setAreaTerrenoArrendada(BigDecimal.ZERO);
//                }
//                if (totalAreaUsada.doubleValue() == 0) {
//                    inquilinoDetalle.setAreaTerrenoArrendada(predioSeleccionado.getAreaSolar());
//                }
//                if (inquilinatos.isEmpty()) {
                inquilinoDetalle.setAreaTerrenoArrendada(predioSeleccionado.getAreaSolar());
//                    System.out.println("vacio");
//                }
            } else {
                inquilinoDetalle.setAreaTerrenoArrendada(BigDecimal.ZERO);
            }
        } else {
            JsfUtil.addInformationMessage("", "Solo debe seleccionar una ocupacion terreno");
        }
    }

    public void cargarNiveles() {
        System.out.println("bloqueSelect: " + bloqueSelect);
        niveles = inquilinatoDetalleService.cargarNivels(bloqueSelect);
    }

    public void validarAreaTotal() {
        if (inquilinoDetalle.getAreaTerrenoArrendada() != null) {
            if (inquilinoDetalle.getAreaTerrenoArrendada().doubleValue() > predioSeleccionado.getAreaSolar().doubleValue()) {
                JsfUtil.addInformationMessage("", "El valor digitado no debe ser mayor al area solar");
            }
//                List<InquilinatoDetalle> inquilinatos = inquilinatoDetalleService.inquilinatosPredios(predioSeleccionado.getClaveCat());
//                BigDecimal totalAreaUsada = BigDecimal.ZERO;
//                if (ocupacionTerrenoListSelect.get(0).getDescripcion().equals("PARCIAL")) {
//                    for (InquilinatoDetalle detalle : inquilinatos) {
//                        totalAreaUsada = totalAreaUsada.add(detalle.getAreaTerrenoArrendada());
//                    }
//                    if (inquilinoDetalle.getAreaTerrenoArrendada().doubleValue() + totalAreaUsada.doubleValue() > predioSeleccionado.getAreaSolar().doubleValue()) {
//                        JsfUtil.addInformationMessage("", "No debe exceder al area total");
//                        System.out.println("aqio");
//                    } else {
//                        System.out.println("si");
//                    }
//                } else {
//                    JsfUtil.addWarningMessage("", "No debe exceder el area total");
//                }
//            } else {
//                JsfUtil.addInformationMessage("", "El valor digitado no debe ser mayor al area solar");
//            }

        }
    }

    public void buscarInquilinos() {
        if (crieterioFiltro == 0) {
            inquilinos = inquilinatoService.buscarInquilinoCriterio("", 0);
        } else {
            inquilinos = inquilinatoService.buscarInquilinoCriterio(campoBuscar, crieterioFiltro);
        }
//        if (crieterioFiltro == 1) {
//            inquilinos = inquilinatoService.buscarInquilinoCriterio(campoBuscar, 1);
//        }
//        if (crieterioFiltro == 2) {
//            inquilinos = inquilinatoService.buscarInquilinoCriterio(campoBuscar, 2);
//        }
//        if (crieterioFiltro == 3) {
//            inquilinos = inquilinatoService.buscarInquilinoCriterio(campoBuscar, 3);
//        }
//        if (crieterioFiltro == 1) {
//            inquilinos = inquilinatoService.buscarInquilinoCriterio(campoBuscar, 1);
//        }
//        if (crieterioFiltro == 2) {
//            inquilinos = inquilinatoService.buscarInquilinoCriterio(campoBuscar, 2);
//        }
//        if (crieterioFiltro == 3) {
//            inquilinos = inquilinatoService.buscarInquilinoCriterio(campoBuscar, 3);
//        }
//        if (crieterioFiltro == 4) {
//            inquilinos = inquilinatoService.buscarInquilinoCriterio(campoBuscar, 4);
//        }
        if (crieterioFiltro == 4) {
            inquilinos = inquilinatoService.buscarInquilinoCriterio(campoBuscar, 4);
        }
        if (crieterioFiltro == 5) {
            inquilinos = inquilinatoService.buscarInquilinoCriterio(campoBuscar, 5);
        }

    }

    public void limpiarNuevoRegistro() {
        inquilinoDetalle = new InquilinatoDetalle();
        inquilinoCabecera = new InquilinatoCabecera();
        predioSeleccionado = new CatPredio();
        condicionArrendamientoList = inquilinatoService.traerCatalogoCategorias("cond_arrend");
        espacioArrendadoList = inquilinatoService.traerCatalogoCategorias("esp_arrend");
        tipoOcupacionList = inquilinatoService.traerCatalogoCategorias("tipo_ocupacion");
        ocupacionTerrenoList = inquilinatoService.traerCatalogoCategorias("ocupacion_terreno");
        ocupacionConstruccionList = inquilinatoService.traerCatalogoCategorias("ocupacion_construccion");
        condicionArrendamientoListSelect = new ArrayList<>();
        espacioArrendadoListSelect = new ArrayList<>();
        tipoOcupacionListSelect = new ArrayList<>();
        ocupacionTerrenoListSelect = new ArrayList<>();
        ocupacionConstruccionListSelect = new ArrayList<>();
        propietarios = new ArrayList<>();
    }

    public void limpiar() {
        claveBuscar = "";
        crieterioFiltro = 2;
        campoBuscar = "";
        inquilinos = inquilinatoService.buscarInquilinoCriterio("", 0);
        predioSeleccionado = new CatPredio();
    }

    public List<InquilinatoDetalle> getInquilinos() {
        return inquilinos;
    }

    public void setInquilinos(List<InquilinatoDetalle> inquilinos) {
        this.inquilinos = inquilinos;
    }

    public int getCrieterioFiltro() {
        return crieterioFiltro;
    }

    public void setCrieterioFiltro(int crieterioFiltro) {
        this.crieterioFiltro = crieterioFiltro;
    }

    public String getCampoBuscar() {
        return campoBuscar;
    }

    public void setCampoBuscar(String campoBuscar) {
        this.campoBuscar = campoBuscar;
    }

    public List<String> getNombresInquilinos() {
        return nombresInquilinos;
    }

    public void setNombresInquilinos(List<String> nombresInquilinos) {
        this.nombresInquilinos = nombresInquilinos;
    }

    public CatPredio getPredioSeleccionado() {
        return predioSeleccionado;
    }

    public void setPredioSeleccionado(CatPredio predioSeleccionado) {
        this.predioSeleccionado = predioSeleccionado;
    }

    public String getClaveBuscar() {
        return claveBuscar;
    }

    public void setClaveBuscar(String claveBuscar) {
        this.claveBuscar = claveBuscar;
    }

    public InquilinatoDetalle getInquilinoDetalle() {
        return inquilinoDetalle;
    }

    public void setInquilinoDetalle(InquilinatoDetalle inquilinoDetalle) {
        this.inquilinoDetalle = inquilinoDetalle;
    }

    public InquilinatoCabecera getInquilinoCabecera() {
        return inquilinoCabecera;
    }

    public void setInquilinoCabecera(InquilinatoCabecera inquilinoCabecera) {
        this.inquilinoCabecera = inquilinoCabecera;
    }

    public List<CatPredioPropietario> getPropietarios() {
        return propietarios;
    }

    public void setPropietarios(List<CatPredioPropietario> propietarios) {
        this.propietarios = propietarios;
    }

    public List<CatalogoItemInquilinato> getCondicionArrendamientoList() {
        return condicionArrendamientoList;
    }

    public void setCondicionArrendamientoList(List<CatalogoItemInquilinato> condicionArrendamientoList) {
        this.condicionArrendamientoList = condicionArrendamientoList;
    }

    public List<CatalogoItemInquilinato> getEspacioArrendadoList() {
        return espacioArrendadoList;
    }

    public void setEspacioArrendadoList(List<CatalogoItemInquilinato> espacioArrendadoList) {
        this.espacioArrendadoList = espacioArrendadoList;
    }

    public List<CatalogoItemInquilinato> getTipoOcupacionList() {
        return tipoOcupacionList;
    }

    public void setTipoOcupacionList(List<CatalogoItemInquilinato> tipoOcupacionList) {
        this.tipoOcupacionList = tipoOcupacionList;
    }

    public List<CatalogoItemInquilinato> getOcupacionTerrenoList() {
        return ocupacionTerrenoList;
    }

    public void setOcupacionTerrenoList(List<CatalogoItemInquilinato> ocupacionTerrenoList) {
        this.ocupacionTerrenoList = ocupacionTerrenoList;
    }

    public List<CatalogoItemInquilinato> getOcupacionConstruccionList() {
        return ocupacionConstruccionList;
    }

    public void setOcupacionConstruccionList(List<CatalogoItemInquilinato> ocupacionConstruccionList) {
        this.ocupacionConstruccionList = ocupacionConstruccionList;
    }

    public List<CatalogoItemInquilinato> getCondicionArrendamientoListSelect() {
        return condicionArrendamientoListSelect;
    }

    public void setCondicionArrendamientoListSelect(List<CatalogoItemInquilinato> condicionArrendamientoListSelect) {
        this.condicionArrendamientoListSelect = condicionArrendamientoListSelect;
    }

    public List<CatalogoItemInquilinato> getEspacioArrendadoListSelect() {
        return espacioArrendadoListSelect;
    }

    public void setEspacioArrendadoListSelect(List<CatalogoItemInquilinato> espacioArrendadoListSelect) {
        this.espacioArrendadoListSelect = espacioArrendadoListSelect;
    }

    public List<CatalogoItemInquilinato> getTipoOcupacionListSelect() {
        return tipoOcupacionListSelect;
    }

    public void setTipoOcupacionListSelect(List<CatalogoItemInquilinato> tipoOcupacionListSelect) {
        this.tipoOcupacionListSelect = tipoOcupacionListSelect;
    }

    public List<CatalogoItemInquilinato> getOcupacionTerrenoListSelect() {
        return ocupacionTerrenoListSelect;
    }

    public void setOcupacionTerrenoListSelect(List<CatalogoItemInquilinato> ocupacionTerrenoListSelect) {
        this.ocupacionTerrenoListSelect = ocupacionTerrenoListSelect;
    }

    public List<CatalogoItemInquilinato> getOcupacionConstruccionListSelect() {
        return ocupacionConstruccionListSelect;
    }

    public void setOcupacionConstruccionListSelect(List<CatalogoItemInquilinato> ocupacionConstruccionListSelect) {
        this.ocupacionConstruccionListSelect = ocupacionConstruccionListSelect;
    }

    public Short getNumeroBloque() {
        return numeroBloque;
    }

    public void setNumeroBloque(Short numeroBloque) {
        this.numeroBloque = numeroBloque;
    }

    public CatPredioS6 getS6() {
        return s6;
    }

    public void setS6(CatPredioS6 s6) {
        this.s6 = s6;
    }

    public void setInquilinosReporte(List<InquilinatoDetalle> inquilinosReporte) {
        this.inquilinosReporte = inquilinosReporte;
    }

    public GeDocumentos getDocumento() {
        return documento;
    }

    public void setDocumento(GeDocumentos documento) {
        this.documento = documento;
    }

    public LazyModel<GeDocumentos> getDocumentos() {
        return documentos;
    }

    public void setDocumentos(LazyModel<GeDocumentos> documentos) {
        this.documentos = documentos;
    }

    public String getTipoDoc() {
        return tipoDoc;
    }

    public void setTipoDoc(String tipoDoc) {
        this.tipoDoc = tipoDoc;
    }

    public String getObservacionHistorico() {
        return observacionHistorico;
    }

    public void setObservacionHistorico(String observacionHistorico) {
        this.observacionHistorico = observacionHistorico;
    }

    public CatPredioEdificacion getBloqueSelect() {
        return bloqueSelect;
    }

    public void setBloqueSelect(CatPredioEdificacion bloqueSelect) {
        this.bloqueSelect = bloqueSelect;
    }

    public List<CtlgItem> getNiveles() {
        return niveles;
    }

    public void setNiveles(List<CtlgItem> niveles) {
        this.niveles = niveles;
    }

    public CtlgItem getNivelSelect() {
        return nivelSelect;
    }

    public void setNivelSelect(CtlgItem nivelSelect) {
        this.nivelSelect = nivelSelect;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public List<CatPredioPropietario> getPropietariosBuscar() {
        return propietariosBuscar;
    }

    public void setPropietariosBuscar(List<CatPredioPropietario> propietariosBuscar) {
        this.propietariosBuscar = propietariosBuscar;
    }

    public List<String> getNombresPropietariosActivos() {
        return nombresPropietariosActivos;
    }

    public void setNombresPropietariosActivos(List<String> nombresPropietariosActivos) {
        this.nombresPropietariosActivos = nombresPropietariosActivos;
    }

    public int getPeriodo() {
        return periodo;
    }

    public void setPeriodo(int periodo) {
        this.periodo = periodo;
    }

    public InquilinatoDetalle getInquilinoDetalleSeleccionado() {
        return inquilinoDetalleSeleccionado;
    }

    public void setInquilinoDetalleSeleccionado(InquilinatoDetalle inquilinoDetalleSeleccionado) {
        this.inquilinoDetalleSeleccionado = inquilinoDetalleSeleccionado;
    }

    public LazyModel<GeDocumentos> getFotos() {
        return fotos;
    }

    public void setFotos(LazyModel<GeDocumentos> fotos) {
        this.fotos = fotos;
    }

    public Integer getEstadoInquilino() {
        return estadoInquilino;
    }

    public void setEstadoInquilino(Integer estadoInquilino) {
        this.estadoInquilino = estadoInquilino;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Date getFechaHasta() {
        return fechaHasta;
    }

    public void setFechaHasta(Date fechaHasta) {
        this.fechaHasta = fechaHasta;
    }

    public List<FotoPredio> getFotosPredios() {
        return fotosPredios;
    }

    public void setFotosPredios(List<FotoPredio> fotosPredios) {
        this.fotosPredios = fotosPredios;
    }

}
