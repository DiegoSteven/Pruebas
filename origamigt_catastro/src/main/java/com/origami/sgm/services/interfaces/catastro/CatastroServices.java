/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.services.interfaces.catastro;

import com.origami.sgm.entities.*;
import com.origami.sgm.entities.historic.Predio;
import com.origami.sgm.entities.models.ListCollectionsReff;
import com.origami.sgm.entities.models.ModelDepuracionEntes;
import com.origami.sgm.entities.models.ModelUsuarios;
import com.origami.sgm.services.ejbs.ServiceLists;

import jakarta.ejb.Local;
import java.io.ByteArrayInputStream;
import java.math.BigInteger;
import java.util.Collection;
import java.util.List;

/**
 * Services con los metodos transaccionales de la ficha.
 *
 * @author AngelNavarro
 */
@Local
public interface CatastroServices {

    /**
     * Busca en la tabla de CatPredio por el id de la tabla.
     *
     * @param id Id de la tabla CatPredio
     * @return CatPredio si existe caso contrario retorna null.
     */
    public CatPredio getPredioId(Long id);

    /**
     * Busca en la tabla de CatPredio por el número de predio.
     *
     * @param numPredio Campo número de Predio.
     * @return CatPredio si existe caso contrario retorna null.
     */
    public CatPredio getPredioNumPredio(Long numPredio);

    /**
     * Busca en la tabla CatPredio por query de consulta y el arreglo de los
     * parametros de la consulta que se pasa como parametro.
     *
     * @param query  Query de la consulta que se realizar.
     * @param params Arreglo de parametros que nesecita la consulta.
     * @param vals   Arreglo de valores para cada parametro.
     * @return CatPredio si existe caso contrario retorna null.
     */
    public CatPredio getPredio(String query, String[] params, Object[] vals);

    /**
     * Realiza la busqueda de todos los predios que esten el estado activo.
     *
     * @return Lista de todos los predios que estan en estado activo.
     */
    public List<CatPredio> getPredios();

    /**
     * Recibe el query para CatPredio que se va a realizar, la lista de los
     * parametros de la consulta y la lista de los valores para cada uno de los
     * parametros.
     *
     * @param query  Query de la consulta que se realizar.
     * @param params Arreglo de parametros que nesecita la consulta.
     * @param vals   Arreglo de valores para cada parametro.
     * @return Lista de los predios si existen caso contrario retorna null.
     */
    public List<CatPredio> getPredios(String query, String[] params, Object[] vals);

    /**
     * Recibe el query de la consulta que se va a realizar, la lista de los
     * parametros de la consulta y la lista de los valores para cada uno de los
     * parametros.
     *
     * @param query  Query de la consulta para CatEscritura que se realizar.
     * @param params Arreglo de parametros que nesecita la consulta.
     * @param vals   Arreglo de valores para cada parametro.
     * @return Entity CatEscritura si existe caso contrario null.
     */
    public CatEscritura getEscritura(String query, String[] params, Object[] vals);

    /**
     * Genera en número de predio y envia a persistir la entity en la base de
     * datos.
     *
     * @param predio Entity CatPredio persistida o sin persistir.
     * @return Entity CatPredio persistida si no error en la transacciòn caso
     * contario null.
     */
    public CatPredio generarNumPredio(CatPredio predio);

    /**
     * Envia a persistir la entity CatPredioS4 en la base de datos.
     *
     * @param s4 Entity CatPredioS4
     * @return Entity CatPredioS4 si no hay error en la transacción caso
     * contrario null.
     */
    public CatPredioS4 guardarPredioS4(CatPredioS4 s4);

    /**
     * Obtiene el número de predio y lo envia a persistir si no hubo error el la
     * transacción retorna la entity persistida.
     *
     * @param predio Entity CatPredio a persistir.
     * @return Entity persitida si no hubo error en la transacción caso
     * contrario null.
     */
    public CatPredio guardarPredio(CatPredio predio);

