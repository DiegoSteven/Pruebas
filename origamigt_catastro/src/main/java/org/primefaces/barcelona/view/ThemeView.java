package org.primefaces.barcelona.view;

import com.origami.app.config.SisVars;
import java.io.Serializable;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Named;

@Named
@ApplicationScoped
public class ThemeView implements Serializable {

    /**
     *
     */
    private static final long serialVersionUID = 1L;

    @PostConstruct
    public void init() {
        this.color = SisVars.DEFAULT_THEME_LAYOUT;
    }
    private String color;

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void change(String color) {
        if (color.equals(SisVars.DEFAULT_THEME_LAYOUT)) {
            this.color = null;
        } else {
            this.color = "-" + color;
        }
    }

}
