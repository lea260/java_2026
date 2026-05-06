FROM tomcat:10.1-jdk21-temurin

# Instalamos Maven dentro del contenedor para poder compilar ahí mismo
RUN apt-get update && apt-get install -y maven

# Eliminamos las apps por defecto para que nuestra app sea la principal
RUN rm -rf /usr/local/tomcat/webapps/*

WORKDIR /workspaces/app
# ENV CATALINA_OPTS="-agentlib:jdwp=transport=dt_socket,address=*:8000,server=y,suspend=n"
EXPOSE 8080