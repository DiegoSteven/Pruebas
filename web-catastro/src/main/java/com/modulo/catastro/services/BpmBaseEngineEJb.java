/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.modulo.catastro.services;

import com.modulo.catastro.models.RespuestaWs;
import com.modulo.catastro.models.bpm.*;
import com.modulo.catastro.services.interfaces.BpmBaseEngine;
import com.modulo.catastro.services.interfaces.RestService;
import com.modulo.catastro.utils.SisVars;
import jakarta.ejb.Stateless;
import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;

import java.awt.image.BufferedImage;
import java.awt.image.Raster;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

@Stateless
@Dependent
public class BpmBaseEngineEJb implements BpmBaseEngine {

    private static final Logger LOG = Logger.getLogger(BpmBaseEngineEJb.class.getName());

    @Inject
    private RestService service;

    /**
     * @return
     */
    @Override
    public List<ProcessDefinition> getProcessDesployedList() {
//        List<ProcessDefinition> list;
//        if (engine.getProcessEngine() == null) {
//            list = new ArrayList<>();
//            return list;
//        }
//        list = engine.getProcessEngine().getRepositoryService().createProcessDefinitionQuery()
//                .latestVersion().list();
//        return list;
        return List.of();
    }

    /**
     * @return
     */
    @Override
    public List<ProcessDefinition> getAllProcessDesployedList() {
//        List<ProcessDefinition> list;
//        if (engine.getProcessEngine() == null) {
//            list = new ArrayList<>();
//            return list;
//        }
//        return engine.getProcessEngine().getRepositoryService().createProcessDefinitionQuery().list();
        return List.of();
    }

    /**
     * @param taskId
     * @param parameters
     * @return
     * @throws Exception
     */
    @Override
    public boolean completeTask(String taskId, HashMap<String, Object> parameters) throws Exception {
        Tarea tarea = new Tarea();
        tarea.setParametros(parameters);
        tarea.setObservacion(taskId);
        Tarea result = (Tarea) service.methodPOST(tarea, SisVars.wsBpmn + "process/completar/tarea", Tarea.class);
        if (result != null) {
            return true;
        }
        return false;
    }

    /**
     * @param processDefinitionKey
     * @param parameters
     * @return
     * @throws Exception
     */
    @Override
    public ProcessInstance startProcessByDefinitionKey(String processDefinitionKey, HashMap<String, Object> parameters) throws Exception {
        /*ProcessInstance p;
        try {
            RuntimeService runtimeService = engine.getProcessEngine().getRuntimeService();
            p = runtimeService.startProcessInstanceByKey(processDefinitionKey, parameters);
        } catch (Exception e) {
            p = null;
            LOG.log(Level.SEVERE, null, e);
        }
        return p;*/
        ProcessBpm process = new ProcessBpm();
        process.setParametros(parameters);
        process.setConcepto(processDefinitionKey);

        RespuestaWs respuestaWs = (RespuestaWs) service.methodPOST(process, SisVars.wsBpmn + "process/crearTramite", RespuestaWs.class);
        return null;

    }

    /**
     * @param taskId
     * @param varName
     * @return
     */
    @Override
    public Object getvariable(String taskId, String varName) {
        Object o = "0";
        /*try {
            Task t = engine.getProcessEngine().getTaskService().createTaskQuery().taskId(taskId).singleResult();
            if (t != null) {
                o = engine.getProcessEngine().getRuntimeService().getVariable(t.getProcessInstanceId(), varName);
                if (o == null) {
                    o = engine.getProcessEngine().getRuntimeService().getVariable(t.getExecutionId(), varName);
                }
            }
        } catch (Exception e) {
            o = null;
            LOG.log(Level.SEVERE, null, e);
        }*/
        return o;
    }

    /**
     * @param processInstanceId
     * @param varName
     * @return
     */
    @Override
    public Object getVariableByProcessInstance(String processInstanceId, String varName) {
        Object o = null;
       /* try {
            // o = engine.getProcessEngine().getRuntimeService().getVariable(processInstanceId, varName);
            HistoricVariableInstance historicVariableInstance = engine.getProcessEngine().getHistoryService().createHistoricVariableInstanceQuery()
                    .processInstanceId(processInstanceId).variableName(varName).singleResult();
            if (historicVariableInstance != null) {
                o = historicVariableInstance.getValue();
            }

        } catch (Exception e) {
            o = null;
            LOG.log(Level.SEVERE, null, e);
        }*/
        return o;
    }

    /**
     * @param instanceId
     * @return
     */
    @Override
    public HashMap getvariables(String instanceId) {
        HashMap<String, Object> o = null;
        /*try {
            o = (HashMap<String, Object>) engine.getProcessEngine().getRuntimeService().getVariables(instanceId);
        } catch (Exception e) {
            o = null;
            LOG.log(Level.SEVERE, null, e);
        }*/
        return o;
    }

