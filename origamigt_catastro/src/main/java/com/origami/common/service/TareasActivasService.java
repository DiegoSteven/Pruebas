/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.common.service;

import com.origami.app.config.SisVars;
import com.origami.common.lazy.LazyModelWSAnt;
import com.origami.procesos.TareasPendientes;
import com.origami.sgm.entities.view.TareasActivas;
import jakarta.ejb.Stateless;

import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;


@Stateless
public class TareasActivasService extends AbstractService<TareasActivas> {

    private static final long serialVersionUID = 1L;

    /**
     *
     */
    public TareasActivasService() {
        super(TareasActivas.class);
    }



    public LazyModelWSAnt<TareasActivas> cargarTareas(String nameUser) {
        AtomicReference<LazyModelWSAnt<TareasActivas>> tareasVentanilla = new AtomicReference<>();
        try {
            Thread thread = new Thread(() -> {
                try {
                    LazyModelWSAnt<TareasActivas> result = new LazyModelWSAnt<>(
                            SisVars.wsBpmn.concat("tramite/findAllTareasActivas/" + nameUser),
                            TareasActivas[].class,
                            null
                    );
                    tareasVentanilla.set(result);
                    System.out.println("Final de execucion");
                } catch (Exception e) {
                    Logger.getLogger(TareasPendientes.class.getName()).log(Level.SEVERE, "Error loading tasks", e);
                    tareasVentanilla.set(null);
                }
            });

            thread.start();
            thread.join();

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
        return tareasVentanilla.get();
    }

}
