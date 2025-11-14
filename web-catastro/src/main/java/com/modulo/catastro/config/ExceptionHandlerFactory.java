/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.modulo.catastro.config;

/**
 * @author ANGEL NAVARRO
 */
public class ExceptionHandlerFactory extends jakarta.faces.context.ExceptionHandlerFactory {

    private jakarta.faces.context.ExceptionHandlerFactory wrapped_;

    public ExceptionHandlerFactory(jakarta.faces.context.ExceptionHandlerFactory wrapped) {
        super(wrapped);
        wrapped_ = wrapped;
    }

    @Override
    public jakarta.faces.context.ExceptionHandler getExceptionHandler() {
        return new ExceptionHandler(wrapped_.getExceptionHandler());
    }

    @Override
    public jakarta.faces.context.ExceptionHandlerFactory getWrapped() {
        return wrapped_;
    }
}
