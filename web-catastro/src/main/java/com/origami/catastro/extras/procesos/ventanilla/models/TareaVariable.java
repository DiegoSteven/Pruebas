package com.origami.catastro.extras.procesos.ventanilla.models;

public class TareaVariable {

    private String usuario;
    private Integer tareasAsignadas;
    private Integer tareasCandidatas;
    private String taskId;
    private String nombreVariable;
    private String valorVariable;

    public TareaVariable() {
    }

    public TareaVariable(String taskId, String nombreVariable, String valorVariable) {
        this.taskId = taskId;
        this.nombreVariable = nombreVariable;
        this.valorVariable = valorVariable;
    }

    public TareaVariable(String usuario) {
        this.usuario = usuario;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public Integer getTareasAsignadas() {
        return tareasAsignadas;
    }

    public void setTareasAsignadas(Integer tareasAsignadas) {
        this.tareasAsignadas = tareasAsignadas;
    }

    public Integer getTareasCandidatas() {
        return tareasCandidatas;
    }

    public void setTareasCandidatas(Integer tareasCandidatas) {
        this.tareasCandidatas = tareasCandidatas;
    }

    public String getTaskId() {
        return taskId;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public String getNombreVariable() {
        return nombreVariable;
    }

    public void setNombreVariable(String nombreVariable) {
        this.nombreVariable = nombreVariable;
    }

    public String getValorVariable() {
        return valorVariable;
    }

    public void setValorVariable(String valorVariable) {
        this.valorVariable = valorVariable;
    }
}
