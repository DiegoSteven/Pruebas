/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.origami.sgm.bpm.managedbeans.cementerios;

import com.origami.common.util.FilesUtil;
import com.origami.common.util.JsfUtil;
import com.origami.common.util.Utils;
import com.origami.session.ServletSession;
import com.origami.session.UserSession;
import com.origami.sgm.database.Querys;
import com.origami.sgm.entities.CemCatalogo;
import com.origami.sgm.entities.CemCatalogoItem;
import com.origami.sgm.entities.CemDocumento;
import com.origami.sgm.entities.CemFoto;
import com.origami.sgm.entities.CemInventario;
import com.origami.sgm.services.ejbs.arriendo.CementerioService;
import com.origami.sgm.services.ejbs.censocat.OmegaUploader;
import com.origami.entitymanager.Entitymanager;
import java.io.IOException;
import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.primefaces.event.FileUploadEvent;

/**
 *
 * @author eduar
 */
@Named
@ViewScoped
public class FichaCementerio implements Serializable {

    private static final Logger LOG = Logger.getLogger(FichaCementerio.class.getName());

    @Inject
    private UserSession us;
    @Inject
    private ServletSession ss;
    @Inject
    private CementerioService serv;
    @Inject
    private Entitymanager manager;
    @Inject
    private OmegaUploader upload;

    private Long idFicha;
    private CemCatalogo catalogo;
    private Boolean editar = false;
    private String titulo;
    private CemFoto foto;
    private CemDocumento documento;
    private CemInventario cementerio;

    private List<CemFoto> fotos;
    private List<CemDocumento> documentos;
    private Map<String, Object> map;
    private List<CemCatalogoItem> cementerios;
    private List<CemCatalogoItem> lugares;
    private List<CemCatalogoItem> sectores;
    private List<CemCatalogoItem> tipos;
    //private LazyModel<CatPredio> predios;

