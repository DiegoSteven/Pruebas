package com.modulo.catastro.lazy;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.modulo.catastro.models.BusquedaModel;
import com.modulo.catastro.session.UserSession;
import com.modulo.catastro.utils.SisVars;
import com.modulo.catastro.utils.Utils;
import org.primefaces.model.DefaultTreeNode;
import org.primefaces.model.TreeNode;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;
import java.lang.reflect.Array;
import java.net.URI;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Función lazy para los TreeTable.
 *
 * @param <T>
 */
public class TreeTableLazy<T extends Object> extends DefaultTreeNode<T> {

    private static final Logger LOG = Logger.getLogger(TreeTableLazy.class.getName());

    protected static final String pathBusqueda = "busquedas/findBy/page";
    private final Function<T, BusquedaModel> loadFunction;
    private final UserSession session;
    private volatile boolean lazyLoaded;
    private Class clazz;
    private final String url;

    private List<T> result;
    private BusquedaModel busqueda;
    private static HttpHeaders headers;

    private final AtomicBoolean loading = new AtomicBoolean(false);

    public TreeTableLazy(Class clazz, BusquedaModel busqueda, UserSession session, Function<T, BusquedaModel> loadFunction) {
        super(null);
        this.busqueda = busqueda;
        this.session = session;
        this.clazz = clazz;
        this.url = SisVars.wsRecaudacion.concat(pathBusqueda);
        this.loadFunction = loadFunction;

        result = loadData(session, busqueda, clazz, url);
        addChildData(result, session, loadFunction);

        super.setExpanded(true);
        this.lazyLoaded = true;
    }

