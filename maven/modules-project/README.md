# modules-project

Demonstrates the usage of PMD via its API and Maven using Java modules.

It creates a custom rule to count method declarations and executes PMD
programmatically ([PMD Java API](https://docs.pmd-code.org/latest/pmd_userdocs_tools_java_api.html)).

Build and run it with:

```shell
./mvnw clean package
java --module-path target/classes:target/lib \
     --add-modules ALL-MODULE-PATH,java.sql \
     --module net.sourceforge.pmd.examples.maven.modules/net.sourceforge.pmd.examples.maven.modules.Main \
     src/main/java
```
