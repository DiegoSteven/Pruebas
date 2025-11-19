/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.common.service.interfaces;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import jakarta.ejb.Local;
import org.activiti.engine.ProcessEngine;
import org.activiti.engine.history.HistoricIdentityLink;
import org.activiti.engine.history.HistoricProcessInstance;
import org.activiti.engine.history.HistoricTaskInstance;
import org.activiti.engine.repository.ProcessDefinition;
import org.activiti.engine.repository.ProcessDefinitionQuery;
import org.activiti.engine.runtime.ProcessInstance;
import org.activiti.engine.task.IdentityLink;
import org.activiti.engine.task.Task;

/**
 *
 * @author AngelNavarro
 */
@Local
public interface BpmBaseEngine {

    /**
     * @author AngelNavarro description: Get processEngine object
     * @return Object ProcessEngine
     *
     *
     */
    public ProcessEngine getProcessEngine();

    /**
     * @author AngelNavarro
     * @param processId String description: Get procees key by process id
     * @return String
     *
     *
     */
    public String getProcessKey(String processId);

    /**
     * @author AngelNavarro
     * @param asignee String
     * @param keyTarea String description: Get user tasks by asignee value and
     * by keyTarea
     * @return List Task
     *
     *
     */
    public List<Task> getUsertasksList(String asignee, String keyTarea);

    /**
     * @author Anyelo
     * @param asignee description: Retorna la lista de tareas por usuarios
     * candidatos a completarla
     * @return List Task
     */
    public List<Task> getCandidateUsertasksList(String asignee);

    /**
     * @author AngelNavarro description: Get ProcessDefinition or process
     * deployed list
     * @return List ProcessDefinition
     *
     *
     */
    public List<ProcessDefinition> getProcessDesployedList();

    /**
     *
     * @return
     */
    public List<ProcessDefinition> getAllProcessDesployedList();

    /**
     * @author AngelNavarro
     * @param proccessDefKey String description: Get a counter of tasks from the
     * process
     * @return long
     *
     *
     */
    public long getTaskCounterByProcessKey(String proccessDefKey);

    /**
     * @author AngelNavarro
     * @return long description: Get number of task by user
     * @param asignee String
     *
     */
    public long getTaskCounterByUser(String asignee);

    /**
     * @author AngelNavarro
     * @return boolean description:
     * @param taskId String
     *
     * @param parameters Hashmap
     * @throws java.lang.Exception Exception
     */
    public boolean completeTask(String taskId, HashMap<String, Object> parameters) throws Exception;

    /**
     * @author AngelNavarro description:
     * @param processDefinitionKey String
     * @param parameters HashMap
     * @return ProcessInstance
     * @throws java.lang.Exception Exception
     */
    public ProcessInstance startProcessByDefinitionKey(String processDefinitionKey, HashMap<String, Object> parameters) throws Exception;

    /**
     * @author AngelNavarro description:
     * @param taskId String
     * @param varName String
     * @return Object variable
     */
    public Object getvariable(String taskId, String varName);

    /**
     * @author henryPilco description:
     * @param processInstanceId String
     * @param varName String
     * @return Object variable
     */
    public Object getVariableByProcessInstance(String processInstanceId, String varName);

    /**
     * @author AngelNavarro description:
     * @param instanceId String
     * @return HashMap values
     */
    public HashMap<String, Object> getvariables(String instanceId);

    /**
     * @author AngelNavarro
     * @return boolean description:
     * @param taskId String
     *
     */
    public boolean completeTask(String taskId);

    /**
     * @author AngelNavarro description:
     * @param taskId String
     * @param priority Integer
     */
    public void setTaskPriority(String taskId, int priority);

    /**
     * @author AngelNavarro description: return task data from current
     * taskId
     * @param taskId String
     * @return Object Task
     */
    public Task getTaskDataByTaskID(String taskId);

    /**
     * @author AngelNavarro description: return ProcessDefinition from task
     * by definition id
     * @param defId String
     * @return Object ProcessDefinition
     */
    public ProcessDefinition getProcessDataByDefID(String defId);

