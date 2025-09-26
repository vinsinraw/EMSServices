FROM openjdk:17

WORKDIR /app

COPY ./tarket/EMSService.jar /app

EXPOSE 8080

CMD ["java", "-jar", EMSService.jar]