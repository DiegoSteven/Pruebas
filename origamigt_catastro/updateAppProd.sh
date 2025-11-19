#!/bin/bash

SERVERS_APP=("172.16.8.125" "172.16.8.145")
USER="root"
DIR_SERVER="/opt/prod/app-sgm/"
WAR_FILE="origamigt_catastro-1.0.0.war"
FINAL_WAR_FILE="sgmEE"
NAME_SERVICE="origami-sgm"
MSGS="UPDATE SERVER"
CLEAN_BUILD="true"
LOG_FILE="actualizacion_prod.log"
JAVA_HOME="C:\\Users\anava\\.jdks\\temurin-11.0.25\\"


# Función para logging
log_message() {
    echo "$(date '+%Y-%m-%d %H:%M:%S') $1" | tee -a "$LOG_FILE"
}

# Manejo de parámetro de compilación
if [ -z "$1" ] ; then
    log_message "[INFO] Compile true"
else
    CLEAN_BUILD=$(echo $1 | tr '[:upper:]' '[:lower:]')
    log_message "[INFO] Clean build: $CLEAN_BUILD"
fi

# Copiar archivos de configuración
cp src/main/webapp/WEB-INF/applicationContext.xml applicationContext.xml
cp src/main/webapp/WEB-INF/sistema.props sistema.props
cp src/main/webapp/WEB-INF/sistema.props.produccion src/main/webapp/WEB-INF/sistema.props
log_message "[INFO] Archivos de configuración copiados"


cat <<EOF > src/main/webapp/WEB-INF/applicationContext.xml
<?xml version="1.0" encoding="UTF-8"?>
<beans xmlns="http://www.springframework.org/schema/beans"
       xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance" xmlns:context="http://www.springframework.org/schema/context"
       xsi:schemaLocation="http://www.springframework.org/schema/beans http://www.springframework.org/schema/beans/spring-beans-3.1.xsd
       http://www.springframework.org/schema/context http://www.springframework.org/schema/context/spring-context-3.1.xsd">
    <context:annotation-config />
    <bean class="com.origami.common.config.ApplicationContextUtils"></bean>
    <bean id="dataSource" class="com.mchange.v2.c3p0.ComboPooledDataSource" destroy-method="close">
        <property name="driverClass" value="org.postgresql.Driver" />
        <property name="user" value="sisapp" />
        <property name="jdbcUrl" value="jdbc:postgresql://172.16.8.127/activiti?ApplicationName=OrigamiCatastro&amp;tcpKeepAlive=true&amp;socketTimeout=60&amp;connectTimeout=10&amp;prepareThreshold=5&amp;preparedStatementCacheQueries=256&amp;preparedStatementCacheSizeMiB=5" />
        <property name="password" value="Fg22clIeo4M" />
        <property name="minPoolSize" value="1" />
        <property name="maxPoolSize" value="5" />
        <property name="maxIdleTime" value="1800" />
    </bean>
    <bean id="transactionManager" class="org.springframework.jdbc.datasource.DataSourceTransactionManager">
        <property name="dataSource" ref="dataSource"  />
    </bean>
    <bean id="processEngineConfiguration" class="org.activiti.spring.SpringProcessEngineConfiguration">
        <property name="dataSource" ref="dataSource"  />
        <property name="transactionManager" ref="transactionManager" />
        <property name="databaseSchemaUpdate" value="true" />
        <property name="asyncExecutorActivate" value="false" />
        <property name="databaseType" value="postgres"/>
        <property name="activiti5CompatibilityEnabled" value="true" />
        <property name="activiti5CompatibilityHandlerFactory" ref="activiti5CompabilityFactory" />
    </bean>
    <bean id="processEngine" class="org.activiti.spring.ProcessEngineFactoryBean" destroy-method="destroy">
        <property name="processEngineConfiguration" ref="processEngineConfiguration" />
    </bean>
    <bean id="activiti5CompabilityFactory" class="org.activiti.compatibility.spring.SpringActiviti5CompatibilityHandlerFactory" />
</beans>

EOF

# Función para restaurar archivos
restore_files() {
    log_message "[INFO] Restaurando archivos originales..."
    cp -rf applicationContext.xml src/main/webapp/WEB-INF/applicationContext.xml
    rm -rf applicationContext.xml
    cp -rf sistema.props src/main/webapp/WEB-INF/sistema.props
    rm -rf sistema.props
}

# Iniciar y configurar SSH agent
log_message "[INFO] Iniciando clave SSH para agente agent..."
#ssh-keygen -t rsa
log_message "[INFO] Configurando SSH agent..."

eval $(ssh-agent -s)
ssh-add

# Proceso principal
if [ $CLEAN_BUILD = "true" ]; then
    log_message "[INFO] Compilando aplicación..."
    if mvn clean install -DSkinpTest ; then
        if [ ! -r "target/$WAR_FILE" ] ; then
            log_message "[ERROR] No se encuentra el archivo target/${WAR_FILE}"
            restore_files
            ssh-agent -k
            exit 1
        fi

        for IPSV in "${SERVERS_APP[@]}"; do
            log_message "[INFO] Desplegando en $USER@$IPSV"

            # Copiar archivo WAR
            if scp -o StrictHostKeyChecking=no "target/$WAR_FILE" "$USER@$IPSV:$DIR_SERVER"; then
                log_message "[INFO] Archivo WAR copiado exitosamente a $IPSV"

                # Ejecutar comandos remotos
                log_message "[INFO] Iniciando despliegue en $IPSV"
                if ssh -o StrictHostKeyChecking=no "$USER@$IPSV" "systemctl stop $NAME_SERVICE && \
                    rm -rf ${DIR_SERVER}webapps/${FINAL_WAR_FILE}* && \
                    mv ${DIR_SERVER}${WAR_FILE} ${DIR_SERVER}webapps/${FINAL_WAR_FILE}.war && \
                    systemctl start $NAME_SERVICE"; then
                    log_message "[INFO] Despliegue completado exitosamente en $IPSV"
                else
                    log_message "[ERROR] Error durante el despliegue en $IPSV"
                fi
            else
                log_message "[ERROR] Fallo en la copia del archivo WAR a $IPSV"
            fi
        done
    else
        log_message "[ERROR] Error en la compilación de la aplicación"
    fi
fi

# Limpiar
restore_files
log_message "[INFO] Proceso completado"

# Detener el SSH agent
log_message "[INFO] Deteniendo SSH agent..."
ssh-agent -k
