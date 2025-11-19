#!/bin/bash

IPSV="192.168.10.243"
USER="root"
DIR_SERVER="/opt/app-ibarra/"
WAR_FILE="origamigt_catastro-1.0.0.war"
FINAL_WAR_FILE="sgmEE"
NAME_SERVICE="catastro-ibarra"
MSGS="UPDATE SERVER"
CLEAN_BUILD="true"

if [ -z "$1" ] ; then
    echo "Compile true"
else 
	CLEAN_BUILD=$(echo $1 | tr '[:upper:]' '[:lower:]')
	echo "Clean build " $CLEAN_BUILD
fi;


cp src/main/webapp/WEB-INF/applicationContext.xml applicationContext.xml
echo "`DATE` [!! INFO !!] COPY FILE applicationContext.XML"
echo "`DATE` [!! INFO !!] COPY FILE applicationContext.XML" >> test.txt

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
        <!-- Desarrollo -->
        <property name="jdbcUrl" value="jdbc:postgresql://192.168.10.12:5432/ib_activiti?ApplicationName=OrigamiCatastro"/>
        <property name="password" value="sisapp98"/>
<!--        <property name="jdbcUrl" value="jdbc:postgresql://172.16.8.127/activiti?ApplicationName=OrigamiCatastro" />
        <property name="password" value="Fg22clIeo4M" />-->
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

echo "`DATE` [!! INFO !!] COMPILE APPLICATION"
echo "`DATE` [!! INFO !!] COMPILE APPLICATION" >> test.txt

if [ $CLEAN_BUILD = "true" ]; then 
        JAVA_HOME="C:\\Program Files\\Java\\jdk-11.0.11\\"
	if mvn clean install -DSkinpTest ; then
		if [ ! -r "target/"$WAR_FILE ] ; then
			echo "`DATE` [!! INFO !!] Could not find file target/${WAR_FILE}" 1>&2
			echo "`DATE` [!! INFO !!] Could not find file target/${WAR_FILE}" >> test.txt
			cp -rf applicationContext.xml src/main/webapp/WEB-INF/applicationContext.xml 
			rm -rf applicationContext.xml 
			exit 1
		fi;
		echo "`DATE` [!! INFO !!] "$MSGS" "$USER@$IPSV >> test.txt
		echo "`DATE` [!! INFO !!] "$MSGS" "$USER@$IPSV

		if ! scp "target/"$WAR_FILE $USER@$IPSV:$DIR_SERVER ; then
			echo "`DATE` [!!ERROR!!] Failed to copy war file"
			echo "`DATE` [!!ERROR!!] Failed to copy war file" >> test.txt
		else 
			echo "`DATE` [!! INFO !!] CONNECTION ON SERVER "$IPSV":"$DIR_SERVER
		ssh $USER"@"$IPSV -- "sh -c 'systemctl stop "$NAME_SERVICE" && rm -rf "$DIR_SERVER"webapps/"$FINAL_WAR_FILE"* && mv "$DIR_SERVER$WAR_FILE" "$DIR_SERVER"webapps/"$FINAL_WAR_FILE".war && systemctl start "$NAME_SERVICE"'"
			echo "`DATE` [!! INFO !!] EXECUTE UPDATE APPLICATION ON SERVER "$IPSV":"$DIR_SERVER
			echo "`DATE` [!! INFO !!] EXECUTE UPDATE APPLICATION ON SERVER "$IPSV":"$DIR_SERVER >> test.txt
		fi;
		
		echo "`DATE` [!! INFO !!] RESTORE FILE applicationContext.XML"
		echo "`DATE` [!! INFO !!] RESTORE FILE applicationContext.XML" >> test.txt

	else 
		echo "`DATE` [!!ERROR!!] ERROR IN APPLICATION"
		echo "`DATE` [!!ERROR!!] ERROR IN APPLICATION" >> test.txt
	fi;
else 
	if [ ! -r "target/"$WAR_FILE ] ; then
		echo "`DATE` [!! INFO !!] Could not find file target/${WAR_FILE}" 1>&2
		echo "`DATE` [!! INFO !!] Could not find file target/${WAR_FILE}" >> test.txt
		cp -rf applicationContext.xml src/main/webapp/WEB-INF/applicationContext.xml 
		rm -rf applicationContext.xml 
		exit 1
	fi;
	echo "`DATE` [!! INFO !!] "$MSGS" "$USER@$IPSV >> test.txt
	echo "`DATE` [!! INFO !!] "$MSGS" "$USER@$IPSV

	if ! scp "target/"$WAR_FILE $USER@$IPSV:$DIR_SERVER ; then
		echo "`DATE` [!!ERROR!!] Failed to copy war file"
		echo "`DATE` [!!ERROR!!] Failed to copy war file" >> test.txt
	else 
		echo "`DATE` [!! INFO !!] CONNECTION ON SERVER "$IPSV":"$DIR_SERVER
		ssh $USER"@"$IPSV -- "sh -c 'systemctl stop "$NAME_SERVICE" && rm -rf "$DIR_SERVER"webapps/"$FINAL_WAR_FILE"* && mv "$DIR_SERVER$WAR_FILE" "$DIR_SERVER"webapps/"$FINAL_WAR_FILE".war && systemctl start "$NAME_SERVICE"'"
		echo "`DATE` [!! INFO !!] EXECUTE UPDATE APPLICATION ON SERVER "$IPSV":"$DIR_SERVER
		echo "`DATE` [!! INFO !!] EXECUTE UPDATE APPLICATION ON SERVER "$IPSV":"$DIR_SERVER >> test.txt
	fi;
	
	echo "`DATE` [!! INFO !!] RESTORE FILE applicationContext.XML"
	echo "`DATE` [!! INFO !!] RESTORE FILE applicationContext.XML" >> test.txt
	fi;
fi;

final
cp -rf applicationContext.xml src/main/webapp/WEB-INF/applicationContext.xml 
rm -rf applicationContext.xml 