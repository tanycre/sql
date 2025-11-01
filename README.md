# sql-generator

<span style="color:red;"><h4>用户须知</h4></span>

1. 新生成的工程，用IDEA打开后，建议重新选择 Maven 插件中的 profiles，如下：   
![r9vQbY](https://static.yximgs.com/bs2/infra-docs/liushilong/r9vQbY.png)
2. api及runner模块中的application.yml文件中的 spring.profiles.active 被替换成了 dev，建议改成如下变量，以适应pipeline打包：
```yaml
spring:
  profiles:
    active: @mvn.profile.active@
```
具体的`@mvn.profile.active@`作用见文档：[不同环境的yaml配置是如何激活的？](https://infra.corp.kuaishou.com/01-framework/10-ksboot/04-ksboot-faq.html#%E4%B8%8D%E5%90%8C%E7%8E%AF%E5%A2%83%E7%9A%84yaml%E9%85%8D%E7%BD%AE%E6%98%AF%E5%A6%82%E4%BD%95%E6%BF%80%E6%B4%BB%E7%9A%84)

3.新生成工程编译等checkstyle不通过，参考：[[KsBoot 修复Checkstyle]](https://halo.corp.kuaishou.com/help/docs/0b4f6c98e31ab5ebd3035555586a3c1a#%E9%80%9A%E8%BF%87%E8%84%9A%E6%89%8B%E6%9E%B6%E7%94%9F%E6%88%90%E5%B7%A5%E7%A8%8B%E5%90%8E-%E6%89%93%E5%8C%85%E6%97%B6%E4%B8%BA%E4%BB%80%E4%B9%88%E6%8F%90%E7%A4%BA-checkstyle-%E5%A4%B1%E8%B4%A5)

<h4>KsBoot 文档</h4>

**必看文档**
* [[配置说明]](https://infra.corp.kuaishou.com/01-framework/10-ksboot/00-ksboot-overview/01-ksboot-configuration.html)
* [[部署教程]](https://infra.corp.kuaishou.com/01-framework/10-ksboot/02-ksboot-guide/10-ksoot-deploy.html)
* [[常见问题]](https://infra.corp.kuaishou.com/01-framework/10-ksboot/04-ksboot-faq.html)
* [[必读开发文档]](https://docs.corp.kuaishou.com/d/home/fcADKn8igpCj_ddYMR6uztiEM)

**参考文档**
* [[需求收集]](https://git.corp.kuaishou.com/ks/kuaishou-spring-boot/-/issues)
* [[更新日志]](https://infra.corp.kuaishou.com/01-framework/10-ksboot/03-ksboot-plan/00-ksboot-release-notes.html)
* [[代码示例]](http://ksurl.cn/dbWDczNf)
* [[runner示例]](https://git.corp.kuaishou.com/infra/infra-java-archetypes/-/tree/master/ks-boot-archetype-modules/src/main/resources/archetype-resources/__projectName__-runner/src/main/java/runner)


<h4>上线脚本</h4>

**SDK 发布**
```bash
mvn clean deploy -P release-sdk
```

**Api 本地打包 & 测试环境运行示例**
```bash
mvn clean package -P prod -Dmaven.source.skip=true -pl sql-generator-api -am
java -jar sql-generator-api/target/sql-generator-api.jar
```

**Runner 本地打包 & 测试环境运行示例**
```bash
mvn clean package -P prod -Dmaven.source.skip=true -pl sql-generator-runner -am
java -cp sql-generator-runner/target/dependency/*:sql-generator-runner/target/sql-generator-runner.jar com.kuaishou.framework.runner.ScheduledTaskStarter com.kuaishou.infra.demo.runner.task.ExampleTask
```
