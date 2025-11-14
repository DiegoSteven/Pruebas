package com.origami.report.model;

import jakarta.enterprise.context.SessionScoped;

import java.io.Serializable;

@SessionScoped
public class ExportProgress implements Serializable {
    private static final long serialVersionUID = 1L;

    private int totalRows;
    private int processedRows;
    private String status;
    private boolean inProgress;

    public void startExport(int totalRows) {
        this.totalRows = totalRows;
        this.processedRows = 0;
        this.status = "Starting export...";
        this.inProgress = true;
    }

    public synchronized void updateProgress(int processed, String status) {
        this.processedRows = processed;
        this.status = status;
    }

    public synchronized int getPercentage() {
        return totalRows > 0 ? (processedRows * 100) / totalRows : 0;
    }

    public synchronized String getStatus() {
        return status;
    }

    public boolean isInProgress() {
        return inProgress;
    }

    public void completeExport() {
        this.inProgress = false;
    }
}

