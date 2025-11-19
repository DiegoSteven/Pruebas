package com.origami.app;

import com.origami.common.util.JsfUtil;
import com.origami.session.UserSession;
import com.origami.sgm.entities.PubGuiMenu;
import com.origami.sgm.entities.PubGuiMenubar;
import com.origami.sgm.services.interfaces.MenuCacheLocal;
import com.origami.sgm.services.interfaces.MenuServiceLocal;
import org.primefaces.model.menu.DefaultMenuItem;
import org.primefaces.model.menu.DefaultMenuModel;
import org.primefaces.model.menu.DefaultSubMenu;
import org.primefaces.model.menu.MenuModel;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.util.List;

@Named
@RequestScoped
public class AppMenu {

    @Inject
    protected MenuServiceLocal menuService;

    @Inject
    protected MenuCacheLocal menuCache;

    @Inject
    protected UserSession userSession;

    private String busqueda;
    private MenuModel model;

    public List<PubGuiMenu> getMenuWorkflow() {
        PubGuiMenubar menubar = menuService.genMenuStruct("workflow.main", userSession);
        return menubar.getMenuListSoyMenubar_byOrden();
    }

    @PostConstruct
    public void initView() {
        if (model == null) {
            model = new DefaultMenuModel();
        }
        llenarMenu(getMenuWorkflow());
    }

    private void llenarMenu(List<PubGuiMenu> menus) {
        int count = 0;
        model = new DefaultMenuModel();

        for (PubGuiMenu menu : menus) {
            if (!tieneSubmenus(menu)) continue;

            DefaultSubMenu subMenu = DefaultSubMenu.builder()
                    .id("menu_" + count)
                    .styleClass("layout-menubar-container")
                    .build();

            for (PubGuiMenu itemMenu : menu.getMenusHijos_byNumPosicion()) {
                DefaultMenuItem item = DefaultMenuItem.builder()
                        .value(itemMenu.getNombre())
                        .icon("ui-icon-search")
                        .build();
                item.setHref(menuUrl(itemMenu));
                subMenu.getElements().add(item);
            }

            model.getElements().add(subMenu);
            count++;
        }
    }

    public Boolean tieneSubmenus(PubGuiMenu menu) {
        return menu.getMenusHijos_byNumPosicion() != null
                && !menu.getMenusHijos_byNumPosicion().isEmpty();
    }

    public void clearMenuWorkflow() {
        menuCache.clearCache("workflow.main");
    }

    public String menuUrl(PubGuiMenu menu) {
        if (menu.getHrefUrl() == null || menu.getHrefUrl().isEmpty() || "#".equals(menu.getHrefUrl())) {
            return "#";
        }

        if (menu.getHrefUrl().startsWith("/")) {
            return JsfUtil.getHostContextUrl() + menu.getHrefUrl();
        }

        if (menu.getHrefUrl().contains("http://")) {
            return menu.getHrefUrl().startsWith("http:") ?
                    menu.getHrefUrl() :
                    menu.getHrefUrl().substring(1);
        }

        return JsfUtil.getHostContextUrl() + "/" + menu.getHrefUrl();
    }

    public MenuModel getModel() {
        return model;
    }

    public void setModel(MenuModel model) {
        this.model = model;
    }

    public String getBusqueda() {
        return busqueda;
    }

    public void setBusqueda(String busqueda) {
        this.busqueda = busqueda;
    }
}