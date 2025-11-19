/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.managedbeans.component;

import com.origami.app.AppConfig;
import com.origami.app.config.MainConfig;
import com.origami.catastro.extras.geotx.model.BloquePredio;
import com.origami.common.util.EntityBeanCopy;
import com.origami.common.util.FilesUtil;
import com.origami.common.util.JsfUtil;
import com.origami.common.util.Utils;
import com.origami.entitymanager.Entitymanager;
import com.origami.session.ServletSession;
import com.origami.session.UserSession;
import com.origami.sgm.entities.*;
import com.origami.sgm.entities.models.EstadosPredio;
import com.origami.sgm.services.ejbs.catastro.CatPredioEdificacionPropService;
import com.origami.sgm.services.ejbs.censocat.OmegaUploader;
import com.origami.sgm.services.ejbs.censocat.UploadFotoBean;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.event.NodeSelectEvent;
import org.primefaces.model.DefaultTreeNode;
import org.primefaces.model.TreeNode;

import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author elcid
 */
@Named(value = "bloques")
@ViewScoped
public class BloquesView implements Serializable {

    /**
     *
     */
    protected static final Logger LOG = Logger.getLogger(BloquesView.class.getName());

    /**
     *
     */
    @Inject
    protected CatastroServices catast;

    /**
     *
     */
    @Inject
    protected OmegaUploader fserv;

    /**
     *
     */
    @Inject
    protected UploadFotoBean fotoBean;

    /**
     *
     */
    @Inject
    protected AppConfig conf;

    /**
     *
     */
    protected MainConfig mainConfig;

    /**
     *
     */
    @Inject
    protected Entitymanager manager;

    /**
     *
     */
    protected TreeNode nodo;

    /**
     *
     */
    protected TreeNode selectedNodo;
    private Integer nodeIndex = 0;

    /**
     *
     */
    protected List<FotoPredio> fotos;

    /**
     *
     */
    protected FotoPredio foto;

    /**
     *
     */
    protected List<FotoPredio> idFotoPredio;

    /**
     *
     */
    protected Boolean nuevo;

    /**
     *
     */
    protected CatPredioEdificacion bloq;

    /**
     *
     */
    protected String idCatPredioBloq;

    /**
     *
     */
    protected String idPredio;

    /**
     *
     */
    protected String esNuevo;

    /**
     *
     */
    protected String ver;

    /**
     *
     */
    protected String noPersist;

    /**
     *
     */
    protected Boolean esVer;

    /**
     *
     */
    protected Integer padreItem;

    /**
     *
     */
    protected Integer hijoItem;

    /**
     *
     */
    protected String Caracteristica;

    /**
     *
     */
    protected List<CatPredioEdificacion> seleccionados;

    // CATEGORIAS DE CONSTRUCCION
    /**
     *
     */
    protected CatEdfCategProp categoriaConst;

    /**
     *
     */
    protected CatEdfProp propiedadCategoria;

    /**
     *
     */
    protected List<CatEdfCategProp> categProp;

    /**
     *
     */
    protected List<CatEdfProp> prop;

    // categorias de construccion es por la columna orden
    /**
     *
     */
    protected Integer estructura = 1;

    /**
     *
     */
    protected Integer pared = 6;

    /**
     *
     */
    protected Integer revExterior = 10;

    /**
     *
     */
    protected Integer revInterior = 11;

    /**
     *
     */
    protected Integer puertas = 15;

    /**
     *
     */
    protected Integer ventanas = 16;

    /**
     *
     */
    protected Integer vidrios = 17;

    /**
     *
     */
    protected Integer cubreVentanas = 18;

    /**
     *
     */
    protected Integer CUBIERTA = 8;

    /**
     *
     */
    protected Integer REBESTIMIENTO_CUBIERTA = 14;

    /**
     *
     */
    protected Integer COLUMNAS_Y_PILASTRAS = 2;

    /**
     *
     */
    protected Integer VIGAS_Y_CADENAS = 3;

    /**
     *
     */
    protected Integer ENTREPISO = 5;

    // Iterm de estructura es por la columna orden
    /**
     *
     */
    protected Integer aporticada = 1;

    /**
     *
     */
    protected Integer soportante = 2;

    /**
     *
     */
    protected Integer mixta = 3;

    /**
     *
     */
    protected Integer tipoEstructura;

    /**
     *
     */
    protected Boolean existePared = false;

    // NIVEL PISO
    /**
     *
     */
    protected CtlgItem nivel;

    /**
     *
     */
    protected BigDecimal areaNivel;

    /**
     *
     */
    protected Integer maxNivel = 0;

    /**
     *
     */
    @jakarta.inject.Inject
    protected CatastroServices catastroService;

    /**
     *
     */
    @Inject
    protected UserSession us;

    /**
     *
     */
    protected Long idTramite;

    /**
     *
     */
    protected String tramite;

    /**
     *
     */
    protected String nombreTabEdificacion;

    /**
     *
     */
    protected Integer transitorio = 0;

    /**
     *
     */
    @Inject
    protected BloquesDialogConf bloqueDlgCnf;

    /**
     *
     */
    @Inject
    private CatPredioEdificacionPropService propService;
    @Inject
    protected ServletSession ss;

    private BloquePredio geoBloque;
    private String keyGeoBloque = "geoBloque";
    private List<CatPredioEdificacionProp> caractEliminar;