    private void addChildData(List<T> result, UserSession session, Function<T, BusquedaModel> loadFunction) {
        try {
            if (Utils.isNotEmpty(result)) {
                System.out.println("Add child data " + result.size());
                int coutn = 0;
                for (T childData : result) {
                    if (childData != null) {
                        TreeTableLazy node = new TreeTableLazy<>(childData, this, this.clazz, loadFunction, session, url);
                        node.setRowKey(coutn + "");
                    }
                    coutn++;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * @param clazz
     * @param busqueda
     * @param session
     * @param loadFunction
     * @param moduleUrl    Pasar la url del módulo
     */
    public TreeTableLazy(Class clazz, BusquedaModel busqueda, UserSession session, Function<T, BusquedaModel> loadFunction, String moduleUrl) {
        super(null);
        this.busqueda = busqueda;
        this.session = session;
        this.clazz = clazz;
        this.url = moduleUrl.concat(pathBusqueda);
        this.loadFunction = loadFunction;

        result = loadData(session, busqueda, clazz, url);
        addChildData(result, session, loadFunction);

        super.setExpanded(true);
        this.lazyLoaded = true;
    }

    private TreeTableLazy(T data, org.primefaces.model.TreeNode<T> parent, Class clazz, Function<T, BusquedaModel> loadFunction, UserSession session, String url) {
        super(data, parent);
        this.loadFunction = loadFunction;
        this.session = session;
        this.url = url;
        this.clazz = clazz;
        this.lazyLoaded = false;
    }

    @Override
    public void setExpanded(boolean expanded) {
        boolean wasExpanded = super.isExpanded();
        System.out.println("wasExpanded " + wasExpanded + " expanded " + expanded);
        super.setExpanded(expanded);
        if (expanded && !wasExpanded && getData() != null) {
            lazyLoad();
        }
    }

    @Override
    public List<TreeNode<T>> getChildren() {
        if (!lazyLoaded && getData() != null && loadFunction != null && !loading.get()) {
            lazyLoad();
        }
        return super.getChildren();
    }

    @Override
    public boolean isLeaf() {
        if (getData() == null) {
            return super.isLeaf();
        }

        if (!lazyLoaded && loadFunction != null) {
            return false;
        }

        return super.getChildCount() == 0;
    }

    @Override
    public int getChildCount() {
        if (getData() != null && !lazyLoaded && loadFunction != null) {
            return 0;
        }

        return super.getChildCount();
    }


    public void reload() {
        super.getChildren().clear();
        lazyLoaded = false;
        if (super.isExpanded()) {
            lazyLoad();
        }
    }


    protected static <T extends Object> List<T> loadData(UserSession session, BusquedaModel busqueda, Class clazz, String url) {
        try {
            RestTemplate restTemplate = initVariable(session.getToken(), session.getNameUser());

            URI uri = new URI(url);
            String jsData = Utils.toJsonObjectMapper(busqueda);
            System.out.println("load " + uri + " JsData  " + jsData);

            HttpEntity<Object> entity = new HttpEntity<>(busqueda, headers);

            @SuppressWarnings("unchecked") Class<T[]> arrayClazz = (Class<T[]>) Array.newInstance(clazz, 0).getClass();

            ResponseEntity<T[]> response = restTemplate.exchange(uri, HttpMethod.POST, entity, arrayClazz);

            if (response.hasBody() && response.getBody() != null) {
                List<String> listSize = response.getHeaders().get("rootSize");
                if (listSize != null) {
                    System.out.println("Datos del treeTable: " + listSize.get(0));
                }
                return Arrays.asList(response.getBody());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Collections.emptyList();
    }

    private static RestTemplate initVariable(String token, String user) {
        RestTemplate restTemplate = new RestTemplate();

        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.setDateFormat(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"));
        objectMapper.setTimeZone(TimeZone.getDefault());
        objectMapper.disable(DeserializationFeature.READ_DATE_TIMESTAMPS_AS_NANOSECONDS);
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNRESOLVED_OBJECT_IDS, false);
        objectMapper.configure(DeserializationFeature.ADJUST_DATES_TO_CONTEXT_TIME_ZONE, false);
        SimpleModule simpleModule = new SimpleModule();
        simpleModule.addDeserializer(Date.class, new JsonDeserializer() {
            @Override
            public Object deserialize(JsonParser p, DeserializationContext ctxt) throws IOException, JsonProcessingException {
                try {
                    return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(p.getText());
                } catch (IOException | ParseException e) {
                    try {
                        return new SimpleDateFormat("yyyy-MM-dd").parse(p.getText());
                    } catch (ParseException ex) {
                        LOG.log(Level.SEVERE, null, ex);
                    }
                } catch (Exception e) {
                    return null;
                }
                return null;
            }
        });
        objectMapper.registerModule(simpleModule);
        restTemplate.getMessageConverters().add(0, new MappingJackson2HttpMessageConverter(objectMapper));
        headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + token);
        headers.set("user", user);
        return restTemplate;
    }

    private void lazyLoad() {
        System.out.println("LazyLoad " + lazyLoaded + " loading " + loading.get());
        if (lazyLoaded || loading.getAndSet(true)) {
            return;
        }
        try {
            System.out.println("\tgetData == null " + (getData() == null) + ", loadFunction == null " + (loadFunction == null));
            if (getData() == null || loadFunction == null) {
                return;
            }
            System.out.println("\tloadFunction.apply data " + getData());
            BusquedaModel childSearch = loadFunction.apply(getData());
            if (childSearch == null) {
                lazyLoaded = true;
                return;
            }

            System.out.println("\tchildSearch " + childSearch);
            List<T> childrenData = loadData(session, childSearch, clazz, url);
            System.out.println("\tchildrenData " + (childrenData == null ? "null" : childrenData.size()));
            if (Utils.isNotEmpty(childrenData)) {
                int coutn = 0;
                for (T child : childrenData) {
                    if (child != null) {
                        System.out.println("\tchild " + child);
                        TreeTableLazy nodec = new TreeTableLazy<>(child, this, this.clazz, loadFunction, session, url);
                        nodec.setRowKey(this.getRowKey() + "_" + coutn);
                    }
                    coutn++;
                }
            }

//            for (T o : result) {
////                BusquedaModel busqueda1 = loadFunction.apply(o);
////                List<T> childrenData = loadData(session, busqueda1, clazz, url);
//                List<TreeTableLazy<T>> children = childrenData.stream().filter(Objects::nonNull).map(childData -> new TreeTableLazy<>(this.clazz, childSearch, session, loadFunction, url)).collect(Collectors.toList());
//                if (Utils.isNotEmpty(children)) {
//                    super.getChildren().addAll(children);
//                }
//            }


            lazyLoaded = true;
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Error cargando hijos para el nodo", e);
        } finally {
            loading.set(false);
        }
    }


    public boolean isLazyLoaded() {
        return lazyLoaded;
    }

    public boolean getLazyLoaded() {
        return lazyLoaded;
    }

    public void setLazyLoaded(boolean lazyLoaded) {
        this.lazyLoaded = lazyLoaded;
    }

    public Class getClazz() {
        return clazz;
    }

    public void setClazz(Class clazz) {
        this.clazz = clazz;
    }
}