package org.ibarra.catastro.services;

import org.ibarra.catastro.config.AppProps;
import org.ibarra.catastro.dto.documental.*;
import org.ibarra.catastro.util.ReporteFormato;
import org.ibarra.catastro.util.Utils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class DocumentalService {

    @Autowired
    private AppProps appProps;
    @Autowired
    private RestService restService;
    @Autowired
    private RestTemplate restTemplate;
    @Autowired
    private CacheApplication cache;

    public byte[] consultarDocumento(String archivo) {
        byte[] fsdf = restService.restGET(appProps.getUrlDocumental() + "archivo/consultarDocumento/" + archivo,
                null,

                byte[].class);
        return fsdf;
    }

    @Async
    public ArchivoDocs guardarGestorDocumental(Long referenciaId, String referenciaClazz, String detalle, String nombreArchivo,
                                               String indexTipo, UsuarioDocs usuarioDocs, byte[] reporte, Boolean generarImagenes) {

        ArchivoIndexDto archivoIndex = new ArchivoIndexDto();
        archivoIndex.setReferenciaId(referenciaId);
        archivoIndex.setReferencia(referenciaClazz);
        archivoIndex.setDetalleDocumento(detalle);
        archivoIndex.setEstado(Boolean.TRUE);
        archivoIndex.setFormatoUpload(ReporteFormato.PDF.getDescripcion());
        archivoIndex.setTipoIndexacion(indexTipo);
        ArchivoDocs archivoDocs = guardarArchivo(usuarioDocs, ReporteFormato.PDF.getCodigo(),
                nombreArchivo + ReporteFormato.PDF.getExtension(), reporte, archivoIndex, generarImagenes);
        System.out.println("Archivo guardado: " + (archivoDocs != null));
        return archivoDocs;
    }

    public ArchivoDocs guardarArchivo(UsuarioDocs usuario, String contentType, String nameFile,
                                      byte[] content, ArchivoIndexDto archivoIndex, Boolean generarImagenes) {
        String nombreArchivo = nameFile;
        if (content == null) {
            System.out.println("NO se envio archivo");
            return null;
        }
        if (content.length == 0) {
            System.out.println("Archivo vacio");
            return null;
        }
        nombreArchivo = new String(nameFile.getBytes(Charset.defaultCharset()), StandardCharsets.UTF_8);
        HttpHeaders headers = new HttpHeaders();
        headers.add("Accept", MediaType.APPLICATION_JSON_VALUE);
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);

        MultiValueMap<String, String> fileMap = new LinkedMultiValueMap<>();
        ContentDisposition contentDisposition = ContentDisposition.builder("form-data").name("document").filename(nombreArchivo).build();
        fileMap.add(HttpHeaders.CONTENT_DISPOSITION, contentDisposition.toString());
        HttpEntity<byte[]> fileEntity = new HttpEntity<>(content, fileMap);

        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
        body.add("document", fileEntity);
        body.add("usuario", Utils.gsonTransform(usuario));
        body.add("formato", contentType);
        body.add("indexacion", Utils.gsonTransform(archivoIndex));
        body.add("generarImagenes", generarImagenes);

        HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(body, headers);
        try {
            System.out.println(appProps.getUrlDocumental() + "archivo/cargarDocumento");
            ResponseEntity<ArchivoDocs> response = restTemplate.exchange(appProps.getUrlDocumental() + "archivo/cargarDocumento", HttpMethod.POST, requestEntity, ArchivoDocs.class);
            if (response != null) {
                return response.getBody();
            }
            return null;
        } catch (HttpClientErrorException e) {
            e.printStackTrace();
        }
        return null;
    }

    public String guardarGestorDocumental(Long referenciaId, String referenciaClazz, String detalle, String nombreArchivo,
                                          String indexTipo, UsuarioDocs usuarioDocs, byte[] reporte, Map<String, String> campos) {
        //logger.info("guardarGestorDocumental");
        Indexacion indice = cache.getOrCompute(indexTipo, () -> {
            return restService.restGET(appProps.getUrlDocumental() + "indexacion/consultar/" + indexTipo, Indexacion.class);
        }, Duration.ofDays(30));

        ArchivoIndexDto archivoIndex = new ArchivoIndexDto();
        archivoIndex.setReferenciaId(referenciaId);
        archivoIndex.setReferencia(referenciaClazz);
        archivoIndex.setDetalleDocumento(detalle);
        archivoIndex.setEstado(Boolean.TRUE);
        archivoIndex.setFormatoUpload(ReporteFormato.PDF.getDescripcion());
        if (indice != null) {
            archivoIndex.setTipoIndexacion(indice.getDescripcion());
            List<ArchivoIndexCampoDto> detalles = new ArrayList<>();
            if (indice.getCampos() != null) {
                for (IndexacionCampo ic : indice.getCampos()) {
                    if (ic != null && campos != null) {
                        if (campos.containsKey(ic.getDescripcion())) {
                            ic.setDetalle(campos.get(ic.getDescripcion()));
                        }
                        detalles.add(new ArchivoIndexCampoDto(ic.getTipoDato(), ic.getDescripcion(), ic.getCategorias(), ic.getDetalle(), ic.getObligatorio()));
                    }
                }
            }
            archivoIndex.setDetalles(detalles);
        } else {
            archivoIndex.setTipoIndexacion(indexTipo);
        }
        ArchivoDocs archivoDocs = restService.guardarArchivo(usuarioDocs, ReporteFormato.PDF.getCodigo(), nombreArchivo + ReporteFormato.PDF.getExtension(), reporte, archivoIndex);
        if (archivoDocs != null) {
            return archivoDocs.getId();
        } else {
            return "";
        }
    }

}
