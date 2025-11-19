package com.origami.catastro.extras.procesos.ventanilla.models;

public enum CodigoPlantilla {

    NUM_TRAMITE("_NUM_TRAMITE"),
    CIUDADANO("_CIUDADANO"),
    NUM_IDENTIFICACION("_NUM_IDENTIFICACION"),
    CLAVE_CATASTRAL("_CLAVE_CATASTRAL"),
    PARROQUIA("_PARROQUIA"),
    PROPIETARIO("_PROPIETARIO"),
    NUM_IDENTIFICACION_PROP("_NUM_IDENTIFICACION_PROP"),
    SECTOR("_SECTOR"),
    NOTARIA("_NOTARIA"),
    FECHA_ESCRITURA("_FECHA_ESCRITURA"),
    FECHA_INCRIPCION("_FECHA_INCRIPCION"),
    DIRECCION("_DIRECCION"),
    CEDULA_PROP_ANTERIOR("_CEDULA_PROP_ANTERIOR"),
    PROP_ANTERIOR("_PROP_ANTERIOR")
    ;

    private String nombre;

    CodigoPlantilla(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
}
