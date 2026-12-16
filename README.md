# App4 · Relaciones entre entidades y vistas con Thymeleaf

**Esteban Muñoz**

## 1. Piratas

**Respuesta JSON de GET /api/pirata/1 mostrando su barco.**

![GET /api/pirata/1](capturas/1-api-pirata-1.png)

**La página /piratas con la columna Barco y el cartel SE BUSCA.**

![Página /piratas](capturas/1-pagina-piratas.png)

**La tabla pirata en la base de datos con la columna barco_id.**

![Tabla pirata](capturas/1-tabla-pirata.png)

## 2. Dinosaurios

**Respuesta JSON de GET /api/recinto/1 con sus dinosaurios.**

![GET /api/recinto/1](capturas/2-api-recinto-1.png)

**La página /recintos.**

![Página /recintos](capturas/2-pagina-recintos.png)

### Pregunta de reflexión

**Si agregas un dinosaurio a la lista dinosaurios de un recinto y guardas el recinto, ¿cambia algo en la base de datos? ¿Por qué? ¿Desde qué clase se debe mover un dinosaurio a otro recinto?**

No cambia nada, porque la lista Dinosaurios de Recinto es solo un "reflejo" de la relación que tienen las tablas y JPA la ignora al guardar. Quien guarda de verdad la FK recinto_id es Dinosaurio. Por eso, para mover un dinosaurio de recinto, hay que hacerlo desde Dinosaurio con setRecinto y guardar ese dinosaurio.

## 3. Superhéroes

**El resultado de SELECT * FROM heroe_superpoder; en la base de datos.**

![Tabla heroe_superpoder](capturas/3-tabla-heroe-superpoder.png)

**La página de detalle /heroes/1.**

![Detalle /heroes/1](capturas/3-detalle-heroe-1.png)

**Una búsqueda en la página de héroes que encuentre a los dos héroes que comparten poder.**

![Búsqueda por Vuelo](capturas/3-busqueda-vuelo.png)
