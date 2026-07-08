# App de e-commerce - Listado de productos (Mobile Testing - Actividad 3)

Este proyecto es la funcionalidad que pide la Actividad 3 de Mobile Testing. Es una
aplicación hecha en Kotlin que se conecta a una API externa, trae el listado de
productos y lo muestra por consola.

## Qué hace

1. Se conecta a la API: `https://jsonkeeper.com/b/MX0A`
2. Trae el JSON con la lista de productos.
3. Convierte ese JSON en objetos de Kotlin.
4. Muestra por consola el nombre y el precio de cada producto (y si está en stock).

Como dice la consigna, no hace falta una interfaz detallada, así que el resultado
se muestra directamente por consola.

## Tecnologías usadas

- **Kotlin** como lenguaje.
- **OkHttp** para hacer la conexión a la API.
- **Gson** para leer el JSON y pasarlo a objetos.

## Cómo correrlo

Lo más fácil es abrir la carpeta del proyecto con **IntelliJ IDEA** o **Android Studio**.
El IDE descarga solo las dependencias y después se ejecuta desde el botón de Run.

También se puede correr desde la terminal (si tenés Gradle instalado):

```
gradle run
```

## Ejemplo de salida

```
Listado de productos:
---------------------------------------------
iPhone 13 - 999.99 USD  (En stock)
Samsung Galaxy S21 - 899.99 USD  (En stock)
Google Pixel 6 - 799.99 USD  (Sin stock)
---------------------------------------------
Total de productos: 3
```
