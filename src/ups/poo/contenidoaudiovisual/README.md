# Proyecto Contenido Audiovisual

La explicación completa y actualizada está en [el README principal](../../../../README.md).
Incluye instalación clases métodos ajuste MVC serialización pruebas JUnit y cobertura.

## Descripción

Este proyecto fue realizado en Java con el objetivo de practicar y entender mejor la Programación Orientada a Objetos.

En el programa se crearon diferentes tipos de contenidos audiovisuales, como películas, series, documentales, videos musicales y reels de TikTok.

También se utilizaron conceptos como herencia, polimorfismo, agregación y composición.

## Contenido del proyecto

El proyecto tiene una clase base llamada `ContenidoAudiovisual`, de la cual se crean diferentes clases hijas.
El punto de entrada de la aplicación es `MainContenidoAudiovisual`.

Las clases utilizadas son:

* `ContenidoAudiovisual`
* `Pelicula`
* `SerieDeTV`
* `Documental`
* `VideoMusical`
* `ReelTikTok`
* `Actor`
* `Temporada`
* `Investigador`
* `Artista`
* `Influencer`
* `CatalogoContenidos`

`Temporadas` y `RelsTiktok` se conservan como adaptadores obsoletos para mantener
compatibles los estados guardados antes del cambio de nombres. El código de la
aplicación utiliza `Temporada` y `ReelTikTok`.

## Arquitectura MVC

* **Modelo (`modelo`):** entidades serializables, atributos y relaciones entre
  contenidos. Los getters permiten consultar los datos desde la vista.
  `getTipo()` mantiene el comportamiento polimórfico de las subclases.
  `CatalogoContenidos` conserva en memoria la lista actual de contenidos.
  También busca contenidos por título o ID, cambia títulos y elimina contenidos.
  `FabricaContenidosEjemplo` construye los ejemplos complementarios.
* **Persistencia (`modelo.persistencia`):** `LectorContenidoCsv` lee los registros
  del archivo y `ConversorContenidoCsv` valida su esquema y los convierte en
  entidades. `AnalizadorCsv` interpreta comillas y separadores. `ArchivoEstado`
  guarda el catálogo completo en un archivo binario mediante serialización.
* **Vista (`vista`):** `FormateadorTextoContenido` prepara las líneas de texto y
  `ContenidoVista` muestra el menú, los contenidos y los mensajes. `EntradaConsola`
  solicita datos al usuario y valida su formato numérico.
* **Controlador (`controlador`):** `ContenidoControlador` solicita la carga al
  contrato `FuenteContenidos` y entrega los contenidos a `VistaContenidos`.
  También solicita el guardado del catálogo y entrega a la vista los mensajes
  de éxito y los errores de lectura o escritura. Su bucle de interacción conecta
  las opciones del menú con las operaciones del modelo.
* **Arranque (`aplicacion`):** `MainContenidoAudiovisual` configura las rutas y crea
  las clases de persistencia, la vista y el controlador para iniciar la aplicación.

La impresión se realiza en la vista. Los modelos conservan operaciones propias
como `agregarTemporada` y `agregarInvestigador`; el lector conserva la lógica de
acceso al CSV.

## Menú interactivo de consola

Ejecutar `MainContenidoAudiovisual` carga los contenidos y abre el menú:

| Opción | Acción |
| --- | --- |
| 1 | Listar los contenidos y sus identificadores. |
| 2 | Buscar por parte del título, sin distinguir mayúsculas. |
| 3 | Cambiar el título de un contenido por su ID. |
| 4 | Eliminar un contenido por su ID. |
| 5 | Cargar otro CSV y reemplazar el catálogo actual. |
| 6 | Guardar el catálogo, con posibilidad de elegir otro destino. |
| 0 | Guardar el estado actual y salir. |

En las rutas, Enter conserva la ruta actual. Una carga fallida no reemplaza el
catálogo. Un guardado fallido mantiene abierto el menú para elegir otra ruta.
La ruta elegida después de un guardado correcto se utiliza al salir.

