# FSAD End Exam Hibernate Project

This Maven project demonstrates a persistent `Project` entity using Hibernate and MySQL.

## Project details
- Package: `com.klef.fsad.exam`
- Entity class: `Project`
- Client class: `ClientDemo`
- Database name: `fsadendexam`
- ORM: Hibernate with MySQL database

## Build and run
1. Open a terminal in `C:\FSAD\LABENDSEM`
2. Run `mvn clean package`
3. Run the jar:
   `java -jar target/fsadendexam-1.0-SNAPSHOT.jar`

## Eclipse import
1. Open Eclipse
2. `File` → `Import...`
3. Choose `Maven` → `Existing Maven Projects`
4. Select `C:\FSAD\LABENDSEM`
5. Finish and run `ClientDemo.java`

## Notes
This project uses MySQL on `localhost:3306` with database name `fsadendexam`.
The current credentials in `src/main/resources/hibernate.cfg.xml` are:
- username: `root`
- password: `Yesh@1625Reddy`

MySQL does not create a local database file inside `C:\FSAD\LABENDSEM`, so it is normal if you do not see one.
If MySQL is running on a different host or port, edit the JDBC URL in `hibernate.cfg.xml` accordingly.
