/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.app.config;

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;

//CLASE PARA QUE LOS SERVICIOS WEB EMPIECEN CON "/api/"

/**
 *
 * @author AngelNavarro
 */
@ApplicationPath("api")
public class ApiApplicationPath extends Application {

}