    /**
     * Envia a persistir en la base el registro que contiene la entity que se
     * pasa como parametro.
     *
     * @param catPredioS6             Entity sin persistir CatPredioS6
     * @param vias
     * @param instalacionesEspeciales
     * @return Entity catPredioS6 ya persistida si hubo ningun error caso
     * contrario null.
     */
    public CatPredioS6 guardarPredioS6(CatPredioS6 catPredioS6, List<CtlgItem> vias, List<CtlgItem> instalacionesEspeciales);

    /**
     * Realiza la busqueda en la tabla por el id.
     *
     * @param id Primary key de la tabla CatPredioS4.
     * @return CatPredioS4 sis existe caso contrario null.
     */
    public CatPredioS4 getCatPredioS4(Long id);

    /**
     * Realiza la busqueda en la tabla por el id.
     *
     * @param id Primary key de la tabla CatPredioS6.
     * @return CatPredioS6 sis existe caso contrario null.
     */
    public CatPredioS6 getCatPredioS6(Long id);


    /**
     * Recibe una lista de {@link CatEnte}, por cada {@link CatEnte} que esta en
     * {@code listEntesSel} se busca los {@link Collection} y las {@link List}
     * para extraer todos las entities que estan relacionados para cada
     * {@link CatEnte}.
     *
     * @param listEntesSel Lista de {@link CatEnte} para extraer todos los
     *                     entities que estan relacionadas a cada {@link CatEnte} de la lista
     * @return Lista de {@link ModelDepuracionEntes}
     */
    public List<ModelDepuracionEntes> getObjectosAsociados(List<CatEnte> listEntesSel);

    /**
     * Recorre cada elemento de la lista {@link ModelDepuracionEntes} y envia a
     * actualizar todos los elementos de la lista que contiene
     * {@link ListCollectionsReff} y despues inactiva la lista de
     * {@link CatEnte}
     *
     * @param sel            Lista de {@link CatEnte} que seran inactivados en la bade de
     *                       datos.
     * @param modificarLista Lista de elementos a ser actualizados en la base de
     *                       datos.
     * @param user
     * @return true si todos elementos se actualizaron correctamente.
     */
    public Boolean actualizarEnteAndCollection(List<CatEnte> sel, List<ModelDepuracionEntes> modificarLista, String user);

    /**
     * @param s1
     * @return
     */
    public Boolean existePredio(CatPredio s1);

    /**
     * @param s1
     * @return
     */
    public Integer getSolarMaxPredio(CatPredio s1);

    /**
     * @param s1
     * @return
     */
    public Integer getUnidadMaxPredio(CatPredio s1);

    /**
     * Usa un 'LIKE' para realizar la busqueda en el campo rezonSocial de
     * {@link CatEnte}
     *
     * @param razonSocial Valor a buscar.
     * @return Lista de {@link CatEnte}.
     */
    public List<CatEnte> getEntesByRazonSocial(String razonSocial);

    /**
     * Realiza un update a la entity que recibe como parametro.
     *
     * @param valido {@link CatEnte}.
     * @return True si fue actualizado caso contrario false.
     */
    public Boolean actualizarEnte(CatEnte valido);

    /**
     * Envia a consultar en {@link CatEnte} usando 'LIKE' primero para el campo
     * apellidos y despues por el de nombres y retorna la lista con todos los
     * registros encontrados.
     *
     * @param entry     Valor a consultar en la base de datos.
     * @param esPersona Si es persona natutal o juridica.
     * @return Lista de {@link CatEnte} si se encontraron coincidencia en los
     * nombres o apellidos.
     */
    public List<CatEnte> getCatEnteByNombresApellidos(String entry, Boolean esPersona);

    public Boolean guardarHistoricoPredio(Long numPredio, String jsPredioAnt, String jsPredioAct, String usurario, String obs, GeDocumentos documento);

    /**
     * @param param
     * @param values
     * @return
     */
    public Long existeEnteByCiRuc(String[] param, Object[] values);

    /**
     * @param ident
     * @param nombres
     * @param apellidos
     * @param rsocial
     * @return
     */
    public List getPropietarios(String ident, String nombres, String apellidos, String rsocial);