Los números inválidos se vuelven a solicitar; los títulos vacíos, los IDs
inexistentes y las rutas inválidas se informan al usuario. El final de la entrada
también finaliza la sesión e intenta guardar el estado. Si falla la carga inicial,
no se abre el menú ni se sobrescribe un estado anterior con un catálogo vacío.

La carga de CSV crea los objetos de negocio y sus relaciones. El menú permite
consultarlos y modificarlos en memoria; `ArchivoEstado` guarda ese estado actual.

## Principios SOLID

### Responsabilidad única (SRP)

Cada componente agrupa un único motivo de cambio:

| Clase | Responsabilidad |
| --- | --- |
| Entidades del modelo | Mantener los datos y relaciones de cada entidad. |
| `CatalogoContenidos` | Mantener y manipular el catálogo actual en memoria. |
| `FabricaContenidosEjemplo` | Construir los contenidos de ejemplo. |
| `AnalizadorCsv` | Interpretar la sintaxis de registros CSV. |
| `LectorContenidoCsv` | Leer el archivo y contextualizar los errores con su ruta y registro. |
| `ConversorContenidoCsv` | Validar el esquema y convertir campos en entidades. |
| `FuenteContenidosConComplementos` | Combinar la fuente principal con contenidos complementarios. |
| `ArchivoEstado` | Persistir el catálogo en un archivo de estado. |
| `FormateadorTextoContenido` | Definir la representación textual de los contenidos. |
| `ContenidoVista` | Escribir las líneas y mensajes en consola. |
| `EntradaConsola` | Solicitar entradas y validar su formato. |
| `ContenidoControlador` | Coordinar las operaciones solicitadas sobre el catálogo y la vista. |
| `MainContenidoAudiovisual` | Configurar rutas y conectar las implementaciones. |
| Adaptadores de compatibilidad | Mantener legibles los nombres y formatos serializados anteriores. |

El controlador coordina la carga y el guardado, pero no analiza CSV, construye
ejemplos ni realiza escritura directa en archivos o consola.

### Abierto/cerrado (OCP)

`ConversorContenidoCsv` busca el creador de cada tipo en un registro de
`CreadorContenidoCsv`. Un tipo adicional se incorpora con `registrarTipo`, sin
agregar casos a un `switch` ni modificar el lector o el controlador. Cada creador
recibe un `RegistroContenidoCsv` inmutable con getters descriptivos.

Por ejemplo, para habilitar videos musicales con los campos comunes del CSV:

```java
ConversorContenidoCsv conversor = new ConversorContenidoCsv();
conversor.registrarTipo("VIDEO_MUSICAL", registro -> new VideoMusical(
        registro.getTitulo(), registro.getDuracionEnMinutos(), registro.getGenero(),
        registro.getEstudio(), registro.getPlataforma(), new String[0]));
FuenteContenidos fuente = new LectorContenidoCsv(conversor);
```

Este ejemplo crea videos sin artistas. Cada creador adicional valida las
relaciones que admita. Para otro esquema de columnas se inyecta otra
implementación de `ConversorRegistroCsv`.

La presentación se extiende con `FormateadorTextoContenido.registrarFormato`.
El formato de una subclase tiene prioridad sobre el de sus clases base.

### Sustitución de Liskov (LSP)

Todas las subclases conservan los getters y setters de `ContenidoAudiovisual` y
devuelven un tipo no nulo ni vacío. El catálogo acepta
`List<? extends ContenidoAudiovisual>`, lo que permite recibir listas de subclases
sin conversiones de tipo. Los contenidos se presentan y serializan a través de
la clase base, conservando sus tipos concretos e identificadores.

Las fuentes pueden devolver listas de solo lectura. El catálogo copia su
estructura y una carga fallida conserva el estado anterior. Los errores de las
implementaciones alternativas siguen los contratos de sus interfaces.

### Segregación de interfaces (ISP)

