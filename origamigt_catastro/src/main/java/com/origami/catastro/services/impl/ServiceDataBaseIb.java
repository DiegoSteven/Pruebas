/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.services.impl;

import com.google.gson.Gson;
import com.origami.app.config.SisVars;
import com.origami.catastro.extras.entities.ibarra.*;
import com.origami.catastro.extras.geotx.TempBloqueFacade;
import com.origami.catastro.extras.geotx.model.*;
import com.origami.common.models.Correo;
import com.origami.common.util.EntityBeanCopy;
import com.origami.common.util.JsfUtil;
import com.origami.common.util.Utils;
import com.origami.entitymanager.Entitymanager;
import com.origami.session.UserSession;
import com.origami.sgm.entities.CatPredio;
import com.origami.sgm.entities.FinanPrestamoPredio;
import com.origami.sgm.entities.HistoricoTramites;
import com.origami.sgm.entities.models.TasaAmortizacion;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import com.origami.sgm.services.query.QuerysDB;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.HttpClientBuilder;

import jakarta.ejb.Stateless;
import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * EJB con metodos de consulta a las tablas especificas de ibarra.
 *
 * @author Angel Navarro
 */
@Stateless
@Dependent

public class ServiceDataBaseIb {

    private static final Logger LOG = Logger.getLogger(ServiceDataBaseIb.class.getName());

    @Inject
    private Entitymanager manager;
    @Inject
    private UserSession session;
    @Inject
    private TempBloqueFacade areasLinderos;
    @Inject
    private CatastroServices catastroServices;

    /**
     * @return
     */
    public Entitymanager getManager() {
        return this.manager;
    }

    /**
     * Busca
     *
     * @return
     */
    public Integer getCodigoRestriccion() {
        try {
            Integer max = (Integer) this.manager.find(QuerysDB.getMaxCodigoRestriccion);
            if (max == null) {
                max = 1;
            } else {
                max += 1;
            }
            return max;
        } catch (NumberFormatException e) {
            LOG.log(Level.SEVERE, "Buscar RestricionPredio", e);
        }
        return null;
    }

    /**
     * Busca
     *
     * @return
     */
    public Integer getCodigoDireccion() {
        try {
            Integer max = (Integer) this.manager.find(QuerysDB.getMaxCodigoDireccion);
            if (max == null) {
                max = 1;
            } else {
                max += 1;
            }
            return max;
        } catch (NumberFormatException e) {
            LOG.log(Level.SEVERE, "Buscar CodigoCiudadno", e);
        }
        return null;
    }

    /**
     * Busca
     *
     * @return
     */
    public Integer getCodigoCiudadano() {
        try {
            Integer max = (Integer) this.manager.find(QuerysDB.getMaxCodigoCiudadano);
            if (max == null) {
                max = 1;
            } else {
                max += 1;
            }
            return max;
        } catch (NumberFormatException e) {
            LOG.log(Level.SEVERE, "Buscar CodigoDireccion", e);
        }
        return null;
    }

    /**
     * Busca
     *
     * @return
     */
    public Integer getCodigoTelefono() {
        try {
            Integer max = (Integer) this.manager.find(QuerysDB.getMaxCodigoTelefono);
            if (max == null) {
                max = 1;
            } else {
                max += 1;
            }
            return max;
        } catch (NumberFormatException e) {
            LOG.log(Level.SEVERE, "Buscar CodigoTelefono", e);
        }
        return null;
    }

    /**
     * Busca la restriccion y la retorna si la encuentra caso contrario retorna
     * null
     *
     * @param idRestriccion
     * @return
     */
    public Restricciones findRestricciones(String idRestriccion) {
        try {
            return this.manager.find(Restricciones.class, Integer.valueOf(idRestriccion));
        } catch (NumberFormatException e) {
            LOG.log(Level.SEVERE, "Guardar o Actualizar Restriccion", e);
        }
        return null;
    }

