/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.report.cdi;

import com.modulo.catastro.utils.JsfUtil;
import com.modulo.catastro.utils.Utils;
import com.origami.report.ejb.ReportServices;
import com.origami.report.enums.*;
import com.origami.report.model.*;
import jakarta.annotation.PostConstruct;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ActionEvent;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.primefaces.event.MenuActionEvent;
import org.primefaces.event.NodeSelectEvent;
import org.primefaces.event.NodeUnselectEvent;
import org.primefaces.model.TreeNode;
import org.primefaces.model.menu.DefaultMenuItem;
import org.primefaces.model.menu.DefaultMenuModel;
import org.primefaces.model.menu.MenuItem;
import org.primefaces.model.menu.MenuModel;

import java.io.IOException;
import java.io.Serializable;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Permite crear reporte y exportarlos a excel
 *
 * @author ANGEL NAVARRO
 */
@Named
@ViewScoped
public class ReportBuilder implements Serializable {

    private static final Logger LOG = Logger.getLogger(ReportBuilder.class.getName());

    private TreeNode node;
    private TreeNode nodeSelect;
    private TreeNode[] selectionNodes;
    private String selectEdit;
    private StringBuilder SELECT;
    private StringBuilder selectUser;

    private ModelMetadata selectItem;
    /**
     * Variable para agregar una nueva condicion WHERE
     */
    private ModelWhere condition;
    /**
     * Mapa que almacena todas las condiciones where agregadas
     */
    private Map<TreeNode, ModelMetadata> nodesSeleccionados;

    @Inject
    private ServletSessionReport ss;
    /**
     * Ejb para obtener arblor con las tablas y campos de una tabla
     */
    @Inject
    private ReportServices services;
    /**
     * Coordenadas dibujadas en el visor de predios
     */
    private String bbox;
    /**
     * Modelo con la informacion del poligono que se va realizar la consulta.
     */
    private MetadataPoligon metadataPoligon;
    private FeatureCollectionPoligon collectionPoligon;
    private boolean showContext = false;
    private MenuModel model;
    private Integer limit = -1;
    private String tipoPredio = "U";

    /**
     * Inicializa los datos para el facelet.
     */
    @PostConstruct
    public void InitView() {
        System.out.println("Iniciado arbol de tablas");
        node = services.listarTablas();
        SELECT = new StringBuilder();
        System.out.println("Arbol de tablas listas");
    }

    /**
     * Llama al servlet y envia a ejecutar el sql y realiza la exportacion a
     * xlsx
     */
    public void exportar() {
        try {
            int countWhere = 0;
            if (nodesSeleccionados != null) {
                for (Map.Entry<TreeNode, ModelMetadata> e : nodesSeleccionados.entrySet()) {
                    if (e.getValue().getWhere() != null) {
                        countWhere++;
                    }
                }
                System.out.println("Where count " + countWhere);
                if (countWhere == 0) {
                    JsfUtil.addErrorMessage("", "Debe agregar agregar una clausula where");
                    return;
                }
            }
            if (countWhere <= 0) {
                if (!selectEdit.contains("WHERE") || !selectEdit.contains("where")) {
                    JsfUtil.addErrorMessage("", "Debe agregar agregar una clausula where");
                    return;
                }
            }
            System.out.println("Exportando datos...");
            ss.agregarParametro(Variables.SENTENCIA, selectEdit);
            ss.setNombreDocumento("generacion_reporte_(" + new Date().getTime() + ")");
            ss.setNombreReporte("Informacion Alfanumerica");
            Utils.redirectNewTab(Utils.getContextPath() + "/exporter/xlsx");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Error el exportar datos", e);
        }
    }

    /**
     * Limpia todos los datos del formulario
     */
    public void clearData() {
        Utils.redirectFaces("/faces/report/reportBuilder.xhtml");
    }

