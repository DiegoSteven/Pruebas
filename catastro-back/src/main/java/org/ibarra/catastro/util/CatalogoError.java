package org.ibarra.catastro.util;

public enum CatalogoError {

    E000("E000", "Ejecución satisfactoria", ""),
    E001("E001", "Autentificación incorrecta", "Clave incorrecta"),
    E002("E002", "Debe  ingresar una  Cédula/RUC/PAS  una placa o DUI para  la búsqueda", "Por favor verifique el parámetro de consulta"),
    E003("E003", "El usuario o placa del vehículo tiene un título de crédito pendiente no se puede proceder con la recaudación", "El usuario o placa tiene títulos de crédito pendientes, debe realizar el trámite en las oficinas de la EMOV EP en Tesorería"),
    E004("E004", "La placa del vehículo tiene infracciones de control en la vía pública en un título de crédito pendiente, no se puede proceder con la recaudación", "La placa del vehículo se encuentra en un título de crédito, debe realizar el trámite en las oficinas de la EMOV EP en Tesorería"),
    E005("E005", "No hay valores pendientes pago", "No hay valores pendientes de pago"),
    E006("E006", "No se ha enviado un usuario recaudador", "Revisar el valor que  se envía  en el usuario recaudador"),
    E007("E007", "No se ha enviado el código del establecimiento", "Revisar el valor que  se envía  en el establecimiento"),
    E008("E008", "El establecimiento enviado, no se encuentra o está inactivo", "Revisar el código del establecimiento enviado"),
    E009("E009", "No se ha enviado el número de transacción", "Revisar el valor que  se envía  en el número de transacción"),
    E010("E010", "Nro. de transacción ya existe", "El número de transacción enviado, ya consta como recaudado"),
    E011("E011", "No hay rubros manuales a recaudar", "Revise el detalle de recaudación manual"),

    E027("E027", "Total de recaudación manual no es igual al total detalle", "Revisar valores en el detalle de la recaudación manual"),
    E028("E028", "Documento de identificación de usuario vacío", "No se ha enviado el documento de identificación del usuario"),
    E029("E029", "Documento de identificación de usuario incorrecto", "El formato de identificación del usuario no es válido"),


    E998("E998", "Error al guardar los datos", "Error al guardar los datos"),
    E999("E999", "No se ejecutó correctamente la recaudación", "Todo o uno de los lotes no se ejecutaron correctamente, por lo que se cancela toda la transacción"),

    E060("E060", "No se ha enviado el usuario que  realizo el reverso", "Revisar el usuario que reversa"),
    E061("E061", "Error al consultar", "Error al consultar"),
    E062("E062", "No devolvió el código el servicio de rodaje", "No devolvió el código el servicio de rodaje"),
    E063("E063", "Vehiculo se encuentra cantonizado en cuenca en el sistema ERP EMOV", "Vehiculo se encuentra cantonizado en cuenca en el sistema ERP EMOV"),
    E064("E064", "Existe rodaje registrado en el sistema anterior", "Existe rodaje registrado en el sistema anterior"),

    E100("E100", "El nro. de Transacción ya se ha utilizado", "Revisar el nro. de Transacción"),
    E101("E101", "Certificado de no adeudar", "Certificado de no adeudar"),
    E102("E102", "No se puede generar el certificado de no adeudar debido a que el vehículo tiene deudas", "No se puede generar el certificado de no adeudar debido a que el vehículo tiene deudas"),
    E103("E103", "Existe una transacción pendiente de pago, espere mientras se efectua el pago", "Existe una transacción pendiente de pago, espere mientras se efectua el pago"),
    E104("E104", "El vehículo ya posee un certificado de no adeudar vigente", "El vehículo ya posee un certificado de no adeudar vigente"),
    E105("E105", "Intente nuevamente", "Intente nuevamente"),
    E106("E106", "La transacción aún se está procesando. Intente nuevamente.", "Intente nuevamente"),


    ;

    private final String codigo;
    private final String descripcion;
    private final String sugerencia;

    CatalogoError(String codigo, String descripcion, String sugerencia) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.sugerencia = sugerencia;
    }

    public String codigo() {
        return codigo;
    }

    public String descripcion() {
        return descripcion;
    }

    public String sugerencia() {
        return sugerencia;
    }

    public static CatalogoError of(String codigo) {
        for (CatalogoError mode : CatalogoError.values()) {
            if (mode.codigo().equals(codigo)) {
                return mode;
            }
        }
        return null;
    }
}
