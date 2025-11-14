package com.modulo.catastro.session;

import com.modulo.catastro.entities.AclUser;
import com.modulo.catastro.models.RespuestaWs;
import com.modulo.catastro.models.configuracion.Servidor;
import com.modulo.catastro.models.menu.Menu;
import com.modulo.catastro.models.session.*;
import com.modulo.catastro.services.MenuCache;
import com.modulo.catastro.services.interfaces.RestService;
import com.modulo.catastro.utils.JsfUtil;
import com.modulo.catastro.utils.SisVars;
import com.modulo.catastro.utils.Utils;
import com.modulo.catastro.utils.Variables;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.context.ExternalContext;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Named
@SessionScoped
public class UserSession implements Serializable {
    private String nameUser;
    private String token;
    private String urlImagen;
    private Boolean sexoUser;
    private String actKey;
    private String taskID;
    private Long userId = (long) -1;
    private String name = "invitado";
    private String urlSolicitada;
    private Boolean temp = false;
    private Object varTemp;
    private String departamento;
    private String cargo;
    private String nombrePersonaLogeada;
    private Boolean esDirector;
    private String ipClient;
    private String macClient;
    private String osClient;
    private String topPage;
    private Long idAclLogin;
    private String taskDefKey;
    private Boolean isUserAdmin = Boolean.FALSE;
    private Boolean isUserResponsable = Boolean.FALSE;
    private Long numTramite;
    private Long idSolicitud;
    private Long idDepartamento;
    private Long tipoLugar;
    private String codigoTramite;
    private Long persona;
    private String nombres;
    private String apellidos;
    private String frase;
    private Boolean forgotPassword;
    private String notificacionFirma;
    private UsuarioRegistroSesion aclLogin = new UsuarioRegistroSesion();
    private FirmaElectronica firmaElectronica;
    private ServidorDatos servidor;
    private UsuarioVerificacion usuarioVerificacion;
    private String titlePage;
    private Integer movimientoX;
    private List<String> opcionesFicha = new ArrayList<>();

    protected List<Long> roles = new ArrayList<>();
    protected List<Long> depts = new ArrayList<>();

    @Inject
    private RestService service;
    @Inject
    private UserSessionContainer sessionContainer;
    @Inject
    private MenuCache menuCache;
    private AclUser usuario;


    public String getDatosEquipo() {
        try {
            if (getIpClient() != null) {
                return getIpClient();
            }
            FacesContext ctx = FacesContext.getCurrentInstance();
            HttpServletRequest sr = (HttpServletRequest) ctx.getExternalContext().getRequest();
            sr.getHeader("X-FORWARDED-FOR");
            this.setIpClient(sr.getRemoteAddr());
            return sr.getRemoteAddr();
        } catch (Exception e) {
            Logger.getLogger(UserSession.class.getName()).log(Level.SEVERE, null, e.getMessage());
            return null;
        }
    }

    public String getOsEquipo() {
        try {
            if (getOsClient() != null) {
                return getOsClient();
            }

            FacesContext ctx = FacesContext.getCurrentInstance();
            HttpServletRequest sr = (HttpServletRequest) ctx.getExternalContext().getRequest();
            sr.getHeader("User-Agent");
            this.setOsClient(sr.getHeader("User-Agent"));
            return sr.getHeader("User-Agent");
        } catch (Exception e) {
            Logger.getLogger(UserSession.class.getName()).log(Level.SEVERE, null, e.getMessage());
            return null;
        }
    }

    /**
     *
     */
    protected String perfil = "/image/usuarios/avatar2.jpg";


    /**
     * @return
     */
    public String getPerfil() {
        return perfil;
    }

    /**
     * @return
     */
    public String getMACAddressEquipo() {
        if (macClient != null) {
            return macClient;
        }

        Pattern macpt = null;
        // Find OS and set command according to OS
        String OS = System.getProperty("os.name").toLowerCase();
        String[] cmd;
        if (OS.contains("win")) {
            // Windows
            macpt = Pattern.compile("[0-9a-f]+-[0-9a-f]+-[0-9a-f]+-[0-9a-f]+-[0-9a-f]+-[0-9a-f]+");
            String[] a = {"arp", "-a", this.getIpClient()};
            cmd = a;
        } else {
            // Mac OS X, Linux
            macpt = Pattern.compile("[0-9a-f]+:[0-9a-f]+:[0-9a-f]+:[0-9a-f]+:[0-9a-f]+:[0-9a-f]+");
            String[] a = {"arp", this.getIpClient()};
            cmd = a;
        }
        try {
            System.out.println("arp -a " + ipClient);
            // Run command
            Process p = Runtime.getRuntime().exec("arp -a " + ipClient);
            p.waitFor();
            // read output with BufferedReader
            BufferedReader reader = new BufferedReader(new InputStreamReader(p.getInputStream()));
            String line = reader.readLine();
            // Loop trough lines
//            System.out.println("Line " + line);
            while (line != null) {
                Matcher m = macpt.matcher(line);
                // when Matcher finds a Line then return it as result
                if (m.find()) {
                    //System.out.println("MAC: " + m.group(0));
                    macClient = m.group(0);
                    return m.group(0);
                }
                line = reader.readLine();
            }
            if (line != null) {
                macClient = line.toUpperCase();
                return line.toUpperCase();
            }
            return "";
        } catch (IOException | InterruptedException e1) {
            e1.printStackTrace();
            macClient = "";
            return "";
        }

    }

