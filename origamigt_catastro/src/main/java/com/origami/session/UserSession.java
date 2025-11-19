/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.session;

import com.origami.app.AppConfig;
import com.origami.app.auth.services.CacheApp;
import com.origami.app.auth.services.UsuarioService;
import com.origami.common.models.commons.UsuarioInicioSesion;
import com.origami.common.util.Utils;
import com.origami.app.config.RolesEspeciales;
import com.origami.app.config.SisVars;
import com.origami.sgm.entities.*;
import com.origami.sgm.entities.view.Tarea;
import com.origami.catastro.extras.procesos.ventanilla.models.Persona;
import com.origami.catastro.extras.procesos.ventanilla.models.ServidorDatos;
import com.origami.catastro.extras.procesos.ventanilla.models.UsuarioDocs;
import com.origami.entitymanager.Entitymanager;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.subject.Subject;

import jakarta.annotation.PreDestroy;
import jakarta.ejb.EJB;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.context.ExternalContext;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @author Origami
 */
@Named
@SessionScoped
public class UserSession implements WfUserSession {

    @Inject
    private Entitymanager acl;
    @Inject
    private AppConfig appConfig;
    @Inject
    private CacheApp cache;

    private FirmaElectronica firmaElectronica;
    private com.origami.catastro.extras.procesos.ventanilla.models.FirmaElectronica firmaElectronicaws;
    /**
     *
     */
    protected String name_user;

    /**
     *
     */
    protected String actKey;

    /**
     *
     */
    protected String taskID;

    /**
     *
     */
    protected Long userId = (long) -1;

    /**
     *
     */
    protected String name = "invitado";

    /**
     *
     */
    protected String urlSolicitada;

    /**
     *
     */
    protected Boolean temp = false;

    /**
     *
     */
    protected String departamento;

    /**
     *
     */
    protected String nombrePersonaLogeada;

    /**
     *
     */
    protected Boolean esDirector;

    /**
     *
     */
    protected String perfil = "/image/usuarios/avatar2.jpg";

    /**
     *
     */
    protected List<Long> roles = new ArrayList<>();

    /**
     *
     */
    protected List<Long> depts = new ArrayList<>();
    private Object varTemp;
    private String passTemp;
    private List<String> opcionesFicha = new ArrayList<>();
    private AclUser usuario;
    private UsuarioInicioSesion usuarioErp;

    /**
     *
     */
    protected String ipClient;
    private Map params = null;
    private static final long serialVersionUID = 1L;

    private Boolean esSuperUser;

    private AclLogin aclLogin = new AclLogin();
    private Long idAclLogin;
    private Pattern macpt = null;
    private String sitioWebMunicipio;
    private ServidorDatos servidor;
    protected String token;
    protected Tarea tarea;
    @EJB
    private UsuarioService usuarioService;

    /**
     * @return
     */
    public String getNombreBienvenida() {
        if (this.esLogueado()) {
            return this.getNombrePersonaLogeada();
        }
        return "invitado";
    }

    /**
     * @return
     */
    public Boolean esLogueado() {
        return userId != null && userId > 0L;
    }

