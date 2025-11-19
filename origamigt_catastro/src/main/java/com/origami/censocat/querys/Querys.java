/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.censocat.querys;

import java.io.Serializable;

/**
 *
 * @author AngelNavarro
 */
public class Querys implements Serializable {

    //SGM

    /**
     *
     */
    public static String getPredios = "select cp.id,cp.sector,cp.mz,cp.mzdiv,cp.solar,cp.div1,cp.div2,cp.div3,cp.div4,cp.div5,cp.div6,cp.div7,cp.div8,cp.div9,"
            + "cp.phv,cp.phh,cp.nombre_urb,cp.num_predio,cp.soporta_hipoteca,cp.urb_mz,cp.inst_creacion,cp.cdla,urb_solarnew,cp.urb_secnew,cp.calle,"
            + "cp.num_departamento,cp.nombre_edificio,cp.propiedad_horizontal,cp.estado,cp.avaluo_solar,cp.avaluo_construccion,cp.avaluo_municipal,"
            + "cp.uso_ph,cp.division_urb,cp.num_pisos, cc.nombre as ciudadela, cc.id as idCiudadela "
            + "from  sgm_app.cat_predio cp "
            + " inner join  sgm_app.cat_ciudadela cc on cc.id = cp.ciudadela "
            + " where cp.estado = 'A' "
            + " order by cp.num_predio asc";

    /**
     *
     */
    public static String getOrdenes = "select e from OrdenTrabajo e where e.responsable=:responsable AND e.estadoOt = :estadoOt";

    /**
     *
     */
    public static String getOrdenesMayorFecha = "SELECT e FROM OrdenTrabajo e WHERE e.responsable=:responsable AND e.estadoOt = :estadoOt AND e.fecCre > :fecCre";

    /**
     *
     */
    public static String getCiudadelas = "select nombre from  sgm_app.cat_ciudadela cc where cc.estado = true order by nombre asc";

    /**
     *
     */
    public static String getPropietarios = "select p.id, p.tipo,e.id as ente, e.ci_ruc,e.es_persona,e.nombres,e.apellidos,e.razon_social "
            + "from  sgm_app.cat_predio_propietario p inner join  sgm_app.cat_ente e on e.id = p.ente where p.predio = ?";

    /**
     *
     */
    public static String getEdificaciones = "select p.id, p.no_edificacion, p.num_pisos, p.area_cons_censo, p.area_cons_permiso, p.area_cons_losa, "
            + "p.anio_cons, p.esta_rentado, p.num_pisosnew, p.vidautil, p.estado from  sgm_app.cat_predio_edificacion p where p.predio = ?";

    /**
     *
     */
    public static String getPredio = "select e from CatPredio e where e.numPredio = :numPredio";

    /**
     *
     * @param arg
     * @param valor
     * @return
     */
    public static String getDetOrdenes(String arg, String valor) {
        return "select e from OrdenDet e where e." + arg + " = " + valor + " and e.estadoDet = 'P' order by e.orden.numOrden asc";
    }

    /**
     *
     */
    public static String getOrdenPredio = "select e from OrdenDet e where e.predio= :idPredio and e.estadoDet = 'P'";

    /**
     *
     */
    public static String getUsuario = "select e from AclUser e where e.usuario = :user and e.pass = :pass";



}