    /**
     * La carga Incial de esta metodo esta sobreescrito en la BloquesIbarra.
     */
    public void initView() {
        try {
            if (!JsfUtil.isAjaxRequest()) {
                nuevo = Boolean.valueOf(esNuevo);
                esVer = Boolean.valueOf(ver);
                // por favor no comentar esta linea
                mainConfig = conf.getMainConfig();
                if (noPersist != null) {
                    transitorio = Integer.valueOf(noPersist);
                    bloqueDlgCnf.setTransitorio(Boolean.TRUE);
                }
                if (tramite != null) {
                    idTramite = Long.valueOf(tramite);
                }
                if (ss.tieneParametro(keyGeoBloque)) {
                    geoBloque = (BloquePredio) ss.getParametro(keyGeoBloque);
                }
                if (nuevo) {
                    bloq = new CatPredioEdificacion();
                    if (idPredio != null) {
                        bloq.setPredio((CatPredio) EntityBeanCopy.clone(catast.getPredioId(Long.valueOf(idPredio))));
                    } else {
                        idPredio = "-1";
                        bloq.setPredio(new CatPredio());
                    }
                    bloq.setUsuario(us.getName_user());
                    bloq.setEstado("A");
                    if (bloq.getPredio().getId() == null) {
                        CatPredio temp = (CatPredio) JsfUtil.getSessionBean("predioVirtual");
                        if (temp != null && Utils.isEmpty(temp.getCatPredioEdificacionCollection())) {
                            bloq.setNoEdificacion(Short.valueOf("1"));
                        } else {
                            bloq.setNoEdificacion(Short.valueOf("" + temp.getCatPredioEdificacionCollection().size()));
                        }
                    } else {
                        if (geoBloque != null) {
                            bloq.setNoEdificacion(geoBloque.getNumBloq());
                            bloq.setNumPisos(Short.valueOf("" + geoBloque.getOrderNiveles().size()));
                            for (com.origami.catastro.extras.geotx.model.Bloques nv : geoBloque.getOrderNiveles()) {
                                nivel = this.manager.find(CtlgItem.class, nv.getId_desc_piso());
                                areaNivel = nv.getArea();
                                this.agregarCaracteristicaNivel();
                            }
                            bloq.setAreaBloque(sumarAreaNiveles());
                            bloq.setAreaConsCenso(bloq.getAreaBloque());
                        } else {
                            bloq.setNoEdificacion(catast.obtenerNumEdificacion(bloq.getPredio()));
                        }
                    }

                } else {
                    // Bloque en edicion
                    if (idCatPredioBloq == null) {
                        return;
                    }
                    System.out.println(idCatPredioBloq);
                    bloq = (CatPredioEdificacion) JsfUtil.getSessionBean("bloque");
                    if (Long.valueOf(idCatPredioBloq) > 0 && bloq == null) {
                        bloq = catastroService.getPredioBloqueById(Long.valueOf(idCatPredioBloq));
                        if (bloq.getAnioCons() != null) {
                            this.devolver_edad(bloq.getAnioCons());
                        }
                        if (geoBloque != null) {
                            if (bloq.getPredio().getFichaMadre()) {
                                geoBloque.setNiveles(geoBloque.getOrderNiveles());
                            }
                            if (Utils.isNotEmpty(geoBloque.getNiveles())) {
                                for (com.origami.catastro.extras.geotx.model.Bloques nv : geoBloque.getNiveles()) {
                                    if (!Boolean.TRUE.equals(ver)) {
                                        CatEdificacionPisosDet niv = bloq.getNivel(nv.getOrden());
                                        System.out.println("Nivel " + niv);
                                        if (niv != null) {
                                            niv.setArea(nv.getArea_piso());
                                            Utils.setCollection(bloq.getCatEdificacionPisosDetCollection(), niv);
                                        } else {
                                            nivel = this.catast.getCtlgitemById(nv.getId_desc_piso());
                                            areaNivel = nv.getArea_piso();
                                            this.agregarCaracteristicaNivel();
                                        }
                                    }
                                    if (maxNivel < nv.getOrden().intValue()) {
                                        maxNivel = nv.getOrden().intValue();
                                    }
                                }
                            }
                        }
                        bloq.setAreaBloque(sumarAreaNiveles());
                    } else {
                        bloq = (CatPredioEdificacion) JsfUtil.getSessionBean("bloque");
                        JsfUtil.setSessionBean("bloque", null);
                        if (bloq == null) {
                            return;
                        }
                    }

                    for (CatPredioEdificacionProp catBloqueCaracteristica : bloq.getCatPredioEdificacionPropCollection()) {
                        if (catBloqueCaracteristica.getProp().getCategoria().getGuiOrden() == estructura) {
                            tipoEstructura = catBloqueCaracteristica.getProp().getOrden().intValue();
//                            break;
                        }
                        if (catBloqueCaracteristica.getProp().getCategoria().getGuiOrden() == pared) {
                            existePared = true;
                        }
                    }
                    cargarFotos();
                    validarCaracteristicasEdif();
                }
                llenarNodo();
                if (nodo != null && nodo.getChildCount() > 0) {
                    TreeNode node = (TreeNode) nodo.getChildren().get(nodeIndex);
                    node.setExpanded(true);
                }
                this.cargarDefult();
            }
        } catch (NumberFormatException ne) {
            LOG.log(Level.SEVERE, null, ne);
        }
    }

    /**
     * @param edf
     * @return
     */
    public List<CatPredioEdificacionProp> getCaracteristicasEdificacion(CatPredioEdificacion edf) {
        return catast.getCaracteristicasEdificacion(edf);
    }

    /**
     * @param obraEspecial
     */
    public void obraEspecial(CatBloqueObraEspecial obraEspecial) {
        Map<String, List<String>> params = new HashMap<>();
        List<String> p = new ArrayList<>();
        p.add(bloq.getId().toString());
        params.put("idBloque", p);
        p = new ArrayList<>();
        if (obraEspecial != null && obraEspecial.getId() != null) {
            p.add(obraEspecial.getId().toString());
        }
        params.put("idCatBloqueObraEspecial", p);
        p = new ArrayList<>();
        if (obraEspecial == null) {
            p.add("true");
        } else {
            p.add("false");
        }
        params.put("nuevo", p);
        Utils.openDialog("/resources/dialog/obraEspecial", params);
    }

