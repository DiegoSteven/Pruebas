FROM openjdk:23-oraclelinux8

COPY ./fonts/*.ttf ./
RUN mkdir -p /usr/share/fonts/truetype/
RUN install -m644 Calibri.ttf /usr/share/fonts/truetype/
RUN install -m644 calibrib.ttf /usr/share/fonts/truetype/
RUN install -m644 calibril.ttf /usr/share/fonts/truetype/
RUN rm ./*.ttf

COPY ./target/catastro-1.0.0.jar /opt/app/catastro-1.0.0.jar
WORKDIR /opt/app
RUN sh -c 'touch catastro-1.0.0.jar'
EXPOSE 8716
ENTRYPOINT ["java", "-jar","catastro-1.0.0.jar"]