FROM eclipse-temurin:17-jre

## 创建目录，并使用它作为工作目录
RUN mkdir -p /sn-module-rule-biz
WORKDIR /sn-module-rule-biz
## 将后端项目的 Jar 文件，复制到镜像中
COPY ./target/sn-module-rule-biz.jar app.jar

## 设置 TZ 时区
## 设置 JAVA_OPTS 环境变量，可通过 docker run -e "JAVA_OPTS=" 进行覆盖
ENV TZ=Asia/Shanghai JAVA_OPTS="-Xms1024m -Xmx1024m"

## 暴露后端项目的 48099 端口
EXPOSE 48099

## 启动后端项目
CMD java ${JAVA_OPTS} -Djava.security.egd=file:/dev/./urandom -jar app.jar