    /**
     * @return
     */
    public Boolean validarCampos() {
        if (mainConfig.getFichaPredial().getMostrarPorcentajeEdificacion()) {
            if (!this.validarPorcentajes()) {
                return false;
            }
        }
        if (this.tipoEstructura == null) {
            JsfUtil.addErrorMessage("Advertencia", "Debe seleccionar el tipo de estructura.");
            return false;
        }
        if (this.bloq.getNumPisos() == null) {
            JsfUtil.addErrorMessage("Advertencia", "Debe ingresar el Número de Pisos");
            return false;
        }
        if (this.bloq.getEstadoConservacion() == null) {
            JsfUtil.addErrorMessage("Advertencia", "Debe ingresar el Estado Conservación");
            return false;
        }
        if (this.bloq.getAnioCons() == null) {
            JsfUtil.addErrorMessage("Advertencia", "Debe ingresar el Año Construcción");
            return false;
        }
        if (this.bloq.getAnioCons() < 1000) {
            JsfUtil.addErrorMessage("Advertencia", "Año Construcción no es valido.");
            return false;
        }
        if (!mainConfig.getFichaPredial().getRedenerFichaIb()) {
            if (this.bloq.getAreaConsCenso() == null) {
                JsfUtil.addErrorMessage("Advertencia", "Debe ingresar el Area de Construccion");
                return false;
            }
            if (this.bloq.getCategoria() == null) {
                JsfUtil.addErrorMessage("Advertencia", "Debe seleccionar la Categoria de construcción");
                return false;
            }
            return true;
        }
        if (this.bloq.getNoEdificacion() == null) {
            JsfUtil.addErrorMessage("Advertencia", "Debe ingresar el Número de Bloque");
            return false;
        }

        if (this.bloq.getUsoConstructivoPiso() == null) {
            JsfUtil.addErrorMessage("Advertencia", "Debe ingresar el uso constructivo");
            return false;
        }
        if (Utils.isEmpty((List<?>) this.bloq.getCatEdificacionPisosDetCollection())) {
            JsfUtil.addErrorMessage("Advertencia", "Debe ingresar al menos un piso o nivel para el bloque");
            return false;
        }
        if (this.bloq.getNumPisos() != this.bloq.getCatEdificacionPisosDetCollection().size()) {
            JsfUtil.addErrorMessage("Advertencia", "El número de piso debe ser igual al número de niveles agregados");
            return false;

        }
        if (Utils.isEmpty(this.bloq.getCatPredioEdificacionPropCollection())) {
            JsfUtil.addErrorMessage("Advertencia", "Debe ingresar características del bloque");
            return false;
        }
        if (this.bloq.getNumPisos() > 1 && !this.existeCaracteristica(ENTREPISO.shortValue())) {
            JsfUtil.addErrorMessage("Advertencia", "Debe ingresar el Entrepiso");
            return false;
        }
        if (this.bloq.getNumPisos() == 1 && this.existeCaracteristica(ENTREPISO.shortValue())) {
            if (!this.existeNoTiene(ENTREPISO)) {
                JsfUtil.addErrorMessage("Advertencia", "No debe Ingresar entrepiso en bloque de un piso.");
                return false;
            }
        }
        if (Objects.equals(this.tipoEstructura, this.aporticada)) { // Aporticada...
            if (!this.existeCaracteristica(COLUMNAS_Y_PILASTRAS.shortValue())) {
                JsfUtil.addErrorMessage("Advertencia", "Debe ingresar el tipo de columnas y pilastras");
                return false;
            }
            if (!this.existeCaracteristica(Short.valueOf(VIGAS_Y_CADENAS.shortValue()))) {
                JsfUtil.addErrorMessage("Advertencia", "Debe ingresar el tipo de vigas y cadenas");
                return false;
            }
        } else { // Soportante o Mixta
            if (!this.existeCaracteristica(pared.shortValue())) {
                JsfUtil.addErrorMessage("Advertencia", "Debe ingresar el tipo de pared");
                return false;
            }
            if (this.existeCaracteristica(COLUMNAS_Y_PILASTRAS.shortValue())) {
                if (!this.existeNoTiene(COLUMNAS_Y_PILASTRAS)) {
                    JsfUtil.addErrorMessage("Advertencia", "No se permite columnas y pilastras cuando es Mixta o Soportante.");
                    return false;
                }
            }
            if (this.existeCaracteristica(VIGAS_Y_CADENAS.shortValue())) {
                if (!this.existeNoTiene(VIGAS_Y_CADENAS)) {
                    JsfUtil.addErrorMessage("Advertencia", "No se permite vigas y cadenas cuando es Mixta o Soportante.");
                    return false;
                }
            }
        }
        for (TreeNode nd : (List<TreeNode>) nodo.getChildren()) {
            CatEdfCategProp cpnodo = (CatEdfCategProp) nd.getData();
            CatEdfCategProp cp = bloq.getCategoriaCons(cpnodo);
            if (cp == null) {
                JsfUtil.addErrorMessage("Advertencia", "Debe ingresar " + cpnodo.getNombre());
                return false;
            }
        }
        return true;
    }

