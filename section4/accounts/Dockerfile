#Start with a base image containing Java runtime
FROM openjdk:24-jdk-bookworm

# Information around who maintains the image
MAINTAINER ajaybank.com

# Add application jar to the image
copy target/accounts-0.0.1-SNAPSHOT.jar accounts-0.0.1-SNAPSHOT.jar

# Execute the application
ENTRYPOINT ["java","-jar","accounts-0.0.1-SNAPSHOT.jar"]