    @PostConstruct
    protected void load() {
        try {
            if (ss.getParametros() != null) {
                if (ss.tieneParametro("ficha")) {
                    titulo = "Visualizar Ficha de Cementerio";
                    if (ss.tieneParametro("editar")) {
                        System.out.println("//  boolean: " + ss.getParametro("editar").toString());
                        editar = Boolean.valueOf(ss.getParametro("editar").toString());
                        if (editar) {
                            titulo = "Editar Ficha de Cementerio";
                        }
                    }
                    idFicha = Long.valueOf(ss.getParametro("ficha").toString());
                    cementerio = serv.find(idFicha);
                    //predios = new LazyModel<>(CatPredio.class);
                    //predios.getFilterss().put("estado", 'A');
                    this.cargarListas();
                    this.cargarFotos();
                    this.cargarDocumentos();
                } else {
                    JsfUtil.redirectFaces("/vistaprocesos/cementerios/inventario.xhtml");
                }
            } else {
                JsfUtil.redirectFaces("/vistaprocesos/cementerios/inventario.xhtml");
            }
        } catch (NumberFormatException e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    public void cargarListas() {
        try {
            map = new HashMap<>();
            map.put("codigo", "cem.cementerios");
            catalogo = manager.findObjectByParameter(CemCatalogo.class, map);
            map = new HashMap<>();
            map.put("catalogo", catalogo);
            cementerios = manager.findObjectEntCopyList(CemCatalogoItem.class, map);

            map = new HashMap<>();
            map.put("codigo", "cem.lugar");
            catalogo = manager.findObjectByParameter(CemCatalogo.class, map);
            map = new HashMap<>();
            map.put("catalogo", catalogo);
            lugares = manager.findObjectEntCopyList(CemCatalogoItem.class, map);

            map = new HashMap<>();
            map.put("codigo", "cem.sector");
            catalogo = manager.findObjectByParameter(CemCatalogo.class, map);
            map = new HashMap<>();
            map.put("catalogo", catalogo);
            sectores = manager.findObjectEntCopyList(CemCatalogoItem.class, map);

            map = new HashMap<>();
            map.put("codigo", "cem.propiedad");
            catalogo = manager.findObjectByParameter(CemCatalogo.class, map);
            map = new HashMap<>();
            map.put("catalogo", catalogo);
            tipos = manager.findObjectEntCopyList(CemCatalogoItem.class, map);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    public void cargarFotos() {
        try {
            fotos = manager.findAll(Querys.getFotosCementerio, new String[]{"idCementerio"},
                    new Object[]{cementerio.getId()});
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    public void cargarDocumentos() {
        try {
            documentos = manager.findAll(Querys.getDocsCementerio, new String[]{"idCementerio"},
                    new Object[]{cementerio.getId()});
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    public void redirecGeoportal(String clavePredial) {
        try {
            String url = "https://gisimi.ibarra.gob.ec/GsVisor.php/sfGuardAuth/IngresoExternoEmb?"
                    + "username=SISAC&password=SISAC&clave_catastral=" + clavePredial;
            JsfUtil.redirectNewTab(url);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    public String completarCeros(Number n, Integer numCaracteres) {
        try {
            if (n != null) {
                return Utils.completarCadenaConCeros(n.toString(), numCaracteres);
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Completar con ceros", e);
        }
        return "";
    }

    public void guardarCambios() {
        try {
            //cementerio = (CemInventario) manager.saveAll(cementerio);
            cementerio.setFechaUltimaModificacion(new Date());
            cementerio.setUsuarioUltimaModificacion(us.getNameUser());
            System.out.println("// cementerio: " + cementerio);
            serv.edit(cementerio);
            //cementerio = serv.create(cementerio);
            JsfUtil.addInformationMessage("", "Cambios guardados con exito.");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    public void showDlgFoto() {
        try {
            JsfUtil.update("frmSubFotos");
            JsfUtil.executeJS("PF('dlgSubida').show();");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    public void handleFileUpload(FileUploadEvent event) {
        try {
            Long oid = upload.uploadFile(FilesUtil.copyFileServer1(event),
                    event.getFile().getFileName(), event.getFile().getContentType());
            if (oid != null) {
                foto = new CemFoto();
                foto.setNombre(event.getFile().getFileName());
                foto.setContentType(event.getFile().getContentType());
                foto.setDescripcion(event.getFile().getContentType());
                foto.setFileOid(oid);
                foto.setCementerio(cementerio);
                foto.setEstado(true);
                foto.setFechaCarga(new Date());
                foto.setUsuarioCarga(us.getName_user());
                foto = manager.persist(foto);
                if (foto != null && foto.getId() != null) {
                    System.out.println("Foto Guardada... " + "Foto: " + foto.getNombre() + ", oid: " + oid);
                    JsfUtil.addInformationMessage("Nota", "Foto guardada satisfactoriamente.");
                    this.cargarFotos();
                    JsfUtil.executeJS("PF('dlgSubida').hide();");
                } else {
                    JsfUtil.addWarningMessage("", "No se pudo guardar la imagen.");
                }
            } else {
                JsfUtil.addErrorMessage("Archivo", "Ocurrio un error al cargar archivo: " + event.getFile().getFileName());
            }
        } catch (IOException e) {
            LOG.log(Level.SEVERE, null, e);
            JsfUtil.addErrorMessage("", "Error al guardar la imagen.");
        }
    }

    public void showDlgDocumento() {
        try {
            documento = new CemDocumento();
            JsfUtil.update("frmSubirDoc");
            JsfUtil.executeJS("PF('dlgSubirDoc').show();");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    public void handleFileUploadDoc(FileUploadEvent event) {
        try {
            Long oid = upload.uploadFile(FilesUtil.copyFileServer1(event),
                    event.getFile().getFileName(), event.getFile().getContentType());
            if (oid != null) {
                documento.setCementerio(cementerio);
                documento.setContentType(event.getFile().getContentType());
                documento.setEstado(true);
                documento.setFechaCarga(new Date());
                documento.setFileOid(oid);
                documento.setNombre(event.getFile().getFileName());
                documento.setRutaDocumento(documento.getContentType());
                documento.setUsuarioCarga(us.getName_user());
                documento = manager.persist(documento);
                if (documento != null && documento.getId() != null) {
                    System.out.println("Documento guardado... " + "Archivo: " + documento.getNombre() + ", oid: " + oid);
                    JsfUtil.addInformationMessage("Nota", "Documento guardado satisfactoriamente.");
                    this.cargarDocumentos();
                    JsfUtil.executeJS("PF('dlgSubirDoc').hide();");
                } else {
                    JsfUtil.addWarningMessage("", "No se pudo guardar el archivo.");
                }
            } else {
                JsfUtil.addErrorMessage("Archivo", "Ocurrio un error al cargar archivo: " + event.getFile().getFileName());
            }
        } catch (IOException e) {
            LOG.log(Level.SEVERE, null, e);
            JsfUtil.addErrorMessage("", "Error al subir el documento.");
        }
    }

    public void inactivarFoto() {
        try {
            if (foto != null && foto.getId() != null) {
                foto.setEstado(false);
                manager.update(foto);
                upload.deleteFile(foto.getFileOid());
                JsfUtil.addInformationMessage("Nota", "Foto eliminada.");
                this.cargarFotos();
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    public void inactivarDoc(CemDocumento delete) {
        try {
            delete.setEstado(false);
            manager.update(delete);
            upload.deleteFile(delete.getFileOid());
            JsfUtil.addInformationMessage("Nota", "Documento eliminado.");
            this.cargarDocumentos();
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    public CemInventario getCementerio() {
        return cementerio;
    }

    public void setCementerio(CemInventario cementerio) {
        this.cementerio = cementerio;
    }

    /*public LazyModel<CatPredio> getPredios() {
        return predios;
    }

    public void setPredios(LazyModel<CatPredio> predios) {
        this.predios = predios;
    }*/
    public List<CemCatalogoItem> getCementerios() {
        return cementerios;
    }

    public void setCementerios(List<CemCatalogoItem> cementerios) {
        this.cementerios = cementerios;
    }

    public List<CemCatalogoItem> getLugares() {
        return lugares;
    }

    public void setLugares(List<CemCatalogoItem> lugares) {
        this.lugares = lugares;
    }

    public List<CemCatalogoItem> getSectores() {
        return sectores;
    }

    public void setSectores(List<CemCatalogoItem> sectores) {
        this.sectores = sectores;
    }

    public List<CemCatalogoItem> getTipos() {
        return tipos;
    }

    public void setTipos(List<CemCatalogoItem> tipos) {
        this.tipos = tipos;
    }

    public Boolean getEditar() {
        return editar;
    }

    public void setEditar(Boolean editar) {
        this.editar = editar;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public List<CemFoto> getFotos() {
        return fotos;
    }

    public void setFotos(List<CemFoto> fotos) {
        this.fotos = fotos;
    }

    public List<CemDocumento> getDocumentos() {
        return documentos;
    }

    public void setDocumentos(List<CemDocumento> documentos) {
        this.documentos = documentos;
    }

    public CemFoto getFoto() {
        return foto;
    }

    public void setFoto(CemFoto foto) {
        this.foto = foto;
    }

    public CemDocumento getDocumento() {
        return documento;
    }

    public void setDocumento(CemDocumento documento) {
        this.documento = documento;
    }

}
