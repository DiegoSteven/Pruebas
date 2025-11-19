package org.ibarra.catastro.services.catastro.administracion;

import org.ibarra.catastro.config.AppProps;
import org.ibarra.catastro.dto.RespuestaWs;
import org.ibarra.catastro.entity.CtlgCatalogo;
import org.ibarra.catastro.entity.CtlgItem;
import org.ibarra.catastro.entity.configuracion.SalarioBasico;
import org.ibarra.catastro.repository.administracion.CatalogoItemRepository;
import org.ibarra.catastro.repository.administracion.CatalogoRepository;
import org.ibarra.catastro.services.RestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.math.BigInteger;
import java.util.Collections;
import java.util.List;

@Service
public class CatalogoService {

    @Autowired
    private AppProps appProps;

    @Autowired
    private RestService restService;

    @Autowired
    private CatalogoRepository catalogoRepository;

    @Autowired
    private CatalogoItemRepository catalogoItemRepository;

    public RespuestaWs obtenerSecuencia(String code, Integer periodo) {
        RespuestaWs respuestaWs = new RespuestaWs();
        respuestaWs = (RespuestaWs) restService.restPOST(appProps.getUrlAdministrativo() + "configuraciones/secuencia/generar/codigo/" + code + "/periodo/" + periodo, null, RespuestaWs.class);
        return respuestaWs;
    }

    public SalarioBasico salarioBasicoActual() {
        SalarioBasico salario = new SalarioBasico();
        salario = (SalarioBasico) restService.restPOST(appProps.getUrlAdministrativo() + "salarioBasico/consultar/salarioActual", null, SalarioBasico.class);
        return salario;
    }

    // ==================== OPERACIONES DE CATÁLOGO ====================

    /**
     * Listar catálogos con paginación y filtro opcional por nombre.
     */
    // Migrado del BaseLazyDataModel usado en CatalogoMantenimiento.xhtml
    public Page<CtlgCatalogo> listarCatalogos(Pageable pageable, String filtroNombre) {
        if (StringUtils.hasText(filtroNombre)) {
            return catalogoRepository.findByNombreContainingIgnoreCase(filtroNombre.trim(), pageable);
        }
        return catalogoRepository.findAll(pageable);
    }

    /**
     * Guardar catálogo (crear o actualizar)
     */
    // Migrado de CatalogoMantenimiento.guardar()
    @Transactional
    public CtlgCatalogo guardarCatalogo(CtlgCatalogo catalogo) {
        if (catalogo == null) {
            throw new IllegalArgumentException("Debe proporcionar un catálogo válido");
        }
        catalogo.setCtlgItemCollection(null);
        return catalogoRepository.save(catalogo);
    }

    /**
     * Obtener catálogo por ID
     */
    public CtlgCatalogo obtenerCatalogoPorId(Long id) {
        return catalogoRepository.findById(id).orElse(null);
    }

    // ==================== OPERACIONES DE ITEMS ====================

    /**
     * Guardar item (crear o actualizar)
     */
    // Migrado de CatalogoMantenimiento.guardarItem() y CatalogoMantenimiento.guardarItemHijos()
    @Transactional
    public CtlgItem guardarItem(CtlgItem item) {
        validarCatalogo(item);
        return catalogoItemRepository.save(item);
    }

    /**
     * Eliminar item
     */
    // Migrado de CatalogoMantenimiento.eliminarItem() y CatalogoMantenimiento.eliminarItemHijos()
    @Transactional
    public void eliminarItem(Long itemId) {
        if (itemId == null) {
            throw new IllegalArgumentException("Debe indicar el item a eliminar");
        }
        if (!catalogoItemRepository.existsById(itemId)) {
            throw new IllegalArgumentException("El item no existe");
        }
        catalogoItemRepository.deleteById(itemId);
    }

    /**
     * Listar items hijos por padre ID
     */
    // Migrado de CatalogoMantenimiento.hijos()
    public List<CtlgItem> listarItemsHijos(Long padreId) {
        if (padreId == null) {
            return Collections.emptyList();
        }
        return catalogoItemRepository.findByPadreOrderByOrdenAsc(BigInteger.valueOf(padreId));
    }

    /**
     * Listar items por catálogo
     */
    // Migrado del dataTable principal de CatalogoMantenimiento.xhtml
    public List<CtlgItem> listarItemsPorCatalogo(Long catalogoId) {
        if (catalogoId == null) {
            return Collections.emptyList();
        }
        return catalogoItemRepository.findByCatalogoIdOrderByOrdenAsc(catalogoId);
    }

    /**
     * Listar items por nombre de catálogo
     * Usado por el frontend para cargar combos filtrados por catálogo
     */
    public List<CtlgItem> listarItemsPorNombreCatalogo(String nombreCatalogo) {
        if (!StringUtils.hasText(nombreCatalogo)) {
            return Collections.emptyList();
        }
        return catalogoItemRepository.findByCatalogoNombreOrderByOrdenAsc(nombreCatalogo.trim());
    }

    /**
     * Generar orden automático para items de un catálogo
     */
    // Migrado de CatalogoMantenimiento.generarOrdenItems()
    @Transactional
    public void generarOrdenAutomatico(Long catalogoId) {
        if (catalogoId == null) {
            throw new IllegalArgumentException("Debe indicar el catálogo");
        }
        CtlgCatalogo catalogo = catalogoRepository.findById(catalogoId)
                .orElseThrow(() -> new IllegalArgumentException("Catálogo no encontrado"));

        Integer maxOrden = catalogoItemRepository.findMaxOrdenByCatalogo(catalogo.getId());
        int orden = (maxOrden != null) ? maxOrden : 1;

        List<CtlgItem> items = catalogoItemRepository.findByCatalogoIdOrderByOrdenAsc(catalogo.getId());
        for (CtlgItem item : items) {
            if (item.getOrden() == null) {
                item.setOrden(orden);
                catalogoItemRepository.save(item);
                orden++;
            }
        }
    }

    private void validarCatalogo(CtlgItem item) {
        if (item == null) {
            throw new IllegalArgumentException("Debe proporcionar un item válido");
        }
        if (item.getCatalogo() == null || item.getCatalogo().getId() == null) {
            throw new IllegalArgumentException("Debe indicar el catálogo al que pertenece el item");
        }
        Long catalogoId = item.getCatalogo().getId();
        if (!catalogoRepository.existsById(catalogoId)) {
            throw new IllegalArgumentException("El catálogo indicado no existe");
        }
        item.setCatalogo(new CtlgCatalogo(catalogoId));
    }
}

