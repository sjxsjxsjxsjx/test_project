# 1. 选择基础镜像（必须和项目的 Java 版本一致！）
# 例如：项目用 Java 17 就选 openjdk:17-jdk-slim；用 Java 11 就选 openjdk:11-jdk-slim
FROM openjdk:21-jdk-slim

# 2. 设置工作目录（Docker 容器内的代码存放路径，自定义即可）
WORKDIR /app 

# 3. 复制 pom.xml 到容器，提前下载依赖（利用 Docker 缓存加速后续构建）
COPY pom.xml .
# 执行 Maven 命令下载依赖（-B 表示批处理模式，避免交互）
RUN ./mvnw dependency:go-offline -B 

# 4. 复制源代码到容器（只复制 src 目录，因为依赖已提前下载）
COPY src ./src 

# 5. 打包项目（生成 Jar 包到 target 目录，-DskipTests 跳过测试加快打包）
RUN ./mvnw package -DskipTests -B 

# 6. 暴露端口（必须和 Spring Boot 配置的 server.port 一致，默认 8080）
# 查看项目的 application.yml 或 application.properties 中的 server.port
EXPOSE 8080 

# 7. 启动命令（运行打包好的 Jar 包，替换为你的实际 Jar 包名！）
# 本地执行 mvn clean package 后，去 target 目录看生成的 Jar 包名（例如：demo-0.0.1-SNAPSHOT.jar）
CMD ["java", "-jar", "target/customer-managementone-0.0.1-SNAPSHOT.jar"]