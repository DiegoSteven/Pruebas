package org.ibarra.catastro.config;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.deser.DeserializationProblemHandler;
import com.fasterxml.jackson.datatype.hibernate6.Hibernate6Module;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.ibarra.catastro.config.module.LocalDateModule;
import org.springframework.boot.autoconfigure.jackson.Jackson2ObjectMapperBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.converter.ByteArrayHttpMessageConverter;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Configuration
@EnableWebMvc
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**").allowedMethods("*").allowedOrigins("*");
    }

    public MappingJackson2HttpMessageConverter messageConverter() {
        MappingJackson2HttpMessageConverter jsonConverter = new MappingJackson2HttpMessageConverter();
        ObjectMapper mapper = new ObjectMapper();
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        mapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);
        mapper.setSerializationInclusion(JsonInclude.Include.NON_EMPTY);

        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

        jsonConverter.setObjectMapper(mapper);

        return jsonConverter;
    }

    @Override
    public void extendMessageConverters(List<HttpMessageConverter<?>> converters) {
        converters.add(new ByteArrayHttpMessageConverter());
    }

    @Override
    public void configureMessageConverters(List converters) {

        MappingJackson2HttpMessageConverter converter = new MappingJackson2HttpMessageConverter();
        converter.setObjectMapper(new HibernateAwareObjectMapper());
        converters.add(converter);
    }

    private class HibernateAwareObjectMapper extends ObjectMapper {

        ObjectMapper om = null;

        public HibernateAwareObjectMapper() {
            this.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            Hibernate6Module hm = new Hibernate6Module();
            hm.configure(Hibernate6Module.Feature.FORCE_LAZY_LOADING, true);
            hm.disable(Hibernate6Module.Feature.USE_TRANSIENT_ANNOTATION);
            hm.configure(Hibernate6Module.Feature.REPLACE_PERSISTENT_COLLECTIONS, false);
            registerModule(hm);
            configure(SerializationFeature.INDENT_OUTPUT, true);
            this.setDateFormat(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"));

            this.setSerializationInclusion(JsonInclude.Include.NON_NULL);
            om = this;

            om.registerModule(new JavaTimeModule());
            om.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

            this.addHandler(new DeserializationProblemHandler() {
                @Override
                public Object handleWeirdStringValue(DeserializationContext ctxt, Class<?> targetType, String valueToConvert, String failureMsg) throws IOException {
                    if (targetType == Boolean.class) {
                        return Boolean.TRUE.toString().equalsIgnoreCase(valueToConvert);
                    }
                    if (targetType == Date.class) {
                        if (valueToConvert == null) {
                            return null;
                        }
                        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
                        if (valueToConvert.length() > 10) {
                            formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                            if (valueToConvert.length() > 19) {
                                formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
                            }
                        }
                        try {
                            return formatter.parse(valueToConvert);
                        } catch (Exception e) {
                            System.out.println("Sin horas");
//                            return formatter.parse(valueToConvert);
                        }
                    }
                    if (targetType == LocalDateTime.class) {
                        if (valueToConvert == null) {
                            return null;
                        }
                        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
                        if (valueToConvert.length() > 10) {
                            formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                            if (valueToConvert.length() > 19) {
                                formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
                            }
                        }
                        try {
                            return formatter.parse(valueToConvert);
                        } catch (Exception e) {
                            System.out.println("Sin horas");
                        }
                    }
                    System.out.println("HibernateAwareObjectMapper.addHandler failureMsg " + failureMsg + " targetType " + targetType);
                    return super.handleWeirdStringValue(ctxt, targetType, valueToConvert, failureMsg);
                }
            });

            om.registerModule(new LocalDateModule());

        }

    }

    @Bean
    public Jackson2ObjectMapperBuilderCustomizer javaTimeCustomizer() {
        return builder -> {
            builder.modules(new JavaTimeModule());
            builder.featuresToDisable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        };
    }


}