    /**
     *
     */
    public void agregarBloque() {
        try {
            if (bloq == null) {
                JsfUtil.addErrorMessage("Error", "No se encontro registro a guardar");
                return;
            }
            if (!validarCampos()) {
                return;
            }
            bloq.setAreaBloque(sumarAreaNiveles());
            CatPredioEdificacion guardarBloque = catastroService.guardarBloque(bloq, us.getName_user());
            if (Utils.isNotEmpty(idFotoPredio)) {
                idFotoPredio.stream().map((fotoPredio) -> {
                    System.out.println("Foto: " + fotoPredio.getId() + " bloque " + fotoPredio.getBloque());
                    return fotoPredio;
                }).filter((fotoPredio) -> (fotoPredio.getBloque() == null)).map((fotoPredio) -> {
                    fotoPredio.setBloque(guardarBloque.getId());
                    return fotoPredio;
                }).forEachOrdered((fotoPredio) -> {
                    catast.actualizarFotos(fotoPredio);
                });
            }
            JsfUtil.closeDialog(guardarBloque);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    /**
     * @param edadCosntruccion
     */
    public void devolver_edad(Integer edadCosntruccion) {
        if (edadCosntruccion == null || edadCosntruccion == 0) {
            bloq.setEdadConstruccion(Short.valueOf("0"));
        }

        bloq.setEdadConstruccion(Short.valueOf("" + (Utils.getAnio(new Date()) - edadCosntruccion)));
        if (bloq.getEdadConstruccion() == 0) {
            bloq.setEdadConstruccion(Short.valueOf("1"));
        }

    }

    /**
     *
     */
    public void modificarBloque() {
        try {
            if (bloq == null) {
                JsfUtil.addErrorMessage("Error", "No se encontro registro a actualizar");
                return;
            }
            if (!validarCampos()) {
                return;
            }
            bloq.setAreaBloque(sumarAreaNiveles());
            bloq.setModificado(us.getName_user());
            if (Utils.isNotEmpty(caractEliminar)) {
                propService.eliminarCaracteristicas(caractEliminar);
            }
            bloq = catastroService.guardarBloque(bloq, us.getName_user());
            this.catastroService.valorarPredio(bloq.getPredio(), 2);
            bloq = catastroService.getPredioBloqueById(bloq.getId());
            JsfUtil.closeDialog(bloq);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    /**
     *
     */
    public void agregarCaracteristicaNivel() {
        try {
            if (nivel == null) {
                JsfUtil.addErrorMessage("Debe Seleccionar Nivel.", "");
                return;
            }
            if (areaNivel == null) {
                JsfUtil.addErrorMessage("Debe Seleccionar Area.", "");
                return;
            }
            if (Utils.isEmpty((List<?>) bloq.getCatEdificacionPisosDetCollection())) {
                bloq.setCatEdificacionPisosDetCollection(new ArrayList<>());
            } else {
                for (CatEdificacionPisosDet bc : bloq.getCatEdificacionPisosDetCollection()) {
                    if (bc.getNivel() != null) {
                        if (bc.getNivel().equals(nivel)) {
                            JsfUtil.addErrorMessage("Error", "Nivel ya fue agregada.");
                            return;
                        }
                    }
                }
            }
            if (!validarNiveles(nivel)) {
                JsfUtil.addErrorMessage("No puede agregar un nivel mayor.", "");
                return;
            }
            CatEdificacionPisosDet c = new CatEdificacionPisosDet();
            c.setEdificacion(bloq);
            c.setEstado("A");
            c.setNivel(nivel);
            c.setArea(areaNivel);
            bloq.getCatEdificacionPisosDetCollection().add(c);
            if (bloq.getAreaBloque() == null) {
                bloq.setAreaBloque(BigDecimal.ZERO);
            }
            if (maxNivel < nivel.getOrden()) {
                maxNivel = nivel.getOrden();
            }

            bloq.setAreaBloque(sumarAreaNiveles());
            bloq.setAreaConsCenso(bloq.getAreaBloque());
            nivel = null;
            areaNivel = null;
        } catch (Exception e) {
            Logger.getLogger(BloquesView.class.getName()).log(Level.SEVERE, null, e);
        }

    }

    /**
     * @return
     */
    protected BigDecimal sumarAreaNiveles() {
        try {
            BigDecimal areaTemp = BigDecimal.ZERO;
            for (CatEdificacionPisosDet nv : bloq.getCatEdificacionPisosDetCollection()) {
                if (nv.getArea() == null) {
                    nv.setArea(BigDecimal.ZERO);
                }
                if (nv.getEstado().equalsIgnoreCase(EstadosPredio.ACTIVO)) {
                    areaTemp = areaTemp.add(nv.getArea());
                }
            }
            return areaTemp;
        } catch (Exception e) {
            Logger.getLogger(BloquesView.class.getName()).log(Level.SEVERE, null, e);
            return BigDecimal.ZERO;
        }
    }

    /**
     * @param nv
     * @return
     */
    protected Boolean validarNiveles(CtlgItem nv) {
        CtlgItem ct = this.catalogoDefault();
        Boolean existeDefault = false;
        try {
            for (CatEdificacionPisosDet bp : bloq.getCatEdificacionPisosDetCollection()) {
                if (bp.getNivel().equals(ct)) {
                    existeDefault = true;
                    break;
                }
            }
            Integer orden = ct.getOrden();
            if (nv.getOrden() > orden) {
                // SIEMPRE DEBE ESTAR LLENO EL CAMPO ORDEN DEL CTLG_ITEM ESO ES LO PERMITE VALIDAR
                // EL INGRESO ORDENADO DE LOS DIFERENTES NIVELES
                return nv.getOrden() == (maxNivel + 1);
            } else {
                return true;
            }
        } catch (Exception e) {
            Logger.getLogger(BloquesView.class.getName()).log(Level.SEVERE, null, e);
        }
        return false;
    }

    /**
     * @param nv
     * @return
     */
    protected Boolean validarNivelesEliminar(CtlgItem nv) {
        CtlgItem ct = this.catalogoDefault();
        Boolean existeDefault = false;
        try {
            if (nv == null) {
                return false;
            }
            Integer orden = ct.getOrden();
            if (nv.getOrden() > orden) {
                // SIEMPRE DEBE ESTAR LLENO EL CAMPO ORDEN DEL CTLG_ITEM ESO ES LO PERMITE VALIDAR
                // EL INGRESO ORDENADO DE LOS DIFERENTES NIVELES
                return nv.getOrden() == (maxNivel - 1);
            } else {
                return false;
            }
        } catch (Exception e) {
            Logger.getLogger(BloquesView.class.getName()).log(Level.SEVERE, null, e);
        }
        return false;
    }

    /**
     * @param caract
     */
    public void eliminarCaracteristicaNivel(CatEdificacionPisosDet caract) {
        try {
            if (Utils.isEmpty(bloq.getCatEdificacionPisosDetCollection())) {
                JsfUtil.addErrorMessage("Eliminar caracteristica", "No hay caracteristicas para eliminar");
                return;
            }
            if (validarNivelesEliminar(caract.getNivel())) {
                JsfUtil.addErrorMessage("No puede eliminar un nivel intermedio.", "");
                return;
            }
            caract.setEstado("I");
            if (caract.getId() != null) {
                catast.guardarCaracteristica(caract);
            }
            int index = 0;
            if (caract.getId() == null) {
                for (CatEdificacionPisosDet pbp : bloq.getCatEdificacionPisosDetCollection()) {
                    if (pbp.getNivel() == caract.getNivel()) {
                        break;
                    }
                    index++;
                }
                bloq.setCatEdificacionPisosDetCollection(Utils.removerItemCollecion(bloq.getCatEdificacionPisosDetCollection(), index));
            } else {
                bloq.getCatEdificacionPisosDetCollection().remove(caract);
            }
            if (bloq.getAreaBloque() == null) {
                bloq.setAreaBloque(BigDecimal.ZERO);
            }
            bloq.setAreaBloque(bloq.getAreaBloque().subtract(caract.getArea()));
            bloq.setAreaConsCenso(bloq.getAreaBloque());
            if (caract.getNivel().getOrden() > this.catalogoDefault().getOrden()) {
                maxNivel--;
            }
        } catch (Exception e) {
            Logger.getLogger(BloquesView.class.getName()).log(Level.SEVERE, null, e);
        }
    }

    /**
     * @param event
     */
    public void agregarCaracteristica(NodeSelectEvent event) {
        try {
            if (bloq.getNumPisos() == null) {
                JsfUtil.addErrorMessage("Error.", "Debe ingresar el numero de piso");
                return;
            }
            if (selectedNodo == null) {
                return;
            }
            if (selectedNodo.getData() instanceof CatEdfCategProp) {
                return;
            } else {
                propiedadCategoria = (CatEdfProp) selectedNodo.getData();
                categoriaConst = (CatEdfCategProp) EntityBeanCopy.clone(selectedNodo.getParent().getData());
                propiedadCategoria.setCategoria(categoriaConst);
            }

            if (propiedadCategoria == null) {
                JsfUtil.addErrorMessage("Debe Seleccionar Característica.", "");
                JsfUtil.update(":formProp:caractBloque:treeCaract");
                return;
            }
            if (!this.existePared) {
                existePared = categoriaConst.getGuiOrden() == pared;
            }
            // Inicializamos las lista de Caracteristicas si esta nula
            if (Utils.isEmpty(bloq.getCatPredioEdificacionPropCollection())) {
                bloq.setCatPredioEdificacionPropCollection(new ArrayList<>());
            } else {
                for (CatPredioEdificacionProp bc : bloq.getCatPredioEdificacionPropCollection()) {
                    if (bc.getProp() != null) {
                        if (bc.getProp().equals(propiedadCategoria) && bc.getEstado()) {
                            JsfUtil.addErrorMessage("Error", "Característica ya fue agregada.");
                            JsfUtil.update(":formProp:caractBloque:treeCaract");
                            return;
                        }
                    }
                }
            }
            if (bloq.getCatPredioEdificacionPropCollection().isEmpty()) {
                if (categoriaConst.getGuiOrden() > estructura) {
                    JsfUtil.addErrorMessage("Error", "Debe seleccionar la estructura para continuar.");
                    return;
                }
            }
            // Si existe ''No Tiene no le dejamos agregar ni una caracteristica mas a la misma categoria.
            if (this.existeNoTiene(propiedadCategoria)) {
                JsfUtil.addErrorMessage("Advertencia.", "Ha agregado 'No Tiene' a la categoria: " + categoriaConst.getNombre() + ".");
                JsfUtil.update(":formProp:caractBloque:treeCaract");
                return;
            }
            // Verificamos que si existe la categoria para dejar agregar 'No Tiene'
            if (this.existeCaracteristica(categoriaConst.getGuiOrden()) && propiedadCategoria.getNombre().toUpperCase().contains("NO TIENE")) {
                JsfUtil.addErrorMessage("Advertencia.", "No puede agregar 'No tiene' porque ya existe otra agregada.");
                JsfUtil.update(":formProp:caractBloque:treeCaract");
                return;
            }
            // Verfificamos que no se agregen dos tipos de estructura...
            if (this.existeCaracteristica(estructura.shortValue()) && categoriaConst.getGuiOrden() == estructura.shortValue()) {
                JsfUtil.addErrorMessage("Advertencia.", "Ya existe estructura agregada, si dese cambiarla elimine la existe y agrege la que desee.");
                JsfUtil.update(":formProp:caractBloque:treeCaract");
                return;
            }
            // Si pasa todas las validaciones que se agrege...
            CatPredioEdificacionProp c = new CatPredioEdificacionProp();
            c.setEdificacion(bloq);
            c.setEstado(true);
            c.setFecha(new Date());
            c.setUsuario(us.getName_user());
            c.setProp(propiedadCategoria);
            if (mainConfig.getFichaPredial().getMostrarPorcentajeEdificacion()) {
                c.setPorcentaje(BigDecimal.valueOf(100.00));
            }
            if (categoriaConst.getGuiOrden() == estructura && mainConfig.getFichaPredial().getRedenerFichaIb()) {
                tipoEstructura = propiedadCategoria.getOrden().intValue();
                validarCaracteristicasEdif();
            }
            bloq.getCatPredioEdificacionPropCollection().add(c);
            categoriaConst = null;
            propiedadCategoria = null;
            this.llenarNodo();
            nodeIndex++;
            if (nodeIndex <= (nodo.getChildCount() - 1)) {
                TreeNode node = (TreeNode) nodo.getChildren().get(nodeIndex);
                node.setExpanded(true);
            } else {
                nodeIndex = 0;
            }
            JsfUtil.update(":formProp:caractBloque:treeCaract");
        } catch (Exception e) {
            Logger.getLogger(BloquesView.class.getName()).log(Level.SEVERE, null, e);
        }
    }

    /**
     * @param caract
     */
    public void eliminarCaracteristica(CatPredioEdificacionProp caract) {
        try {
            if (Utils.isEmpty(bloq.getCatPredioEdificacionPropCollection())) {
                JsfUtil.addErrorMessage("Eliminar caracteristica", "No hay caracteristicas para eliminar");
            }
            caract.setEstado(false);
            if (caract.getId() != null) {
                if (Utils.isEmpty(caractEliminar)) {
                    caractEliminar = new ArrayList<>();
                }
                caractEliminar.add(caract);
            }
            int index = 0;
            if (caract.getId() == null) {
                for (CatPredioEdificacionProp pbp : bloq.getCatPredioEdificacionPropCollection()) {
                    if (pbp.getProp() == caract.getProp()) {
                        break;
                    }
                    index++;
                }
                bloq.getCatPredioEdificacionPropCollection().remove(index);
            } else {
                bloq.getCatPredioEdificacionPropCollection().remove(caract);
            }
            this.validarCaracteristicasEdif();
        } catch (Exception e) {
            Logger.getLogger(BloquesView.class.getName()).log(Level.SEVERE, null, e);
        }
    }

    /**
     * @return
     */
    public List<CatEdfCategProp> getCategoriasEdificacion() {
        try {
            return catast.getCategoriasConst();
        } catch (Exception e) {
            Logger.getLogger(BloquesView.class.getName()).log(Level.SEVERE, "Cargar Categorias de Contruccion", e);
        }
        return null;
    }

    /**
     * @param cc
     * @return
     */
    public List<CatEdfProp> getPropsCategoria(CatEdfCategProp cc) {
        if (cc != null) {
            List<CatEdfProp> result = new ArrayList<>();
            try {
                List<CatEdfProp> props = catast.getPropiedadesConst(cc);
                props.forEach((prop1) -> {
                    if (prop1.getTipoEstruc() != null) {
                        if (Objects.equals(tipoEstructura, aporticada)) { // si es aproticada
                            if (prop1.getTipoEstruc().contains("1")) {
                                if (existePared) {
                                    result.add(prop1);
                                } else { // No tiene Pared
                                    if (prop1.getCategoria().getGuiOrden() == puertas) {
                                        if (prop1.getOrden().intValue() == 1) {// comparo por el orden que sea no tiene
                                            result.add(prop1);
                                        }
                                    } else if (prop1.getCategoria().getGuiOrden() == ventanas) {
                                        if (prop1.getOrden().intValue() == 1) {
                                            result.add(prop1);
                                        }
                                    } else if (prop1.getCategoria().getGuiOrden() == cubreVentanas) {
                                        if (prop1.getOrden().intValue() == 1) {
                                            result.add(prop1);
                                        }
                                    } else if (prop1.getCategoria().getGuiOrden() == revExterior) {
                                        if (prop1.getOrden().intValue() == 1) {
                                            result.add(prop1);
                                        }
                                    } else if (prop1.getCategoria().getGuiOrden() == revInterior) {
                                        if (prop1.getOrden().intValue() == 1) {
                                            result.add(prop1);
                                        }
                                    } else {
                                        result.add(prop1);
                                    }
                                }
                            }
                        } else {// SI ES SOPORTANTE O MIXTA
                            if (prop1.getTipoEstruc().contains("2")) {
                                if (existePared) {
                                    result.add(prop1);
                                } else { // No tiene Pared
                                    if (prop1.getCategoria().getGuiOrden() == puertas) {
                                        if (prop1.getOrden().intValue() == 1) {// comparo por el orden que sea no tiene
                                            result.add(prop1);
                                        }
                                    } else if (prop1.getCategoria().getGuiOrden() == ventanas) {
                                        if (prop1.getOrden().intValue() == 1) {
                                            result.add(prop1);
                                        }
                                    } else if (prop1.getCategoria().getGuiOrden() == cubreVentanas) {
                                        if (prop1.getOrden().intValue() == 1) {
                                            result.add(prop1);
                                        }
                                    } else if (prop1.getCategoria().getGuiOrden() == revExterior) {
                                        if (prop1.getOrden().intValue() == 1) {
                                            result.add(prop1);
                                        }
                                    } else if (prop1.getCategoria().getGuiOrden() == revInterior) {
                                        if (prop1.getOrden().intValue() == 1) {
                                            result.add(prop1);
                                        }
                                    } else {
                                        result.add(prop1);
                                    }
                                }
                            }
                        }
                    } else { // carga todo pero se valida que escoga la estructura
                        if (existePared) {
                            result.add(prop1);
                        } else { // No tiene Pared
                            if (prop1.getCategoria().getGuiOrden() == puertas) {
                                if (prop1.getOrden().intValue() == 1) {// comparo por el orden que sea no tiene
                                    result.add(prop1);
                                }
                            } else if (prop1.getCategoria().getGuiOrden() == ventanas) {
                                if (prop1.getOrden().intValue() == 1) {
                                    result.add(prop1);
                                }
                            } else if (prop1.getCategoria().getGuiOrden() == cubreVentanas) {
                                if (prop1.getOrden().intValue() == 1) {
                                    result.add(prop1);
                                }
                            } else if (prop1.getCategoria().getGuiOrden() == revExterior) {
                                if (prop1.getOrden().intValue() == 1) {
                                    result.add(prop1);
                                }
                            } else if (prop1.getCategoria().getGuiOrden() == revInterior) {
                                if (prop1.getOrden().intValue() == 1) {
                                    result.add(prop1);
                                }
                            } else {
                                result.add(prop1);
                            }
                        }
                    }
                });
                return result;
            } catch (Exception e) {
                Logger.getLogger(BloquesView.class.getName()).log(Level.SEVERE, "Cargar Categorias de Contruccion", e);
            }
        }
        return null;
    }

    /**
     * @return
     */
    public Boolean validarCaracteristicasEdif() {
        try {
            categProp = new ArrayList<>();
            if (bloq.getNumPisos() == null) {
                bloq.setNumPisos(Short.valueOf("0"));
            }
            if (bloq.getNumPisos() == 1 && mainConfig.getFichaPredial().getRedenerFichaIb()) {
                getCategoriasEdificacion().forEach((cecp) -> {
                    if (cecp.getGuiOrden() == 5 || cecp.getGuiOrden() == 7 || cecp.getGuiOrden() == 12) {
                    } else {
                        if (categoriaConst != null) {
                            if (categoriaConst.getGuiOrden() == estructura) {
                                if (Objects.equals(tipoEstructura, aporticada)) {
                                    if (cecp.getTipoEstruc().contains("1")) {
                                        categProp.add((CatEdfCategProp) EntityBeanCopy.clone(cecp));
                                    }
                                } else if (Objects.equals(tipoEstructura, soportante)) {
                                    if (cecp.getTipoEstruc().contains("2")) {
                                        categProp.add((CatEdfCategProp) EntityBeanCopy.clone(cecp));
                                    }
                                } else {
                                    if (cecp.getTipoEstruc().contains("2")) {
                                        categProp.add((CatEdfCategProp) EntityBeanCopy.clone(cecp));
                                    }
                                }
                            }
                        } else {
                            if (cecp.getGuiOrden() == 5 || cecp.getGuiOrden() == 7 || cecp.getGuiOrden() == 12) {
                            } else {
                                categProp.add((CatEdfCategProp) EntityBeanCopy.clone(cecp));
                            }
                        }
                    }
                });
            } else {
                categProp = (List<CatEdfCategProp>) EntityBeanCopy.clone(this.getCategoriasEdificacion());
            }
            llenarNodo();
        } catch (Exception e) {
            Logger.getLogger(BloquesView.class.getName()).log(Level.SEVERE, null, e);
        }
        return false;
    }

    /**
     *
     */
    public void llenarNodo() {
        try {
            nodo = new DefaultTreeNode();
            if (Utils.isEmpty(categProp)) {
                categProp = getCategoriasEdificacion();
            }
            categProp.forEach((cd) -> {
                TreeNode chaild = new DefaultTreeNode(cd, nodo);
                if (mainConfig.getFichaPredial().getRedenerFichaIb()) {
                    getPropsCategoria(cd).forEach((p) -> {
                        TreeNode item = new DefaultTreeNode(p, chaild);
                    });
                } else {
                    catast.getPropiedadesConst(cd).forEach((p) -> {
                        TreeNode item = new DefaultTreeNode(p, chaild);
                    });
                }
            });
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "LLenar Nodo", e);
        }
    }

    /**
     *
     */
    public void cerrar() {
        try {
            if (bloq.getId() == null) {
                System.out.println("Bloque sin guardar...");
                if (Utils.isNotEmpty(idFotoPredio)) {
                    idFotoPredio.stream().map((fotoPredio) -> {
                        catast.quitarFoto(fotoPredio);
                        return fotoPredio;
                    }).forEachOrdered((fotoPredio) -> {
                        fserv.deleteFile(fotoPredio.getFileOid());
                    });
                }
            } else {
                if (this.tipoEstructura == null) {
                    JsfUtil.addErrorMessage("Advertencia", "Debe seleccionar el tipo de estructura.");
                    return;
                }
            }
            JsfUtil.closeDialog(null);
        } catch (Exception e) {
            Logger.getLogger(BloquesView.class.getName()).log(Level.SEVERE, "Cerrar Dialog", e);
        }
    }

    /**
     * @param event
     */
    public void handleFileUpload(FileUploadEvent event) {
        try {
            try (InputStream is = FilesUtil.copyFileServer1(event)) {
                Long fileId = fserv.uploadFile(is, event.getFile().getFileName(), event.getFile().getContentType());
                fotoBean.setNombre(event.getFile().getFileName());
                if (bloq.getPredio() != null) {
                    fotoBean.setPredioId(bloq.getPredio().getNumPredio().longValue());
                }

                if (bloq.getId() != null) {
                    fotoBean.setBloque(bloq.getId());
                }
                fotoBean.setContentType(event.getFile().getContentType());
                fotoBean.setFileId(fileId);
                if (idFotoPredio == null) {
                    idFotoPredio = new ArrayList<>();
                }
                idFotoPredio.add((FotoPredio) EntityBeanCopy.clone(fotoBean.saveFotoBloque()));
                FotoPredio ftpTemp;
                if (idFotoPredio.size() > 0) {
                    fotos = new ArrayList<>();
                    ftpTemp = idFotoPredio.get(idFotoPredio.size() - 1);
                    fotos.add(ftpTemp);
                } else {
                    ftpTemp = idFotoPredio.get(idFotoPredio.size());
                    fotos.add(ftpTemp);
                }
            }
            cargarFotos();
            JsfUtil.addInformationMessage("Nota!", "Foto guardada satisfactoriamente");
        } catch (IOException e) {
            Logger.getLogger(BloquesView.class.getName()).log(Level.SEVERE, null, e);
        }
    }

    /**
     *
     */
    public void cargarFotos() {
        if (bloq == null) {
            return;
        }
        if (bloq.getId() == null) {
            return;
        }
        fotos = this.catast.getFotosBloque(bloq);
        foto = new com.origami.sgm.entities.FotoPredio();
    }

    /**
     * @param prop
     */
    public void validarSumaPorcentaje(CatPredioEdificacionProp prop) {
        BigDecimal totalPorcentaje = BigDecimal.ZERO;
        if (prop.getPorcentaje() == null) {
            prop.setPorcentaje(BigDecimal.ZERO);
        }
        if (Utils.isNotEmpty(bloq.getCatPredioEdificacionPropCollection())) {
            for (CatPredioEdificacionProp tempprop : bloq.getCatPredioEdificacionPropCollection()) {
                CatEdfCategProp tempCat = (CatEdfCategProp) EntityBeanCopy.clone(tempprop.getProp().getCategoria());
                CatEdfCategProp tempCat1 = (CatEdfCategProp) EntityBeanCopy.clone(prop.getProp().getCategoria());
                if (tempCat.equals(tempCat1)) {
                    if (tempprop.getPorcentaje() == null) {
                        tempprop.setPorcentaje(BigDecimal.ZERO);
                    }
                    totalPorcentaje = totalPorcentaje.add(tempprop.getPorcentaje());
                }
            }
        }
        if (totalPorcentaje.doubleValue() > 100d) {
            JsfUtil.addErrorMessage("Nota!", "El porcentaje no debe exceder el 100%");
            return;
        }
    }

    /**
     *
     */
    public void eliminarFoto() {
        if (catast.quitarFoto(foto)) {
            fserv.deleteFile(foto.getFileOid());
            fotos.remove(foto);
            JsfUtil.addInformationMessage("Nota!", "Foto eliminada satisfactoriamente, actualice la pagina para continuar");
        } else {
            JsfUtil.addWarningMessage("Advertencia!", "No se pudo eliminar la foto seleccionada");
        }
    }

    /**
     *
     */
    public void selecEdificaciones() {
        if (seleccionados != null) {
            JsfUtil.closeDialog(seleccionados);
        }
    }

    /**
     * @return
     */
    public CtlgItem catalogoDefault() {
        return (CtlgItem) EntityBeanCopy.clone(this.catast.getDefaultItem("bloque.nivel"));
    }

    /**
     * @return
     */
    public List<CtlgItem> getListadoCultivos() {
        if (padreItem != null && padreItem > 0) {
            return this.catast.getListadoCultivos(padreItem);
        }
        return null;
    }

    /**
     * @return
     */
    public List<CtlgItem> getListadoItemsCultivos() {
        if (hijoItem != null && hijoItem > 0) {
            return this.catast.getListadoItemsCultivos(hijoItem);
        }
        return null;
    }

    /**
     * @param numOrdenCacact Numero de la columna guiOrden
     * @return true si existe caso contrario false.
     */
    public Boolean existeCaracteristica(Short numOrdenCacact) {
        if (bloq.getCatPredioEdificacionPropCollection().stream().anyMatch((cbc) -> (cbc.getProp().getCategoria().getGuiOrden() == numOrdenCacact && cbc.getEstado()))) {
            return true;
        }
        return false;
    }

    /**
     * @param catalogo
     * @return
     */
    public List<CtlgItem> catalogos(String catalogo) {
        return catastroService.getItemsByCatalogo(catalogo);
    }

    /**
     * @return
     */
    public List<CtlgItem> getCondicionFisica() {
        return catastroService.propiedadHorizontal().getCtlgItem("predio.bloque.condicionfisica");
    }

    /**
     * @return
     */
    public List<CtlgItem> getValorCultural() {
        return catastroService.propiedadHorizontal().getCtlgItem("predio.bloque.valorcultural");
    }

    /**
     * @return
     */
    public List<CtlgItem> getEstadoConservacion() {
        return catastroService.propiedadHorizontal().getCtlgItem("predio.bloque.estadoconservaci");
    }

    /**
     * @return
     */
    public List<CtlgItem> getUsoConstructivo() {
        return catastroService.propiedadHorizontal().getCtlgItem("predio.bloque.usoconstructivo");
    }

    //<editor-fold defaultstate="collapsed" desc="GETTER AND SETTER">

    /**
     * @return
     */
    public BloquePredio getGeoBloque() {
        return geoBloque;
    }

    /**
     * @param geoBloque
     */
    public void setGeoBloque(BloquePredio geoBloque) {
        this.geoBloque = geoBloque;
    }

    /**
     * @return
     */
    public String getKeyGeoBloque() {
        return keyGeoBloque;
    }

    /**
     * @param keyGeoBloque
     */
    public void setKeyGeoBloque(String keyGeoBloque) {
        this.keyGeoBloque = keyGeoBloque;
    }

    /**
     * @return
     */
    public Boolean getNuevo() {
        return nuevo;
    }

    /**
     * @param nuevo
     */
    public void setNuevo(Boolean nuevo) {
        this.nuevo = nuevo;
    }

    /**
     * @return
     */
    public CatPredioEdificacion getBloq() {
        return bloq;
    }

    /**
     * @param edif
     */
    public void setBloq(CatPredioEdificacion edif) {
        this.bloq = edif;
    }

    /**
     * @return
     */
    public String getIdCatPredioBloq() {
        return idCatPredioBloq;
    }

    /**
     * @param idCatPredioBloq
     */
    public void setIdCatPredioBloq(String idCatPredioBloq) {
        this.idCatPredioBloq = idCatPredioBloq;
    }

    /**
     * @return
     */
    public String getIdPredio() {
        return idPredio;
    }

    /**
     * @param idPredio
     */
    public void setIdPredio(String idPredio) {
        this.idPredio = idPredio;
    }

    /**
     * @return
     */
    public List<CatPredioEdificacion> getSeleccionados() {
        return seleccionados;
    }

    /**
     * @param seleccionados
     */
    public void setSeleccionados(List<CatPredioEdificacion> seleccionados) {
        this.seleccionados = seleccionados;
    }

    /**
     * @return
     */
    public String getEsNuevo() {
        return esNuevo;
    }

    /**
     * @param esNuevo
     */
    public void setEsNuevo(String esNuevo) {
        this.esNuevo = esNuevo;
    }

    /**
     * @return
     */
    public String getCaracteristica() {
        return Caracteristica;
    }

    /**
     * @param Caracteristica
     */
    public void setCaracteristica(String Caracteristica) {
        this.Caracteristica = Caracteristica;
    }

    /**
     * @return
     */
    public CatEdfCategProp getCategoriaConst() {
        return categoriaConst;
    }

    /**
     * @param categoriaConst
     */
    public void setCategoriaConst(CatEdfCategProp categoriaConst) {
        this.categoriaConst = categoriaConst;
    }

    /**
     * @return
     */
    public CatEdfProp getPropiedadCategoria() {
        return propiedadCategoria;
    }

    /**
     * @param propiedadCategoria
     */
    public void setPropiedadCategoria(CatEdfProp propiedadCategoria) {
        this.propiedadCategoria = propiedadCategoria;
    }

    /**
     * @return
     */
    public CtlgItem getNivel() {
        return nivel;
    }

    /**
     * @param nivel
     */
    public void setNivel(CtlgItem nivel) {
        this.nivel = nivel;
    }

    /**
     * @return
     */
    public BigDecimal getAreaNivel() {
        return areaNivel;
    }

    /**
     * @param areaNivel
     */
    public void setAreaNivel(BigDecimal areaNivel) {
        this.areaNivel = areaNivel;
    }

    /**
     * @return
     */
    public List<FotoPredio> getFotos() {
        return fotos;
    }

    /**
     * @param fotos
     */
    public void setFotos(List<FotoPredio> fotos) {
        this.fotos = fotos;
    }

    /**
     * @return
     */
    public FotoPredio getFoto() {
        return foto;
    }

    /**
     * @param foto
     */
    public void setFoto(FotoPredio foto) {
        this.foto = foto;
    }

    /**
     * @return
     */
    public Integer getPadreItem() {
        return padreItem;
    }

    /**
     * @param padreItem
     */
    public void setPadreItem(Integer padreItem) {
        this.padreItem = padreItem;
    }

    /**
     * @return
     */
    public Integer getHijoItem() {
        return hijoItem;
    }

    /**
     * @param hijoItem
     */
    public void setHijoItem(Integer hijoItem) {
        this.hijoItem = hijoItem;
    }

    /**
     * @return
     */
    public List<CatEdfCategProp> getCategProp() {
        return categProp;
    }

    /**
     * @param categProp
     */
    public void setCategProp(List<CatEdfCategProp> categProp) {
        this.categProp = categProp;
    }

    /**
     * @return
     */
    public List<CatEdfProp> getProp() {
        return prop;
    }

    /**
     * @param prop
     */
    public void setProp(List<CatEdfProp> prop) {
        this.prop = prop;
    }

    /**
     * @return
     */
    public String getVer() {
        return ver;
    }

    /**
     * @param ver
     */
    public void setVer(String ver) {
        this.ver = ver;
    }

    /**
     * @return
     */
    public Boolean getEsVer() {
        return esVer;
    }

    /**
     * @param esVer
     */
    public void setEsVer(Boolean esVer) {
        this.esVer = esVer;
    }

    /**
     * @return
     */
    public TreeNode getNodo() {
        return nodo;
    }

    /**
     * @param nodo
     */
    public void setNodo(TreeNode nodo) {
        this.nodo = nodo;
    }

    /**
     * @return
     */
    public TreeNode getSelectedNodo() {
        return selectedNodo;
    }

    /**
     * @param selectedNodo
     */
    public void setSelectedNodo(TreeNode selectedNodo) {
        this.selectedNodo = selectedNodo;
    }

    /**
     * @return
     */
    public Integer getTransitorio() {
        return transitorio;
    }

    /**
     * @param transitorio
     */
    public void setTransitorio(Integer transitorio) {
        if (Integer.valueOf(1).equals(transitorio)) {
            bloqueDlgCnf.setTransitorio(true);
        } else {
            bloqueDlgCnf.setTransitorio(false);
        }
        this.transitorio = transitorio;
    }

    /**
     * @return
     */
    public String getNoPersist() {
        return noPersist;
    }

    /**
     * @param noPersist
     */
    public void setNoPersist(String noPersist) {
        this.noPersist = noPersist;
    }

    /**
     * @return
     */
    public Long getIdTramite() {
        return idTramite;
    }

    /**
     * @param idTramite
     */
    public void setIdTramite(Long idTramite) {
        this.idTramite = idTramite;
    }

    /**
     * @return
     */
    public String getTramite() {
        return tramite;
    }

    /**
     * @param tramite
     */
    public void setTramite(String tramite) {
        this.tramite = tramite;
    }
//</editor-fold>

    /**
     * @return
     */
    public String getNombreTabEdificacion() {
        nombreTabEdificacion = "Caracteristicas del bloque";
        return nombreTabEdificacion;
    }

    /**
     *
     */
    public void cargarDefult() {
        if (this.bloq != null) {
            if (this.bloq.getValorCultural() == null) {
                this.bloq.setValorCultural(this.catast.getDefaultItem("predio.bloque.valorcultural"));
            }
        }
        if (bloq.getAnioCons() == null) {
            bloq.setAnioCons(Utils.getAnio(new Date()));
        }
        if (bloq.getUsoConstructivoPiso() == null) {
            List<CtlgItem> list = getUsoConstructivo();
            if (Utils.isNotEmpty(list)) {
                for (CtlgItem item : list) {
                    if ("CASA VIVIENDA".equalsIgnoreCase(item.getValor())) {
                        bloq.setUsoConstructivoPiso(item);
                    }
                }
            }
        }

        if (bloq.getEstadoConservacion() == null) {
            List<CtlgItem> liste = getEstadoConservacion();
            if (Utils.isNotEmpty(liste)) {
                for (CtlgItem item : liste) {
                    if ("MUY BUENO".equalsIgnoreCase(item.getValor())) {
                        bloq.setEstadoConservacion(item);
                    }
                }
            }
        }

    }

    /**
     * @return
     */
    protected boolean validarPorcentajes() {
        Map<String, BigDecimal> suma = new HashMap<>();
        try {
            bloq.getCatPredioEdificacionPropCollection().forEach((p) -> {
                BigDecimal get = suma.get(p.getProp().getCategoria().getNombre());
                if (p.getPorcentaje() == null) {
                    p.setPorcentaje(BigDecimal.ZERO);
                }
                if (get == null) {
                    suma.put(p.getProp().getCategoria().getNombre(), p.getPorcentaje());
                } else {
                    suma.put(p.getProp().getCategoria().getNombre(), get.add(p.getPorcentaje()));
                }
            });
            for (Map.Entry<String, BigDecimal> entry : suma.entrySet()) {
                BigDecimal value = entry.getValue();
                if (value.doubleValue() <= 0 || value.doubleValue() > 100) {
                    JsfUtil.addErrorMessage("Error", "La suma de las caracteristicas de " + entry.getKey() + " no debe ser igual a cero o mayor a 100, valor actual es: " + value);
                    return false;
                }
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
        return true;
    }

    /**
     * @param propiedad CatEdfProp Verifica con la colunma guiOrden.
     * @return true si esta agregado 'No tiene' en la categoria.
     */
    protected Boolean existeNoTiene(CatEdfProp propiedad) {
        try {
            for (CatPredioEdificacionProp e : bloq.getCatPredioEdificacionPropCollection()) {
                if (e.getProp().getCategoria().equals(propiedad.getCategoria()) && e.getProp().getNombre().toUpperCase().contains("NO TIENE")) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Existe No Tiene", e);
            return false;
        }
    }

    /**
     * Valida por la columna GuiOrden
     *
     * @param categoria columna GuiOrden
     * @return true si esta agregado 'No tiene' en la categoria.
     */
    protected Boolean existeNoTiene(Integer categoria) {
        try {
            for (CatPredioEdificacionProp e : bloq.getCatPredioEdificacionPropCollection()) {
                if (e.getProp().getCategoria().getGuiOrden() == categoria.shortValue() && e.getProp().getNombre().toUpperCase().contains("NO TIENE") && e.getEstado()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Existe No Tiene", e);
            return false;
        }
    }

    public Integer getNodeIndex() {
        return nodeIndex;
    }

    public void setNodeIndex(Integer nodeIndex) {
        this.nodeIndex = nodeIndex;
    }
}