    /**
     * @param numPredio
     * @param pant
     * @param pact
     * @param sac
     * @param usurario
     * @param obs
     * @return
     */
    public Boolean guardarHistoricoPredio(Long numPredio, String pant, String pact, String sac, String usurario, String obs);

    /**
     * @param valueOf
     * @return
     */
    public CatPredioPropietario getPredioPropietarioById(Long valueOf);

    /**
     * @param predio
     * @param idEnte
     * @return
     */
    public boolean existePropietarioPredio(CatPredio predio, Long idEnte);

    /**
     * @param edif
     * @param usuario
     * @return
     */
    public CatPredioEdificacion guardarEdificacion(CatPredioEdificacion edif, String usuario);

    /**
     * @param p
     * @param usuario
     * @return
     */
    public CatPredioPropietario guardarPropietario(CatPredioPropietario p, String usuario);

    /**
     * @param predio
     * @return
     */
    public Collection<CatPredioEdificacion> getEdificaciones(CatPredio predio);

    public Collection<CatPredioEdificacion> getEdificacionesPhs(CatPredio predio, Short numBloque);

    /**
     * @param f
     * @return
     */
    public Boolean quitarFoto(FotoPredio f);

    /**
     * @param pisos
     * @return
     */
    public Boolean guardarDetallePisos(List<CatEdificacionPisosDet> pisos);

    /**
     * @return
     */
    public List<CatNacionalidad> getNacionalidades();

    /**
     * @return
     */
    public List<CatPais> getPaises();

    /**
     * @param catalogo
     * @return
     */
    public List<CtlgItem> getItemsByCatalogo(String catalogo);

    /**
     * @param v
     * @param h
     * @return
     */
    public List<CatPredio> registrarPHs(List<CatPredio> v, List<CatPredio> h);

    /**
     * @param catPredioS6
     * @return
     */
    public CatPredioS6 guardarPredioS6(CatPredioS6 catPredioS6);

    /**
     * @param predio
     * @return
     */
    public CatPredio saveUpdatePredio(CatPredio predio);

    /**
     * @param predio
     * @return
     */
    public CatPredioS4 getPredioS4ByPredio(CatPredio predio);

    /**
     * @param predio
     * @return
     */
    public CatPredioS6 getPredioS6ByPredio(CatPredio predio);

    /**
     * @param geDepartamento
     * @return
     */
    public List<AclUser> getUser(GeDepartamento geDepartamento);

    /**
     * @param linderos
     * @return
     */
    public List<CatPredioLinderos> guardarLinderos(List<CatPredioLinderos> linderos);

    /**
     * @param c
     * @return
     */
    public Boolean actualizarLindero(CatPredioLinderos c);

    /**
     * @return
     */
    public List<CatEdfCategProp> getCategoriasConst();

    /**
     * @return
     */
    public List<CatEdfCategProp> getCategoriasConstByEstado();

    // Version Ibarra

    /**
     * @param valueOf
     * @return
     */
    public CatPredioCultivo getPredioCultivoById(Long valueOf);

    /**
     * @param p
     * @param usuario
     * @return
     */
    public CatPredioCultivo guardarCultivo(CatPredioCultivo p, String usuario);

    /**
     * @param valueOf
     * @return
     */
    public CatBloqueObraEspecial getBloqueObraEspecialById(Long valueOf);

    /**
     * @param p
     * @param usuario
     * @return
     */
    public CatBloqueObraEspecial guardarObraEspecial(CatBloqueObraEspecial p, String usuario);

    /**
     * @param edificacion
     */
    public void guardarEdificacion(CatPredioEdificacion edificacion);

    /**
     * @param catalogo
     * @return
     */
    public CtlgItem getDefaultItem(String catalogo);

    /**
     * @param argumento
     * @return
     */
    public CtlgCatalogo getCatalogoNombre(String argumento);

    /**
     * @param valueOf
     * @return
     */
    public CatPredioObraInterna getPredioObraInternaById(Long valueOf);

