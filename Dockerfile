
# Stage 1: Build the application
FROM maven:3-eclipse-temurin-21-noble AS build

WORKDIR /app

COPY pom.xml .
COPY src ./src

RUN mvn -B clean package -DskipTests


# Stage 2: Run the application on Tomcat
FROM tomcat:9.0-jdk21-temurin-noble

# Remove default Tomcat applications
RUN rm -rf /usr/local/tomcat/webapps/*

# Deploy the WAR file as the root application
COPY --from=build /app/target/campus-event-portal.war /usr/local/tomcat/webapps/ROOT.war

# Render web service port
EXPOSE 10000

# Configure Tomcat to use Render's PORT
CMD ["sh", "-c", "sed -i \"s/port=\\\"8080\\\"/port=\\\"${PORT:-10000}\\\"/\" \"$CATALINA_HOME/conf/server.xml\" && exec catalina.sh run"]
