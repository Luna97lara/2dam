# Examen Spring

Tenemos una web con Usuarios y estos tienen casas, con direcciones, las Direcciones son únicas por casa, no hace falta comprobarlo.

La aplicacion tengra endpoints publicos y privados a los que solo podrán acceder usuarios autorizados

Se pide:
- 0,5 Pto: Crear un proceso de registro de usuarios, con confirmación por mail.
- 1,5 Pto: Crear un proceso de login: este se hará con dos peticiones
  - la primera donde se recibe el usuario
  - la segunda para la contraseña
  - Si el usuario no está activado se le enviará un mail para que active su cuenta
- 0,5 Pto: Crear un logout.

- 1,5 Pto: Crear un endpoint de usuarios, Es PRIVADO: El objeto usuario q se devuelve no de contener ni contraseña ni nada relacionado con la activación de la cuenta.
  - 0,5 Pto GET /users: devuelve todos los usuarios
  - 0,5 Pto GET /users/{id}: devuelve un usuario por id
  - 0,5 Pto DELETE /users/{id}: elimina un usuario si no tiene casas asociadas

- 6Pto: Crear un endpoint de casas, Es PRIVADO:
  - 0,5 Pto: GET /houses: devuelve todas las casas
  - 0,5 Pto: GET /houses/{id}: devuelve una casa por id
  - 0,5 Pto: GET /houses/{id}/address: devuelve la dirección completa de una casa por id
  - 1,5Pto: GET /houses/mias: devuelve todas las casas del usuario logueado
  - 1,5Pto: POST /houses: crea una casa para el usuario logueado
  - 1PTo: PUT /houses/{id}: actualiza una casa, solo posible para casa que pertenecen al usuario logueado.
  - 0,5 Pto: DELETE /houses/{id}: elimina una casa, puedes eliminar casas de otros usuarios.


- Genera la prueba para el registro de usuarios.
- Genera las pruebas necesarias para cada enpoint en un fichero separado.