    /**
     * @author AngelNavarro description: return HistoricTaskInstance task
     * ended by user asignee
     * @param asignee String
     *
     * @return List HistoricTaskInstance
     */
    public List<HistoricTaskInstance> getEndedUsertasksList(String asignee);

    /**
     * @return boolean
     * @author AngelNavarro description: activate suspend process by procees
     * Instance number
     * @param processInstanceId String
     *
     */
    public boolean activateProcess(String processInstanceId);

    /**
     * @return boolean
     * @author AngelNavarro description: pause process runtime by procees
     * Instance number
     * @param processInstanceId String
     *
     */
    public boolean suspendProcess(String processInstanceId);

    /**
     * @author AngelNavarro
     * @param taskId String description: return var value from current execution
     * identifier
     * @param varName String
     * @return Object variable
     */
    public Object getvariableByExecutionId(String taskId, String varName);

    /**
     * @author AngelNavarro
     * @param taskId String
     * @param assignee String
     * @return boolean
     */
    public boolean setAssigneeTask(String taskId, String assignee);

    /**
     *
     * @param taskId
     * @param candidate
     * @return
     */
    public boolean setCandidateUser(String taskId, String candidate);

    /**
     *
     * @param taskId
     * @param candidate
     * @return
     */
    public boolean deleteCandidateUser(String taskId, String candidate);

    /**
     * @author AngelNavarro
     * @param candidate String
     * @return ArrayList Task
     */
    public ArrayList<Task> getTaskGroup(String candidate);

    /**
     * @author AngelNavarro
     * @param path String description: Load/Deploy a process by class path
     *
     */
    public void loadSingleProcessByClassPath(String path);

    /**
     * @author AngelNavarro
     * @param key String
     * @return ProcessDefinition Object description: return the
     * ProcessDefinition by process key
     *
     */
    public ProcessDefinition getProcessDefinitionByKey(String key);

    /**
     * @author AngelNavarro
     * @param id String
     * @return ProcessDefinition Object description: return the
     * ProcessDefinition by process key
     *
     */
    public ProcessDefinition getProcessDefinitionById(String id);

    /**
     * @author AngelNavarro
     * @return List HistoricProcessInstance description: return the List of
     * ProcessInstance
     *
     */
    public List<HistoricProcessInstance> getProcessInstanceHistoric();

    /**
     *
     * @param state
     * @return
     */
    public List<HistoricProcessInstance> getProcessInstanceHistoric(boolean state);

    /**
     * @author AngelNavarro
     * @param init int
     * @param max int
     * @param state boolean
     * @return List HistoricProcessInstance description: return the List of
     * ProcessInstance
     *
     */
    public List<HistoricProcessInstance> getProcessInstanceHistoric(int init, int max, boolean state);

    /**
     * @author AngelNavarro
     * @param id String
     * @param state boolean
     * @return List HistoricProcessInstance description: return the List of
     * ProcessInstance
     *
     */
    public List<HistoricProcessInstance> getProcessInstanceHistoric(String id, boolean state);

    /**
     * @author AngelNavarro
     * @param key String
     * @return List HistoricProcessInstance description: return the List of
     * ProcessInstance Filter by Key Process
     *
     */
    public List<HistoricProcessInstance> getProcessInstanceHistoricByKey(String key);

    /**
     * @author AngelNavarro
     * @param processInstanceId String
     * @return ProcessInstance Object description: return a ProcessInstance by
     * id
     *
     */
    public ProcessInstance getProcessInstanceById(String processInstanceId);

    /**
     * @author AngelNavarro
     * @param processInstanceDefId String
     * @return ProcessInstance Object description: return a ProcessInstance by
     * processInstanceDefId
     *
     */
    public ProcessInstance getProcessInstanceByDefId(String processInstanceDefId);

    /**
     * @author AngelNavarro
     * @param processInstanceId String
     * @return HistoricTaskInstance List description: return a list of all task
     * by processInstanceId
     *
     */
    public List<HistoricTaskInstance> getTaskByProcessInstanceId(String processInstanceId);

