package com.origami.app.auth.controllers;

import com.origami.app.auth.services.MenuEjb;
import com.origami.app.auth.services.ModuloEjb;
import com.origami.app.auth.services.RolService;
import com.origami.app.config.CONFIG;
import com.origami.common.lazy.LazyModel;
import com.origami.common.service.interfaces.FileUploadDoc;
import com.origami.common.util.JsfUtil;
import com.origami.common.util.JsonUtil;
import com.origami.common.util.Utils;
import com.origami.session.ServletSession;
import com.origami.session.UserSession;
import com.origami.sgm.database.Querys;
import com.origami.sgm.entities.*;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import com.origami.entitymanager.Entitymanager;
import org.apache.commons.lang.RandomStringUtils;
import org.apache.shiro.authc.credential.DefaultPasswordService;
import org.primefaces.PrimeFaces;
import org.primefaces.barcelona.domain.Document;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.event.SelectEvent;
import org.primefaces.model.TreeNode;
import org.primefaces.model.file.UploadedFile;

import jakarta.annotation.PostConstruct;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.IOException;
import java.io.Serializable;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;
//import org.primefaces.commons.file.UploadedFile;

/**
 *
 * @author ANGEL NAVARRO
 */
@Named
@ViewScoped
public class MenuUsuarioAppBean implements Serializable {

    /**
     *
     */
    private static final long serialVersionUID = 1L;

    private static final Logger LOG = Logger.getLogger(MenuUsuarioAppBean.class.getName());

    // Roles
    private LazyModel<AclRol> rolesLazy;
    private AclRol rol;
    // PubGuiMenuBar y menu
    private LazyModel<PubGuiMenubar> modulos;
    private PubGuiMenubar modulo;
    private PubGuiMenu menu;
    private Boolean esSubMenu;
    private Document datoAccion;
    private List<String> permisosSeleccionados;
    private List<Document> permisos;
    private LazyModel<PubGuiMenu> menuLazy;
    private List<PubGuiMenu> menuSeleccionados;
    private List<PubGuiMenuRol> menuRols;
    @Inject
    private RolService rolService;
    @Inject
    private ModuloEjb moduloEjb;
    @Inject
    private Entitymanager manager;
    @Inject
    private MenuEjb menuEjb;
    @Inject
    private CatastroServices servEjb;
    // Usuarios
    private LazyModel<AclUser> usersLazy;
    private LazyModel<AclUser> usuariosLazy;
    private AclUser usuario;
    private List<AclUser> usuariosSeleccionados;
    @Inject
    private UserSession userSession;
    private String pass1;
    private String pass2;
    private Boolean sendMail = false;
    private Boolean ver = false;
    private List<AclRol> roles;

    @Inject
    private ServletSession ss;

    private Converter docConverter = new Converter() {

        @Override
        public Object getAsObject(FacesContext context, UIComponent component, String value) {
            Document orElse = permisos.stream().filter(p -> p.getName().equals(value)).findFirst().orElse(null);
            return orElse;
        }

        @Override
        public String getAsString(FacesContext context, UIComponent component, Object value) {
            return (value != null)
                    ? ((Document) value).getName()
                    : null;
        }
    };

    private List<UploadedFile> files;
    @Inject
    private FileUploadDoc uploadDoc;

    /**
     *
     */
    @PostConstruct
    public void initView() {
        if (!PrimeFaces.current().isAjaxRequest()) {
            modulos = new LazyModel<>(PubGuiMenubar.class);
            modulos.getSorteds().put("orden", "ASC");
            filtroActivosInactivos(3);
            rol = new AclRol();
            modulo = new PubGuiMenubar();
            menu = new PubGuiMenu();
            datoAccion = new Document();
            esSubMenu = false;
            usuario = new AclUser();
//            sendMail = (valoresService.findByCodigo1(Variables.ENVIAR_MAIL_NUEVO_USUARIO).doubleValue() == BigDecimal.ONE.doubleValue());
        }
    }

    /**
     *
     */
    public void reloadMenus() {
        moduloEjb.clearReloadMenu();
        this.reloadConfig();
        JsfUtil.redirect(JsfUtil.getHostContextUrl() + "menu-roles");
    }

    /**
     *
     * @param aux
     */
    public void filtroActivosInactivos(int aux) {
        //usuarios
        usersLazy = new LazyModel<>(AclUser.class);
        usersLazy.getSorteds().put("usuario", "ASC");
        usersLazy.getSorteds().put("ente.apellidos", "ASC");
        usersLazy.getSorteds().put("ente.nombres", "ASC");
        usersLazy.setDistinct(false);
        //roles
        rolesLazy = new LazyModel<>(AclRol.class);
        rolesLazy.setDistinct(false);
        rolesLazy.getSorteds().put("nombre", "ASC");
        switch (aux) {
            case 1:
                usersLazy.getFilterss().put("estado", true);
                rolesLazy.getFilterss().put("estado", true);
                break;
            case 2:
                usersLazy.getFilterss().put("estado", false);
                rolesLazy.getFilterss().put("estado", false);
                break;
        }
        JsfUtil.update("tbMain:dtUsers");
        JsfUtil.update("tbMain:dtRoles");
    }

