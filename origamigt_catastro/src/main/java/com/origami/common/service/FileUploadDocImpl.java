/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.common.service;

import com.itextpdf.text.pdf.PdfReader;
import com.origami.common.models.Archivador;
import com.origami.common.models.ArchivadorMetadata;
import com.origami.common.models.Documento;
import com.origami.common.service.interfaces.DatabaseLocal;
import com.origami.common.service.interfaces.FileUploadDoc;
import com.origami.common.util.JsonUtil;
import com.origami.common.util.ReflexionEntity;
import com.origami.common.util.SqlUtils;
import com.origami.common.util.Utils;
import com.origami.session.UserSession;
import com.origami.sgm.entities.HistoricoTramites;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.xslf.usermodel.XMLSlideShow;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.postgresql.core.BaseConnection;
import org.postgresql.jdbc.PgConnection;
import org.postgresql.largeobject.LargeObject;
import org.postgresql.largeobject.LargeObjectManager;
import org.primefaces.model.file.UploadedFile;

import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author ANGEL NAVARRO
 */
@Stateless
@jakarta.enterprise.context.Dependent
public class FileUploadDocImpl implements FileUploadDoc {

    private static final Logger LOG = Logger.getLogger(FileUploadDocImpl.class.getName());
    @Inject
    private DatabaseLocal conexionPool;
    @Inject
    private UserSession session;

    private final String findDoc = "SELECT a.id, a.descripcion, a.archivador_padre FROM archivo.archivador a WHERE a.descripcion = ?;";
    private final String findDocMeta = "SELECT a.descripcion, am.id, am.campo_descripcion, am.campo_tipo, am.campo_orden, am.campo_key  "
            + "FROM archivo.archivador a INNER JOIN archivo.archivador_metadata am ON am.archivador = a.id WHERE a.id = ? ORDER BY am.campo_orden; ";
    private final String findDocTranite = "SELECT a.id, a.descripcion, a.archivador_padre FROM archivo.archivador a "
            + "LEFT JOIN archivo.archivador ap ON ap.id = a.archivador_padre WHERE a.descripcion = ? AND ap.id = ?";
    private final String newArchivador = "INSERT INTO archivo.archivador VALUES (DEFAULT, ?, ?, DEFAULT, now());";
    private final String findFileTramite = "SELECT d.id, d.descripcion, d.metadata, d.archivador, db.paginas, d.padre, d.size_doc, d.cre_usuario, d.cre_fecha, "
            + "db.page_size, db.\"extension\", db.archivo_nombre, db.blob_data, db.page_height, db.page_width "
            + "FROM archivo.documento d INNER JOIN archivo.documento_blob db ON db.documento = d.id "
            + "WHERE UPPER(regexp_replace(d.metadata, E'[\\\\n\\\\r]+', ' ', 'g' )) LIKE UPPER('%\"TIPO TRAMITE\": \":tipoTramite\"%\"NUMERO TRAMITE\": :numTramite %') "
            + " AND d.estado = 'ACT'";
    private final String findFiles = "SELECT d.id, d.descripcion, d.metadata, d.archivador, db.paginas, d.padre, d.size_doc, db.cre_usuario, db.cre_fecha, "
            + "db.page_size, db.\"extension\", db.archivo_nombre, db.blob_data, db.page_height, db.page_width "
            + "FROM archivo.documento d INNER JOIN archivo.documento_blob db ON db.documento = d.id  WHERE d.estado = 'ACT' AND EXTRACT(YEAR from db.cre_fecha) = " + Utils.getAnio(new Date()) + " AND d.descripcion = ?";
    private final String fDoc = "SELECT id FROM archivo.documento WHERE descripcion = ?";
    private final String newDoc = "INSERT INTO archivo.documento VALUES(DEFAULT, ?,?,?,?,?,NULL,?,DEFAULT,?,DEFAULT,DEFAULT,DEFAULT);";
    private final String newDocBlob = "INSERT INTO archivo.documento_blob(documento, blob_data, extension, archivo_nombre, archivo_orden, cre_usuario, ult_mod_usuario, page_size, paginas) VALUES(?,?,?,?,?,?,?,?,?);";
    private final String deleteBlob = "DELETE FROM archivo.documento_blob WHERE blob_data = ?";