    /**
     *
     * @param processInstanceId
     * @return
     */
    public HistoricTaskInstance getLastTaskByProcessInstance(String processInstanceId);

    /**
     * @author henrypilco
     * @param processInstanceId String
     * @return HistoricTaskInstance List description: return a list of all task
     * by superProcessInstanceId
     *
     */
    public List<HistoricTaskInstance> getTaskByProcessInstanceIdMain(String processInstanceId);

    /**
     * @author AngelNavarro
     * @param id String
     * @return List HistoricProcessInstance description: return the List of
     * ProcessInstance
     *
     */
    public List<HistoricProcessInstance> getProcessInstanceHistoricById(String id);

    /**
     * @author AngelNavarro
     * @param processInstanceId String
     * @return HistoricProcessInstance description: return the List of
     * ProcessInstance
     *
     */
    public HistoricProcessInstance getHistoricProcessInstanceByInstanceID(String processInstanceId);

    /**
     * @author henryPilco
     * @param porcessInstanceId String
     * @param varName String
     * @param value Object description: set varible in ProcessInstance
     *
     */
    public void setVariableProcessInstance(String porcessInstanceId, String varName, Object value);

    /**
     * @author henryPilco
     * @param porcessInstanceId String
     * @return List Task description: listado de tareas activas por Instancia
     * del proceso
     */
    public List<Task> getListTaskActiveByProcessInstance(String porcessInstanceId);

    /**
     * @author henryPilco
     * @param idTarea String
     * @return List IdentityLink description: listado de IdentityLink por Id de
     * la tarea
     */
    public List<IdentityLink> identityLinkPorTareaId(String idTarea);

    /**
     * @author henryPilco
     * @param processInstanceId String
     * @return List String description: listado de porcessInstanceIds asociados
     * a porcessInstanceId principal del proceso
     */
    public List<String> getListProcessInstanceIdsByProcessInstanceIdMain(String processInstanceId);

    /**
     *
     * @param taskId
     * @return
     */
    public Map<String, Object> getVar(String taskId);

    /**
     *
     * @param processInstance
     * @param reason
     */
    public void deleteProcessInstance(String processInstance, String reason);

    /**
     *
     * @param idTarea
     * @return
     */
    public List<HistoricIdentityLink> HistoricidentityLinkPorTareaId(String idTarea);

    /**
     *
     * @param processId
     * @return
     */
    public Task getTaskDataByProcessID(String processId);

    /**
     *
     * @param taskId
     * @param executionId
     * @param varName
     * @return
     */
    public Object getvariableByExecutionId(String taskId, String executionId, String varName);

    /**
     *
     * @param asignee
     * @param taskDefKey
     * @return
     */
    public Integer getNumberTasksUser(String asignee, String taskDefKey);

    /**
     *
     * @param asignee
     * @param first
     * @param pageSize
     * @return
     */
    public List<Task> getAllTasksUser(String asignee, int first, int pageSize);

    /**
     *
     * @param asignee
     * @param first
     * @param pageSize
     * @param taskDefKey
     * @return
     */
    public List<Task> getTasksUserByTaskDefKey(String asignee, int first, int pageSize, String taskDefKey);

    /**
     *
     * @param asignee
     * @param limite
     * @return
     */
    public List<Task> getAllTasksUser(String asignee, int limite);

    /**
     *
     * @param asignee
     * @param limite
     * @param taskDefKey
     * @return
     */
    public List<Task> getTasksUserByNameTask(String asignee, int limite, String taskDefKey);

    /**
     *
     * @param asignee
     * @param processID
     * @return
     */
    public List<Task> getTasksUserProcessId(String asignee, String processID);

    /**
     *
     * @param processID
     * @param diagramName
     * @return
     */
    public InputStream getProcessDiagram(String processID, String diagramName);

    /**
     *
     * @return
     */
    public ProcessDefinitionQuery getProcessDesployedLatestVersion();

    /**
     *
     * @param procInstId
     * @return
     */
    public InputStream getProcessInstanceDiagram(String procInstId);

    /**
     *
     * @param processId
     * @return
     */
    public List<Task> allTaskDataByProcessID(String processId);

}