* `FuenteContenidos`: solo lectura de contenidos.
* `AlmacenEstado`: solo guardado del catálogo.
* `CreadorContenidoCsv`: solo creación de un contenido a partir de un registro.
* `FormateadorContenido`: solo generación de líneas de texto.
* `ConversorRegistroCsv`: validación del encabezado y conversión de sus registros.
* `VistaContenidos`: presentación de contenidos, mensajes y errores, que son las
  operaciones utilizadas por el controlador.
* `EntradaUsuario`: lectura de texto y enteros, con final de entrada explícito.
* `MenuContenidos`: presentación del menú, separada de la salida de contenidos.

No se exige a una fuente implementar guardado ni a un formateador acceder a archivos.

### Inversión de dependencias (DIP)

El constructor de `ContenidoControlador` recibe `FuenteContenidos`, `AlmacenEstado`
y `VistaContenidos`. `LectorContenidoCsv` recibe un `ConversorRegistroCsv` y
`ContenidoVista` recibe un `FormateadorContenido`. El `main` conecta las
implementaciones concretas mediante sus constructores. Las pruebas utilizan
fuentes, almacenes, vistas y formateadores alternativos sin modificar estas clases.

### Pruebas opcionales de desarrollo

La suite está en `test/`, organizada por los paquetes de producción, y no forma
parte de la compilación normal de Eclipse. La aplicación utiliza únicamente Java
estándar y se puede compilar y ejecutar sin estas herramientas.
Utiliza JUnit Jupiter 6.1.3, casos parametrizados y directorios temporales de
JUnit. Las suites manuales de `pruebas/` fueron sustituidas por estas pruebas.

| Área | Casos verificados |
| --- | --- |
| Modelo | Subtipos, identificadores, cambios de atributos, composición, agregación, listas protegidas, búsquedas y edición. |
| Compatibilidad | Adaptadores antiguos, campos serializados históricos y referencias compartidas de una muestra del formato anterior. |
| CSV | UTF-8/BOM, comillas, comas y saltos de línea, registros vacíos, columnas faltantes, números límite, relaciones inválidas y extensiones. |
| Persistencia | Guardado y reemplazo, catálogo vacío, carpetas nuevas, errores de escritura y conservación del archivo anterior. |
| Vista | Formatos por tipo, subclases, canales de salida, menú, entrada inválida, desbordamiento numérico y fin de entrada. |
| Controlador | Coordinación mediante interfaces, estado actual, recuperación de errores, todas las opciones del menú y acciones incompletas. |
| Arranque | Rutas predeterminadas y explícitas, ejecución interactiva y códigos de salida en procesos aislados. |

Solo para ejecutar esta suite, configura `JAVA_HOME` con un JDK 17 o superior.
Desde la raíz del proyecto:

```powershell
cd test
.\mvnw.cmd clean verify
```

En Linux/macOS, desde `test/`, se utiliza `./mvnw clean verify`. El wrapper fija
Maven 3.10.2 y descarga sus dependencias en la primera ejecución. Su configuración
está en `test/pom.xml`; no se utiliza al importar la aplicación como proyecto Java.

Para ejecutar solamente las pruebas: `.\mvnw.cmd test`.
Para una clase: `.\mvnw.cmd -Dtest=CatalogoContenidosTest test`.

JaCoCo genera los informes en:

* `test/target/site/jacoco/index.html`: cobertura por paquete, clase y línea.
* `test/target/site/jacoco/jacoco.xml`: informe procesable.
* `test/target/surefire-reports/`: resultados JUnit, incluidos fallos y excepciones.

`verify` falla si la cobertura global baja de **95 % de líneas** o **85 % de
ramas**, o si queda alguna clase ejecutable sin ejercitar. No se excluye código
de producción del análisis de cobertura.

La ejecución verificada con JDK 26 obtuvo **155 pruebas aprobadas**, sin fallos
ni omisiones, **99,13 % de líneas**, **97,70 % de ramas** y **27 de 27 clases
ejercitadas**. La cobertura no equivale a una garantía de ausencia de errores:
no se simulan fallos internos del sistema de archivos que impidan eliminar un
temporal, ni un terminal nativo real. Los subprocesos sí verifican los resultados
de arranque y error, aunque sus instrucciones no se suman a la cobertura del
proceso de pruebas.

