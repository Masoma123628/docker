FROM mcr.microsoft.com/playwright:v1.43.1-jammy

# Install Java (e.g., OpenJDK 17)
RUN apt-get update && apt-get install -y openjdk-17-jdk

# Set JAVA_HOME environment variable
ENV JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64
ENV PATH=$JAVA_HOME/bin:$PATH

# (Optional) Install Gradle or Maven if needed
# RUN apt-get install -y gradle

CMD [ "bash" ]
