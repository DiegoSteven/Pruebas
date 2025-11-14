package com.modulo.catastro.config;

import jakarta.faces.application.Application;
import jakarta.faces.application.ApplicationFactory;

public class ConfiguracionAppApplicationFactory extends ApplicationFactory {

    public ConfiguracionAppApplicationFactory(ApplicationFactory wrapped) {
        super(wrapped);
    }

    @Override
    public Application getApplication() {
        return new ConfiguracionDefaultCompoments(getWrapped().getApplication());
    }

    @Override
    public void setApplication(Application application) {
        getWrapped().setApplication(application);
    }
}
