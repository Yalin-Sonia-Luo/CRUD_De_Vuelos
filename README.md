
# CRUD de Vuelos - Spring Boot

Este proyecto es una aplicación de gestión de vuelos desarrollada con Spring Boot.
Permite realizar operaciones de crear, leer, actualizar y eliminar (CRUD) sobre vuelos, así como listar vuelos activos.

# Tecnologías utilizadas

  - Java 17
  - Spring Boot 3
  - Lombok
  - Jakarta Validation
  - Maven
  - IDE recomendado: IntelliJ IDEA o Eclipse

# Funcionalidades

  Crear vuelos: Permite agregar un nuevo vuelo asegurando que no se repita el nombre de vuelo.

  Listar vuelos: Devuelve todos los vuelos no eliminados, con opción de ordenar por fecha de salida.

  Obtener vuelo por ID: Permite consultar un vuelo específico por su ID, incluyendo su estado de eliminado o activo.

  Actualizar vuelos: Se pueden actualizar todos los datos de un vuelo existente.

  Eliminar/Restaurar vuelos: Permite marcar un vuelo como eliminado o restaurarlo posteriormente, sin borrar la información de la base de datos.

# Validaciones

  Campos obligatorios (nombre, empresa, fechas, lugares)

  Validación de duplicidad de nombres de vuelo

# Respuestas uniformes

Todas las respuestas se devuelven usando un formato estándar (ApiResponse):

  - Success: indica si la operación fue exitosa.
  - Message: mensaje descriptivo.
  - Data: objeto de respuesta.
  - TimeStamp: fecha y hora de la respuesta

 # Endpoints disponibles
 
 
    GET      |  	   /vuelos            |        Listar todos los vuelos
    
    GET      |	      /vuelos/{id}        |	       Obtener un vuelo por ID
    
    POST     |	      /vuelos	          |        Crear un nuevo vuelo
    
    PUT      |	      /vuelos/{id}        |	       Actualizar un vuelo existente
    
    PATCH    |        /vuelos/{id}        |	       Eliminar o restaurar un vuelo

# Ejecutar y probar la API con Postman

    Para interactuar con tu aplicación CRUD de vuelos usando Postman:
    
    1. Iniciar la aplicación
    
    2. Abre tu IDE (IntelliJ IDEA).
    
    3. Ejecuta la clase principal CrudDeVuelosApplication.java.
    
    4. Asegúrate de que el servidor arranca sin errores.
    
    5. Por defecto estará corriendo en: http://localhost:8080.

    6. Abre Postman y crea una nueva colección llamada por ejemplo: CRUD de Vuelos.

    7. Probar los endpoints:
          a) Listar todos los vuelos
              Método: GET
              URL: http://localhost:8080/vuelos
              Enviar → Debe devolver un JSON con todos los vuelos activos (no eliminados).
          
          b) Obtener vuelo por ID
              Método: GET
              URL: http://localhost:8080/vuelos/{id} (reemplaza {id} por el ID real)
              Enviar → Debe devolver un JSON con la información del vuelo.
          
          c) Crear un nuevo vuelo
              Método: POST
              URL: http://localhost:8080/vuelos
              En la pestaña Body, selecciona raw → JSON y escribe un ejemplo de vuelo.

          d) Actualizar un vuelo existente
              Método: PUT
              URL: http://localhost:8080/vuelos/{id}
              En la pestaña Body, selecciona raw → JSON y escribe un ejemplo de vuelo.

          e) Eliminar un vuelo
              Método: Delete
              URL: http://localhost:8080/vuelos/{id}
              Enviar → Debe devolver un JSON indicando que el vuelo se eliminó.

          f) Restaurar un vuelo
              Método: Patch
              URL: http://localhost:8080/vuelos/{id}
              Enviar → Debe devolver un JSON indicando que el vuelo se restauró.


# Ejemplo de creación de vuelo (POST /vuelos)

    {
      "nombreVuelo": "IB1234",
      "empresa": "Iberia",
      "lugarSalida": "Madrid",
      "lugarLlegada": "Barcelona",
      "fechaSalida": "2026-01-15",
      "fechaLlegada": "2026-01-15"
    }
    
# Respuesta:

    {
      "succes": true,
      "message": "Vuelo creado",
      "data": {
        "id": 11,
        "nombreVuelo": "IB1234",
        "empresa": "Iberia",
        "lugarSalida": "Madrid",
        "lugarLlegada": "Barcelona",
        "fechaSalida": "2026-01-15",
        "fechaLlegada": "2026-01-15"
      },
      "timeStamp": "2025-12-28T17:22:59"
    }
    
