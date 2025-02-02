FROM openjdk:17
EXPOSE 8080
ADD target/k8sstarter.jar k8sstarter.jar
ENTRYPOINT [ "java" ,"-jar","k8sstarter.jar"] 