    /**
     * @param valueOf
     * @return
     */
    public CatPredioClasificRural getPredioClasificRuralById(Long valueOf);

    /**
     * @param p
     * @param usuario
     * @return
     */
    public CatPredioClasificRural guardarClasificacionSueloRural(CatPredioClasificRural p, String usuario);

    /**
     * @param valueOf
     * @return
     */
    public CatPredioEdificacion getPredioBloqueById(Long valueOf);

    /**
     * @param b
     * @param usuario
     * @return
     */
    public CatPredioEdificacion guardarBloque(CatPredioEdificacion b, String usuario);

    /**
     * @param valueOf
     * @return
     */
    public CtlgItem getCtlgitemById(Long valueOf);

    /**
     * @param categoriaConst
     * @return
     */
    public List<CatEdfProp> getPropiedadesConst(CatEdfCategProp categoriaConst);

    /**
     * @param caract
     */
    public void guardarCaracteristica(CatEdificacionPisosDet caract);

    /**
     * @param fotoPredio
     * @return
     */
    public Boolean actualizarFotos(FotoPredio fotoPredio);

    /**
     * @param p
     * @param usuario
     * @return
     */
    public CatPredioPropietario guardarPropietarioCiudadano(CatPredioPropietario p, String usuario);

    /**
     * @param prediobloquerevestpiso
     * @param orden
     * @return
     */
    public CtlgItem getItemByCatalagoOrder(String prediobloquerevestpiso, BigInteger orden);

    /**
     * @param p
     * @param usuario
     * @return
     */
    public CatPredioObraInterna guardarObraInterna(CatPredioObraInterna p, String usuario);

    /**
     * @param predio
     * @return
     */
    public Short obtenerNumEdificacion(CatPredio predio);

    /**
     * @param edf
     * @return
     */
    public List<CatPredioEdificacionProp> getCaracteristicasEdificacion(CatPredioEdificacion edf);

    /**
     * @param l
     * @return
     */
    public List<CatParroquia> getProrroquias(Long l);

    /**
     * @return
     */
    public CatCanton getCantonDefault();

    /**
     * @param tipoConjunto
     * @return
     */
    public List<CatCiudadela> getCiudadelasByTipoConjunto(CatTipoConjunto tipoConjunto);

    /**
     * @param p
     * @return
     */
    public CatPredio savePredio(CatPredio p);

    /**
     * @param claveCat
     * @return
     */
    public CatPredio getPredioByClaveCat(String claveCat);

    /**
     * @param claveCat
     * @param estado
     * @return
     */
    public CatPredio getPredioByClaveCat(String claveCat, String estado);

    /**
     * @param claveCatAnt
     * @return
     */
    public CatPredio getPredioByClaveCatAnt(String claveCatAnt);

    /**
     * @param claveCatAnt
     * @param estado
     * @return
     */
    public CatPredio getPredioByClaveCatAnt(String claveCatAnt, String estado);

    /**
     * @param padreItem
     * @return
     */
    public List<CtlgItem> getListadoCultivos(Integer padreItem);

    /**
     * @param hijoItem
     * @return
     */
    public List<CtlgItem> getListadoItemsCultivos(Integer hijoItem);

    /**
     * @param bloq
     * @return
     */
    public List<FotoPredio> getFotosBloque(CatPredioEdificacion bloq);

    /**
     * Realiza la busqueda de los CatPredioPropietarios por numero de
     * identificacion
     *
     * @param cuiCiRuc
     * @return Lista de CatPredioPropietario
     */
    public List<CatPredioPropietario> getPropietarios(String cuiCiRuc);

    /**
     * @param parroquia
     * @return
     */
    public CatParroquia getCatParroquia(Short parroquia);

    /**
     * @param nombre
     * @return
     */
    public GeDepartamento getDptoByName(String nombre);

    /**
     * Realiza la busqueda de los CatPredio por numero de identificacion del
     * propietario
     *
     * @param cuiCiRuc
     * @return Lista de CatPredio
     */
    public List<CatPredio> getPrediosByPropietarios(String cuiCiRuc);

