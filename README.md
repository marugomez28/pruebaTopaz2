#Prueba tecnica desarrollador junior 

##Requisitos Previos
* Java 17 (JDK)
* SQL Server (Express o Developer)
* Maven o Gradle 
* Utilice el ID Intellij el cual ya via con sprintboot descargardo 

## 1 Base de datos 
El proyecto requiere una base de datos la cual se llama LibrosDb
*  En la raiz de este programa encontrara database_script.sql
*  Ejecute el contenido en el cliente sql
## 2 enpoint para probar con postman
Método:** POST**
URL: http://localhost:8080/api/libros
{
    "nombre": "Cien años de soledad",
    "autor": "Gabriel García Márquez",
    "costo": 45.50,
    "descripcion": "Una obra maestra de la literatura.",
    "fechaPublicacion": "1967-05-30",
    "numeroEjemplares": 10
}
Metodo GET: Listar todo
URL: http://localhost:8080/api/libros

Metodo GET: Listar por id
URL: http://localhost:8080/api/libros/2

Método: PUT
URL: http://localhost:8080/api/libros/1 (el número al final es el ID)

Metodo DELET: eliminar
URL: http://localhost:8080/api/libros/2
