# Toy KMS

Learn Java backend development with Spring framework through a toy key management
service.

## Notes

With a barebones `pom.xml`, Maven can compile
`src/main/java/org/example/toykms/Main.java` and package it into `target/toykms-<version>.jar`.
JAR is a ZIP file. Inspect with `jar tf <.jar file>`.

Execute the main class in a JAR with `java -jar <jar file>`. Maven needs
`maven-jar-plugin` to construct the correct main class manifest in the output
JAR:

```xml
<project>
  <build>
    <plugins>
      <plugin>
        <groupId>org.apache.maven.plugins</groupId>
        <artifactId>maven-jar-plugin</artifactId>
        <version>3.5.1</version>
        <configuration>
          <archive>
            <manifest>
              <!-- full path to main class -->
              <mainClass>org.example.toykms.Main</mainClass>
            </manifest>
          </archive>
        </configuration>
      </plugin>
    </plugins>
  </build>
</project>
```
