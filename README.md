# Proyecto de Evaluación Práctica 2° Parcial  
**Análisis funcional de tweets en Java**

## Estructura del proyecto
El proyecto está organizado en capas y paquetes según lo solicitado:
ProyectoTweetsFuncional/ 
  ├── data/ 
  │ └── tweets.csv 
  ├── output/
  │ ├── tweets_limpios.txt 
  │ └── resumen_estadisticas.txt ├── src/ 
  │ ├── app/ 
  │ │ └── Main.java 
  │ ├── model/ 
  │ │ └── Tweet.java 
  │ ├── service/ 
  │ │ ├── TweetLoader.java 
  │ │ ├── TextTransformService.java
  │ │ └── TweetAnalyticsService.java 
  │ └── report/ 
    │ └── ReportGenerator.java

## Descripción de las capas

### `model/Tweet.java`
- Clase de datos que representa un tweet.
- Atributos: `id`, `entidad`, `sentimiento`, `texto`.
- Incluye getters y `toString()`.
- **No contiene lógica de análisis.**

### `service/TweetLoader.java`
- Método `crearLectorTweets(String rutaArchivo) : Supplier<List<Tweet>>`.
- Usa **Supplier** para cargar los tweets desde el archivo CSV.
- Maneja el parsing de las columnas y devuelve una lista de objetos `Tweet`.

### `service/TextTransformService.java`
- Método `transformarTweets(List<Tweet>, Function<Tweet,Tweet>)`.
- Aplica una **Function** para transformar el texto de cada tweet (ejemplo: eliminar menciones `@usuario`).
- Implementado con **Streams** (`map`, `collect`).

### `service/TweetAnalyticsService.java`
- Método `procesarTweets(List<Tweet>, Function<Tweet,Tweet>, Consumer<Tweet>)`.
  - Combina **Function + Consumer** en un pipeline con Streams.
- Método `calcularPromedioLongitud(List<Tweet>, String sentimiento) : double`.
  - Calcula el promedio de longitud de los tweets filtrados por sentimiento.
- Método `contarTweetsPorSentimiento(List<Tweet>) : Map<String,Long>`.
  - Devuelve un mapa con el conteo de tweets por sentimiento.

### `report/ReportGenerator.java`
- Método `guardarTweetsLimpios(List<Tweet>, String rutaSalida)`.
- Método `guardarResumenEstadisticas(String resumen, String rutaSalida)`.
- Se encarga de escribir los resultados en archivos dentro de la carpeta `output`.

### `app/Main.java`
- Define un **Runnable** (`pipelinePrincipal`) que orquesta todo el flujo:
  1. Cargar datos con `Supplier`.
  2. Transformar tweets con `Function`.
  3. Guardar resultados con `ReportGenerator`.
  4. Calcular estadísticas con Streams.
- Ejecuta el pipeline desde `main`.


## ⚙️ Uso de interfaces funcionales
- **Supplier** → `TweetLoader.crearLectorTweets` para cargar datos.  
- **Function** → Transformaciones de texto (`limpiarArrobas`).  
- **Consumer** → Procesamiento final de tweets (`procesarTweets`).  
- **Runnable** → Pipeline principal en `Main`.  


## Evidencia de Streams
- Uso de `.stream()`, `.map()`, `.filter()`, `.forEach()`, `.mapToInt()`, `.collect()` en los métodos de análisis y transformación.


## Declaratoria de uso de IA generativa
Si usé  herramientas de IA generativa (Copilot y ChatGpt) para:
- Generar ejemplos de código y expresiones regulares.
- Explicar errores de parsing en el CSV.
- Sugerir mejoras en la organización del proyecto y README.

Todo el código fue revisado, comprendido y probado antes de entregarse.  
Soy responsable de su funcionamiento.


## Conclusión
El proyecto cumple con:
- Organización en paquetes.  
- Uso de Supplier, Function, Consumer, Runnable.  
- Procesamiento con Streams.  
- Generación de reportes en archivos TXT.  
- Documentación básica (README + comentarios).  