## Código limpio y refactorización

* Los nombres del dominio usan singular para cada entidad (`Temporada`,
  `ReelTikTok`) y los atributos y variables siguen `camelCase`.
* Los métodos expresan su operación: `agregarInfluencer`, `getDescripcion`,
  `leerNombresActores`, `reemplazarContenidos` y `guardarEstado`.
* El conversor identifica las columnas con nombres de un `enum`, evitando índices
  numéricos dispersos y repeticiones del encabezado.
* La validación de textos y números, la separación de valores y la presentación
  de datos comunes se realizan con métodos reutilizables.
* La creación de ejemplos, el análisis de CSV y la persistencia del estado tienen
  responsabilidades separadas. El controlador coordina estas operaciones.
* Los comentarios explican la composición y la compatibilidad del formato
  serializado. Se eliminaron etiquetas redundantes de atributos, constructores,
  getters y setters.

Los nombres históricos del formato serializado permanecen estables aunque los
atributos del código cambien. Esto permite leer estados anteriores sin perder
los nombres de artistas, las temporadas ni los influencers. Los métodos antiguos
que cambiaron de nombre quedan marcados con `@Deprecated` y delegan en los nuevos.

## Relaciones entre las clases

En el proyecto se utilizaron diferentes relaciones entre clases.

### Composición

Se utilizó composición en:

* `Pelicula` con `Actor`
* `VideoMusical` con `Artista`

En estos casos, la clase principal se encarga de crear los objetos que necesita.

Por ejemplo, una película recibe los nombres de los actores y crea los objetos `Actor` dentro de la misma clase.

```java
this.actores = Arrays.stream(nombresActores)
        .map(Actor::new)
        .toArray(Actor[]::new);
```

### Agregación

También se utilizó agregación en:

* `SerieDeTV` con `Temporada`
* `Documental` con `Investigador`
* `ReelTikTok` con `Influencer`

En estos casos, primero se crea el objeto y después se agrega a la clase correspondiente.

Ejemplo:

```java
Investigador investigador1 = new Investigador("Juan Pérez");

documental.agregarInvestigador(investigador1);
```

## Stream y map

También se utilizó `Stream` y `map()` para trabajar con varios objetos y obtener la información que necesitamos.

Por ejemplo:

```java
Arrays.stream(pelicula.getActores())
        .map(actor -> actor.getNombre())
        .forEach(salida::println);
```

Este ejemplo se puede utilizar en la salida de consola, donde `salida` es su `PrintStream`.
Se recorren los actores y se muestra solamente el nombre de cada uno.

## Lectura de datos desde CSV

`modelo.persistencia.LectorContenidoCsv.leerContenidos(Path archivo)` devuelve una
`List<ContenidoAudiovisual>` con películas, series y documentales creados desde
un archivo UTF-8. Como `ContenidoAudiovisual` es abstracta, se inicializa a través
de sus subclases.

El archivo de ejemplo es `datos/contenidos.csv`, ubicado en la raíz del proyecto.
La primera fila debe contener estas nueve columnas, en este orden:

```csv
tipo,titulo,duracionEnMinutos,genero,estudio,plataforma,actores,temporadas,investigadores
PELICULA,Avatar,125,Accion,20th Century Studios,Netflix,Belén Veintimilla|David Cantos,,
SERIE,Arcane,1440,Fantasy,Riot Games,Disney,,1:12|2:12,
DOCUMENTAL,Cosmos,45,Science,Astronomy,Facebook,,,Juan Pérez|Marianela Messi
```

* Por defecto, `tipo` admite `PELICULA`, `SERIE` y `DOCUMENTAL`, sin distinguir
  mayúsculas. Los tipos adicionales se configuran con `registrarTipo`.
* Los actores e investigadores se separan con `|`. Este carácter se reserva como
  separador y no se utiliza dentro de sus nombres.