    public List<Long> getDepts() {
        return depts;
    }


    public void redirectUrlSolicitada() {
        ExternalContext ec = FacesContext.getCurrentInstance().getExternalContext();
        if (this.getUrlSolicitada() != null || (this.getUrlSolicitada() != null && this.getUrlSolicitada().equals(ec.getRequestContextPath() + SisVars.urlInicioSesion))) {
            try {
                HttpSession session = (HttpSession) ec.getSession(false);
                session.setAttribute("usuario", this.getNameUser());
                ec.redirect(this.getUrlSolicitada());
                this.setUrlSolicitada(null);
                this.getDatosEquipo();
            } catch (IOException ex) {
                Logger.getLogger(UserSession.class.getName()).log(Level.SEVERE, null, ex);
            }
        } else {
            try {
                ec.redirect(ec.getRequestContextPath() + "/");
                this.getDatosEquipo();
            } catch (IOException ex) {
                Logger.getLogger(UserSession.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }


    public void logout(HttpServletResponse response, HttpServletRequest request, Long userId) {
        SessionUser user = new SessionUser();
        user.setId(this.getUserId() + "");
        user.setUser(this.getNameUser());
        user.setUsername(getNameUser());
        user.setPathModulo(SisVars.urlbase);
        if (aclLogin != null && aclLogin.getId() != null) {
            aclLogin.setFechaDoLogout(Utils.getDate(new Date()));
            service.methodPOST(aclLogin, SisVars.wsLogs + "logsInicioSesion/guardar", UsuarioRegistroSesion.class);
        }
        try {
            if (userId != null) {
                sessionContainer.invalidateUserSessionId(userId);
            } else {
                System.out.println("Invalidando session por usaernme " + this.getNameUser());
                sessionContainer.invalidateUserSession(this.getNameUser());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.setToken(null);
        this.setTemp(false);
        this.setUrlSolicitada(null);
    }

    public void logout2() {
        ExternalContext ec = FacesContext.getCurrentInstance().getExternalContext();
        SessionUser user = new SessionUser();
        user.setId(this.getUserId() + "");
        user.setUser(getNameUser());
        user.setUsername(getNameUser());
        user.setPathModulo(SisVars.urlbase);
        if (aclLogin != null && aclLogin.getId() != null) {
            aclLogin.setFechaDoLogout(Utils.getDate(new Date()));
            service.methodPOST(aclLogin, SisVars.wsLogs + "logsInicioSesion/guardar", UsuarioRegistroSesion.class);
        }
        menuCache.clearCache(getNameUser());
        clearCookies(ec);

        sessionContainer.invalidateUserSession(getNameUser());
        ec.invalidateSession();
        this.setTemp(false);
        this.setUrlSolicitada(null);
        try {
            ec.redirect(ec.getRequestContextPath() + "/iniciarSesion.xhtml");
        } catch (IOException ex) {
            Logger.getLogger(UserSession.class.getName()).log(Level.SEVERE, null, ex);
        }
        try {
            String server = SisVars.ws.substring(0, SisVars.ws.lastIndexOf(":"));
            service.methodPOST(user, server + "/origamiGT/gateway/clearsession/", RespuestaWs.class, ec);
        } catch (Exception ex) {
            Logger.getLogger(UserSession.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void clearCookies(ExternalContext externalContext) {
        Map<String, Object> cookies = externalContext.getRequestCookieMap();

        cookies.forEach((name, cookie) -> {
            if (cookie instanceof Cookie) {
                Cookie cookieToDelete = (Cookie) cookie;
                cookieToDelete.setValue("");
                cookieToDelete.setPath("/");
                cookieToDelete.setMaxAge(0);
                ((HttpServletResponse) externalContext.getResponse()).addCookie(cookieToDelete);
            }
        });
    }

    public void actualizarMenu() {
        try {
            menuCache.limpiarCacheRedis();
            menuCache.clearCache(this.getNameUser());
            this.menuCache.init(this.getNameUser());
            String currentPage = JsfUtil.getCurrentPage();
            System.out.println("currentPage " + currentPage);
            JsfUtil.redirectFaces("/procesos/menuRol");
            JsfUtil.redirect(currentPage.substring(1));
        } catch (Exception e) {
            System.out.println("Error ");
        }
    }

    public void ayuda() {
        ExternalContext ec = FacesContext.getCurrentInstance().getExternalContext();
        try {
            ec.redirect(ec.getRequestContextPath() + "/procesos/ayuda.xhtml");
        } catch (IOException ex) {
            Logger.getLogger(UserSession.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void perfil() {
        ExternalContext ec = FacesContext.getCurrentInstance().getExternalContext();
        try {
            ec.redirect(ec.getRequestContextPath() + "/procesos/datosUsuario.xhtml");
        } catch (IOException ex) {
            Logger.getLogger(UserSession.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void correos() {
        ExternalContext ec = FacesContext.getCurrentInstance().getExternalContext();
        try {
            ec.redirect(ec.getRequestContextPath() + "/procesos/notificaciones/notificacionesCorreos.xhtml");
        } catch (IOException ex) {
            Logger.getLogger(UserSession.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public Menu getMenuRol(String requestURI) {
        List<Menu> userMenu = menuCache.getDataCache(getNameUser());
        if (userMenu == null) {
            return null;
        }
        if (!userMenu.isEmpty() && requestURI != null) {
            for (Menu pubGuiMenu : userMenu) {
                if (pubGuiMenu.getIdMenuPadre() == null && pubGuiMenu.getMenusHijos_byNumPosicion() != null) {
                    for (Menu menu : pubGuiMenu.getMenusHijos_byNumPosicion()) {
                        if (menu.getUrl() != null && menu.getUrl().contains(requestURI)) {
                            return menu;
                        }
                    }
                }
            }
        }
        return null;
    }

    public String getNameUser() {
        return nameUser;
    }

    public String getName_user() {
        return nameUser;
    }

    public void setNameUser(String nameUser) {
        this.nameUser = nameUser;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getUrlImagen() {
        return urlImagen;
    }

    public void setUrlImagen(String urlImagen) {
        this.urlImagen = urlImagen;
    }

    public Boolean getSexoUser() {
        if (sexoUser == null) {
            sexoUser = Boolean.FALSE;
        }
        return sexoUser;
    }

    public void setSexoUser(Boolean sexoUser) {
        this.sexoUser = sexoUser;
    }

    public String getActKey() {
        return actKey;
    }

    public void setActKey(String actKey) {
        this.actKey = actKey;
    }

    public String getTaskID() {
        return taskID;
    }

    public void setTaskID(String taskID) {
        this.taskID = taskID;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUrlSolicitada() {
        return urlSolicitada;
    }

    public void setUrlSolicitada(String urlSolicitada) {
        this.urlSolicitada = urlSolicitada;
    }

    public Boolean getTemp() {
        return temp;
    }

    public void setTemp(Boolean temp) {
        this.temp = temp;
    }

    public Object getVarTemp() {
        return varTemp;
    }

    public void setVarTemp(Object varTemp) {
        this.varTemp = varTemp;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public String getNombrePersonaLogeada() {
        return nombrePersonaLogeada;
    }

    public void setNombrePersonaLogeada(String nombrePersonaLogeada) {
        this.nombrePersonaLogeada = nombrePersonaLogeada;
    }

    public Boolean getEsDirector() {
        return esDirector;
    }

    public void setEsDirector(Boolean esDirector) {
        this.esDirector = esDirector;
    }

    public String getIpClient() {
        return ipClient;
    }

    public void setIpClient(String ipClient) {
        this.ipClient = ipClient;
    }

    public String getMacClient() {
        return macClient;
    }

    public void setMacClient(String macClient) {
        this.macClient = macClient;
    }

    public String getOsClient() {
        return osClient;
    }

    public void setOsClient(String osClient) {
        this.osClient = osClient;
    }

    public String getTopPage() {
        return topPage;
    }

    public void setTopPage(String topPage) {
        this.topPage = topPage;
    }

    public Long getIdAclLogin() {
        return idAclLogin;
    }

    public void setIdAclLogin(Long idAclLogin) {
        this.idAclLogin = idAclLogin;
    }

    public String getTaskDefKey() {
        return taskDefKey;
    }

    public void setTaskDefKey(String taskDefKey) {
        this.taskDefKey = taskDefKey;
    }

    public Boolean getUserAdmin() {
        return isUserAdmin;
    }

    public void setUserAdmin(Boolean userAdmin) {
        isUserAdmin = userAdmin;
    }

    public Boolean getUserResponsable() {
        return isUserResponsable;
    }

    public void setUserResponsable(Boolean userResponsable) {
        isUserResponsable = userResponsable;
    }

    public Long getNumTramite() {
        return numTramite;
    }

    public void setNumTramite(Long numTramite) {
        this.numTramite = numTramite;
    }

    public Long getIdSolicitud() {
        return idSolicitud;
    }

    public void setIdSolicitud(Long idSolicitud) {
        this.idSolicitud = idSolicitud;
    }

    public Long getIdDepartamento() {
        return idDepartamento;
    }

    public void setIdDepartamento(Long idDepartamento) {
        this.idDepartamento = idDepartamento;
    }

    public Long getTipoLugar() {
        return tipoLugar;
    }

    public void setTipoLugar(Long tipoLugar) {
        this.tipoLugar = tipoLugar;
    }

    public String getCodigoTramite() {
        return codigoTramite;
    }

    public void setCodigoTramite(String codigoTramite) {
        this.codigoTramite = codigoTramite;
    }

    public Long getPersona() {
        return persona;
    }

    public void setPersona(Long persona) {
        this.persona = persona;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getFrase() {
        return frase;
    }

    public void setFrase(String frase) {
        this.frase = frase;
    }

    public Boolean getForgotPassword() {
        return forgotPassword;
    }

    public void setForgotPassword(Boolean forgotPassword) {
        this.forgotPassword = forgotPassword;
    }

    public FirmaElectronica getFirmaElectronica() {
        return firmaElectronica;
    }

    public void setFirmaElectronica(FirmaElectronica firmaElectronica) {
        this.firmaElectronica = firmaElectronica;
    }

    public ServidorDatos getServidor() {
        return servidor;
    }

    public void setServidor(ServidorDatos servidor) {
        this.servidor = servidor;
    }

    public UsuarioVerificacion getUsuarioVerificacion() {
        return usuarioVerificacion;
    }

    public void setUsuarioVerificacion(UsuarioVerificacion usuarioVerificacion) {
        this.usuarioVerificacion = usuarioVerificacion;
    }

    public UsuarioRegistroSesion getAclLogin() {
        return aclLogin;
    }

    public void setAclLogin(UsuarioRegistroSesion aclLogin) {
        this.aclLogin = aclLogin;
    }

    public String getNotificacionFirma() {
        return notificacionFirma;
    }

    public void setNotificacionFirma(String notificacionFirma) {
        this.notificacionFirma = notificacionFirma;
    }

    public String getTitlePage() {
        return titlePage;
    }

    public void setTitlePage(String titlePage) {
        this.titlePage = titlePage;
    }

    public UsuarioDocs getUsuarioDocs() {
        return new UsuarioDocs(userId, nombrePersonaLogeada, getNameUser());
    }

    public Servidor getServidorObj() {
        if (servidor == null) {
            return null;
        }
        return new Servidor(servidor.getId());
    }

    public FirmaElectronica getFirmaElectronicaws() {
        return firmaElectronica;
    }


    public AclUser getUsuario() {
        return usuario;
    }

    public void setUsuario(AclUser usuario) {
        this.usuario = usuario;
    }

    public Integer getMovimientoX() {
        return movimientoX;
    }

    public void setMovimientoX(Integer movimientoX) {
        this.movimientoX = movimientoX;
    }

    public void setFirmaElectronicaws(FirmaElectronica firmaElectronica) {
        this.firmaElectronica = firmaElectronica;
    }

    public void iniciarDatosServidor() {
        try {
            Persona p = new Persona(this.usuario.getEnte().getIdentificacion());
//            usuarioService.cargarServidor(p);
        } catch (Exception e) {
            System.out.println("Ocurrio un error al buscar datos del servidor: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public boolean esLogueado() {
        return userId != null && userId > 0L;

    }

    public Collection<Long> getRoles() {
        return List.of(userId);
    }

    /**
     * @return
     */
    public Boolean getIsAdmin() {
        return roles.contains(Variables.ADMINISTRADOR);
    }

    /**
     * @return
     */
    public List<String> getOpcionesFicha() {
        return opcionesFicha;
    }

    /**
     * @param nameRol
     * @return
     */
    public boolean hasRole(String nameRol) {
//        return roles.contains(nameRol);
        return true;
    }

    /**
     * @param nameRoles
     * @return
     */
    public boolean[] hasRoles(List<String> nameRoles) {
//        Subject subject = SecurityUtils.getSubject();
//        return subject.hasRoles(nameRoles);
        return new boolean[]{true};
    }

    /**
     * @param nameRoles
     * @return
     */
    public boolean hasAnyRoles(List<String> nameRoles) {
        boolean[] hasRoles = hasRoles(nameRoles);
        for (boolean hasRol : hasRoles) {
            if (hasRol) {
                return hasRol;
            }
        }
        return false;
    }

    public String resolverUrlSeguridad(){
        if(SisVars.wsBpmn.contains("8.66") || SisVars.wsBpmn.contains("8.92")) {
            return "http://localhost:8081/";
        } else {
            return "https://smartgob.ibarra.gob.ec/origamiGT/";
        }
    }

}