    //<editor-fold defaultstate="collapsed" desc="ROLES">
    /**
     *
     * @param rol
     */
    public void nuevoRol(AclRol rol) {
        if (rol == null) {
            this.rol = new AclRol();
            this.rol.setEstado(true);
        } else {
            this.rol = rol;
        }
        PrimeFaces.current().executeScript("PF('dlgRol').show();");
    }

    /**
     *
     */
    public void guardarRol() {
        if (rol.getNombre() == null) {
            JsfUtil.addErrorMessage("Error", "Debe ingresar el nombre del rol");
            return;
        }
//        if (rol.getUnidadAdministrativa() != null) {
//            if (rol.getUnidadAdministrativa().getId() != null) {
//                rol.setUnidadAdministrativa(null);
//            }
//        }
        if (rolService.existe(rol)) {
            JsfUtil.addErrorMessage("Error", "Ya existe un rol con ese nombre");
            return;
        }
        AclRol temp = rolService.save(rol);
        if (temp != null) {
            rol = new AclRol();
            cerrarDialogo();
            PrimeFaces.current().executeScript("PF('dlgRol').hide();");
            JsfUtil.addSuccessMessage("Info", "Rol guardado correctamente");
        } else {
            JsfUtil.addErrorMessage("Error", "Ocurrio un error al guardar el rol.");
        }
    }

    /**
     *
     * @param rol
     */
    public void deshabilitar(AclRol rol) {
        rol.setEstado(false);
        AclRol temp = rolService.save(rol);
        if (temp != null) {
            JsfUtil.addSuccessMessage("Info", "Rol eliminado correctamente");
        } else {
            JsfUtil.addErrorMessage("Error", "Ocurrio un error al eliminar el rol.");
        }
    }

    /**
     *
     */
    public void buscarUnidad() {
        Utils.openDialog("/facelet/talentoHumano/unidadAdministrativa/dialogUnidadAdministrativa", "55%", "500");
    }

    /**
     *
     * @param evt
     */
    public void selectUnidad(SelectEvent evt) {
        try {
            if (rol == null) {
                rol = new AclRol();
            }
            if (rol.getId() == null) {
                rol = new AclRol();
            }
            rol.setDepartamento((GeDepartamento) evt.getObject());
            roles = this.rolService.rolesUnidadAdministrativa(rol.getDepartamento());
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Select Unidad", e);
        }
    }

    /**
     *
     * @param rol
     */
    public void asignarMenu(AclRol rol) {
        try {
            this.rol = rol;
            menuLazy = new LazyModel<>(PubGuiMenu.class);
//            menuLazy.getFilterss().put("prettyPattern:notEqual", null);
//            menuLazy.getFilterss().put("esPublico", false);
            menuLazy.getSorteds().put("descripcion", "ASC");
            JsfUtil.executeJS("PF('dlgAsiganacionMenu').show();");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "asignarMenu", e);
        }
    }

    /**
     *
     */
    public void asignarMasiva() {
        try {
            if (menuSeleccionados != null) {
                int count = 0;
                for (PubGuiMenu ms : menuSeleccionados) {
                    if (ms.getPubGuiMenuCollection() == null) {
                        ms.setPubGuiMenuCollection(new ArrayList<>());
                    }
                    try {
                        boolean existe = false;
                        for (PubGuiMenuRol mr : ms.getPubGuiMenuRolCollection()) {
                            if (mr.getRol().equals(rol.getId())) {
                                existe = true;
                                break;
                            }
                        }
                        if (!existe) {
                            PubGuiMenuRol mr = new PubGuiMenuRol();
                            mr.setMenu(ms);
                            mr.setRol(rol.getId());
                            ms.getPubGuiMenuRolCollection().add(mr);
                            menuEjb.edit(ms);
                            count++;
                        }
                    } catch (Exception e) {
                        LOG.log(Level.SEVERE, "Asignacion masiva de rol a menu " + ms.getId() + " rol " + rol.getId(), e);
                        continue;
                    }
                }
                JsfUtil.addSuccessMessage("Asignacion", "Rol agregago correctamante a " + count + " menu.");
                JsfUtil.executeJS("PF('dlgAsiganacionMenu').hide();");
                menuSeleccionados = new ArrayList<>();
                menuLazy = null;
                this.rol = new AclRol();
            } else {
                JsfUtil.addSuccessMessage("Asignacion", "No se encontraron menu a asignar.");
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "asignarMasiva", e);
        }
    }

    /**
     *
     * @param rol
     */
    public void asignarUsuario(AclRol rol) {
        try {
            this.rol = rol;
            usuariosLazy = new LazyModel<>(AclUser.class);
            usuariosLazy.getFilterss().put("estado", true);
            usuariosLazy.getSorteds().put("usuario", "ASC");
            JsfUtil.executeJS("PF('dlgAsiganacionUsuario').show();");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "asignarMenu", e);
        }
    }

    /**
     *
     */
    public void asignarMasivaUsuario() {
        try {
            if (usuariosSeleccionados != null) {
                int count = 0;
                for (AclUser ms : usuariosSeleccionados) {
                    if (ms.getRoles() == null) {
//                        ms.setRoles(new ArrayList<>());
                    }
                    try {
                        boolean existe = false;
//                        for (AclUrlHasRol mr : ms.getRoles()) {
//                            if (mr.getRol().equals(rol)) {
//                                existe = true;
//                                break;
//                            }
//                        }
//                        if (!existe) {
//                            AclUse mr = new AclUrlHasRol();
//                            mr.setUsuario(ms);
//                            mr.setRol(rol);
//                            ms.getRoles().add(mr);
//                            usuarioService.edit(ms);
//                            count++;
//                        }
                    } catch (Exception e) {
                        LOG.log(Level.SEVERE, "Asignacion masiva de rol a menu " + ms.getId() + " rol " + rol.getId(), e);
                        continue;
                    }
                }
                JsfUtil.addSuccessMessage("Asignacion", "Rol agregago correctamante a " + count + " usuarios.");
                JsfUtil.executeJS("PF('dlgAsiganacionUsuario').hide();");
                usuariosSeleccionados = new ArrayList<>();
                usuariosLazy = null;
                this.rol = new AclRol();
            } else {
                JsfUtil.addSuccessMessage("Asignacion", "No se encontraron usuarios a asignar.");
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "asignarMasiva", e);
        }
    }

