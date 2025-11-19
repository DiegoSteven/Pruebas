/*
 * Copyright 2009-2014 PrimeTek.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.primefaces.barcelona.view;

import com.origami.common.util.JsfUtil;
import com.origami.app.config.SisVars;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

@Named
@RequestScoped
public class GuestPreferences implements Serializable {

    /**
     *
     */
    private static final long serialVersionUID = 1L;
    private Map<String, String> themeColors;
    private String theme = SisVars.DEFAULT_THEME_LAYOUT;
    private String layout = SisVars.DEFAULT_THEME_LAYOUT;
    private boolean overlayMenu;
    private boolean darkMenu = true;
    private boolean orientationRTL;
    private String nameApp = "SMART-GOB";
    private String titlePage = nameApp;

    @PostConstruct
    public void init() {
        themeColors = new HashMap<>();
        themeColors.put("turquoise", "#47c5d4");
        themeColors.put("blue", "#3192e1");
        themeColors.put("orange", "#ff9c59");
        themeColors.put("pink", "#e42a7b");
        themeColors.put("purple", "#985edb");
        themeColors.put("green", "#5ea980");
        themeColors.put("black", "#545b61");
        themeColors.put("teal", "#009688");
        themeColors.put("new", "#456F9B");
        themeColors.put("borgonia", "#9a0526");
        themeColors.put("borgonia1", "#ab0d2f");
        themeColors.put("ibarra", "#68c7ae");
        themeColors.put("lata", "#214E7C");
    }

    public String getTheme() {
        return theme;
    }

    public void setTheme(String theme) {
        this.theme = theme;
        this.layout = theme;
    }

    public String getLayout() {
        return layout;
    }

    public boolean isDarkMenu() {
        return this.darkMenu;
    }

    public void setDarkMenu(boolean value) {
        this.darkMenu = value;
    }

    public boolean isOverlayMenu() {
        return this.overlayMenu;
    }

    public void setOverlayMenu(boolean value) {
        this.overlayMenu = value;
    }

    public Map getThemeColors() {
        return this.themeColors;
    }

    public boolean isOrientationRTL() {
        return orientationRTL;
    }

    public void setOrientationRTL(boolean orientationRTL) {
        this.orientationRTL = orientationRTL;
    }

    public String getNameApp() {
        return nameApp;
    }

    public void setNameApp(String nameApp) {
        this.nameApp = nameApp;
    }

    public String getTitlePage() {
        if (JsfUtil.getSessionBean("titlePage") != null) {
            titlePage = (String) JsfUtil.getSessionBean("titlePage");
            JsfUtil.setSessionBean("titlePage", null);
        }
        return titlePage;
    }

}
