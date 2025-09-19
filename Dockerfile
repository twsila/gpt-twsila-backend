#
# Build stage
#
FROM maven:3-openjdk-17 AS build

# Copy the pom file to home driectory
WORKDIR /home/app
COPY pom.xml .
COPY twsila-common/ /home/app/twsila-common/
COPY twsila-persistence/ /home/app/twsila-persistence/
COPY twsila-security/ /home/app/twsila-security/
COPY twsila-trip/ /home/app/twsila-trip/
COPY twsila-driver/ /home/app/twsila-driver/
COPY twsila-business-owner/ /home/app/twsila-business-owner/
COPY twsila-passenger/ /home/app/twsila-passenger/
COPY twsila-bootstrap/ /home/app/twsila-bootstrap/
RUN mvn dependency:go-offline

COPY twsila-bootstrap/src twsila-bootstrap/src
COPY pom.xml /home/app
RUN mvn -f /home/app/pom.xml clean package -DskipTests

#
# Package stage
#

FROM openjdk:17-slim-buster

ARG AWS_ACCESS_KEY_ID
ARG AWS_SECRET_ACCESS_KEY
ARG SPRING_PROFILE

ENV AWS_ACCESS_KEY_ID=$AWS_ACCESS_KEY_ID
ENV AWS_SECRET_ACCESS_KEY=$AWS_SECRET_ACCESS_KEY
ENV SPRING_PROFILE=$SPRING_PROFILE

COPY --from=build /home/app/twsila-bootstrap/target/twsila-bootstrap-0.0.1.jar /usr/local/lib/twsila.jar
EXPOSE 8080

ENTRYPOINT java -Dspring.profiles.active=${SPRING_PROFILE} \
                -Dspring.cloud.aws.credentials.accessKey=${AWS_ACCESS_KEY_ID} \
                -Dspring.cloud.aws.credentials.secretKey=${AWS_SECRET_ACCESS_KEY} \
                -jar /usr/local/lib/twsila.jar