//</editor-fold>
    //<editor-fold defaultstate="collapsed" desc="MODULOS">
    /**
     *
     * @param modulo
     */
    public void nuevoModulo(PubGuiMenubar modulo) {
        if (modulo == null) {
            this.modulo = new PubGuiMenubar();
        } else {
            this.modulo = modulo;
        }
        PrimeFaces.current().executeScript("PF('dlgModulo').show();");
    }

    /**
     *
     */
    public void guardarModulo() {
        if (modulo.getNombre() == null) {
            JsfUtil.addErrorMessage("Error", "Debe ingresar el nombre del Módulo");
            return;
        }
        PubGuiMenubar temp = moduloEjb.save(modulo);
        if (temp != null) {
            modulo = new PubGuiMenubar();
            cerrarDialogo();
            PrimeFaces.current().executeScript("PF('dlgModulo').hide();");
            JsfUtil.addSuccessMessage("Info", "Módulo guardado correctamente");
        } else {
            JsfUtil.addErrorMessage("Error", "Ocurrio un error al guardar el Modulo.");
        }
    }

//</editor-fold>
    //<editor-fold defaultstate="collapsed" desc="MENU">
    /**
     *
     * @param modulo
     * @param menu
     */
    public void nuevoMenu(PubGuiMenubar modulo, PubGuiMenu menu) {
        try {
            if (menu == null) {
                this.menu = new PubGuiMenu();
                this.menu.setModulo(modulo);
                this.menu.setOrden(modulo.getMenuList().size() + 1);
                menuRols = new ArrayList<>();
            } else {
                this.menu = menu;
                menuRols = this.menu.getMenuRolList();
//                esSubMenu = menu.getPrettyPattern() == null;
//                if (this.menu.getPrettyId() != null) {
//                    JsonUtil jsonUtil = new JsonUtil();
//                    List<Document> acciones = (List<Document>) jsonUtil.fromJson(this.menu.getPrettyId(), Document[].class);
//                    permisos = new ArrayList<>();
//                    if (Utils.isNotEmpty(acciones)) {
//                        permisos.addAll(acciones);
//                    }
//                }
            }
            datoAccion = new Document();
            if (rol == null) {
                rol = new AclRol();
                if (rol.getUnidadAdministrativa() == null) {
                    rol.setUnidadAdministrativa(new GeDepartamento());
                }
            }
            PrimeFaces.current().executeScript("PF('dlgMenu').show();");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "menu", e);
        }
    }

    /**
     *
     * @param idMenu
     * @param ver
     */
    public void editMenu(Long idMenu, Boolean ver) {
        try {
            this.ver = ver;
            this.menu = menuEjb.find(idMenu);
            esSubMenu = menu.getPrettyPattern() == null;
            if (menu.getPrettyPattern() != null) {
                esSubMenu = menu.getPrettyPattern().equals("/");
            }
            if (rol == null) {
                rol = new AclRol();
                if (rol.getUnidadAdministrativa() == null) {
                    rol.setUnidadAdministrativa(new GeDepartamento());
                }
            }
            permisos = new ArrayList<>();
            if (this.menu.getPrettyId() != null) {
                JsonUtil jsonUtil = new JsonUtil();
                List<Document> acciones = (List<Document>) jsonUtil.fromJson(this.menu.getPrettyId(), Document[].class);
                if (Utils.isNotEmpty(acciones)) {
                    permisos.addAll(acciones);
                }
            }
            menuRols = this.menu.getMenuRolList();
            PrimeFaces.current().executeScript("PF('dlgMenu').show();");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "menu", e);
        }
    }

    /**
     *
     * @param menu
     */
    public void duplicarMenu(PubGuiMenu menu) {
        try {
            this.ver = false;
            this.menu = Utils.clone(menu);
            this.menu.setId(null);
            esSubMenu = menu.getPrettyPattern() == null;
            if (menu.getPrettyPattern() != null) {
                esSubMenu = menu.getPrettyPattern().equals("/");
            }
            if (rol == null) {
                rol = new AclRol();
                if (rol.getUnidadAdministrativa() == null) {
                    rol.setUnidadAdministrativa(new GeDepartamento());
                }
            }
            permisos = new ArrayList<>();
            if (this.menu.getPrettyId() != null) {
                JsonUtil jsonUtil = new JsonUtil();
                List<Document> acciones = (List<Document>) jsonUtil.fromJson(this.menu.getPrettyId(), Document[].class);
                if (Utils.isNotEmpty(acciones)) {
                    permisos.addAll(acciones);
                }
            }
            if (Utils.isNotEmpty(this.menu.getMenuRolList())) {
                for (PubGuiMenuRol mr : this.menu.getMenuRolList()) {
                    mr.setId(null);
                    mr.setMenu(this.menu);
                }
            }
            menuRols = this.menu.getMenuRolList();
            PrimeFaces.current().executeScript("PF('dlgMenu').show();");
        } catch (IOException e) {
            LOG.log(Level.SEVERE, "menu", e);
        }
    }

    /**
     *
     * @param menu
     */
    public void eliminarMenu(PubGuiMenu menu) {
        try {
            menuEjb.remove(menu);
            JsfUtil.addInformationMessage("Información", "Registro Eliminado correctamente.");
        } catch (Exception e) {
            JsfUtil.addErrorMessage("Error", "Ocirrio un error al eliminar el menu");
            LOG.log(Level.SEVERE, "Eliminar menu", e);
        }
    }

    /**
     *
     */
    public void cambiarTipoMenu() {
        if (esSubMenu) {
            menu.setHrefUrl(null);
            menu.setPrettyId(null);
            menu.setPrettyPattern(null);
        } else {

        }
    }

    /**
     *
     */
    public void setOrderItem() {
        if (!esSubMenu) {
            if (menu.getMenuPadre() != null && menuRols != null) {
                menu.setOrden(menuRols.size() + 1);
            } else {
                menu.setOrden(1);
            }
        }
    }

    /**
     *
     */
    public void guardarMenu() {
        if (menu.getDescripcion() == null) {
            JsfUtil.addErrorMessage("Error", "Debe ingresar el nombre del Menu");
            return;
        }
//        if (menu.getIcono() == null) {
//            JsfUtil.addErrorMessage("Error", "Debe ingresar el Icono del Menu");
//            return;
//        }
        if (!esSubMenu) {
            if (menu.getHrefUrl() == null) {
                JsfUtil.addErrorMessage("Error", "Debe ingresar la url absoluta de la paguina");
                return;
            }
            if (menu.getPrettyId() == null) {
                JsfUtil.addErrorMessage("Error", "Debe ingresar la url o el identificador de la pagina");
                return;
            }
            if (menu.getPrettyPattern() == null) {
                JsfUtil.addErrorMessage("Error", "Debe ingresar la url que se va mostrar");
                return;
            }
            if (menu.getMenuPadre() != null) {
                menu.setModulo(null);
            }
        }
        if (permisos != null) {
            JsonUtil jsonUtil = new JsonUtil();
            menu.setPrettyId(jsonUtil.toJsonNotSerializeNulls(permisos));
            if (Utils.isNotEmpty(menuRols)) {
                for (PubGuiMenuRol menuRol : menuRols) {
                    if (menuRol.getPermisos() != null) {
                        menuRol.setOpciones(jsonUtil.toJsonNotSerializeNulls(menuRol.getPermisos()));
                    }
                }
            }
        }
        menu.setMenuRolList(menuRols);
        boolean nuevo = menu.getId() == null;
        PubGuiMenu temp = menuEjb.save(menu, menuRols);
        if (temp != null) {
            cerrarDialogo();
//            JoinPath path = Join.path(temp.getPrettyPattern().trim());
//            Join rule = path.to(temp.getHrefUrl().trim());
//            if (nuevo) {
//                ConfigurationBuilder.begin().addRule(rule.withInboundCorrection());
//                UrlMapping mappingForUrl = PrettyContext.getCurrentInstance().getConfig().getMappingForUrl(URL.build(temp.getHrefUrl()));
//                PrettyContext.getCurrentInstance().getConfig().getGlobalRewriteRules().add(rule);
//            } else {
//                boolean contains = ConfigurationBuilder.begin().getRules().contains(rule);
//                System.out.println("Existe rule " + contains);
//                if (contains) {
//                    ConfigurationBuilder.begin().getRules().set(ConfigurationBuilder.begin().getRules().indexOf(rule), rule);
//                }
//            }
            menu = new PubGuiMenu();
            esSubMenu = false;
            PrimeFaces.current().executeScript("PF('dlgMenu').hide();");
            JsfUtil.addSuccessMessage("Info", "Menu guardado correctamente");
        } else {
            JsfUtil.addErrorMessage("Error", "Ocurrio un error al guardar el Menu.");
        }
    }

    /**
     *
     */
    public void agregarMenuRol() {
        if (rol == null || rol.getId() == null) {
            JsfUtil.addWarningMessage("Advertencia", "Debe seleccionar el Rol");
            return;
        }
        if (menuRols == null) {
            menuRols = new ArrayList<>();
        }
        if (Utils.isNotEmpty(menuRols)) {
            for (PubGuiMenuRol mr : menuRols) {
                if (mr.getRol().equals(rol)) {
                    JsfUtil.addWarningMessage("Advertencia", "Rol ya existe agregado.");
                    return;
                }
            }
        }
        PubGuiMenuRol ur = new PubGuiMenuRol();
        ur.setRol(rol);
        ur.setMenu(menu);
        menuRols.add(ur);
        rol = new AclRol();
    }

    /**
     *
     * @param menuRol
     * @param index
     */
    public void elimarRolMenu(PubGuiMenuRol menuRol, int index) {
        try {
            if (menuRol.getId() == null) {
                PubGuiMenuRol remove = menuRols.remove(index);
                if (remove != null) {
                    JsfUtil.addInformationMessage("Info", "Rol eliminado correctamente");
                } else {
                    JsfUtil.addWarningMessage("Error", "Rol no puedo ser eliminado");
                }
            } else {
                boolean remove = menuEjb.removeMenuRol(menuRol);
                if (remove) {
                    menuRols.remove(menuRol);
//                    PrimeFaces.current().ajax().update("tdRolesMenu");
                }
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Eliminar rol", e);
        }
    }

    /**
     *
     * @param mod
     * @return
     */
    public TreeNode initMenus(PubGuiMenubar mod) {
        if (mod.getNodeMenus() == null) {
            return menuEjb.createNode(mod);
        } else {
            return mod.getNodeMenus();
        }
    }

    /**
     *
     */
    public void agregarAcciones() {
        if (permisos == null) {
            permisos = new ArrayList<>();
        }
        if (datoAccion.getName() == null) {
            JsfUtil.addErrorMessage("Campo faltante", "Tipo componete");
            return;
        }
        if (datoAccion.getType() == null) {
            JsfUtil.addErrorMessage("Campo faltante", "Nombre componete");
            return;
        }
        try {
            permisos.add(datoAccion);
            datoAccion = new Document();
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "agregarAcciones", e);
        }
    }
