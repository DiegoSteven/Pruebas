/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.app.config;

import java.math.BigInteger;

/**
 *
 * @author Dairon Freddy
 */
public class CONFIG {

    /**
     *
     */
    public static final String PERSISTENCE_UNIT = "persistence-sigef";

    /**
     *
     */
    public static String SERVICE_USER = "adminVentanilla";

    /**
     *
     */
    public static String SERVICE_PASS = "NKPCSQ10@PROPIEDAD";

    /**
     *
     */
    public static String SERVICE_URL = "http://200.124.240.62:8790/api/rp/persona/aplicacion/%s/codigoPaquete/%s/identificacion/%s";

    /**
     *
     */
    public static String URL_APP;

    /**
     *
     */
    public static int IVA;

    /**
     *
     */
    public static BigInteger TIEMPO_EXPIRACION = BigInteger.ONE;

    /**
     *
     */
    public static String ESTADO_ACTIVO_REG = "ACT";

    /**
     *
     */
    public static String ESTADO_INACTIVO_REG = "IN";

    /**
     *
     */
    public static String ESTADO_PENDIENTE_REG = "PEN";
    public static String appAtlantisUrlDesarrollo;

}