    /**
     *
     */
    public void redirectUrlSolicitada() {
        ExternalContext ec = FacesContext.getCurrentInstance().getExternalContext();
        if (this.getUrlSolicitada() != null || (this.getUrlSolicitada() != null && this.getUrlSolicitada().equals(ec.getRequestContextPath() + "/faces/login.xhtml"))) {
            try {
                ec.redirect(this.getUrlSolicitada());
                this.setUrlSolicitada(null);
            } catch (IOException ex) {
                Logger.getLogger(UserSession.class.getName()).log(Level.SEVERE, null, ex);
            }
        } else {
            try {
                ec.redirect(ec.getRequestContextPath() + "/");
            } catch (IOException ex) {
                Logger.getLogger(UserSession.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }

    /**
     *
     */
    public void logout() {
        if (aclLogin != null) {
            aclLogin.setFechaDoLogout(new Date());
            acl.update(aclLogin);
            aclLogin = null;
        }
        if (appConfig.getPrediosedicion().containsKey(ipClient + ":" + this.name_user)) {
            appConfig.getPrediosedicion().remove(ipClient + ":" + this.name_user);
        }

        //System.out.println("logout");
        this.setUrlSolicitada(null);
        ((HttpSession) FacesContext.getCurrentInstance().getExternalContext().getSession(true)).invalidate();
        com.origami.common.util.JsfUtil.redirect(SisVars.urlbase + "/faces/login.xhtml");
    }

    /**
     * @return
     */
    public String getDatosEquipo() {
        String ip = "";
        try {

            FacesContext ctx = FacesContext.getCurrentInstance();
            HttpServletRequest sr = (HttpServletRequest) ctx.getExternalContext().getRequest();
            sr.getHeader("X-FORWARDED-FOR");
            if (this.name_user != null) {
                System.out.println(sr.getRemoteHost() + " >> " + this.name_user);
            }

            this.setIpClient(sr.getRemoteAddr());
            ip = (sr.getRemoteAddr().toString());
            return ip;
        } catch (Exception e) {
            Logger.getLogger(UserSession.class.getName()).log(Level.SEVERE, null, e.getMessage());
        }
        return null;
    }

    /**
     * @return
     */
    public String getMACAddressEquipo() {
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
            // Run command
            Process p = Runtime.getRuntime().exec(cmd);
            p.waitFor();
            // read output with BufferedReader
            BufferedReader reader = new BufferedReader(new InputStreamReader(p.getInputStream()));
            String line = reader.readLine();
            // Loop trough lines
            while (line != null) {
                Matcher m = macpt.matcher(line);
                // when Matcher finds a Line then return it as result
                if (m.find()) {
                    return m.group(0);
                }
                line = reader.readLine();
            }
            if (line != null) {
                return line.toUpperCase();
            }
        } catch (IOException | InterruptedException e1) {
            Logger.getLogger(UserSession.class.getName()).log(Level.SEVERE, "", e1);
        }
        return "";
    }

    /**
     *
     */
    @PreDestroy
    public void cleanUp() {
        if (aclLogin != null) {
            aclLogin.setFechaDoLogout(new Date());
            try {
                acl.update(aclLogin);
            } catch (Exception e) {
            }
            aclLogin = null;
        }
        if (appConfig.getPrediosedicion().containsKey(ipClient + ":" + this.name_user)) {
            appConfig.getPrediosedicion().remove(ipClient + ":" + this.name_user);
        }

        this.setUrlSolicitada(null);
        System.out.println("User Session cleanUp..." + (ipClient + ":" + this.name_user));
    }

    public void iniciarDatosServidor() {
        try {
            Persona p = new Persona(this.usuario.getEnte().getIdentificacion());
            usuarioService.cargarServidor(p);
        } catch (Exception e) {
            System.out.println("Ocurrio un error al buscar datos del servidor: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void cargarFirmaServidor() {
        try {
            usuarioService.cargarFirmaServidor(usuario.getId().toString());
        } catch (Exception e) {
            System.out.println("Ocurrio un error al buscar datos del servidor: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * @return
     */
    @Override
    public Long getUserId() {
        return userId;
    }

    /**
     * @param userId
     */
    public void setUserId(Long userId) {
        this.userId = userId;
    }

    /**
     * @return
     */
    @Override
    public Boolean getTemp() {
        return temp;
    }

    /**
     * @param temp
     */
    public void setTemp(Boolean temp) {
        this.temp = temp;
    }

    /**
     * @return
     */
    @Override
    public Boolean getEsDirector() {
        if (esDirector == null) {
            if (this.usuario != null) {
                esDirector = (this.usuario.getUserIsDirector() == null ? false : this.usuario.getUserIsDirector());
            }
        }
        return esDirector;
    }

    /**
     * @param esDirector
     */
    public void setEsDirector(Boolean esDirector) {
        this.esDirector = esDirector;
    }

    /**
     * @return
     */
    @Override
    public String getNombrePersonaLogeada() {
        return nombrePersonaLogeada;
    }

    /**
     * @param nombrePersonaLogeada
     */
    public void setNombrePersonaLogeada(String nombrePersonaLogeada) {
        this.nombrePersonaLogeada = nombrePersonaLogeada;
    }

    /**
     * @return
     */
    @Override
    public String getName() {
        return name;
    }

    /**
     * @param name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * @return
     */
    @Override
    public String getDepartamento() {
        return departamento;
    }

    /**
     * @param departamento
     */
    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    /**
     * @return
     */
    @Override
    public String getUrlSolicitada() {
        return urlSolicitada;
    }

    /**
     * @param urlSolicitada
     */
    public void setUrlSolicitada(String urlSolicitada) {
        this.urlSolicitada = urlSolicitada;
    }

    /**
     * @return
     */
    @Override
    public String getNameUser() {
        return name_user;
    }

    /**
     * @param nameUser
     */
    public void setNameUser(String nameUser) {
        this.name_user = nameUser;
    }

    /**
     * @return
     */
    @Override
    public List<Long> getRoles() {
        return roles;
    }

    /**
     * @param roles
     */
    public void setRoles(List<Long> roles) {
        this.roles = roles;
    }

    /**
     * @return
     */
    @Override
    public List<Long> getDepts() {
        return depts;
    }

    /**
     * @return
     */
    @Override
    public String getIpClient() {
        return ipClient;
    }

    /**
     * @param ipClient
     */
    public void setIpClient(String ipClient) {
        this.ipClient = ipClient;
    }

    /**
     * @param depts
     */
    public void setDepts(List<Long> depts) {
        this.depts = depts;
    }

    /**
     * @return
     */
    public String getPerfil() {
        return perfil;
    }

    /**
     * @param perfil
     */
    public void setPerfil(String perfil) {
        this.perfil = perfil;
    }

    /**
     * @return
     */
    public String getActKey() {
        return actKey;
    }

    /**
     * @param actKey
     */
    public void setActKey(String actKey) {
        this.actKey = actKey;
    }

    /**
     * @return
     */
    public String getTaskID() {
        return taskID;
    }

    /**
     * @param taskID
     */
    public void setTaskID(String taskID) {
        this.taskID = taskID;
    }

    /**
     * @return
     */
    public Object getVarTemp() {
        return varTemp;
    }

    /**
     * @param varTemp
     */
    public void setVarTemp(Object varTemp) {
        this.varTemp = varTemp;
    }

    /**
     * @return
     */
    public Boolean getEsSuperUser() {
        return esSuperUser;
    }

    /**
     * @param esSuperUser
     */
    public void setEsSuperUser(Boolean esSuperUser) {
        this.esSuperUser = esSuperUser;
    }

    /**
     * @return
     */
    public Map getParams() {
        return params;
    }

    /**
     * @param params
     */
    public void setParams(Map params) {
        this.params = params;
    }

    /**
     * @return
     */
    public AclLogin getAclLogin() {
        return aclLogin;
    }

    /**
     * @param aclLogin
     */
    public void setAclLogin(AclLogin aclLogin) {
        this.aclLogin = aclLogin;
    }

    /**
     * @return
     */
    public Long getIdAclLogin() {
        return idAclLogin;
    }

    /**
     * @param idAclLogin
     */
    public void setIdAclLogin(Long idAclLogin) {
        this.idAclLogin = idAclLogin;
    }

    /**
     * @return
     */
    public Boolean getIsAdmin() {
        return roles.contains(RolesEspeciales.ADMINISTRADOR);
    }

    /**
     * @return
     */
    public String getSitioWebMunicipio() {
        return sitioWebMunicipio;
    }

    /**
     * @param sitioWebMunicipio
     */
    public void setSitioWebMunicipio(String sitioWebMunicipio) {
        this.sitioWebMunicipio = sitioWebMunicipio;
    }

    /**
     * @return
     */
    public List<String> getOpcionesFicha() {
        return opcionesFicha;
    }

    /**
     * @param opcionesFicha
     */
    public void setOpcionesFicha(List<String> opcionesFicha) {
        this.opcionesFicha = opcionesFicha;
    }

    /**
     * @return
     */
    public String getPassTemp() {
        return passTemp;
    }

    /**
     * @param passTemp
     */
    public void setPassTemp(String passTemp) {
        this.passTemp = passTemp;
    }

    /**
     * @return
     */
    public AclUser getUsuario() {
        return usuario;
    }

    /**
     * @param usuario
     */
    public void setUsuario(AclUser usuario) {
        this.usuario = usuario;
    }

    /**
     * @param nameRol
     * @return
     */
    public boolean hasRole(String nameRol) {
        Subject subject = SecurityUtils.getSubject();
        return subject.hasRole(nameRol);
    }

    /**
     * @param nameRoles
     * @return
     */
    public boolean[] hasRoles(List<String> nameRoles) {
        Subject subject = SecurityUtils.getSubject();
        return subject.hasRoles(nameRoles);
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

    /**
     * @param url
     * @return
     */
    public PubGuiMenu getMenuRol(String url) {
        if (roles == null) {
            return null;
        }
        return cache.hasUrlPage(url);
    }

    /**
     * @param menuRol
     * @return
     */
    public Long getRoles(PubGuiMenuRol menuRol) {
        if (Utils.isNotEmpty(roles)) {
            for (Long usuarioRol : roles) {
                if (menuRol.getRol().equals(usuarioRol)) {
                    return usuarioRol;
                }
            }
        }
        return null;
    }

    /**
     * @return
     */
    public String getName_user() {
        return this.name_user;
    }

    /**
     * @param name_user
     */
    public void setName_user(String name_user) {
        this.name_user = name_user;
    }

    public FirmaElectronica getFirmaElectronica() {
        return firmaElectronica;
    }

    public void setFirmaElectronica(FirmaElectronica firmaElectronica) {
        this.firmaElectronica = firmaElectronica;
    }

    public Boolean getRenderedNombreTemp() {
        try {
            Date d = new Date();
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");
            if ("2023-07-11".equalsIgnoreCase(df.format(d))
                    || "2023-07-12".equalsIgnoreCase(df.format(d))) {
                return false;
            }
        } catch (Exception e) {
            return true;
        }
        return true;
    }

    public ServidorDatos getServidor() {
        if (servidor == null) {
            System.out.println("Servidor inicializado debe buscar los datos del servidor.");
            servidor = new ServidorDatos();
        }
        return servidor;
    }

    public void setServidor(ServidorDatos servidor) {
        this.servidor = servidor;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public com.origami.catastro.extras.procesos.ventanilla.models.FirmaElectronica getFirmaElectronicaws() {
        return firmaElectronicaws;
    }

    public void setFirmaElectronicaws(com.origami.catastro.extras.procesos.ventanilla.models.FirmaElectronica firmaElectronicaws) {
        this.firmaElectronicaws = firmaElectronicaws;
    }

    public UsuarioDocs getUsuarioDocs() {
        return new UsuarioDocs(userId, nombrePersonaLogeada, name_user);
    }

    public Tarea getTarea() {
        return tarea;
    }

    public void setTarea(Tarea tarea) {
        this.tarea = tarea;
    }

    public UsuarioInicioSesion getUsuarioErp() {
        return usuarioErp;
    }

    public void setUsuarioErp(UsuarioInicioSesion usuarioErp) {
        this.usuarioErp = usuarioErp;
    }

    public String resolverUrlSeguridad(){
        if(SisVars.wsBpmn.contains("8.66") || SisVars.wsBpmn.contains("8.92")) {
            return "http://172.16.8.92:8081/";
        } else {
            return "https://smartgob.ibarra.gob.ec/origamiGT/";
        }
    }
}