//</editor-fold>

    //<editor-fold defaultstate="collapsed" desc="USUARIO">
    /**
     *
     * @param usuario
     */
    public void nuevoUsuario(AclUser usuario) {
        if (usuario == null) {
            this.usuario = new AclUser();
        } else {
            this.usuario = usuario;
            if (Utils.isNotEmpty(this.usuario.getRolesId())) {
                this.usuario.getRolesId().size();
            }
        }
        if (this.usuario.getFuncionario() == null) {
            this.usuario.setFuncionario(new CatEnte());
        }
        if (rol == null) {
            rol = new AclRol();
        }
        PrimeFaces.current().executeScript("PF('dlgUsuario').show();");
        PrimeFaces.current().ajax().update("frmUsuario");
    }

    /**
     *
     */
    public void buscarFuncionario() {
        try {
            if (usuario.getFuncionario().getIdentificacion() != null) {
                String ciRuc = usuario.getFuncionario().getIdentificacion();
                AclUser temp = (AclUser) manager.find(Querys.getAclUserByCiRucEnte, new String[]{"id"}, new Object[]{ciRuc});
                if (temp == null) {
                    Map<String, Object> paramt = new HashMap<>();
                    paramt.put("ciRuc", ciRuc);
                    CatEnte servidor = servEjb.propiedadHorizontal().getCatEnteByParemt(paramt);
                    if (servidor != null) {
                        usuario.setFuncionario(servidor);
                        createNameUser();
                    } else {
                        Utils.openDialog("/facelet/talentoHumano/dialogServidor", null);
                    }
                } else {
                    usuario = temp;
                    if (usuario.getFuncionario() == null) {
                        Map<String, Object> paramt = new HashMap<>();
                        paramt.put("ciRuc", ciRuc);
                        CatEnte servidor = servEjb.propiedadHorizontal().getCatEnteByParemt(paramt);
                        usuario.setFuncionario(servidor);
                    }
                }
                PrimeFaces.current().ajax().update("@(.ui-panelgrid)");
            } else {
                Utils.openDialog("/facelet/talentoHumano/dialogServidor", null);
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, usuario.getUsuario(), e);
        }
    }

    private void createNameUser() {
        CatEnte servidor = usuario.getFuncionario();
        String userTemp = servidor.getNombres().subSequence(0, 1) + servidor.getApellidos().split(" ")[0];
        usuario.setUsuario(userTemp);
    }

    /**
     *
     */
    public void validarPass() {
        if (!pass1.equals(pass2)) {
            JsfUtil.addErrorMessage("Contraseña", "La contraseña no coinciden");
            return;
        }
    }

    /**
     *
     */
    public void saveUser() {
        try {
            if (usuario.getFuncionario() == null) {
                JsfUtil.addErrorMessage("Funcionario", "Debe buscar un funcionario");
                return;
            }
            if (usuario.getFuncionario().getId() == null) {
                JsfUtil.addErrorMessage("Funcionario", "Debe buscar un funcionario");
                return;
            }
            if (usuario.getUsuario() == null) {
                JsfUtil.addErrorMessage("Usuario", "Debe ingresar el usuario");
                return;
            }
            if (usuario.getId() == null) {
                if (!sendMail) {
                    if (!pass1.equals(pass2)) {
                        JsfUtil.addErrorMessage("Contraseña", "La contraseña no coinciden");
                        return;
                    }
                } else {
                    pass1 = RandomStringUtils.randomAlphanumeric(10);
                }
                if (pass1 == null || pass1.length() == 0) {
                    JsfUtil.addErrorMessage("Contraseña", "Debe ingresar la contraseña");
                    return;
                }
//                usuario.setClaveTemp(pass1);
                DefaultPasswordService passwordService = new DefaultPasswordService();
                usuario.setPass(passwordService.encryptPassword(pass1));
            }
            usuario = manager.persist(usuario);
            if (usuario != null) {
                if (files != null) {
                    uploadDoc.upload(usuario, files);
                }
                JsfUtil.addInformationMessage("Usuario", "Datos almacenados correctamente");
            } else {
                JsfUtil.addErrorMessage("Usuario", "Ocurrio un error al guardar los datos del usuario");
            }
            this.usuario = new AclUser();
            this.usuario.setFuncionario(new CatEnte());
            rol = new AclRol();
            pass1 = null;
            pass2 = null;
            cerrarDialogo();
            PrimeFaces.current().executeScript("PF('dlgUsuario').hide();");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Cliente Select", e);
        }
    }

    /**
     *
     * @param usuario
     */
    public void deshabilitarUsuario(AclUser usuario) {
        try {
            usuario.setEstado(false);
            usuario = this.manager.persist(usuario);
            if (usuario != null) {
                JsfUtil.addInformationMessage("Info", "Usuario Deshabilitado correctamente");
            } else {
                JsfUtil.addErrorMessage("Error", "Ocurrio un error al deshabilitar Usuario" + usuario.getUsuario());
            }

        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Cliente Select", e);
        }
    }

    /**
     *
     * @param usuario
     */
    public void cambiarClaveUsuario(AclUser usuario) {
        try {
            setVer(false);
            pass1 = null;
            pass2 = null;
            this.usuario = usuario; // dlgCambioClave
            PrimeFaces.current().executeScript("PF('dlgCambioClave').show();");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Cliente Select", e);
        }
    }

    /**
     *
     */
    public void actualizarClave() {
        if (!pass1.equals(pass2)) {
            JsfUtil.addErrorMessage("Contraseña", "La contraseña no coinciden");
            return;
        }
        DefaultPasswordService passwordService = new DefaultPasswordService();
        usuario.setPass(passwordService.encryptPassword(pass1));
        usuario = this.manager.persist(usuario);
        if (usuario != null) {
            cerrarDialogo();
            JsfUtil.addInformationMessage("Usuario", "Datos almacenados correctamente");
        } else {
            JsfUtil.addErrorMessage("Usuario", "Ocurrio un error al guardar los datos del usuario");
        }
        this.usuario = new AclUser();
        this.usuario.setFuncionario(new CatEnte());
        pass1 = null;
        pass2 = null;
        PrimeFaces.current().executeScript("PF('dlgCambioClave').hide();");
    }

    /**
     *
     * @param evt
     */
    public void listener(SelectEvent evt) {
        try {
            usuario.setFuncionario((CatEnte) evt.getObject());
            this.createNameUser();
            PrimeFaces.current().ajax().update("@(.ui-panelgrid)");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Cliente Select", e);
        }
    }

