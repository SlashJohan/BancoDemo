Proyecto: BancoDemoJava

Objetivo: Programa en Java que permite registrar clientes en una base de datos SQL Server utilizando procedimientos almacenados.


Requisitos previos

JDK 17 o superior (usa JDK 24 en este caso)
SQL Server Express con base de datos BancoDemo
Conector JDBC de Microsoft (mssql-jdbc-13.2.1.jre11.jar)
Librería de autenticación (mssql-jdbc_auth-13.2.1.x64.dll)



Cómo compilar y ejecutar el proyecto

Abrir terminal en la raíz del proyecto

Compilar:

javac -cp "lib/mssql-jdbc-13.2.1.jre11.jar;src" -d out src/*.java

Ejecutar:

java --enable-native-access=ALL-UNNAMED -cp "lib/mssql-jdbc-13.2.1.jre11.jar;out" Main