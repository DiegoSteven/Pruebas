package com.modulo.catastro.beans;

import com.modulo.catastro.models.menu.Menu;
import com.modulo.catastro.services.MenuCache;
import com.modulo.catastro.services.interfaces.AsyncServices;
import com.modulo.catastro.session.UserSession;
import com.modulo.catastro.utils.SisVars;
import com.modulo.catastro.utils.Utils;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ActionEvent;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.primefaces.PrimeFaces;
import org.primefaces.model.menu.DefaultMenuItem;
import org.primefaces.model.menu.DefaultMenuModel;
import org.primefaces.model.menu.DefaultSubMenu;
import org.primefaces.model.menu.MenuModel;

import java.util.List;

@Named
@RequestScoped
public class AppMenu {

    @Inject
    private MenuCache menuCache;
    @Inject
    private UserSession userSession;
    @Inject
    private AsyncServices asyncServices;
    private MenuModel model;
    private int count = 0;


    @PostConstruct
    public void init() {
        if (!PrimeFaces.current().isAjaxRequest()) {
            if (model == null) {
                model = new DefaultMenuModel();
            }
            List<Menu> menus = menuCache.getDataCache(userSession.getNameUser());
            if (menus == null) {
                menuCache.init(userSession.getNameUser());
                menus = menuCache.getDataCache(userSession.getNameUser());
            }
            llenarMenu(menus);
        }
    }

    public void llenarMenu(List<Menu> menus) {
        model = new DefaultMenuModel();
        if (menus != null) {
            try {
                for (Menu menu : menus) {
                    DefaultSubMenu subMenu = DefaultSubMenu.builder()
                            .label(menu.getNombre())
                            .icon(Utils.isEmptyString(menu.getIcono())? "fa fa-info" : menu.getIcono()).build();
                    subMenu.setId("menu_" + count);
                    menuAnidado(menu, subMenu);
                    if (tieneSubmenus(menu)) {
                        model.getElements().add(subMenu);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public Boolean tieneSubmenus(Menu menu) {
        if (menu.getMenusHijos_byNumPosicion() != null
                && menu.getMenusHijos_byNumPosicion().size() > 0) {
            return true;
        }
        return false;
    }

    private void menuAnidado(Menu menu, DefaultSubMenu subMenu) {
        if (tieneSubmenus(menu)) {
            for (Menu itemMenu : menu.getMenusHijos_byNumPosicion()) {
                count++;
                String id = "menu_" + count + "_" + count;
                String url = getUrl(itemMenu.getContexto(), itemMenu.getPrettyPattern());
                if (tieneSubmenus(itemMenu)) {
                    DefaultSubMenu subMenui = DefaultSubMenu.builder().label(itemMenu.getNombre())
                            .icon(Utils.isEmptyString(itemMenu.getIcono())? "fa fa-info" : itemMenu.getIcono())
                            .id(id).build();
                    menuAnidado(itemMenu, subMenui);
                    subMenu.getElements().add(subMenui);
                } else {
                    DefaultMenuItem item = DefaultMenuItem.builder()
                            .value(itemMenu.getNombre())
                            .icon(Utils.isEmptyString(itemMenu.getIcono())? "fa fa-info" : itemMenu.getIcono())
                            .url(url).id(id).build();
                    item.setIncludeViewParams(false);
                    item.setOnclick("customfunction([{name:'name_', value:'" + itemMenu.getNombre() + "'}, {name:'url_', value:'" + menuUrl(itemMenu) + "'}]); customMenu(event);");
                    subMenu.getElements().add(item);
                }
            }
        }
    }

    private String getUrl(String context, String url) {
        if (url == null) {
            return "#";
        }
        if (url.startsWith("http")) {
            return url;
        } else {
            return context + (url.startsWith("/") ? url.substring(1).trim() : url.trim());
        }
    }

    public String menuUrl(Menu menu) {

        if (menu.getPrettyPattern() != null && !menu.getPrettyPattern().equals("") && !menu.getPrettyPattern().equals("#")) {
            if (menu.getPrettyPattern().startsWith("http://")) {
                return menu.getPrettyPattern();
            }
            if (menu.getPrettyPattern().startsWith("/")) {
                return menu.getContexto() + menu.getPrettyPattern().substring(1);
            } else {
                return menu.getContexto() + menu.getPrettyPattern();
            }
        }
        return "#";
    }


    public void onClic(ActionEvent x) {
        try {
            String value = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("name_");
            String url = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("url_");
            userSession.setTopPage(value);
            userSession.setTitlePage(value);
            asyncServices.guardarLog(value, SisVars.eventMenu, x.toString(), url, userSession.getNameUser(), userSession.getNombrePersonaLogeada(), userSession.getIpClient(), userSession.getMacClient(), userSession.getOsClient());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void onClicBtn(ActionEvent x) {
        try {
            String value = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("name_");
            String pagina = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("pagina_");
            userSession.setTopPage(value);
            userSession.setTitlePage(value);
            asyncServices.guardarLog(value, SisVars.eventClick, x.toString(), pagina, userSession.getNameUser(), userSession.getNombrePersonaLogeada(), userSession.getIpClient(), userSession.getMacClient(), userSession.getOsClient());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public MenuModel getModel() {
        return model;
    }

    public void setModel(MenuModel model) {
        this.model = model;
    }


}