* Las temporadas usan `numero:episodios`, separadas con `|`.
* La duración, el número de temporada y la cantidad de episodios deben ser enteros
  positivos. El título, el género, el estudio y la plataforma son obligatorios.
* Las columnas de relaciones que no correspondan al tipo se dejan vacías.
  También se permiten contenidos sin actores, temporadas o investigadores.
* Los campos que contengan comas, comillas o saltos de línea se encierran entre
  comillas dobles. Una comilla dentro del campo se escribe como `""`.
* Se eliminan espacios al inicio y al final de los campos y nombres, y se omiten
  líneas vacías.

Los creadores iniciales de `ConversorContenidoCsv`, `crearPelicula`, `crearSerieDeTV`
y `crearDocumental`, construyen cada subclase. `leerNombresActores` obtiene los
nombres y el constructor de `Pelicula` crea
los objetos `Actor`, conservando la composición. `leerTemporadas` y
`leerInvestigadores` crean los objetos que se agregan a su serie o documental.
La clase que representa una temporada se llama `Temporada`.

Ejemplo de arranque a través del controlador:

```java
ContenidoVista vista = new ContenidoVista();
FuenteContenidos fuente = new FuenteContenidosConComplementos(
        new LectorContenidoCsv(), FabricaContenidosEjemplo::crearComplementarios);
ContenidoControlador controlador = new ContenidoControlador(fuente, new ArchivoEstado(), vista);
controlador.iniciar(Paths.get("datos", "contenidos.csv"));
```

Los errores de formato producen una `IOException` con el archivo y el número de
registro. Un registro puede ocupar varias líneas si contiene un campo entre
comillas con saltos de línea. Los errores de acceso al archivo también se
propagan como `IOException`.

## Guardado del estado del sistema

`ContenidoControlador.guardarEstado(Path archivo)` guarda el catálogo que se
mantiene en memoria y devuelve `true` si la escritura termina correctamente.
Se conservan la lista de contenidos, sus atributos e identificadores y sus
actores, temporadas, investigadores, artistas e influencers. Los cambios hechos
a los objetos después de cargar el CSV se incluyen al guardar el estado actual.

El controlador delega la escritura a
`modelo.persistencia.ArchivoEstado.guardarEstado(Path, CatalogoContenidos)`.
Esta clase utiliza `ObjectOutputStream` y escribe primero un archivo temporal en
el directorio de destino. Cuando termina la serialización, reemplaza el archivo
anterior. Los directorios de destino se crean si no existen.

Ejemplo de carga y guardado del estado actual:

```java
FuenteContenidos fuente = new FuenteContenidosConComplementos(
        new LectorContenidoCsv(), FabricaContenidosEjemplo::crearComplementarios);
ContenidoControlador controlador = new ContenidoControlador(
        fuente, new ArchivoEstado(), new ContenidoVista());
if (controlador.iniciar(Paths.get("datos", "contenidos.csv"))) {
    controlador.getContenidos().get(0).setTitulo("Avatar actualizado");
    controlador.guardarEstado(Paths.get("datos", "estado_contenidos.dat"));
}
```

`getContenidos()` permite consultar los objetos actuales sin modificar la
estructura de la lista. Si falla la escritura, el controlador devuelve `false`
y la vista muestra el error.

El `main` configura la sesión interactiva. El estado se guarda desde el menú o al
salir. La ruta predeterminada es `datos/estado_contenidos.dat`; se puede cambiar
con el segundo argumento o desde el menú. Es un archivo binario de objetos Java,
separado del CSV de entrada.
El archivo generado se excluye del control de versiones mediante `.gitignore`.

## Estructura del proyecto