    /**
     * Busca la restriccion y la retorna si la encuentra caso contrario retorna
     * null
     *
     * @param idRestriccion
     * @return
     */
    public Restricciones findRestricciones(Integer idRestriccion) {
        try {
            return this.manager.find(Restricciones.class, idRestriccion);
        } catch (NumberFormatException e) {
            LOG.log(Level.SEVERE, "Guardar o Actualizar Restriccion", e);
        }
        return null;
    }

    /**
     * @return
     */
    public List<Restricciones> listRestricciones() {
        try {
            return this.manager.findObjectByParameterOrderList(Restricciones.class, null,
                    new String[]{"descripcionRestriccion"}, true);
        } catch (NumberFormatException e) {
            LOG.log(Level.SEVERE, "Guardar o Actualizar Restriccion", e);
        }
        return null;
    }

    /**
     * Actualiza o persiste la Restriccion y retorn la restriccion persistida
     *
     * @param rest
     * @return
     */
    public Restricciones saveUpdateRestriccion(Restricciones rest) {
        try {
            if (rest != null) {
                if (rest.getCodigoRestriccion() == null) { // Actualizar
                    rest.setCodigoRestriccion(this.getCodigoRestriccion());
                    rest.setEstadoRestricion("A");
                    return (Restricciones) this.manager.persist(rest);
                } else { // Nuevo
                    this.manager.persist(rest);
                    return EntityBeanCopy.initializeAndUnproxy(rest);
                }
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Guardar o Actualizar Restriccion", e);
        }
        return null;
    }

    /**
     * Actualiza o persiste el Ciudadano y retorna el ciudadano persistido
     *
     * @param ciudadano
     * @return
     */
    public CiuCiudadano saveUpdateCiudadano(CiuCiudadano ciudadano) {
        try {
            if (ciudadano != null) {
                if (ciudadano.getCiuCedRuc() == null || ciudadano.getCiuCedRuc().trim().length() == 0) {
                    JsfUtil.addErrorMessage("", "Debe ingresar el numero de Identificaicon.");
                    return null;
                }
                if (ciudadano.getCiuCodigo() == null) { // Actualizar
                    if (ciudadano.getCiuNombreCompleto() == null || ciudadano.getCiuNombreCompleto().trim().length() == 0) {
                        StringBuffer bf = new StringBuffer();
                        if (ciudadano.getCiuApellidoPat() != null) {
                            bf.append(ciudadano.getCiuApellidoPat()).append(" ");
                        }
                        if (ciudadano.getCiuApellidoMat() != null) {
                            bf.append(ciudadano.getCiuApellidoMat()).append(" ");
                        }
                        if (ciudadano.getCiuPrimerNombre() != null) {
                            bf.append(ciudadano.getCiuPrimerNombre()).append(" ");
                        }
                        if (ciudadano.getCiuSegundoNombre() != null) {
                            bf.append(ciudadano.getCiuSegundoNombre());
                        }
                        bf.trimToSize();
                        ciudadano.setCiuNombreCompleto(bf.toString());
                    }
                    ciudadano.setCiuCodigo(this.getCodigoCiudadano());
                    ciudadano.setCiuEstado('A');
                    return (CiuCiudadano) this.manager.persist(ciudadano);
                } else { // Nuevo
                    if (ciudadano.getCiuNombreCompleto() == null || ciudadano.getCiuNombreCompleto().trim().length() == 0) {
                        StringBuffer bf = new StringBuffer();
                        if (ciudadano.getCiuApellidoPat() != null) {
                            bf.append(ciudadano.getCiuApellidoPat()).append(" ");
                        }
                        if (ciudadano.getCiuApellidoMat() != null) {
                            bf.append(ciudadano.getCiuApellidoMat()).append(" ");
                        }
                        if (ciudadano.getCiuPrimerNombre() != null) {
                            bf.append(ciudadano.getCiuPrimerNombre()).append(" ");
                        }
                        if (ciudadano.getCiuSegundoNombre() != null) {
                            bf.append(ciudadano.getCiuSegundoNombre());
                        }
                        bf.trimToSize();
                        ciudadano.setCiuNombreCompleto(bf.toString());
                    }
                    this.manager.persist(ciudadano);
                    return EntityBeanCopy.initializeAndUnproxy(ciudadano);
                }
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Guardar o Actualizar Restriccion", e);
        }
        return null;
    }

    /**
     * Actualiza o persiste Direccion
     *
     * @param direccion
     * @return
     */
    public CiuDireccion saveUpdateCiudireccion(CiuDireccion direccion) {
        try {
            if (direccion != null) {
                if (direccion.getDiSecuencia() == null) { // Actualizar
                    direccion.setDiSecuencia(this.getCodigoDireccion());
                    return (CiuDireccion) this.manager.persist(direccion);
                } else { // Nuevo
                    this.manager.persist(direccion);
                    return EntityBeanCopy.initializeAndUnproxy(direccion);
                }
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Guardar o Actualizar Direccion", e);
        }
        return null;
    }

    /**
     * Actualiza o persiste Telefono
     *
     * @param telefono
     * @return
     */
    public CiuTelefono saveUpdateTelefono(CiuTelefono telefono) {
        try {
            if (telefono != null) {
                if (telefono.getTeSecuencial() == null) {
                    telefono.setTeEstado('V');
                    telefono.setTeSecuencial(this.getCodigoTelefono());
                    return (CiuTelefono) this.manager.persist(telefono);
                } else {

                    this.manager.persist(telefono);
                    return EntityBeanCopy.initializeAndUnproxy(telefono);
                }
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Guardar o Actualizar Telefono", e);
        }
        return null;
    }

    /**
     * Actualiza Referencias
     *
     * @param referencia
     */
    public void updateReferencia(CiuReferenciasPersonal referencia) {
        try {
            if (referencia != null) {
                this.manager.persist(referencia);
            }

        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Actualizar Referencia", e);
        }

    }

    /**
     * Remueve Direccion
     *
     * @param direccion
     */
    public void removeDireccion(CiuDireccion direccion) {
        try {
            if (direccion != null) {
                this.manager.delete(direccion);
            }

        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Actualizar Referencia", e);
        }

    }

    /**
     * Busca la restriccio por la clave primaria
     *
     * @param rest RestricionPredio
     * @return retorna la entiti persistida
     */
    public RestricionPredio saveUpdateRestriccionPredio(RestricionPredio rest) {
        try {
            if (rest != null) {
                if (rest.getId() == null) { // Nuevo
                    if (this.findRestricciones(rest.getCodCatastralPredio(), rest.getCodigoRestriccion()) != null) {
                        throw new RuntimeException("Ya existe restriccion agregada del mismo tipo.");
                    }
                    rest.setEstado("A");
                    rest.setFechaIngreso(new Date());
                    rest.setUsuarioIngreso(this.session.getNameUser());
                    return (RestricionPredio) this.manager.persist(rest);
                } else { // Actualizar
                    if ("I".equalsIgnoreCase(rest.getEstado())) {
                        if (rest.getCodigoRestriccion() == 27) {
                            CatPredio ph = catastroServices.getPredioByClaveCat(rest.getCodCatastralPredio());
                            CatPredio predioMatriz = catastroServices.getPredioId((ph.getPredioRaiz().longValue()));

                            BigDecimal alc = ph.getAlicuotaConst().divide(new BigDecimal(100), 7, BigDecimal.ROUND_HALF_UP);
                            ph.setAvaluoConstruccion(alc.multiply(predioMatriz.getAvaluoConstruccion(), MathContext.DECIMAL32).setScale(2, RoundingMode.HALF_UP));
                            ph.setAvaluoObraComplement(alc.multiply(predioMatriz.getAvaluoObraComplement(), MathContext.DECIMAL32).setScale(2, RoundingMode.HALF_UP));
                            ph.setBaseImponible(alc.multiply(predioMatriz.getBaseImponible(), MathContext.DECIMAL32).setScale(2, RoundingMode.HALF_UP));
                            ph.setAvaluoMunicipal(alc.multiply(predioMatriz.getAvaluoMunicipal(), MathContext.DECIMAL32).setScale(2, RoundingMode.HALF_UP));
                            manager.update(ph);
                        }
                        rest.setUsuarioInac(session.getNameUser());
                        rest.setFechaInac(new Date());
                    }
                    manager.update(rest);

                    return rest;
                }
            }
        } catch (RuntimeException e) {
            LOG.log(Level.SEVERE, "Guardar o Actualizar RestricionPredio", e);
        }
        return null;
    }

    /**
     * Busca la restriccion y la retorna si la encuentra caso contrario retorna
     * null
     *
     * @param idRestriccion
     * @return
     */
    public RestricionPredio findRestricionPredio(String idRestriccion) {
        try {
            if (idRestriccion == null) {
                return null;
            }
            return this.manager.find(RestricionPredio.class, Long.valueOf(idRestriccion));
        } catch (NumberFormatException e) {
            LOG.log(Level.SEVERE, "Guardar o Actualizar Restriccion", e);
        }
        return null;
    }

    /**
     * Busca la RestricionPredio por el la clave primaria
     *
     * @param claveAnt
     * @param tipo
     * @return retorna null si la restriccion no se encuentra en la base de
     * datos
     */
    public RestricionPredio findRestricciones(String claveAnt, Integer tipo) {
        try {
            if (claveAnt == null) {
                return null;
            }
            if (tipo == null) {
                return null;
            }
            Map<String, Object> paramt = new HashMap<>();
            paramt.put("codCatastralPredio", claveAnt);
            paramt.put("codigoRestriccion", tipo);
            return this.manager.findObjectByParameter(RestricionPredio.class, paramt);
            // return manager.find(RestricionPredio.class, idRestricionPredio);
        } catch (NumberFormatException e) {
            LOG.log(Level.SEVERE, "Buscar RestricionPredio", e);
        }
        return null;
    }

    /**
     * @param CiRuc
     * @return
     */
    public CiuCiudadano getCiudadano(String CiRuc) {
        try {
            if (CiRuc == null) {
                return null;
            }
            Map<String, Object> mp = new HashMap<>();
            mp.put("ciuCedRuc", CiRuc);
            return this.manager.findObjectByParameter(CiuCiudadano.class, mp);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Buscar Propietario", e);
        }
        return null;
    }

    /**
     * Envia a buscar
     *
     * @param id
     * @return
     */
    public List<RestricionPredio> findRestriccionPredio(Long id) {
        try {
            if (id == null) {
                return null;
            }
            Map<String, Object> mp = new HashMap<>();
            mp.put("predio", BigInteger.valueOf(id));
            return this.manager.findObjectByParameterList(RestricionPredio.class, mp);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Buscar RestricionPredio", e);
        }
        return null;
    }

    /**
     * @param predialant
     * @return
     */
    public List<RestricionPredio> findRestriccionPredio(String predialant) {
        try {
            if (predialant == null) {
                return null;
            }
            Map<String, Object> mp = new HashMap<>();
            mp.put("codCatastralPredio", predialant);
            mp.put("estado", "A");
            return this.manager.findObjectByParameterList(RestricionPredio.class, mp);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Buscar RestricionPredio", e);
        }
        return null;
    }

    /**
     * @param predialant Clave catastral
     * @param anio       Anio del predio
     * @return
     */
    public PredioAnio findPredioAnio(String predialant, String anio) {
        try {
            if (predialant == null) {
                return null;
            }
            Map<String, Object> map = new HashMap<>();
            map.put("codCatastralPredio", predialant);
            map.put("anio", anio);
            return this.manager.findObjectByParameter(PredioAnio.class, map);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Buscar Predio Anio", e);
        }
        return null;
    }

    public PredioAnio findPredioAnio(Long idPedio, String anio) {
        try {
            if (idPedio == null) {
                return null;
            }
            Map<String, Object> map = new HashMap<>();
            map.put("idPredio", idPedio);
            map.put("anio", anio);
            return this.manager.findObjectByParameter(PredioAnio.class, map);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Buscar Predio Anio por idPredio", e);
        }
        return null;
    }

    public Integer findAnioCatastro(Long idPredio) {
        try {
            Object ob = this.manager.getNativeQuery("select min(pa.anio) from catastro.predio_anio pa WHERE pa.id_predio=?1", new Object[]{idPredio});
            if (ob != null) {
                return Integer.valueOf(ob.toString());
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Buscar Predio Anio", e);
        }
        return null;
    }

    /**
     * @param clave
     * @return
     */
    public List<String> findAniosPredio(String clave) {
        try {
            if (clave == null) {
                List<String> anios = new ArrayList<>();
                for (int i = 2000; i < Utils.getAnio(new Date()); i++) {
                    anios.add(i + "");
                }
                return anios;
            }
            return this.manager.findAll(QuerysDB.getAniosPredio, new String[]{"codCatastralPredio"},
                    new Object[]{clave});
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Buscar Predio Anio", e);
        }
        return null;
    }

    /**
     * Inserta los diferentes niveles en la capa definitic=va
     *
     * @param bloqueGis
     */
    public void crearBloqueGis(List<BloquePredio> bloqueGis) {
        try {
            if (bloqueGis != null) {
                bloqueGis.forEach((bloqueGi) -> {
                    this.areasLinderos.getTempFac().asentarBloques_porCodigo(bloqueGi.getBloCod());
                });
            }
        } catch (Exception ex) {
            LOG.log(Level.SEVERE, null, ex);
        }
    }

    /**
     * Trae todos los bloque que existen ingresados en el predio.
     *
     * @param codigo Clave catastral del predio
     * @return
     */
    public List<BloquePredio> getBloques(String codigo) {
        try {
            return this.areasLinderos.bloquesPredio(codigo);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
        return null;
    }

    /**
     * @param bloqueGis
     */
    public void crearBloqueGisPhs(List<BloquePredio> bloqueGis) {
        try {
            if (Utils.isEmpty(bloqueGis)) {
                return;
            }
            short co = 1;
            bloqueGis.forEach((bloqueGi) -> {
                System.out.println("Bloque ph " + bloqueGi);
                this.areasLinderos.updateClaveYNumPh(bloqueGi.getBloCod(), bloqueGi.getCodigoPh(), (bloqueGi.getNumeracion() == null ? co : bloqueGi.getNumeracion().shortValue()));
            });
            this.areasLinderos.getTempFac().asentarBloques_porCodigo(bloqueGis.get(0).getBloCod());
        } catch (Exception ex) {
            LOG.log(Level.SEVERE, null, ex);
        }
    }

    /**
     * @param codigo Clave catastral anterior hasta la manzana 12 digitos
     * @return ValoraMnz si existe
     */
    public ValoraMnz getValoraMzn(String codigo) {
        try {
            Map<String, Object> map = new HashMap<>();
            map.put("claveTotal", codigo);
            return this.manager.findObjectByParameter(ValoraMnz.class, map);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
        return null;
    }

    /**
     * @param codigoPrestamo
     */
    public void guardarAmortizacion(Integer codigoPrestamo) {
        List<Object> param = new ArrayList<>();
        param.add(codigoPrestamo);
        System.out.println("Imprimiendo lista: " + param);
        Object valor = this.manager.executeFunction("SELECT catastro.sp_guardar_finan_saldo_anios(?1)", Arrays.asList(codigoPrestamo), false);
        System.out.println("Amortizacion  " + valor);
    }

    /**
     * @return
     */
    public List<FinanPrestamo> getFinanPrestamos() {
        return this.manager.findAll(FinanPrestamo.class);
    }

    /**
     * @param codPredios
     * @return
     */
    public List<TasaAmortizacion> getAmortizacion(Long codPredios) {
        if (codPredios == null) {
            return null;
        }

        List<TasaAmortizacion> result = manager.nativeQuery1("SELECT * FROM catastro.sp_tasa_amortizacion(?1) WHERE num IS NOT NULL",
                new Object[]{codPredios.intValue()}, "SpTasaAmortizacion");
        return result;
    }

    public PredioAllService getDatosGraficosPredio(Integer gidPredioTx) {
        try {
            return Utils.httpConsumerServiceGet(SisVars.getPathGeoApi() + "predio/proceso/all/ident/" + gidPredioTx, PredioAllService.class);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, e.getMessage());
        }
        return null;
    }

    public PredioAllService getDatosGraficosPredio(Integer gidPredioTx, List<String> serv) {
        try {
            return Utils.httpConsumerServiceGet(SisVars.getPathGeoApi() + "predio/proceso/all/ident/" + gidPredioTx + "/" + String.join(",", serv), PredioAllService.class);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, e.getMessage());
        }
        return null;
    }

    public PredioAllService getDatosGraficosPredio(CatPredio p, List<String> serv) {
        try {
            String url = SisVars.getPathGeoApi() + "predio/proceso/all/" + p.getClaveCat() + "/" + p.getPropiedadHorizontal() + "/" + String.join(",", serv);
            if (p.getClaveCat().startsWith("#")) {
                url = SisVars.getPathGeoApi() + "predio/proceso/all/tramite/" + p.getClaveCat().replace("#", "") + "/" + p.getPropiedadHorizontal();
            }
            return Utils.httpConsumerServiceGet(url, PredioAllService.class);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, e.getMessage());
        }
        return null;
    }

    public FinanPrestamoPredio getHipotecaPredioPorCodigoPrestamo(Long codigoPrestamo) {
        Map<String, Object> paramt = new HashMap<>();
        paramt.put("codigoPrestamo", codigoPrestamo);
        return this.manager.findObjectByParameter(FinanPrestamoPredio.class, paramt);
    }

    public FinanPrestamoPredio saveUpdateHipotecaPredio(FinanPrestamoPredio rest) {
        try {
            if (rest != null) {
                rest.setCodCatastralPredio(rest.getPredio().getPredialant());
                if (rest.getCodigoPrestamo() == null) { // Nuevo
                    rest.setFechaIngreso(new Date());
                    return (FinanPrestamoPredio) this.manager.persist(rest);
                } else { // Actualizar
                    this.manager.persist(rest);
                    return EntityBeanCopy.initializeAndUnproxy(rest);
                }
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Guardar o Actualizar RestricionPredio", e);
        }
        return null;
    }

    public List<PredioAllService> getDatosGraficosPredio(String codigo, List<String> asList) {
        try {
            return Utils.httpConsumerServiceGetList(SisVars.getPathGeoApi() + "predio/proceso/list/all/" + codigo + "/" + String.join(",", asList), PredioAllService[].class);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, e.getMessage());
        }
        return null;
    }

    public void enviarCorreo(Correo correo) {
        if (correo.getDestinatario() == null) {
            System.out.println("********* No se encontro destinatario para enviar correo.");
            return;
        }
        Gson gson = new Gson();
        Thread data = new Thread() {
            @Override
            public void run() {
                System.out.println("correo " + correo.toString());
                String creds = String.format("%s:%s", "atlantis", "atlantis");
                String auth = "Basic " + Base64.getEncoder().encodeToString(creds.getBytes());
                HttpClient httpClient = HttpClientBuilder.create().build();
                HttpPost httpPost = new HttpPost(SisVars.serviceCorreo + "enviarCorreo");
//                HttpPost httpPost = new HttpPost(CONFIG.appAtlantisUrlDesarrollo + "enviarCorreo");
                httpPost.setEntity(new StringEntity(gson.toJson(correo), "UTF-8"));
                httpPost.setHeader("Content-type", "application/json; charset=utf-8");
                httpPost.setHeader("Authorization", auth);
                try {
                    httpClient.execute(httpPost);
                } catch (IOException ex) {
                    Logger.getLogger(ServiceDataBaseIb.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        };
        data.start();
    }

    public ResultadoProceso eliminarPoligono(CatPredio p, HistoricoTramites ht) {
        try {
            PrediosTx pt = new PrediosTx();
            pt.setCodigo(p.getClaveCat());
            pt.setObservaciones(ht.getId() + "-" + ht.getIdProceso());
            ResultadoProceso r = (ResultadoProceso) Utils.httpConsumerServicePost(Arrays.asList(pt), SisVars.getPathGeoApi() + "predio/proceso/eliminacion/tramite", ResultadoProceso.class);
            if (r != null) {
                return r;
            } else {
                return new ResultadoProceso("D001", "Ocurrio un error al eliminar el poligono.");
            }
        } catch (Exception e) {
            return new ResultadoProceso("D001", "Ocurrio un error al eliminar el poligono.");
        }
    }

    public ResultadoProceso restaurarPoligono(List<PrediosTx> list) {
        try {
            ResultadoProceso r = (ResultadoProceso) Utils.httpConsumerServicePost(list, SisVars.getPathGeoApi() + "predio/proceso/restaurar", ResultadoProceso.class);
            if (r != null) {
                return r;
            } else {
                return new ResultadoProceso("D001", "Ocurrio un error al eliminar el poligono.");
            }
        } catch (Exception e) {
            return new ResultadoProceso("D001", "Ocurrio un error al eliminar el poligono.");
        }
    }

    public void eliminarPoligono(List<String> codigos) {
        try {
            List<PrediosTx> list = new ArrayList<>();
            for (String s : codigos) {
                PrediosTx cp = new PrediosTx();
                cp.setCodigo(s);
                list.add(cp);
            }
            ResultadoProceso r = (ResultadoProceso) Utils.httpConsumerServicePost(list, SisVars.getPathGeoApi() + "predio/proceso/eliminacion/tramite/solar", ResultadoProceso.class);
            System.out.println("eliminarPoligono " + r);
        } catch (Exception e) {
            System.out.println("Exception " + e.getMessage());
        }
    }

    public void logPoligono(List<String> codigos, HistoricoTramites ht) {
        try {
            List<PrediosTx> list = new ArrayList<>();
            for (String s : codigos) {
                PrediosTx cp = new PrediosTx();
                cp.setCodigo(s);
                if (ht != null) {
                    cp.setObservaciones(ht.getId() + "-" + ht.getIdProceso());
                }
                list.add(cp);
            }
            ResultadoProceso r = (ResultadoProceso) Utils.httpConsumerServicePost(list, SisVars.getPathGeoApi() + "predio/proceso/tramite/logs", ResultadoProceso.class);
            System.out.println("logPoligono " + r);
        } catch (Exception e) {
            System.out.println("Exception " + e.getMessage());
        }
    }

    public void actualizarCodigoTempBloque(CatPredio phGenerada, ModelPhs ph, CatPredio predioMatriz) {
        try {
            BloquePredio bc = new BloquePredio();
            bc.setBloCod(predioMatriz.getClaveCat());
            bc.setCodigoPh(phGenerada.getClaveCat());
            bc.setNumeracion(ph.getNumeracion().intValue());
            ResultadoProceso r = (ResultadoProceso) Utils.httpConsumerServicePost(bc, SisVars.getPathGeoApi() + "temp-bloque/actualizar-phs", ResultadoProceso.class);
            System.out.println("Actualziacion de base grafica: " + r);
        } catch (Exception e) {
            System.out.println("Exception " + e.getMessage());
        }
    }

    public List<CtAreasAfectacion> getDatosGraficosAreaAfectPredio(CatPredio p) {
        try {
            String url = SisVars.getPathGeoApi() + "/predio/tool/areaAfectacion/" + p.getClaveCat();
            return Utils.httpConsumerServiceGetList(url, CtAreasAfectacion[].class);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, e.getMessage());
            return null;
        }
    }

    public CementeriosTx getDatosGraficosCementerio(String codigo) {
        try {
            String url = SisVars.getPathGeoApi() + "cementerio/proceso/tramite/" + codigo;
            return Utils.httpConsumerServiceGet(url, CementeriosTx.class);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, e.getMessage());
        }
        return null;
    }

}
