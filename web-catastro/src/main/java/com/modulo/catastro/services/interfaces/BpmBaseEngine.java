/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.modulo.catastro.services.interfaces;

import com.modulo.catastro.models.bpm.*;
import jakarta.ejb.Local;

import java.io.InputStream;
import java.util.HashMap;
import java.util.List;

/**
 * @author AngelNavarro
 */
@Local
public interface BpmBaseEngine {

    /**
     * @return List ProcessDefinition
     * @author AngelNavarro description: Get ProcessDefinition or process
     * deployed list
     */
    public List<ProcessDefinition> getProcessDesployedList();

    /**
     * @return
     */
    public List<ProcessDefinition> getAllProcessDesployedList();

    /**
     * @param taskId     String
     * @param parameters Hashmap
     * @return boolean description:
     * @throws Exception Exception
     * @author AngelNavarro
     */
    public boolean completeTask(String taskId, HashMap<String, Object> parameters) throws Exception;

    /**
     * @param processDefinitionKey String
     * @param parameters           HashMap
     * @return ProcessInstance
     * @throws Exception Exception
     * @author AngelNavarro description:
     */
    public ProcessInstance startProcessByDefinitionKey(String processDefinitionKey, HashMap<String, Object> parameters) throws Exception;

    /**
     * @param taskId  String
     * @param varName String
     * @return Object variable
     * @author AngelNavarro description:
     */
    public Object getvariable(String taskId, String varName);

    /**
     * @param processInstanceId String
     * @param varName           String
     * @return Object variable
     * @author henryPilco description:
     */
    public Object getVariableByProcessInstance(String processInstanceId, String varName);

    /**
     * @param instanceId String
     * @return HashMap values
     * @author AngelNavarro description:
     */
    public HashMap<String, Object> getvariables(String instanceId);

    /**
     * @param taskId String
     * @return boolean description:
     * @author AngelNavarro
     */
    public boolean completeTask(String taskId);

    /**
     * @param taskId   String
     * @param priority Integer
     * @author AngelNavarro description:
     */
    public void setTaskPriority(String taskId, int priority);

    /**
     * @param taskId String
     * @return Object Task
     * @author AngelNavarro description: return task data from current
     * taskId
     */
    public Task getTaskDataByTaskID(String taskId);


    /**
     * @param asignee String
     * @return List HistoricTaskInstance
     * @author AngelNavarro description: return HistoricTaskInstance task
     * ended by user asignee
     */
    public List<HistoricTaskInstance> getEndedUsertasksList(String asignee);


    /**
     * @param taskId   String
     * @param assignee String
     * @return boolean
     * @author AngelNavarro
     */
    public boolean setAssigneeTask(String taskId, String assignee);

    /**
     * @param path String description: Load/Deploy a process by class path
     * @author AngelNavarro
     */
    public void loadSingleProcessByClassPath(String path);


    /**
     * @param processInstanceId String
     * @return ProcessInstance Object description: return a ProcessInstance by
     * id
     * @author AngelNavarro
     */
    public ProcessInstance getProcessInstanceById(String processInstanceId);


    /**
     * @param processInstanceId String
     * @return HistoricTaskInstance List description: return a list of all task
     * by processInstanceId
     * @author AngelNavarro
     */
    public List<HistoricTaskInstance> getTaskByProcessInstanceId(String processInstanceId);


    /**
     * @param processInstanceId String
     * @return HistoricTaskInstance List description: return a list of all task
     * by superProcessInstanceId
     * @author henrypilco
     */
    public List<HistoricTaskInstance> getTaskByProcessInstanceIdMain(String processInstanceId);

    /**
     * @param porcessInstanceId String
     * @param varName           String
     * @param value             Object description: set varible in ProcessInstance
     * @author henryPilco
     */
    public void setVariableProcessInstance(String porcessInstanceId, String varName, Object value);

    /**
     * @param porcessInstanceId String
     * @return List Task description: listado de tareas activas por Instancia
     * del proceso
     * @author henryPilco
     */
    public List<Task> getListTaskActiveByProcessInstance(String porcessInstanceId);

    /**
     * @param idTarea String
     * @return List IdentityLink description: listado de IdentityLink por Id de
     * la tarea
     * @author henryPilco
     */
    public List<IdentityLink> identityLinkPorTareaId(String idTarea);

    /**
     * @param processInstanceId String
     * @return List String description: listado de porcessInstanceIds asociados
     * a porcessInstanceId principal del proceso
     * @author henryPilco
     */
    public List<String> getListProcessInstanceIdsByProcessInstanceIdMain(String processInstanceId);

    /**
     * @param processInstance
     * @param reason
     */
    public void deleteProcessInstance(String processInstance, String reason);

    /**
     * @param idTarea
     * @return
     */
    public List<HistoricIdentityLink> HistoricidentityLinkPorTareaId(String idTarea);

    /**
     * @param asignee
     * @param processID
     * @return
     */
    public List<Task> getTasksUserProcessId(String asignee, String processID);

    /**
     * @param processID
     * @param diagramName
     * @return
     */
    public InputStream getProcessDiagram(String processID, String diagramName);

    /**
     * @param procInstId
     * @return
     */
    public InputStream getProcessInstanceDiagram(String procInstId);

    /**
     * @param processId
     * @return
     */
    public List<Task> allTaskDataByProcessID(String processId);

}