    /**
     * @param taskId
     * @return
     */
    @Override
    public boolean completeTask(String taskId) {
        boolean flag;
        Tarea tarea = (Tarea) service.methodPOST(new Tarea(taskId), SisVars.wsBpmn + "process/consultarTarea", Tarea.class);

        return tarea != null;
    }

    /**
     * @param taskId
     * @param priority
     */
    @Override
    public void setTaskPriority(String taskId, int priority) {
        try {
            /*TaskService taskService = engine.getProcessEngine().getTaskService();
            taskService.setPriority(taskId, priority);*/
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    /**
     * @param taskId
     * @return
     */
    @Override
    public Task getTaskDataByTaskID(String taskId) {
        /*TaskService taskService = engine.getProcessEngine().getTaskService();
        return taskService.createTaskQuery().taskId(taskId).singleResult();*/
        return null;
    }

    /**
     * @param asignee
     * @return
     */
    @Override
    public List<HistoricTaskInstance> getEndedUsertasksList(String asignee) {
        /*return engine.getProcessEngine().getHistoryService().createHistoricTaskInstanceQuery().taskAssignee(asignee).finished().orderByDeleteReason().desc().list();*/
        return null;
    }

    /**
     * @param taskId
     * @param assignee
     * @return
     */
    @Override
    public boolean setAssigneeTask(String taskId, String assignee) {
        boolean flag = false;
        /*try {
            engine.getProcessEngine().getTaskService().setAssignee(taskId, assignee);
            flag = true;
        } catch (Exception e) {
            flag = false;
            LOG.log(Level.SEVERE, null, e);
        }*/
        return flag;
    }

    /**
     * @param path
     */
    @Override
    public void loadSingleProcessByClassPath(String path) {
        /*try {
            RepositoryService repositoryService = engine.getProcessEngine().getRepositoryService();
            repositoryService.createDeployment().addClasspathResource(path).deploy();
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }*/
    }

    /**
     * @param processInstanceId
     * @return
     */
    @Override
    public ProcessInstance getProcessInstanceById(String processInstanceId) {
        /*try {
            return engine.getProcessEngine().getRuntimeService().createProcessInstanceQuery().processInstanceId(processInstanceId).singleResult();
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }*/
        return null;
    }

    /**
     * @param processInstanceId
     * @return
     */
    @Override
    public List<HistoricTaskInstance> getTaskByProcessInstanceId(String processInstanceId) {
        /*try {
            List<HistoricTaskInstance> allTask = engine.getProcessEngine().getHistoryService().createHistoricTaskInstanceQuery().processInstanceId(processInstanceId).orderByHistoricTaskInstanceEndTime().desc().orderByTaskCreateTime().desc().list();
            ProcessInstance pi = this.getProcessInstanceById(processInstanceId);
            List<HistoricProcessInstance> lista = engine.getProcessEngine().getHistoryService().createHistoricProcessInstanceQuery().superProcessInstanceId(processInstanceId).list();
            if (lista != null) {
                if (allTask == null) {
                    allTask = new ArrayList();
                }
                for (HistoricProcessInstance hpi : lista) {
                    List<HistoricTaskInstance> subList = engine.getProcessEngine().getHistoryService().createHistoricTaskInstanceQuery().processInstanceId(hpi.getId()).orderByHistoricTaskInstanceEndTime().desc().orderByTaskCreateTime().desc().list();
                    allTask.addAll(subList);
                }
            }
            return allTask;
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }*/
        return null;
    }

    /**
     * @param processInstanceId
     * @return
     */
    @Override
    public List<HistoricTaskInstance> getTaskByProcessInstanceIdMain(String processInstanceId) {
        List<String> listaIdsProcessInstace = new ArrayList<>();
        String idProcessInstance = processInstanceId;
//        List<HistoricProcessInstance> instance1;
        /*do {
            listaIdsProcessInstace.add(idProcessInstance);
            instance1 = engine.getProcessEngine().getHistoryService().createHistoricProcessInstanceQuery().superProcessInstanceId(idProcessInstance).list();
            if (instance1 != null && !instance1.isEmpty()) {
                for (int i = 0; i < instance1.size() - 1; i++) {
                    listaIdsProcessInstace.add(instance1.get(i).getId());
                }
                idProcessInstance = instance1.get(instance1.size() - 1).getId();
            }
        } while (instance1 != null && !instance1.isEmpty());

        String ids = "";
        for (String listaIdsProcessInstace1 : listaIdsProcessInstace) {
            ids = ids + "'" + listaIdsProcessInstace1 + "',";
        }
        ids = ids.substring(0, ids.length() - 1);
        String sql = "SELECT TH.* FROM act_hi_taskinst as TH WHERE TH.proc_inst_id_ IN (" + ids + ") ORDER BY TH.start_time_ DESC";
        return engine.getProcessEngine().getHistoryService().createNativeHistoricTaskInstanceQuery().sql(sql).list();*/

        return null;
    }

    /**
     * @param porcessInstanceId
     * @param varName
     * @param value
     */
    @Override
    public void setVariableProcessInstance(String porcessInstanceId, String varName, Object value) {
        /*try {
            engine.getProcessEngine().getRuntimeService().setVariable(porcessInstanceId, varName, value);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }*/
    }

    /**
     * @param porcessInstanceId
     * @return
     */
    @Override
    public List<Task> getListTaskActiveByProcessInstance(String porcessInstanceId) {
        /*try {
            return engine.getProcessEngine().getTaskService().createTaskQuery().processInstanceId(porcessInstanceId).active().list();
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }*/
        return null;
    }

    /**
     * @param idTarea
     * @return
     */
    @Override
    public List<IdentityLink> identityLinkPorTareaId(String idTarea) {
//        return engine.getProcessEngine().getTaskService().getIdentityLinksForTask(idTarea);
        return null;
    }

    /**
     * @param processInstanceId
     * @return
     */
    @Override
    public List<String> getListProcessInstanceIdsByProcessInstanceIdMain(String processInstanceId) {
        List<String> listaIdsProcessInstace = new ArrayList<>();
        /*String idProcessInstance = processInstanceId;
        List<HistoricProcessInstance> instance1;
        do {
            listaIdsProcessInstace.add(idProcessInstance);
            instance1 = engine.getProcessEngine().getHistoryService().createHistoricProcessInstanceQuery().superProcessInstanceId(idProcessInstance).unfinished().list();
            if (instance1 != null && !instance1.isEmpty()) {
                for (int i = 0; i < instance1.size() - 1; i++) {
                    listaIdsProcessInstace.add(instance1.get(i).getId());
                }
                idProcessInstance = instance1.get(instance1.size() - 1).getId();
            }
        } while (instance1 != null && !instance1.isEmpty());*/
        return listaIdsProcessInstace;
    }

    /**
     * @param processInstance
     * @param reason
     */
    @Override
    public void deleteProcessInstance(String processInstance, String reason) {
        try {
//            engine.getProcessEngine().getRuntimeService().deleteProcessInstance(processInstance, reason);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    /**
     * @param idTarea
     * @return
     */
    @Override
    public List<HistoricIdentityLink> HistoricidentityLinkPorTareaId(String idTarea) {
//        return engine.getProcessEngine().getHistoryService().getHistoricIdentityLinksForTask(idTarea);
        return null;
    }

    /**
     * @param asignee
     * @param processID
     * @return
     */
    @Override
    public List<Task> getTasksUserProcessId(String asignee, String processID) {
//        TaskService taskService = engine.getProcessEngine().getTaskService();
        ArrayList<Task> taskAssigne = new ArrayList<>();
//        try {
//            taskAssigne = (ArrayList<Task>) taskService.createTaskQuery().taskCandidateOrAssigned(asignee).processInstanceId(processID).list();
//        } catch (Exception e) {
//            Logger.getLogger(BpmBaseEngineEJb.class.getName()).log(Level.SEVERE, null, e);
//        }
        return taskAssigne;
    }

    /**
     * @param definitionID
     * @param diagramName
     * @return
     */
    @Override
    public InputStream getProcessDiagram(String definitionID, String diagramName) {
//        try {
//            InputStream pocessDf = engine.getProcessEngine().getRepositoryService().getResourceAsStream(definitionID, diagramName);
//            // Realizamos el corte de la imagen de las parte en blanco
//            BufferedImage im = ImageIO.read(pocessDf);
//            BufferedImage crop = crop(im);
//            ByteArrayOutputStream os = new ByteArrayOutputStream();
//            ImageIO.write(crop, "png", os);
////                ImageIO.write(crop, "png", new File("D:\\Documentos\\" + procInstId + ".png"));
//            InputStream is = new ByteArrayInputStream(os.toByteArray());
//            return is;
//        } catch (IOException ex) {
//            Logger.getLogger(BpmBaseEngineEJb.class.getName()).log(Level.SEVERE, null, ex);
//        }
        return null;
    }

    /**
     * @param procInstId
     * @return
     */
    @Override
    public InputStream getProcessInstanceDiagram(String procInstId) {
        ProcessInstance instance = this.getProcessInstanceById(procInstId);
//        if (instance != null) {
//            try {
//                BpmnModel bpmnModel = this.getProcessEngine().getRepositoryService().getBpmnModel(instance.getProcessDefinitionId());
//                List<String> activeActivityIds = this.getProcessEngine().getRuntimeService().getActiveActivityIds(procInstId);
//                ProcessDiagramGenerator diagramGenerator = new DefaultProcessDiagramGenerator();
//                InputStream pd = diagramGenerator.generateDiagram(bpmnModel, "png", activeActivityIds);
//                // Realizamos el corte de la imagen de las parte en blanco
//                BufferedImage im = ImageIO.read(pd);
//                BufferedImage crop = crop(im);
//                ByteArrayOutputStream os = new ByteArrayOutputStream();
//                ImageIO.write(crop, "png", os);
////                ImageIO.write(crop, "png", new File("D:\\Documentos\\" + procInstId + ".png"));
//                InputStream is = new ByteArrayInputStream(os.toByteArray());
//                return is;
//            } catch (IOException ex) {
//                Logger.getLogger(BpmBaseEngineEJb.class.getName()).log(Level.SEVERE, null, ex);
//            }
//        } else {
//            try {
//                HistoricProcessInstance historicInstance = engine.getProcessEngine().getHistoryService().createHistoricProcessInstanceQuery().processInstanceId(procInstId).singleResult();
//                BpmnModel bpmnModel = this.getProcessEngine().getRepositoryService().getBpmnModel(historicInstance.getProcessDefinitionId());
//                List<String> activeActivityIds = new ArrayList<>();
//                List<HistoricActivityInstance> list = this.getProcessEngine().getHistoryService().createNativeHistoricActivityInstanceQuery()
//                        .sql("SELECT * FROM " + this.getProcessEngine().getManagementService().getTableName(HistoricActivityInstance.class) + " x WHERE x.proc_inst_id_= #{procInstId} ")
//                        .parameter("procInstId", procInstId).list();
//                if (list != null) {
//                    list.forEach((hai) -> {
//                        activeActivityIds.add(hai.getActivityId());
//                    });
//                }
//                ProcessDiagramGenerator diagramGenerator = new DefaultProcessDiagramGenerator();
//                InputStream pDiagram = diagramGenerator.generateDiagram(bpmnModel, "png", activeActivityIds);
//                // Realizamos el corte de la imagen de las parte en blanco
//                BufferedImage im = ImageIO.read(pDiagram);
//                BufferedImage crop = crop(im);
//                ByteArrayOutputStream os = new ByteArrayOutputStream();
//                ImageIO.write(crop, "png", os);
////                ImageIO.write(crop, "png", new File("D:\\Documentos\\" + procInstId + ".png"));
//                InputStream is = new ByteArrayInputStream(os.toByteArray());
//                return is;
//            } catch (IOException ex) {
//                Logger.getLogger(BpmBaseEngineEJb.class.getName()).log(Level.SEVERE, null, ex);
//            }
//        }
        return null;
    }

    /**
     * @param processId
     * @return
     */
    @Override
    public List<Task> allTaskDataByProcessID(String processId) {
//        TaskService taskService = engine.getProcessEngine().getTaskService();
        ArrayList<Task> taskAssigne = new ArrayList<>();
//        try {
//            taskAssigne = (ArrayList<Task>) taskService.createTaskQuery().processInstanceId(processId).orderByTaskPriority().desc().orderByTaskCreateTime().asc().active().list();
//        } catch (Exception e) {
//            Logger.getLogger(BpmBaseEngineEJb.class.getName()).log(Level.SEVERE, null, e);
//        }
        return taskAssigne;
    }

    public static BufferedImage crop(BufferedImage image) {
        int minY = 0, maxY = 0, minX = Integer.MAX_VALUE, maxX = 0;
        boolean isBlank, minYIsDefined = false;
        Raster raster = image.getRaster();
        for (int y = 0; y < image.getHeight(); y++) {
            isBlank = true;
            for (int x = 0; x < image.getWidth(); x++) {
                //Change condition to (raster.getSample(x, y, 3) != 0)
                //for better performance
                if (raster.getPixel(x, y, (int[]) null)[3] != 0) {
                    isBlank = false;
                    if (x < minX) {
                        minX = x;
                    }
                    if (x > maxX) {
                        maxX = x;
                    }
                }
            }
            if (!isBlank) {
                if (!minYIsDefined) {
                    minY = y;
                    minYIsDefined = true;
                } else {
                    if (y > maxY) {
                        maxY = y;
                    }
                }
            }
        }
        return image.getSubimage(minX, minY, maxX - minX + 1, maxY - minY + 1);
    }

}