    /**
     *
     * @param tramite
     * @param file
     */
    public void upload(HistoricoTramites tramite, UploadedFile file) {
        try {
            try (Connection c = conexionPool.getConnection(null)) {
                if (c == null) {
                    throw new RuntimeException("No se puedo conectar a la base de datos Documental");
                }
                if (tramite == null) {
                    throw new RuntimeException("Tramite no debe ser nulo");
                }
                processFile(c, tramite.getTipoTramite().getCarpeta(), tramite.getNumTramite(),
                        Arrays.asList(file), tramite.getTipoTramite().getDescripcion(),
                        ReflexionEntity.getIdEntity(tramite));
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Upload File Service", e);
        }
    }

    /**
     *
     * @param tramite
     * @param files
     */
    public void upload(HistoricoTramites tramite, List<UploadedFile> files) {
        try {
            try (Connection c = conexionPool.getConnection(null)) {
                if (c == null) {
                    throw new RuntimeException("No se puedo conectar a la base de datos Documental");
                }
                if (tramite == null) {
                    throw new RuntimeException("Tramite no debe ser nulo");
                }
                processFile(c, tramite.getTipoTramite().getCarpeta(), tramite.getNumTramite(),
                        files, tramite.getTipoTramite().getDescripcion(),
                        ReflexionEntity.getIdEntity(tramite));
                c.close();
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Upload File Service", e);
        }
    }

    private void processFile(Connection c, String carpeta, Long numTramite, List<UploadedFile> files, String tipoTramite, String descripcion) throws Exception {
        String repoTramite = null;
        Archivador a = new Archivador();
        a = SqlUtils.find(c, findDoc, Arrays.asList(repoTramite), a);
        List<ArchivadorMetadata> metadatas = null;
        metadatas = SqlUtils.findAll(c, findDocMeta, Arrays.asList(a.getId()), ArchivadorMetadata.class);
        if (metadatas != null) {
            Long id = a.getId();
            if (carpeta != null) {
                a = SqlUtils.find(c, findDocTranite, Arrays.asList(carpeta, a.getId()), a);
                if (a == null) {
                    id = SqlUtils.insert(c, newArchivador, Arrays.asList(a.getId(), repoTramite));
                } else {
                    id = a.getId();
                }
            }
            List pms = null;
            // verificamos si existe un registro con esee identificador
            Long idDoc = SqlUtils.find(c, fDoc, Arrays.asList(descripcion), null);
            if (idDoc == null) {
                JsonUtil js = new JsonUtil();
                Map<String, Object> mp = new HashMap<>();
                for (ArchivadorMetadata meta : metadatas) {
                    if (meta.getCampoKey().trim().equalsIgnoreCase("numTramite")) {
                        mp.put(meta.getCampoDescripcion(), numTramite);
                    } else if (meta.getCampoKey().equalsIgnoreCase("tipoTramite")) {
                        mp.put(meta.getCampoDescripcion(), tipoTramite);
                    }
                }
                pms = Arrays.asList(descripcion, js.toJson(mp), id, 0, 0, session.getName(), session.getName());
                idDoc = SqlUtils.insert(c, newDoc, pms);
            }
            if (idDoc != null) {
                int count = 1;
                int paginas = 1;
                for (UploadedFile file : files) {
                    if (file.getFileName().toLowerCase().endsWith("pdf")) {
                        PdfReader reader = new PdfReader(file.getInputStream());
                        paginas = reader.getNumberOfPages();
                    } else if (file.getFileName().toLowerCase().endsWith(".xls")) {
                        HSSFWorkbook workbook = new HSSFWorkbook(file.getInputStream());
                        paginas = workbook.getNumberOfSheets();
                    } else if (file.getFileName().toLowerCase().endsWith(".xlsx")) {
                        XSSFWorkbook xwb = new XSSFWorkbook(file.getInputStream());
                        paginas = xwb.getNumberOfSheets();
                    } else if (file.getFileName().toLowerCase().endsWith(".docx")) {
                        XWPFDocument docx = new XWPFDocument(file.getInputStream());
                        paginas = docx.getProperties().getExtendedProperties().getUnderlyingProperties().getPages();
                    } else if (file.getFileName().toLowerCase().endsWith(".pptx")) {
//                        XSLFSlideShow xdocument = new XSLFSlideShow(POIXMLDocument.openPackage(file.getContentType()));
                        XMLSlideShow xslideShow = new XMLSlideShow(file.getInputStream());
                        paginas = xslideShow.getSlides().size();
                    }/*else if (file.getFileName().toLowerCase().endsWith(".doc")) {
                        Document wordDoc = new Document(file.getInputStream());
                        return wordDoc.getSummaryInformation().getPageCount();
                    } else if (file.getFileName().toLowerCase().endsWith(".ppt")) {
                        HSLFSlideShow document = new HSLFSlideShow(file.getInputStream());
                        SlideShow slideShow = new SlideShow(document);
                        return slideShow.getSlides().length;
                    }*/
                    Long oid = uploadFile(c, file.getInputStream());
                    pms = Arrays.asList(idDoc, oid, file.getContentType(), file.getFileName(), count, session.getName(), session.getName(), file.getSize(), paginas);
                    SqlUtils.insert(c, newDocBlob, pms);
                    count++;
                }
            }
        } else {
            throw new Exception("Reporsitorio " + repoTramite + " no tiene metadatos");
        }
    }

    /**
     *
     * @param conn
     * @param stream
     * @return
     */
    public Long uploadFile(Connection conn, InputStream stream) {
        Long oid = null;
        try {
            // All LargeObject API calls must be within a transaction block
            conn.setAutoCommit(false);
            // Get the Large Object Manager to perform operations with
            PgConnection pgConn = null;
            if (conn.isWrapperFor(BaseConnection.class)) {
                pgConn = (PgConnection) ((BaseConnection) conn);
            } else {
                pgConn = (PgConnection) conn;
            }
            LargeObjectManager lobj = pgConn.getLargeObjectAPI();
            // Create a new large object
            oid = lobj.createLO(LargeObjectManager.READ | LargeObjectManager.WRITE);
            // Open the large object for writing
            LargeObject obj = lobj.open(oid, LargeObjectManager.WRITE);
            // Copy the data from the file to the large object
            byte buf[] = new byte[2048];
            int s, tl = 0;
            while ((s = stream.read(buf, 0, 2048)) > 0) {
                obj.write(buf, 0, s);
                tl += s;
            }
            // Close the large object
            obj.close();
            stream.close();
            // Finally, commit the transaction.
            conn.commit();
//            conn.close();
        } catch (SQLException | IOException ex) {
            LOG.log(Level.SEVERE, null, ex);
        }
        return oid;
    }

    /**
     *
     * @param out
     * @param oid
     * @return
     */
    @Override
    public int viewDocumento(OutputStream out, Long oid) {
        LargeObjectManager lobj;
        LargeObject obj = null;
        Connection conn = conexionPool.getConnection(null);
        int size = 0;
        try {
            if (conn == null) {
                return size;
            }
            conn.setAutoCommit(false);
            // Get the Large Object Manager to perform operations with
            lobj = ((org.postgresql.PGConnection) conn).getLargeObjectAPI();
            try {
                obj = lobj.open(oid, LargeObjectManager.READ);
            } catch (SQLException e) {
                LOG.log(Level.SEVERE, null, e);
            }
            byte buf[] = new byte[2048];
            int s, tl = 0;
            while ((s = obj.read(buf, 0, 2048)) > 0) {
                out.write(buf, 0, s);
                tl += s;
            }
            size = obj.size();
            out.flush();
            obj.close();
            conn.commit();
        } catch (SQLException | IOException ex) {
            LOG.log(Level.SEVERE, null, ex);
        } finally {
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException ex) {
                LOG.log(Level.SEVERE, null, ex);
            }
        }
        return size;
    }

        /**
     *
     * @param entitiRelationFile
     * @param files
     */
    public void upload(Object entitiRelationFile, List<UploadedFile> files) {
        try {
            Connection c = conexionPool.getConnection(null);
            if (c == null) {
                throw new RuntimeException("No se puedo conectar a la base de datos Documental");
            }
            if (entitiRelationFile == null) {
                throw new RuntimeException("Entity no debe ser nulo");
            }
            processFile(c, "REPOSITORIO_GENERAL", entitiRelationFile, files);
            c.close();
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Upload File Service", e);
        }
    }

    private void processFile(Connection c, String repoGeneral, Object entiti, List<UploadedFile> files) throws Exception {
        Archivador a = new Archivador();
        a = SqlUtils.find(c, findDoc, Arrays.asList(repoGeneral), a);
        Long id;
        if (a == null) {
            id = SqlUtils.insert(c, newArchivador, Arrays.asList(a.getId(), repoGeneral));
        } else {
            id = a.getId();
        }
        List pms = null;
        String desc = ReflexionEntity.getIdEntity(entiti);
        // verificamos si existe un registro con esee identificador
        Long idDoc = SqlUtils.find(c, fDoc, Arrays.asList(desc), null);
        if (idDoc == null) {
            JsonUtil js = new JsonUtil();
            Map<String, Object> mp = new HashMap<>();
            mp.put("ENTIDAD", entiti.getClass().getName());
            mp.put("IDENTIFICADOR", ReflexionEntity.getIdFromEntity(entiti));
            pms = Arrays.asList(desc, js.toJson(mp), id, 0, 0, session.getName(), session.getName());
            idDoc = SqlUtils.insert(c, newDoc, pms);
        }
        if (idDoc != null) {
            int count = 1;
            int paginas = 1;
            // Realizamos la subida de cada uno de los archivos a la base de datos se guarda como oid
            for (UploadedFile file : files) {
                if (file.getFileName().toLowerCase().endsWith("pdf")) {
                    PdfReader reader = new PdfReader(file.getInputStream());
                    paginas = reader.getNumberOfPages();
                } else if (file.getFileName().toLowerCase().endsWith(".xls")) {
                    HSSFWorkbook workbook = new HSSFWorkbook(file.getInputStream());
                    paginas = workbook.getNumberOfSheets();
                } else if (file.getFileName().toLowerCase().endsWith(".xlsx")) {
                    XSSFWorkbook xwb = new XSSFWorkbook(file.getInputStream());
                    paginas = xwb.getNumberOfSheets();
                } else if (file.getFileName().toLowerCase().endsWith(".docx")) {
                    XWPFDocument docx = new XWPFDocument(file.getInputStream());
                    paginas = docx.getProperties().getExtendedProperties().getUnderlyingProperties().getPages();
                } else if (file.getFileName().toLowerCase().endsWith(".pptx")) {
//                        XSLFSlideShow xdocument = new XSLFSlideShow(POIXMLDocument.openPackage(file.getContentType()));
                    XMLSlideShow xslideShow = new XMLSlideShow(file.getInputStream());
                    paginas = xslideShow.getSlides().size();
                }/*else if (file.getFileName().toLowerCase().endsWith(".doc")) {
                        Document wordDoc = new Document(file.getInputStream());
                        return wordDoc.getSummaryInformation().getPageCount();
                    } else if (file.getFileName().toLowerCase().endsWith(".ppt")) {
                        HSLFSlideShow document = new HSLFSlideShow(file.getInputStream());
                        SlideShow slideShow = new SlideShow(document);
                        return slideShow.getSlides().length;
                    }*/
                Long oid = uploadFile(c, file.getInputStream());
                pms = Arrays.asList(idDoc, oid, file.getContentType(), file.getFileName(), 1, session.getName(), session.getName(), file.getSize(), paginas);
                SqlUtils.insert(c, newDocBlob, pms);
//                c.close();
            }
        }
    }

    /**
     *
     * @param entiti
     * @return
     */
    @Override
    public List<Documento> fileEntiti(Object entiti) {
        Connection c = conexionPool.getConnection(null);
        if (c != null) {
            try {
                String identificador = ReflexionEntity.getIdEntity(entiti);
                List<Documento> files = SqlUtils.findAll(c, findFiles, Arrays.asList(identificador), Documento.class);
                c.close();
                return files;
            } catch (SQLException ex) {
                Logger.getLogger(FileUploadDocImpl.class
                        .getName()).log(Level.SEVERE, null, ex);
            }
        }
        return null;
    }

    /**
     *
     * @param d
     * @return
     */
    @Override
    public boolean eliminar(Documento d) {
        boolean deleteFile = deleteFile(d.getBlobData());
        try {
            Connection c = conexionPool.getConnection(null);
            if (deleteFile) {
                Long o = SqlUtils.execute(c, deleteBlob, Arrays.asList(d.getBlobData()));
            }
            c.close();
        } catch (SQLException ex) {
            LOG.log(Level.SEVERE, null, ex);
        }
        return deleteFile;
    }

    private boolean deleteFile(Long blobData) {
        try {
            Connection c = conexionPool.getConnection(null);
            // All LargeObject API calls must be within a transaction block
            c.setAutoCommit(false);
            // Get the Large Object Manager to perform operations with
            PgConnection pgConn = null;
            if (c.isWrapperFor(BaseConnection.class
            )) {
                pgConn = (PgConnection) ((BaseConnection) c);
            } else {
                pgConn = (PgConnection) c;
            }
            LargeObjectManager lobj = pgConn.getLargeObjectAPI();
            // Create a new large object
            lobj.delete(blobData);

            // Finally, commit the transaction.
            c.commit();
        } catch (SQLException ex) {
            LOG.log(Level.SEVERE, ex.getSQLState(), ex); //42704
            if (ex.getSQLState().equals("42704")) { //  No existe enviamos true
                return true;
            } else {
                return false;
            }
        }
        return true;

    }

}