//    public void agregarRol() {
//        if (rol == null || rol.getId() == null) {
//            JsfUtil.addWarningMessage("Advertencia", "Debe seleccionar el Rol");
//            return;
//        }
//        UsuarioRol ur = new UsuarioRol();
//        ur.setRol(rol);
//        ur.setUsuario(usuario);
//        if (usuario.getRoles() == null) {
//            usuario.setRoles(new ArrayList<>());
//        }
//        rol = new AclRol();
//        usuario.getRoles().add(ur);
//        PrimeFaces.current().ajax().update("tdRolesUsuario");
//        PrimeFaces.current().ajax().update("datosUnidadAdmRol", "pngRolesUser");
//    }
//    public void elimarRolUsuario(UsuarioRol ur, int index) {
//        try {
//            if (ur.getId() == null) {
//                UsuarioRol remove = usuario.getRoles().remove(index);
//                if (remove != null) {
//                    JsfUtil.addInformationMessage("Info", "Rol eliminado correctamente");
//                } else {
//                    JsfUtil.addWarningMessage("Error", "Rol no puedo ser eliminado");
//                }
//            } else {
//                boolean remove = usuarioService.removeUsuarioRol(ur);
//                if (remove) {
//                    usuario.getRoles().remove(ur);
//                }
//            }
//        } catch (Exception e) {
//            LOG.log(Level.SEVERE, "Eliminar rol", e);
//        }
//    }
    /**
     *
     * @param tipo
     */
    public void reporteAceso(String tipo) {
        ss.addParametro("FECHA", Utils.dateFormatPattern("yyyy-MM-dd", new Date()));
        ss.setNombreReporte("access");
        ss.setContentType(tipo);
        ss.setNombreSubCarpeta("AccessUser");
        if (tipo.equalsIgnoreCase("xlsx")) {
            ss.setOnePagePerSheet(true);
        }
        JsfUtil.redirectNewTab(CONFIG.URL_APP + "/Documento");
    }

    /**
     *
     * @param usr
     */
    public void reporteUsuario(AclUser usr) {
        try {
            ss.setNombreReporte("datosUsuario");
            ss.setNombreSubCarpeta("AccessUser");
            ss.setDataSource(Arrays.asList(usr));
            JsfUtil.redirectNewTab(CONFIG.URL_APP + "/Documento");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Generar reporte de usuario.", e);
        }
    }

    /**
     *
     * @param event
     */
    public void handleFileUpload(FileUploadEvent event) {
        if (files == null) {
            files = new ArrayList<>();
        }
        files.add(event.getFile());
    }

