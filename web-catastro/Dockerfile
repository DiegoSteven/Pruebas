# Dockerfile para Apache TomEE Plus 10.1.1 con Java 24
# Usando imagen base de Eclipse Temurin para Java 24
FROM eclipse-temurin:24-jdk

# Información de metadatos
LABEL maintainer="Tu Nombre <tu.email@ejemplo.com>"
LABEL version="1.0"
LABEL description="Apache TomEE Plus 10.1.1 con Java 24"

# Variables de entorno
ENV CATALINA_HOME=/opt/tomee
ENV PATH=$CATALINA_HOME/bin:$PATH
ENV JAVA_OPTS="-Djava.security.egd=file:/dev/./urandom -Djava.awt.headless=true"
ENV JPDA_OPTS="-agentlib:jdwp=transport=dt_socket,address=*:8000,server=y,suspend=n"
ENV JPDA_ADDRESS="8000"
ENV JPDA_TRANSPORT="dt_socket"

# Instalar herramientas útiles
RUN apt-get update && \
    apt-get install -y --no-install-recommends curl xmlstarlet && \
    rm -rf /var/lib/apt/lists/*

# Crear directorio para TomEE
RUN mkdir -p ${CATALINA_HOME}

# Descargar e instalar Apache TomEE Plus 10.1.1
RUN curl -fsSL -o /tmp/tomee-plus-10.1.1.tar.gz https://downloads.apache.org/tomee/tomee-10.1.1/apache-tomee-10.1.1-plus.tar.gz && \
    tar -xf /tmp/tomee-plus-10.1.1.tar.gz -C ${CATALINA_HOME} --strip-components=1 && \
    rm -f /tmp/tomee-plus-10.1.1.tar.gz

# Configuración de usuarios y permisos
RUN groupadd -r tomee && \
    useradd -r -g tomee -d ${CATALINA_HOME} -s /sbin/nologin tomee && \
    chown -R tomee:tomee ${CATALINA_HOME}

# Crear directorio para aplicaciones
RUN mkdir -p ${CATALINA_HOME}/webapps && \
    chown -R tomee:tomee ${CATALINA_HOME}/webapps

# Configurar puertos
EXPOSE 8080

# Cambiar al usuario tomee para mayor seguridad
USER tomee

# Directorio de trabajo
WORKDIR ${CATALINA_HOME}

CMD chmod +x /usr/local/tomee/bin/catalina.sh
RUN rm -rf ${CATALINA_HOME}/webapps/*
ADD target/catastro-web.war ${CATALINA_HOME}/webapps/catastro-web.war

# Comando de inicio
CMD ["catalina.sh", "run"]