    /**
     * Realiza la busqueda de los CatPredio por numero de identificacion del
     * propietario sin predios matrices
     *
     * @param cuiCiRuc
     * @return Lista de CatPredio
     */
    public List<CatPredio> getPrediosSinMatrices(String cuiCiRuc, List<CatPredioPropietario> propietarios);

    /**
     * @param byteArrayInputStream
     * @param nombreFoto
     * @param contentType
     * @param predi
     * @return
     */
    public Boolean subirFotoPredio(ByteArrayInputStream byteArrayInputStream, String nombreFoto, String contentType, CatPredio predi);

    /**
     * @param byteArrayInputStream
     * @param nombreFoto
     * @param contentType
     * @param bloque
     * @return
     */
    public Boolean subirFotoBloque(ByteArrayInputStream byteArrayInputStream, String nombreFoto, String contentType, CatPredioEdificacion bloque);

    /**
     * @param estado False para los informes y true para los formato de
     *               certificados.
     * @return
     */
    public List<FormatoReporte> getFormatosInformes(Boolean estado);

    /**
     * @return
     */
    public List<AclUser> getUserActivos();

    /**
     * Verifica que el propietario no esta agregado considerendo los el estado,
     * el tipo de propietario que pueden ser 'Titular o Accionista'
     *
     * @param predio          Predio a buscar los propietarios
     * @param ciuCedRuc       Cedula del ciudadano
     * @param tipoPropietario tipo de Propietario 'Titular o Accionista'
     * @return true sis esta agregado caso contrario false.
     */
    public boolean existePropietarioPredioCiudadano(CatPredio predio, String ciuCedRuc, CtlgItem tipoPropietario);

    /**
     * Verifica si existe al propietario que este como titular
     *
     * @param predio
     * @return CatPredioPropietario si existe caso contrario null
     */
    public CatPredioPropietario existePropietarioPredioTitular(CatPredio predio);

    /**
     * Envia a llamar al procedimiento de valoracion
     *
     * @param predio            predio con los avaluos actualizados
     * @param tipoProcedimiento 1 para terreno, 2 para construcciones y 3 para
     *                          terreno y construcciones
     * @return predio con los avaluos actualizados.
     */
    public CatPredio valorarPredio(CatPredio predio, Integer tipoProcedimiento);

    /**
     * Genera el numero de certificado
     *
     * @return Numero de certificado.
     */
    public BigInteger getNumCertificado();

    /**
     * @param tempFechaInicio
     * @param time
     * @return
     */
    public List<ModelUsuarios> getCertificadosPorUsuario(String tempFechaInicio, String time);

    /**
     * @param dateFormatPattern
     * @param dateFormatPattern0
     * @param usuario
     * @return
     */
    public List<ModelUsuarios> getCertificadosPorUsuario(String dateFormatPattern, String dateFormatPattern0, String usuario);

    /**
     * Realiza la busqueda de tocos los tramites que tiene este predio .
     *
     * @param predio {@link CatPredio}} a buscar.
     * @return Listado de tramite si existe caso contario return nulo;
     */
    public List<HistoricoTramites> getTramitesPredio(CatPredio predio);

    /**
     * @param prediosGenerado
     * @return
     */
    public boolean existePropietariosPredio(CatPredio prediosGenerado);

    /**
     * @return
     */
    public ServiceLists propiedadHorizontal();

    /**
     * @param modificarLista
     * @param enteValido
     * @return
     */
    public Boolean actualizarEntesDepurado(List<ModelDepuracionEntes> modificarLista, CatEnte enteValido);

    public String nombreUsuarioByRol(String rol);

    public Predio buscarHistoricoTarea(HistoricoTramiteDet tramite);

    public Predio buscarHistoricoTarea(String tramite, CatPredio predio);

    public boolean updateHistoricoTramiteDet(HistoricoTramiteDet tramite);

    public Long getSecuencia(Integer anio, String tipo, GeTipoTramite tipoTramite);

    CatPredio sumarAreasAvaluos(CatPredio predioMatriz, Collection<CatPredioEdificacion> edificaciones);

}
