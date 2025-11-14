package com.modulo.catastro.config;

import jakarta.enterprise.event.Observes;
import jakarta.enterprise.inject.spi.BeforeBeanDiscovery;
import jakarta.enterprise.inject.spi.Extension;

public class DisablePassivationCheckExtension implements Extension {

    public void beforeBeanDiscovery(@Observes BeforeBeanDiscovery event) {
        System.setProperty("org.apache.webbeans.passivation.check", "false");
        System.setProperty("openejb.owb.passivation-capable.check", "false");
    }
}