    /**
     * Evento lanzado al selecionar un nodo nuevo
     *
     * @param selectEvent
     */
    public void selectNode(NodeSelectEvent selectEvent) {
        try {
            if (selectEvent.isContextMenu()) {
                nodeSelect = selectEvent.getTreeNode();
                selectItem = (ModelMetadata) selectEvent.getTreeNode().getData();
                System.out.println("selectEvent.isContextMenu() " + selectEvent.isContextMenu() + " selectItem.getIsWhere() " + selectItem.getIsWhere());
                if (selectItem.getIsWhere()) {
                    condition = selectItem.getWhere();
                } else {
                    condition = new ModelWhere();
                }
            } else {
                // Inicializamos las variables
                SELECT = new StringBuilder("SELECT ");
                // Enviamos a procesar los nodos seleccionados
                nodesSeleccionados = new LinkedHashMap<>();
                for (TreeNode node1 : selectionNodes) {
                    ModelMetadata modelMetadata = (ModelMetadata) node1.getData();
                    if (metadataPoligon != null || collectionPoligon != null) {
                        if (modelMetadata.getSqlName().equalsIgnoreCase("clave_cat")) {
                            ModelWhere cond = new ModelWhere();
                            cond.setComparator(WhereComparator.En);
                            if (collectionPoligon != null) {
                                cond.setValue("(SELECT codigo FROM geodata.predios_tx WHERE ST_Intersects(geom, " + collectionPoligon.toGeomTextTransform() + "))");
                            } else {
                                cond.setValue("(SELECT codigo FROM geodata.predios_tx WHERE ST_Intersects(geom, " + metadataPoligon.toGeomTextTransform() + "))");
                            }
                            modelMetadata.setWhere(cond);
                        }
                    }
                    nodesSeleccionados.putIfAbsent(node1, modelMetadata);
                }
                System.out.println("nodesSeleccionados " + nodesSeleccionados.size() + " selectionNodes " + selectionNodes.length);
                services.processNodesUser(nodesSeleccionados, SELECT, true, tipoPredio);
                // Creamos la sentencia para el usuario final
                selectUser = new StringBuilder("SELECCIONAR ");
                services.processNodesUser(nodesSeleccionados, selectUser, false, tipoPredio);
                selectEdit = SELECT.toString();
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Error al seleccionar nodo", e);
        }
    }

    /**
     * Evento lanzado al deselecionar un nodo
     *
     * @param selectEvent
     */
    public void unSelectNode(NodeUnselectEvent selectEvent) {
        try {
// Inicializamos las variables
            SELECT = new StringBuilder("SELECT ");
            // Removemos el nodo que que fue quitado de la lista los nodos
            if (nodesSeleccionados != null) {
                nodesSeleccionados.remove(selectEvent.getTreeNode());
                deleteChildrenNode(selectEvent.getTreeNode());
            }

            // Enviamos a procesar los nodos seleccionados
            if (nodesSeleccionados != null) {
                services.processNodesUser(nodesSeleccionados, SELECT, true, tipoPredio);
                // Creamos la sentencia para el usuario final
                selectUser = new StringBuilder("SELECCIONAR ");
                services.processNodesUser(nodesSeleccionados, selectUser, false, tipoPredio);
                selectEdit = SELECT.toString();
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Error al quitar nodo", e);
        }
    }

    private void deleteChildrenNode(TreeNode node) {
        if (Utils.isNotEmpty(node.getChildren())) {
            for (Object children : node.getChildren()) {
                nodesSeleccionados.remove(children);
                deleteChildrenNode((TreeNode) children);
            }
        }
    }

    public void addWhereClause(ActionEvent event) {
        Utils.executeJS("PF('dlgCnditions').show();");
        Utils.update("dlgCnditions");
        Utils.update("frmCond");
    }

    public void deleteWhereClause(ActionEvent event) {
        try {
            // Indicamos que el campo esta en la clausula where
            // Asignamos el modelo para la clausula where
            selectItem.setWhere(null);
            // Modificamos el valor del nodo de donde se obtienen los datos para realizar la sentencia
            nodesSeleccionados.put(nodeSelect, selectItem);
            // Modificamos el nodo root
            findNode(node, nodeSelect);
            condition = null;
            selectItem = null;
            // LIMPIAMOS LAS VARIABLES
            SELECT = new StringBuilder("SELECT ");
            // Enviamos a procesar los nodos seleccionados
            services.processNodesUser(nodesSeleccionados, SELECT, true, tipoPredio);
            // Creamos la sentencia para el usuario final
            selectUser = new StringBuilder("SELECCIONAR ");
            services.processNodesUser(nodesSeleccionados, selectUser, false, tipoPredio);
            selectEdit = SELECT.toString();
            showContext = false;
            Utils.executeJS("PF('dlgCnditions').hide();");
            Utils.update(":frmMainReport:tabContainer:sentenciaUser");
            Utils.update(":frmMainReport:tabContainer:sentencia");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Error al eliminar clausula", e);
        }
    }

    /**
     * Agrega la nueva restriccion a la consulta
     */
    public void saveWhereConditions() {
        try {
            if (selectItem == null) {
                return;
            }
            // Indicamos que el campo esta en la clausula where
            // Asignamos el modelo para la clausula where
            selectItem.setWhere(condition);
            // Modificamos el valor del nodo de donde se obtienen los datos para realizar la sentencia
            nodesSeleccionados.put(nodeSelect, selectItem);
            // Modificamos el nodo root
            findNode(node, nodeSelect);
            condition = null;
            selectItem = null;
            // LIMPIAMOS LAS VARIABLES
            SELECT = new StringBuilder("SELECT ");
            // Enviamos a procesar los nodos seleccionados
            services.processNodesUser(nodesSeleccionados, SELECT, true, tipoPredio);
            // Creamos la sentencia para el usuario final
            selectUser = new StringBuilder("SELECCIONAR ");
            services.processNodesUser(nodesSeleccionados, selectUser, false, tipoPredio);
            // Creamos la sentencia sql
            selectEdit = SELECT.toString();
            showContext = false;
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Error al guardar datos", e);
        }
    }

    public void saveLimit() {
        try {
            if (selectItem == null) {
                return;
            }
            condition = null;
            selectItem = null;
            // LIMPIAMOS LAS VARIABLES
            SELECT = new StringBuilder("SELECT ");
            // Enviamos a procesar los nodos seleccionados
            services.processNodesUser(nodesSeleccionados, SELECT, true, tipoPredio);
            // Creamos la sentencia para el usuario final
            selectUser = new StringBuilder("SELECCIONAR ");
            services.processNodesUser(nodesSeleccionados, selectUser, false, tipoPredio);
//            if(limit > 0){
//                
//            }
            // Creamos la sentencia sql
            selectEdit = SELECT.toString();
            showContext = false;
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Error al guardar datos", e);
        }
    }

    public void editJoin(ActionEvent event) {
        try {
            MenuItem menuItem = ((MenuActionEvent) event).getMenuItem();
            selectItem.setJoin(JoinType.valueOf(menuItem.getParams().get("joinType").get(0)));
            // Asignamos el modelo para la clausula where
            // Modificamos el valor del nodo de donde se obtienen los datos para realizar la sentencia
            nodesSeleccionados.put(nodeSelect, selectItem);
            // Modificamos el nodo root
            findNode(node, nodeSelect);
            condition = null;
            selectItem = null;
            // LIMPIAMOS LAS VARIABLES
            SELECT = new StringBuilder("SELECT ");
            // Enviamos a procesar los nodos seleccionados
            services.processNodesUser(nodesSeleccionados, SELECT, true, tipoPredio);
            // Creamos la sentencia para el usuario final
            selectUser = new StringBuilder("SELECCIONAR ");
            services.processNodesUser(nodesSeleccionados, selectUser, false, tipoPredio);
            selectEdit = SELECT.toString();
            showContext = false;
            Utils.update(":frmMainReport:tabContainer:sentenciaUser");
            Utils.update(":frmMainReport:tabContainer:sentencia");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Error editar join", e);
        }
    }

    public void agregarOrderBy(ActionEvent event) {
        try {
            MenuItem menuItem = ((MenuActionEvent) event).getMenuItem();
            // Asignamos la propiedad orderBy
            selectItem.setOrderBy(OrderType.valueOf(menuItem.getParams().get("orderByCode").get(0)));
            // Modificamos el valor del nodo de donde se obtienen los datos para realizar la sentencia
            nodesSeleccionados.put(nodeSelect, selectItem);
            // Modificamos el nodo root
            findNode(node, nodeSelect);
            condition = null;
            selectItem = null;
            // LIMPIAMOS LAS VARIABLES
            SELECT = new StringBuilder("SELECT ");
            // Enviamos a procesar los nodos seleccionados
            services.processNodesUser(nodesSeleccionados, SELECT, true, tipoPredio);
            selectEdit = SELECT.toString();
            System.out.println("Agregar Order by " + selectEdit);
            selectEdit = SELECT.toString();
            Utils.update(":frmMainReport:tabContainer:sentenciaUser");
            Utils.update("frmMainReport:tabContainer:sentencia");
            // Creamos la sentencia para el usuario final
            selectUser = new StringBuilder("SELECCIONAR ");
            services.processNodesUser(nodesSeleccionados, selectUser, false, tipoPredio);
            showContext = false;
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Error agregar order by", e);
        }
    }

    public void actualizarConsulta() {
        try {
            SELECT = new StringBuilder("SELECT ");
            // Enviamos a procesar los nodos seleccionados
            services.processNodesUser(nodesSeleccionados, SELECT, true, tipoPredio);
            // Creamos la sentencia para el usuario final
            selectUser = new StringBuilder("SELECCIONAR ");
            services.processNodesUser(nodesSeleccionados, selectUser, false, tipoPredio);
            selectEdit = SELECT.toString();
            Utils.update("frmMainReport:tabContainer:sentenciaUser");
            Utils.update("frmMainReport:tabContainer:sentencia");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Error agregar order by", e);
        }
    }

    public void deleteOrderByClause(ActionEvent event) {
        try {
// Indicamos que el campo esta en la clausula where
            // Asignamos el modelo para la clausula where
            selectItem.setOrderBy(null);
            // Modificamos el valor del nodo de donde se obtienen los datos para realizar la sentencia
            nodesSeleccionados.put(nodeSelect, selectItem);
            // Modificamos el nodo root
            findNode(node, nodeSelect);
            condition = null;
            selectItem = null;
            // LIMPIAMOS LAS VARIABLES
            SELECT = new StringBuilder("SELECT ");
            // Enviamos a procesar los nodos seleccionados
            services.processNodesUser(nodesSeleccionados, SELECT, true, tipoPredio);
            // Creamos la sentencia para el usuario final
            selectUser = new StringBuilder("SELECCIONAR ");
            services.processNodesUser(nodesSeleccionados, selectUser, false, tipoPredio);
            selectEdit = SELECT.toString();
            showContext = false;
            Utils.update("frmMainReport:tabContainer:sentenciaUser");
            Utils.update("frmMainReport:tabContainer:sentencia");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Error al eliminar order by", e);
        }
    }

    /**
     * Busca el nodo seleccionado dento del nodo root
     *
     * @param node    nodo root
     * @param replace nodo a buscar y reemplazar
     */
    private void findNode(TreeNode node, TreeNode replace) {
        List<TreeNode> subChild = node.getChildren();
        if (Utils.isNotEmpty(subChild)) {
            for (TreeNode treeNode : subChild) {
                if (treeNode == replace) {
                    int indexOf = subChild.indexOf(replace);
                    if (indexOf > -1) {
                        node.getChildren().add(indexOf, replace);
                        break;
                    }
                }
                findNode(treeNode, replace);
            }
        }
    }

    public void consultarUbicacion(ActionEvent event) {
        try {
            FacesContext context = FacesContext.getCurrentInstance();
            Map<String, String> map = context.getExternalContext().getRequestParameterMap();
            String c = map.get("bbox");
            if (c != null) {
                if (c.trim().length() > 0) {
                    // saveWhereConditions

                    collectionPoligon = null;
                    metadataPoligon = null;

                    this.bbox = c;

                    if (c.contains("\"type\":\"FeatureCollection\"")) {
                        if (c.contains("\"type\":\"LineString\"") || !c.contains("\"type\":\"Polygon\"")) {
                            JsfUtil.addErrorMessage("Error", "Figura no compatible vuelva a dibujar.");
                            Utils.executeJS("document.getElementById('grafSelec').contentWindow.clearMap();");
                            return;
                        }
                        if (c.contains("\"type\":\"Point\"")) {
                            c = c.replace("coordinates", "pcoordinates");
                        }
                        collectionPoligon = (FeatureCollectionPoligon) Utils.fromJson(c, FeatureCollectionPoligon.class);
                    } else {
                        if (c.contains("\"type\":\"Point\"")) {
                            c = c.replace("coordinates", "pcoordinates");
                        }
                        metadataPoligon = (MetadataPoligon) Utils.fromJson(c, MetadataPoligon.class);
                    }

                    if (collectionPoligon != null) {
                        this.bbox = collectionPoligon.toGeomText();
                        System.out.println("Polygon Transform " + collectionPoligon);
                    } else {
                        this.bbox = metadataPoligon.toGeomText();
                        System.out.println("Polygon Transform " + metadataPoligon);
                    }
                    // Fin Where Condicion
                    if (selectionNodes != null) {
                        for (TreeNode node1 : selectionNodes) {
                            ModelMetadata modelMetadata = (ModelMetadata) node1.getData();
                            if (modelMetadata.getSqlName().equalsIgnoreCase("clave_cat")) {
                                selectItem = modelMetadata;
                                ModelWhere cond = new ModelWhere();
                                cond.setComparator(WhereComparator.En);
                                if (collectionPoligon != null) {
                                    cond.setValue("(SELECT codigo FROM geodata.predios_tx WHERE ST_Intersects(geom, " + collectionPoligon.toGeomTextTransform() + "))");
                                } else {
                                    cond.setValue("(SELECT codigo FROM geodata.predios_tx WHERE ST_Intersects(geom, " + metadataPoligon.toGeomTextTransform() + "))");
                                }
                                modelMetadata.setWhere(cond);
                                condition = cond;
                                selectItem.setWhere(cond);
                                saveWhereConditions();
                                break;
                            }
                        }
                    }
                    // Fin Where Condicion
                    Utils.update("frmMainReport:tabContainer:message1");
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public TreeNode getNode() {
        return node;
    }

    public void setNode(TreeNode node) {
        this.node = node;
    }

    public TreeNode[] getSelectionNodes() {
        return selectionNodes;
    }

    public void setSelectionNodes(TreeNode[] selectionNodes) {
        this.selectionNodes = selectionNodes;
    }

    public StringBuilder getSELECT() {
        return SELECT;
    }

    public void setSELECT(StringBuilder SELECT) {
        this.SELECT = SELECT;
    }

    public ModelMetadata getSelectItem() {
        return selectItem;
    }

    public void setSelectItem(ModelMetadata selectItem) {
        this.selectItem = selectItem;
    }

    public boolean addWhere() {
        if (selectItem == null) {
            return false;
        }

        return !selectItem.getIsWhere();
    }

    public boolean removeWhere() {
        if (selectItem == null) {
            return false;
        }

        return selectItem.getIsWhere();
    }

    public ModelWhere getCondition() {
        return condition;
    }

    public void setCondition(ModelWhere condition) {
        this.condition = condition;
    }

    public List<WhereType> getWhereTypes() {
        return Arrays.asList(WhereType.values());
    }

    public List<WhereComparator> getWhereComparators() {
        return Arrays.asList(WhereComparator.values());
    }

    public List<JoinType> getJoinTypes() {
        return Arrays.asList(JoinType.values());
    }

    public StringBuilder getSelectUser() {
        return selectUser;
    }

    public void setSelectUser(StringBuilder selectUser) {
        this.selectUser = selectUser;
    }

    public String getSelectEdit() {
        return selectEdit;
    }

    public void setSelectEdit(String SelectEdit) {
        this.selectEdit = SelectEdit;
    }

    /**
     * Genera el contextMenu a partir de las caracteristicas del nodo
     * seleccionado
     *
     * @return MenuModel para item
     */
    public MenuModel getMenuModel() {
        if (!showContext) {
            DefaultMenuItem item = null;
            if (selectItem != null) {
                model = new DefaultMenuModel();
                if (selectItem.getNivel().equals(NivelTree.FIRST)) {
                    item = new DefaultMenuItem();
                    item.setId("0");
                    item.setValue("Limite");
                    item.setTitle("Limite de registros a exportar");
                    item.setImmediate(Boolean.FALSE);
                    model.getElements().add(item);
                } else {
                    if (!selectItem.getIsReferences()) {
                        // Verificacion de condicion WHERE
                        if (selectItem.getIsWhere()) {
                            item = new DefaultMenuItem();
                            item.setId("0");
                            item.setValue("Editar Clausula Where");
                            item.setTitle("Edita los datos de la condicion");
                            item.setCommand("#{reportBuilder.addWhereClause}");
                            model.getElements().add(item);

                            item = new DefaultMenuItem();
                            item.setId("1");
                            item.setValue("Quitar de Clausula Where");
                            item.setTitle("Elimina el campo de la condicion");
                            item.setCommand("#{reportBuilder.deleteWhereClause}");
                            model.getElements().add(item);
                        } else {
                            item = new DefaultMenuItem();
                            item.setId("0");
                            item.setValue("Agregar a Clausula Where");
                            item.setTitle("Agrega el campo a la condición");
                            item.setCommand("#{reportBuilder.addWhereClause}");
                            model.getElements().add(item);
                        }
                        // Agregamos las opciones de ORDER BY
                        for (OrderType value : OrderType.values()) {
                            item = new DefaultMenuItem();
                            item.setId("" + (model.getElements().size()));
                            item.setValue("ORDER BY " + value.getValue());
                            item.setTitle(value.getDescripcion());
                            item.setCommand("#{reportBuilder.agregarOrderBy}");
                            item.setParam("orderByCode", value);
                            model.getElements().add(item);
                        }
                        // Verificacion de Order by
                        if (selectItem.getOrderBy() != null) {
                            item = new DefaultMenuItem();
                            item.setId((model.getElements().size() + 1) + "");
                            item.setValue("Eliminar de Order By");
                            item.setTitle("Elimina la columna de la clausula Order By");
                            item.setCommand("#{reportBuilder.deleteOrderByClause}");
                            model.getElements().add(item);
                        }
                    } else {
                        for (JoinType value : JoinType.values()) {
                            item = new DefaultMenuItem();
                            item.setId((model.getElements().size()) + "");
                            item.setValue(value.getNameJoin());
                            item.setTitle(value.getDescripcion());
                            item.setCommand("#{reportBuilder.editJoin}");
                            item.setParam("joinType", value);
                            model.getElements().add(item);
                        }
                    }
                }
                showContext = true;
            }
//            
            return model;
        } else {
            model.generateUniqueIds();
            return model;
        }
    }

    public String getBbox() {
        return bbox;
    }

    public void setBbox(String bbox) {
        this.bbox = bbox;
    }

    public Integer getLimit() {
        return limit;
    }

    public void setLimit(Integer limit) {
        this.limit = limit;
    }

    public String getTipoPredio() {
        return tipoPredio;
    }

    public void setTipoPredio(String tipoPredio) {
        this.tipoPredio = tipoPredio;
    }

}