//</editor-fold>
    /**
     *
     */
    public void cerrarDialogo() {
        ver = false;
    }

    /**
     *
     */
    public void reloadConfig() {
        this.moduloEjb.getCache().loadApplicationVariables();
    }

//<editor-fold defaultstate="collapsed" desc="GETTER AND SETTER">
    /**
     *
     * @return
     */
    public List<UploadedFile> getFiles() {
        return files;
    }

    /**
     *
     * @param files
     */
    public void setFiles(List<UploadedFile> files) {
        this.files = files;
    }

    /**
     *
     * @return
     */
    public LazyModel<AclRol> getRolesLazy() {
        return rolesLazy;
    }

    /**
     *
     * @param rolesLazy
     */
    public void setRolesLazy(LazyModel<AclRol> rolesLazy) {
        this.rolesLazy = rolesLazy;
    }

    /**
     *
     * @return
     */
    public AclRol getRol() {
        return rol;
    }

    /**
     *
     * @param rol
     */
    public void setRol(AclRol rol) {
        this.rol = rol;
    }

    /**
     *
     * @return
     */
    public LazyModel<PubGuiMenubar> getModulos() {
        return modulos;
    }

    /**
     *
     * @param modulos
     */
    public void setModulos(LazyModel<PubGuiMenubar> modulos) {
        this.modulos = modulos;
    }

    /**
     *
     * @return
     */
    public LazyModel<PubGuiMenu> getMenuLazy() {
        return menuLazy;
    }

    /**
     *
     * @param menuLazy
     */
    public void setMenuLazy(LazyModel<PubGuiMenu> menuLazy) {
        this.menuLazy = menuLazy;
    }

    /**
     *
     * @return
     */
    public PubGuiMenubar getModulo() {
        return modulo;
    }

    /**
     *
     * @param modulo
     */
    public void setModulo(PubGuiMenubar modulo) {
        this.modulo = modulo;
    }

    /**
     *
     * @return
     */
    public PubGuiMenu getMenu() {
        return menu;
    }

    /**
     *
     * @param menu
     */
    public void setMenu(PubGuiMenu menu) {
        this.menu = menu;
    }

    /**
     *
     * @return
     */
    public Boolean getEsSubMenu() {
        return esSubMenu;
    }

    /**
     *
     * @param esSubMenu
     */
    public void setEsSubMenu(Boolean esSubMenu) {
        this.esSubMenu = esSubMenu;
    }

    /**
     *
     * @return
     */
    public LazyModel<AclUser> getUsersLazy() {
        return usersLazy;
    }

    /**
     *
     * @param usersLazy
     */
    public void setUsersLazy(LazyModel<AclUser> usersLazy) {
        this.usersLazy = usersLazy;
    }

    /**
     *
     * @return
     */
    public AclUser getUsuario() {
        return usuario;
    }

    /**
     *
     * @param usuario
     */
    public void setUsuario(AclUser usuario) {
        this.usuario = usuario;
    }

    /**
     *
     * @return
     */
    public String getPass1() {
        return pass1;
    }

    /**
     *
     * @param pass1
     */
    public void setPass1(String pass1) {
        this.pass1 = pass1;
    }

    /**
     *
     * @return
     */
    public String getPass2() {
        return pass2;
    }

    /**
     *
     * @param pass2
     */
    public void setPass2(String pass2) {
        this.pass2 = pass2;
    }

    /**
     *
     * @return
     */
    public Boolean getSendMail() {
        return sendMail;
    }

    /**
     *
     * @param sendMail
     */
    public void setSendMail(Boolean sendMail) {
        this.sendMail = sendMail;
    }

    /**
     *
     * @return
     */
    public List<AclRol> getRoles() {
        return roles;
    }

    /**
     *
     * @param roles
     */
    public void setRoles(List<AclRol> roles) {
        this.roles = roles;
    }

    /**
     *
     * @return
     */
    public Boolean getVer() {
        return ver;
    }

    /**
     *
     * @param ver
     */
    public void setVer(Boolean ver) {
        this.ver = ver;
    }

    /**
     *
     * @return
     */
    public Document getDatoAccion() {
        return datoAccion;
    }

    /**
     *
     * @param datoAccion
     */
    public void setDatoAccion(Document datoAccion) {
        this.datoAccion = datoAccion;
    }

    /**
     *
     * @return
     */
    public List<Document> getPermisos() {
        return permisos;
    }

    /**
     *
     * @param permisos
     */
    public void setPermisos(List<Document> permisos) {
        this.permisos = permisos;
    }

    /**
     *
     * @return
     */
    public List<String> getPermisosSeleccionados() {
        return permisosSeleccionados;
    }

    /**
     *
     * @param permisosSeleccionados
     */
    public void setPermisosSeleccionados(List<String> permisosSeleccionados) {
        this.permisosSeleccionados = permisosSeleccionados;
    }

    /**
     *
     * @return
     */
    public Converter getDocConverter() {
        return docConverter;
    }

    /**
     *
     * @param docConverter
     */
    public void setDocConverter(Converter docConverter) {
        this.docConverter = docConverter;
    }

    /**
     *
     * @return
     */
    public List<PubGuiMenuRol> getMenuRols() {
        return menuRols;
    }

    /**
     *
     * @param menuRols
     */
    public void setMenuRols(List<PubGuiMenuRol> menuRols) {
        this.menuRols = menuRols;
    }

    /**
     *
     * @return
     */
    public List<PubGuiMenu> getMenuSeleccionados() {
        return menuSeleccionados;
    }

    /**
     *
     * @param menuSeleccionados
     */
    public void setMenuSeleccionados(List<PubGuiMenu> menuSeleccionados) {
        this.menuSeleccionados = menuSeleccionados;
    }

    /**
     *
     * @return
     */
    public LazyModel<AclUser> getUsuariosLazy() {
        return usuariosLazy;
    }

    /**
     *
     * @param usuariosLazy
     */
    public void setUsuariosLazy(LazyModel<AclUser> usuariosLazy) {
        this.usuariosLazy = usuariosLazy;
    }

    /**
     *
     * @return
     */
    public List<AclUser> getUsuariosSeleccionados() {
        return usuariosSeleccionados;
    }

    /**
     *
     * @param usuariosSeleccionados
     */
    public void setUsuariosSeleccionados(List<AclUser> usuariosSeleccionados) {
        this.usuariosSeleccionados = usuariosSeleccionados;
    }
//</editor-fold>

}
