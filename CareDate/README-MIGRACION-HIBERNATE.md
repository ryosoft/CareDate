# CareDate — Migración a Hibernate (MySQL)

Este proyecto fue reestructurado a la convención de Maven (`src/main/java` y `src/main/resources`) y migrado a **Hibernate** usando **MySQL**.

## Configuración de base de datos
Edita `src/main/resources/hibernate.cfg.xml` si tus credenciales cambian.

- URL: `jdbc:mysql://localhost:3306/pro_cd?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=America/Mexico_City`
- Usuario: `root`
- Password: `n0m3l0`
- Dialecto: `org.hibernate.dialect.MySQL8Dialect`
- `hbm2ddl.auto=update` (en producción usa `validate` o `none`).

## Dependencias clave (pom.xml)
- `org.hibernate.orm:hibernate-core:6.5.2.Final`
- `jakarta.persistence:jakarta.persistence-api:3.1.0` (scope provided)
- `com.mysql:mysql-connector-j:8.3.0`
- `org.slf4j:slf4j-simple:2.0.13`

## Notas
- Las clases `jdbc.impl.*` ahora tienen implementaciones sobre Hibernate (transaccionales) conservando las mismas interfaces para minimizar cambios en GUI.
- Las entidades en `model/` fueron anotadas con JPA.
- `util/HibernateUtil` inicializa el `SessionFactory` desde `hibernate.cfg.xml`.

## Compilar y ejecutar
```bash
mvn -q -e -DskipTests package
java -cp target/CareDate-1.0-SNAPSHOT.jar:$(mvn -q -Dexec.classpathScope=runtime -DincludeScope=runtime -Dexec.printClasspath=true --non-recursive -Dexec.executable=echo org.codehaus.mojo:exec-maven-plugin:3.1.0:exec) Main
```
(ajusta la clase principal si cambia el paquete de `Main.java`).