```text
datos/
└── contenidos.csv
src/
└── ups/poo/contenidoaudiovisual/
    ├── README.md
    ├── aplicacion/
    │   └── MainContenidoAudiovisual.java
    ├── controlador/
    │   └── ContenidoControlador.java
    ├── vista/
    │   ├── VistaContenidos.java
    │   ├── EntradaUsuario.java
    │   ├── EntradaConsola.java
    │   ├── MenuContenidos.java
    │   ├── ContenidoVista.java
    │   ├── FormateadorContenido.java
    │   └── FormateadorTextoContenido.java
    └── modelo/
        ├── persistencia/
        │   ├── AnalizadorCsv.java
        │   ├── ConversorRegistroCsv.java
        │   ├── ConversorContenidoCsv.java
        │   ├── CreadorContenidoCsv.java
        │   ├── RegistroContenidoCsv.java
        │   ├── FuenteContenidos.java
        │   ├── FuenteContenidosConComplementos.java
        │   ├── AlmacenEstado.java
        │   ├── LectorContenidoCsv.java
        │   └── ArchivoEstado.java
        ├── CatalogoContenidos.java
        ├── FabricaContenidosEjemplo.java
        ├── ContenidoAudiovisual.java
        ├── Pelicula.java
        ├── Actor.java
        ├── SerieDeTV.java
        ├── Temporada.java
        ├── Temporadas.java (compatibilidad)
        ├── Documental.java
        ├── Investigador.java
        ├── VideoMusical.java
        ├── Artista.java
        ├── ReelTikTok.java
        ├── RelsTiktok.java (compatibilidad)
        └── Influencer.java
test/
├── resources/compatibilidad/catalogo-v1.dat
├── ups/poo/contenidoaudiovisual/
│   ├── aplicacion/
│   ├── controlador/
│   ├── modelo/
│   │   └── persistencia/
│   ├── vista/
│   └── apoyo/
├── README.md
├── pom.xml (solo pruebas)
├── mvnw
├── mvnw.cmd
└── .mvn/wrapper/
```

## Requisitos

Para poder utilizar el proyecto se necesita:

* Tener Java 8 o superior. Para compilar desde la terminal se necesita un JDK.
* Tener un programa para trabajar con Java, como Eclipse o IntelliJ IDEA.

Para compilar y ejecutar la aplicación no se necesita Maven, JUnit, plugins,
librerías externas ni conexión a Internet.

## Instalación

Descarga y descomprime el código. Después abre la carpeta del proyecto desde Eclipse.

En Eclipse se puede utilizar:

```text
File → Import → General → Existing Projects into Workspace
```

Luego selecciona la carpeta donde se encuentra el proyecto y pulsa `Finish`.
Eclipse compila únicamente `src/` y genera las clases en `bin/`.

## Ejecución

Para ejecutar el programa se debe abrir la clase:

```text
MainContenidoAudiovisual.java
```

Después hacer clic derecho y seleccionar:

```text
Run As → Java Application
```

Al ejecutar el programa se muestran los contenidos y sus relaciones, seguidos
del menú interactivo de consola.

El directorio de trabajo debe ser la raíz del proyecto. Por defecto, el controlador
solicita al lector las películas, series y documentales de `datos/contenidos.csv`,
agrega los ejemplos de video musical y reel de TikTok y solicita su presentación
a la vista. El usuario puede buscar, modificar, eliminar, recargar y guardar
contenidos desde el menú. Al salir se guarda el catálogo en la ruta de estado actual.
Se puede indicar la ruta de otro CSV como primer argumento y la ruta del archivo
de estado como segundo argumento. Un error de carga inicial finaliza con código
1. Durante la sesión, los fallos de recarga o guardado se muestran y permiten
reintentar. Si termina la entrada y no se puede guardar, el programa finaliza con
código 1.

## Temas utilizados

Durante el desarrollo del proyecto se trabajó con:

* Clases y objetos
* Herencia
* Polimorfismo
* Encapsulamiento
* Asociación
* Agregación
* Composición
* Arreglos
* Listas
* Stream
* map
* forEach
* Serialización con `Serializable`
* Lectura de archivos CSV
* Guardado del estado con `ObjectOutputStream`
* Arquitectura Modelo-Vista-Controlador (MVC)
* Principios SOLID

## Autor

Jeremy
