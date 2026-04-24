FROM openjdk:17
COPY out/artifacts/BankofKigali_jar/BankofKigali.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]