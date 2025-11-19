package org.ibarra.catastro.services.catastro;

import org.ibarra.catastro.dto.catastro.BusquedaPredial;
import org.ibarra.catastro.dto.catastro.EstadoCount;
import org.ibarra.catastro.dto.catastro.PredioTotales;
import org.ibarra.catastro.entity.*;
import org.ibarra.catastro.repository.*;
import org.ibarra.catastro.util.Utils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class PredioServices {

    @Autowired
    private PredioRepository predioRepository;
    @Autowired
    private CatEscrituraRepository escrituraRepository;
    @Autowired
    private CatPredioObraInternaRepository predioObraInternaRepository;
    @Autowired
    private CatPredioClasificRuralRepository predioClasificRuralRepository;
    @Autowired
    private CatPredioS4Repository predioS4Repository;
    @Autowired
    private CatPredioS6Repository predioS6Repository;
    @Autowired
    private CatPredioAlicuotaComponenteRepository catPredioAlicuotaComponenteRepository;
    @Autowired
    private CatPredioLinderosRepository catPredioLinderosRepository;
    @Autowired
    private CatPredioEdificacionRepository catPredioEdificacionRepository;
    @Autowired
    private CatPredioPropietarioRepository catPredioPropietarioRepository;
    @Autowired
    private CatPredioCultivoRepository catPredioCultivoRepository;
    @Autowired
    private FotoPredioRepository  fotoPredioRepository;

    public PredioTotales getPredioTotales() {
        PredioTotales totales = new PredioTotales();
        try {
            totales.setNumPrediosActivos(0l);
            totales.setNumPrediosInactivos(0l);
            totales.setNumPrediosHistorico(0l);
            totales.setNumPrediosOtros(0L);
            totales.setNumPredios(predioRepository.count());
            List<EstadoCount> conteoEstados = predioRepository.conteoEstado();

            for (EstadoCount estado : conteoEstados) {
                if (estado.getEstado() != null) {
                    switch (estado.getEstado()) {
                        case "A":
                        case "P":
                            totales.setNumPrediosActivos(totales.getNumPrediosActivos() + estado.getCount());
                            break;
                        case "I":
                            totales.setNumPrediosInactivos(estado.getCount());
                            break;
                        case "H":
                            totales.setNumPrediosHistorico(estado.getCount());
                            break;
                        default:
                            totales.setNumPrediosOtros(totales.getNumPrediosOtros() + estado.getCount());
                    }
                } else {
                    totales.setNumPrediosOtros(totales.getNumPrediosOtros() + estado.getCount());
                }
            }

            totales.setAvaluosTerrenos(predioRepository.sumAvaluoTerreno());
            totales.setAvaluosConstruccion(predioRepository.sumAvaluoConstruccion());
            totales.setConteoPrediosRurales(predioRepository.counteoTotalTipoPredio("R"));
            totales.setConteoPrediosUrbanos(predioRepository.counteoTotalTipoPredio("U"));

            totales.setAvaluosPropiedad(predioRepository.sumAvaluoPropiedad());
            totales.setNumPrediosPrivados(predioRepository.counteoPredioTipoPropiedad("PRIVADO" + "%"));
            totales.setNumPrediosPublicos(predioRepository.counteoPredioTipoPropiedad("PUBLICO" + "%"));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return totales;
    }

    public CatEscritura guardarEscritura(CatEscritura escritura) {
        // Asignar fechas, estados o lógica adicional
        if (escritura.getFecCre() == null) {
            escritura.setFecCre(new Date());
        }

        return escrituraRepository.save(escritura);
    }

    public CatPredio fichaPredial(BusquedaPredial buscaPredial) {
        try {
            CatPredio predio = null;
            if (buscaPredial != null) {
                if (buscaPredial.getClaveCat() != null) {
                    if (buscaPredial.getClaveCat().length() == 24) {
                        predio = predioRepository.findByPredialant(buscaPredial.getClaveCat());
                    } else {
                        predio = predioRepository.findByClaveCat(buscaPredial.getClaveCat());
                    }
                } else {
                    predio = predioRepository.findById(buscaPredial.getIdPredio()).get();
                }
            }
            if (predio != null) {
                inicializaServicios(predio);
                inicializaCaracteristicas(predio);
                predio.setCatEscrituraCollection(escrituraRepository.findByPredio_IdAndEstado(predio.getId(), "A"));
                predio.setCatPredioObraInternaCollection(predioObraInternaRepository.findByPredio_IdAndEstado(predio.getId(), "A"));
                predio.setCatPredioLinderosCollection(catPredioLinderosRepository.findByPredio_IdAndEstado(predio.getId(), "A"));
                predio.setCatPredioPropietarioCollection(catPredioPropietarioRepository.findByPredio_IdAndEstado(predio.getId(), "A"));
                predio.setCatPredioEdificacionCollection(catPredioEdificacionRepository.findByPredio_IdAndEstado(predio.getId(), "A"));
                predio.setFotoPredios(fotoPredioRepository.findByIdPredioOrCodPredioAndSisEnabled(predio.getId(), predio.getNumPredio(), true));

                if (Boolean.TRUE.equals(predio.getPropiedadHorizontal())) {
                    predio.setAlicuotaComponentes(catPredioAlicuotaComponenteRepository.findByPredio_Id(predio.getId()));
                }
                if ("R".equals(predio.getTipoPredio())) {
                    predio.setCatPredioCultivoCollection(catPredioCultivoRepository.findByPredio_IdAndEstado(predio.getId(), "A"));
                    predio.setCatPredioClasificRuralCollection(predioClasificRuralRepository.findByPredio_IdAndEstado(predio.getId(), "A"));
                }

                if (predio.getVivCencalEstadoAcabadoPiso() == null || predio.getVivCencalAcabadoPiso() == null) {
                    if (Utils.isNotEmpty(predio.getCatPredioEdificacionCollection())) {
                        CatPredioEdificacion get = predio.getCatPredioEdificacionCollection().get(0);
                        if (predio.getVivCencalEstadoAcabadoPiso() == null) {
                            predio.setVivCencalEstadoAcabadoPiso(get.getEstadoConservacion());
                        }
                        if (predio.getVivCencalAcabadoPiso() == null) {
                            for (CatPredioEdificacionProp b : get.getCatPredioEdificacionPropCollection()) {
                                if (b.getProp().getCategoria().getGuiOrden() == 9) {
//                                    predio.setVivCencalAcabadoPiso(catas.getItemByCatalagoOrder("predio.bloque.revestpiso", b.getProp().getOrden()));
                                    break;
                                }
                            }
                        }
                    }
                }
//                try {
//                    if (Utils.isEmpty(this.usosA)) {
//                        this.em.getNativeQuery("SELECT sgm_app.copy_data_predio(" + this.predio.getPredioRaiz().longValue() + ", " + predio.getId() + ")", null);
//                        this.predio.setCatPredioS6(this.catas.getCatPredioS6(this.predio.getCatPredioS6().getId()));
//                        listarUsos();
//                    }
//                } catch (Exception e) {
//                    System.out.println("Error al copiar usos " + e.getMessage());
//                }
//
            }
            return predio;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private void inicializaCaracteristicas(CatPredio predio) {
        if (predio.getCatPredioS4() == null) {
            CatPredioS4 caracteristicas = new CatPredioS4();
            caracteristicas.setLoteEnConflicto(false);
            caracteristicas.setTieneAdosamiento(false);
            caracteristicas.setTieneHipoteca(false);
            caracteristicas.setTieneRetiros(false);
            caracteristicas.setTienePermisoConst(false);

            caracteristicas.setPredio(predio);
            caracteristicas = predioS4Repository.save(caracteristicas);
            predio.setCatPredioS4(caracteristicas);
        }
    }

    private void inicializaServicios(CatPredio predio) {
        if (predio.getCatPredioS6() == null) {
            CatPredioS6 servicios = new CatPredioS6();
            servicios.setAlumbrado(false);
            servicios.setAseoCalles(false);
            servicios.setMedidorEe(false);
            servicios.setRecoleccionbasura(false);
            servicios.setTelefoniasatelital(false);
            servicios.setTieneTelfFijo(false);
            servicios.setTieneAceras(false);
            servicios.setTieneAguaPotable(false);
            servicios.setTieneBordillo(false);
            servicios.setTieneAlcantarillado(false);
            servicios.setTieneCunetas(false);
            servicios.setTieneElectricidad(false);
            servicios.setTieneInternet(false);
            servicios.setTpublico(false);
            servicios.setTvPag(false);
            servicios.setPredio(predio);
            servicios = predioS6Repository.save(servicios);
            predio.setCatPredioS6(servicios);

        }
    }
}
