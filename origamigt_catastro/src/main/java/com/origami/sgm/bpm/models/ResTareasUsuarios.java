/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.bpm.models;

import java.io.Serializable;
import java.util.List;

/**
 *
 * @author AngelNavarro
 */
public class ResTareasUsuarios implements Serializable {

    private String user;
    private String mailUser;
    private long currentTasks;
    private long completedTasks;
    private List<TareaWF> tasks;
    private static final Long serialVersionUID = 1L;

    /**
     *
     */
    public ResTareasUsuarios() {
    }

    /**
     *
     * @param user
     * @param currentTasks
     * @param completedTasks
     * @param tasks
     */
    public ResTareasUsuarios(String user, long currentTasks, long completedTasks, List<TareaWF> tasks) {
        this.user = user;
        this.currentTasks = currentTasks;
        this.completedTasks = completedTasks;
        this.tasks = tasks;
    }

    /**
     *
     * @return
     */
    public String getUser() {
        return user;
    }

    /**
     *
     * @param user
     */
    public void setUser(String user) {
        this.user = user;
    }

    /**
     *
     * @return
     */
    public String getMailUser() {
        return mailUser;
    }

    /**
     *
     * @param mailUser
     */
    public void setMailUser(String mailUser) {
        this.mailUser = mailUser;
    }

    /**
     *
     * @return
     */
    public long getCurrentTasks() {
        return currentTasks;
    }

    /**
     *
     * @param currentTasks
     */
    public void setCurrentTasks(long currentTasks) {
        this.currentTasks = currentTasks;
    }

    /**
     *
     * @return
     */
    public long getCompletedTasks() {
        return completedTasks;
    }

    /**
     *
     * @param completedTasks
     */
    public void setCompletedTasks(long completedTasks) {
        this.completedTasks = completedTasks;
    }

    /**
     *
     * @return
     */
    public List<TareaWF> getTasks() {
        return tasks;
    }

    /**
     *
     * @param tasks
     */
    public void setTasks(List<TareaWF> tasks) {
        this.tasks = tasks;
    }

}
