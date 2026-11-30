# Contenido audiovisual

## Introducción

Aplicación de consola hecha en Java para manejar contenidos audiovisuales

Permite cargar datos desde un CSV y usar un menú para buscar cambiar títulos eliminar contenidos y guardar el catálogo

Funciona con Java 8 o superior

## Objetivo general

Organizar contenidos audiovisuales y aplicar programación orientada a objetos

## Objetivos específicos

Crear clases para cada tipo de contenido

Relacionar contenidos con personas y temporadas

Separar los datos de la vista y del control del programa

Leer archivos y guardar los cambios de la sesión

Mantener el código fácil de entender

## Qué se necesita

Eclipse con soporte para Java y Java 8 o superior

Si Eclipse ya funciona con Java no necesitas instalar más herramientas para ejecutar la aplicación

Para compilar desde la terminal necesitas un JDK que incluya javac

JUnit y Maven se usan solo para las pruebas de desarrollo

## Abrir y compilar en Eclipse

Descarga el código y descomprime el ZIP

Busca la carpeta que contiene .project y .classpath junto con src y datos

En Eclipse abre File luego Import luego General y después Existing Projects into Workspace

Selecciona la carpeta del proyecto y pulsa Finish

Abre MainContenidoAudiovisual.java dentro del paquete ups.poo.contenidoaudiovisual.aplicacion

Haz clic derecho y selecciona Run As luego Java Application

El menú aparece en la consola

Si el proyecto ya estaba abierto ciérralo y vuelve a abrirlo

Pulsa F5 y usa Project luego Clean para actualizar la compilación

## Compilar desde la terminal

Abre PowerShell en la carpeta principal del proyecto

Crea bin y compila src

```powershell
New-Item -ItemType Directory -Force bin | Out-Null
javac -encoding UTF-8 -d bin (Get-ChildItem src -Recurse -Filter *.java).FullName
```

Ejecuta la clase principal

```powershell
java -cp bin ups.poo.contenidoaudiovisual.aplicacion.MainContenidoAudiovisual
```

UTF-8 permite conservar las tildes y la letra ñ

## Usar otras rutas

El primer argumento indica el CSV de entrada

El segundo indica dónde guardar el catálogo

```powershell
java -cp bin ups.poo.contenidoaudiovisual.aplicacion.MainContenidoAudiovisual datos/otro.csv datos/otro_estado.dat
```

Escribe las rutas entre comillas si tienen espacios

En Eclipse puedes usar Run Configurations luego Arguments y Program arguments

## Cómo usar el menú

La opción 1 muestra todos los contenidos

La opción 2 busca por título completo o parcial sin distinguir mayúsculas

La opción 3 cambia el título usando el identificador

La opción 4 elimina un contenido usando el identificador

La opción 5 carga otro CSV y reemplaza el catálogo si la carga termina bien

La opción 6 guarda el catálogo y permite elegir otra ruta

La opción 0 guarda y sale

Si falla el guardado al salir puedes volver a intentarlo desde el menú

Al pedir una ruta puedes pulsar Enter para mantener la actual

## Archivos y carpetas

src contiene el código

datos contiene contenidos.csv y es la carpeta de guardado predeterminada

bin contiene las clases compiladas y se puede volver a generar

.project permite que Eclipse reconozca el proyecto

.classpath indica que se compila src y que la salida va a bin

.settings guarda la configuración de Java y UTF-8

.idea y los archivos de IntelliJ sirven para ese editor

test contiene las pruebas de desarrollo y target contiene resultados generados

## Ajuste MVC

MVC significa Modelo Vista Controlador

Cada parte tiene una tarea

### Modelo

Guarda los datos y realiza las operaciones del catálogo

ContenidoAudiovisual representa los datos comunes

CatalogoContenidos busca contenidos y permite cambiarlos o eliminarlos

El modelo no imprime mensajes

### Vista

ContenidoVista muestra los datos y el menú

EntradaConsola recibe las respuestas

FormateadorTextoContenido prepara el texto que se va a mostrar

### Controlador

ContenidoControlador conecta el menú con las operaciones

Primero solicita la carga y después entrega los datos a la vista

```java
List<ContenidoAudiovisual> contenidosCargados =
        fuenteContenidos.leerContenidos(archivoOrigen);
catalogo.reemplazarContenidos(contenidosCargados);
vista.mostrarContenidos(catalogo.getContenidos());
```

Si la carga falla el catálogo anterior se conserva

### Interfaces que separan las tareas

FuenteContenidos define la lectura

AlmacenEstado define el guardado

VistaContenidos define los mensajes y la presentación

EntradaUsuario define la recepción de respuestas

MenuContenidos define la presentación del menú

FormateadorContenido define cómo preparar el texto

El controlador usa interfaces para poder cambiar las clases con las que trabaja

```java
private final FuenteContenidos fuenteContenidos;
private final AlmacenEstado persistenciaEstado;
private final VistaContenidos vista;
```

### Arranque y recorrido de una operación

MainContenidoAudiovisual crea los objetos y los conecta

```java
ContenidoControlador controlador = new ContenidoControlador(
        fuenteContenidos, persistenciaEstado, vista);
```

Al buscar se lee el texto y el controlador consulta el catálogo

Después la vista muestra los resultados

Al guardar el controlador entrega el catálogo a ArchivoEstado y la vista informa el resultado

### Lectura separada de la conversión

LectorContenidoCsv abre el archivo

AnalizadorCsv separa los campos

ConversorContenidoCsv revisa los datos y crea los objetos

FuenteContenidosConComplementos agrega los ejemplos que crea FabricaContenidosEjemplo

## Palabras del código

Una clase define datos y acciones

El constructor prepara el objeto cuando se crea con new

extends indica herencia e implements indica que se cumple una interfaz

public permite usar un elemento desde otras clases

private limita el acceso a la misma clase

protected permite el acceso desde el mismo paquete y desde clases hijas

static pertenece a la clase y no a cada objeto

final impide reasignar una variable y también puede impedir crear clases hijas

ArrayList es una lista que puede crecer y un arreglo tiene un tamaño fijo

stream permite trabajar con una secuencia de datos

map transforma los datos y filter selecciona los que cumplen una condición

Optional representa un resultado que puede existir o estar ausente

Map relaciona una clave con un valor

Las expresiones lambda permiten pasar acciones

Supplier entrega datos y BiConsumer recibe dos datos para realizar una acción

@Override indica que un método cumple o reemplaza otro método

try y catch permiten manejar errores

try con recursos cierra lectores y salidas al terminar

## Clase principal

### MainContenidoAudiovisual

main elige las rutas y crea la vista el lector el guardado y el controlador

También prepara los ejemplos y la entrada de consola

Después llama a ejecutarMenu

Si no puede completar la ejecución termina con código 1

## Clases del modelo

### ContenidoAudiovisual

Es la clase base

Guarda título duración género plataforma e identificador

siguienteId lleva el contador de identificadores

getSiguienteId lo consulta y setSiguienteId lo cambia

Los métodos get consultan datos y los métodos set los modifican

getTipo lo define cada clase hija

### Pelicula

Agrega el estudio y los actores

El constructor crea objetos Actor a partir de sus nombres

getActores devuelve una copia del arreglo

getEstudio y setEstudio trabajan con el estudio

getTipo identifica la película

### Actor

Guarda un nombre que se consulta con getNombre

El nombre se fija al crear el objeto

### SerieDeTV

Agrega el estudio y una lista de temporadas

agregarTemporada recibe una o varias temporadas

getTemporadas protege la estructura de la lista

getEstudio y setEstudio trabajan con el estudio

getTipo identifica la serie

readObject y writeObject mantienen el formato de archivos anteriores

### Temporada

Guarda el número de temporada y la cantidad de episodios

getNumero y setNumero trabajan con el número

getEpisodios y setEpisodios trabajan con los episodios

### Documental

Agrega el estudio y una lista de investigadores

agregarInvestigador recibe investigadores

getInvestigadores permite consultar la lista sin cambiar su estructura

getEstudio y setEstudio trabajan con el estudio

getTipo identifica el documental

### Investigador

Guarda un nombre

getNombre lo consulta y setNombre lo cambia

### VideoMusical

Agrega el estudio y los artistas

El constructor crea objetos Artista a partir de sus nombres

getArtistas devuelve una copia del arreglo

getEstudio y setEstudio trabajan con el estudio

getTipo identifica el video musical

### Artista

Guarda un nombre que se puede consultar y cambiar

readObject y writeObject conservan el nombre de campo usado en archivos antiguos

### ReelTikTok

Agrega una descripción y una lista de influencers

agregarInfluencer recibe uno o varios influencers

getInfluencers protege la estructura de la lista

getDescripcion y setDescripcion trabajan con la descripción

getTipo identifica el reel

reemplazarInfluencers ayuda a recuperar datos antiguos

### Influencer

Guarda nombre y nacionalidad

Sus métodos get y set permiten consultarlos y cambiarlos

### CatalogoContenidos

Guarda los contenidos de la sesión

getContenidos protege la estructura de la lista

Los objetos de esa lista sí pueden cambiar mediante sus métodos

reemplazarContenidos cambia el catálogo por una copia de la colección recibida

buscarPorTitulo busca coincidencias en los títulos

buscarPorId busca un identificador

actualizarTitulo cambia el título y eliminarContenido elimina el contenido

textoNoVacio rechaza texto vacío y quita espacios de los extremos

### FabricaContenidosEjemplo

crearComplementarios devuelve un video musical y un reel

crearVideoMusical crea el ejemplo Macarena

crearReel crea el ejemplo con un influencer

Los dos se agregan después de cada carga correcta del CSV

El archivo incluido tiene tres registros y la aplicación muestra cinco contenidos

### Temporadas

Es el nombre antiguo de Temporada

Se conserva para leer archivos guardados con ese nombre

Sus métodos de lectura y escritura adaptan los campos antiguos

### RelsTiktok

Es el nombre antiguo de ReelTikTok

Permite leer archivos anteriores

AgregarInfluencer getTematica y setTematica llaman a los métodos actuales

## Clases para trabajar con archivos

### FuenteContenidos

Define leerContenidos

Recibe una ruta y devuelve una lista de contenidos

### LectorContenidoCsv

Abre el CSV con UTF-8

leerContenidos revisa el encabezado y manda los datos al conversor

Los errores indican el archivo y el registro

omitirMarcaBom permite leer archivos que tienen esa marca al inicio

### AnalizadorCsv

leerRegistro separa los campos

Reconoce comas y saltos de línea

Permite campos entre comillas y detecta comillas mal cerradas

### ConversorRegistroCsv

Define validarEncabezado y convertir

Indica cómo revisar las columnas y crear un contenido

### ConversorContenidoCsv

Revisa los datos y crea el tipo solicitado

Columna identifica cada columna por su nombre

validarEncabezado comprueba nombres y orden

crearRegistro revisa la cantidad de columnas y los datos obligatorios

convertir busca el creador del tipo

registrarTipo permite agregar o cambiar un creador

crearPelicula crea películas con actores

crearSerieDeTV crea series con temporadas

crearDocumental crea documentales con investigadores

leerNombresActores separa nombres

leerTemporadas y leerTemporada interpretan temporadas y episodios

leerInvestigadores crea investigadores

separarValores divide los datos de un campo

validarTextoObligatorio rechaza datos vacíos

leerEnteroPositivo exige un entero mayor que cero

exigirVacio rechaza relaciones que no corresponden al tipo

valor obtiene el dato de una columna

### RegistroContenidoCsv

Guarda los datos revisados de un registro

Sus métodos get permiten consultarlos

Los valores no se cambian después de crear el registro

### CreadorContenidoCsv

Define crear

Recibe un RegistroContenidoCsv y devuelve un contenido

### FuenteContenidosConComplementos

leerContenidos obtiene los datos de la fuente principal

Después agrega los ejemplos de la fábrica

### AlmacenEstado

Define guardarEstado

Recibe una ruta de destino y el catálogo

### ArchivoEstado

Guarda el catálogo mediante serialización

guardarEstado revisa la ruta y crea la carpeta si hace falta

escribirCatalogo escribe en un temporal

reemplazarArchivo coloca ese temporal como archivo final

eliminarTemporal intenta limpiar el temporal cuando ocurre un error

## Controlador

### ContenidoControlador

Conecta la lectura el catálogo la vista y el guardado

iniciar carga y muestra los contenidos

La versión de iniciar con dos rutas también guarda después de cargar

getContenidos permite consultar el catálogo

guardarEstado pide el guardado e informa el resultado

ejecutarMenu mantiene el menú activo

buscarDesdeMenu solicita el título y muestra coincidencias

actualizarDesdeMenu pide el identificador y el título nuevo

eliminarDesdeMenu pide el identificador y elimina el contenido

mostrarIdNoEncontrado informa que el contenido no existe

solicitarRuta permite cambiar la ruta o mantenerla con Enter

cerrarSesion guarda antes de confirmar el cierre

## Clases de la vista

### VistaContenidos

Define mostrarContenidos mostrarMensaje y mostrarError

El controlador puede usar distintas vistas con esos métodos

### MenuContenidos

Define mostrarMenu

### ContenidoVista

Implementa VistaContenidos y MenuContenidos

mostrarContenidos recorre el catálogo

mostrarDetalles imprime el texto del formateador

mostrarMensaje presenta mensajes normales

mostrarError presenta errores

mostrarMenu imprime las opciones

### FormateadorContenido

Define formatear

Recibe un contenido y devuelve sus líneas de texto

### FormateadorTextoContenido

Prepara el texto sin imprimir ni abrir archivos

registrarFormato agrega o cambia un formato

formatear prepara las líneas y buscarFormato elige el tipo más específico

formatearPelicula incluye actores

formatearSerie incluye temporadas

formatearDocumental incluye investigadores

formatearVideoMusical incluye artistas

formatearReel incluye descripción e influencers

formatearDatosGenerales reúne título duración y género

formatearDatosConEstudio agrega el estudio

### EntradaUsuario

Define solicitarTexto y solicitarEntero

Permite cambiar la forma de recibir respuestas

### EntradaConsola

solicitarTexto lee una línea

solicitarEntero convierte la respuesta a entero

Si el formato es incorrecto vuelve a preguntar

Cuando termina la entrada devuelve null

## Relaciones entre las clases

### Herencia

Pelicula SerieDeTV Documental VideoMusical y ReelTikTok heredan de ContenidoAudiovisual

Comparten datos y mantienen sus diferencias

### Polimorfismo

El catálogo puede guardar distintos tipos como ContenidoAudiovisual

getTipo ejecuta la versión de cada clase

### Agregación

SerieDeTV recibe temporadas creadas fuera de ella

Documental recibe investigadores y ReelTikTok recibe influencers

Los objetos se pueden crear por separado y luego relacionarse

### Composición

Pelicula crea sus actores y VideoMusical crea sus artistas

Se modelan como partes creadas dentro de cada contenido

### Encapsulamiento

Los atributos privados se usan mediante métodos

Las listas y los arreglos protegen su estructura

Esto no vuelve inmutables a todos los objetos que contienen

## Código limpio y SOLID

Los nombres indican qué hace cada parte

La responsabilidad única separa lectura conversión presentación y guardado

El principio abierto cerrado se aplica al registrar tipos y formatos sin cambiar el lector ni el controlador

La sustitución requiere que las clases hijas respeten el contrato de ContenidoAudiovisual

La segregación de interfaces separa acuerdos pequeños para leer mostrar y guardar

La inversión de dependencias permite al controlador recibir distintas implementaciones por el constructor

## Clases tachadas y Deprecated

Temporadas y RelsTiktok usan @Deprecated porque tienen nombres nuevos

Eclipse las tacha para indicar que se recomienda usar Temporada y ReelTikTok

Se conservan para leer archivos antiguos

getContar y setContar también se conservan y llaman a los métodos actuales del contador

Deprecated es una herramienta de mantenimiento y no impide compilar

## Formato del archivo CSV

Usa UTF-8 y conserva este encabezado

```csv
tipo,titulo,duracionEnMinutos,genero,estudio,plataforma,actores,temporadas,investigadores
```

Cada registro tiene nueve columnas aunque algunas estén vacías

Se aceptan PELICULA SERIE y DOCUMENTAL

Tipo título género estudio y plataforma son obligatorios

La duración debe ser un entero mayor que cero

Los actores se usan solo en películas

Separa los nombres con una barra vertical

```text
Ana|Luis
```

Las temporadas se usan solo en series

Cada una indica número y episodios

```text
1:12|2:10
```

Los investigadores se usan solo en documentales y sus nombres también se separan con una barra vertical

Deja vacías las relaciones que no correspondan al tipo

Este ejemplo representa una película

```csv
PELICULA,Ejemplo,90,Drama,Estudio,Plataforma,Ana|Luis,,
```

Los campos que contienen comas deben ir entre comillas dobles

El lector acepta saltos de línea y comillas escapadas dentro de campos entrecomillados

Los videos musicales y los reels se agregan desde la fábrica

Su lectura desde CSV no está registrada de forma predeterminada

## Serialización del catálogo

Convierte objetos en datos para guardarlos en un archivo

Se guarda el catálogo con sus contenidos y relaciones

### Serializable

CatalogoContenidos y ContenidoAudiovisual implementan Serializable

Las clases hijas de ContenidoAudiovisual heredan esa capacidad

Actor Artista Temporada Investigador e Influencer también la implementan

### Identificación de la versión

Las clases serializables del modelo declaran este campo

```java
private static final long serialVersionUID = 1L;
```

Ayuda a comprobar la versión de la clase al leer el archivo

Mantener ese número no garantiza que cualquier cambio sea compatible

### Escritura del archivo

ArchivoEstado usa ObjectOutputStream

Este fragmento escribe el catálogo y cierra la salida al terminar

```java
try (ObjectOutputStream salida =
        new ObjectOutputStream(Files.newOutputStream(archivo))) {
    salida.writeObject(catalogo);
}
```

### Archivo temporal y reemplazo

Primero se revisa la ruta y se crea la carpeta si hace falta

Después se escribe un archivo temporal

Solo cuando termina la escritura se reemplaza el archivo final

Se usa ATOMIC_MOVE si el sistema lo permite

En caso contrario se usa el reemplazo normal

Si falla la escritura del temporal se conserva el archivo anterior

Si también falla la limpieza se guarda la información de ambos errores

### Lectura usada en las pruebas

Las pruebas usan ObjectInputStream para comprobar los datos guardados

```java
try (ObjectInputStream entrada =
        new ObjectInputStream(Files.newInputStream(archivo))) {
    return (CatalogoContenidos) entrada.readObject();
}
```

La aplicación todavía no recupera ese catálogo al iniciar

### Compatibilidad con archivos anteriores

serialPersistentFields conserva nombres de campos antiguos

Artista conserva Nombre

SerieDeTV conserva estudio y listatemporadas

RelsTiktok conserva descripción y listainfluencers

Temporadas conserva numero y episodios

readObject y writeObject adaptan esos campos a los atributos actuales

### Relaciones compartidas

Dos contenidos pueden apuntar al mismo investigador

La serialización conserva esa referencia dentro del catálogo

Las pruebas usan assertSame para comprobar que no se crean dos objetos separados

### Muestra del formato anterior

test/resources/compatibilidad/catalogo-v1.dat es una muestra fija del formato antiguo

Contiene siete contenidos con una temporada compartida y un investigador compartido

CompatibilidadTest comprueba su lectura y guardado sin perder relaciones ni duplicar influencers

### Contador de identificadores

Los identificadores de cada contenido se guardan

siguienteId es static y no se guarda como parte de los objetos

Si se agrega una carga automática habrá que ajustar ese contador para evitar identificadores repetidos

## Qué se guarda y qué se carga

Al iniciar se lee datos/contenidos.csv y se agregan los ejemplos

Los cambios quedan en memoria durante la sesión

El guardado predeterminado va a datos/estado_contenidos.dat

El CSV original no cambia al guardar

El archivo de estado todavía no se recupera de forma automática

Si la carga inicial falla no se abre el menú ni se reemplaza el estado anterior

## Errores comunes

Si no se encuentra el CSV revisa que ejecutes desde la carpeta principal

En Eclipse puedes cambiar la carpeta de trabajo en Run Configurations luego Arguments y Working directory

Si javac no se reconoce revisa el JDK y su carpeta bin en PATH

Si las letras se ven mal revisa UTF-8

Si falla el CSV revisa las columnas los datos obligatorios y los números positivos

Si falla el guardado revisa la ruta y los permisos

## Pruebas JUnit y cobertura

Las pruebas están en test dentro del repositorio de desarrollo

El ZIP de entrega incluye la aplicación y esta documentación

JUnit no es necesario para ejecutar la aplicación en Eclipse

### Herramientas utilizadas

JUnit Jupiter 6.1.3 ejecuta las comprobaciones

Maven organiza la compilación y Surefire inicia las pruebas

JaCoCo mide cuánto código se ejecuta

test/pom.xml guarda la configuración

El wrapper usa Maven 3.10.2 sin necesitar una instalación global

### Requisitos para las pruebas

Las pruebas necesitan un JDK 17 o superior

La aplicación normal sigue funcionando con Java 8

JAVA_HOME debe apuntar a la carpeta del JDK

La primera ejecución descarga dependencias y necesita conexión

### Cómo está escrita una prueba

Una prueba prepara datos realiza una acción y compara el resultado

Este ejemplo comprueba que un nombre cambiado se conserva al serializar

```java
@Test
void investigadorConservaLosCambios() throws Exception {
    Investigador investigador = new Investigador("Inicial");
    investigador.setNombre("Investigadora");
    assertEquals("Investigadora",
            Fixtures.copiar(investigador, Investigador.class).getNombre());
}
```

El fragmento usa las importaciones y Fixtures de la clase de pruebas

### Anotaciones de JUnit

@Test identifica una prueba

@ParameterizedTest repite una prueba con varios datos

@ValueSource entrega valores simples y @MethodSource los obtiene desde un método

@NullAndEmptySource agrega null y texto vacío

@BeforeEach prepara el estado antes de cada prueba

@TempDir crea carpetas temporales

@Timeout limita el tiempo de ejecución

@ResourceLock coordina las pruebas que cambian entradas o salidas globales

La configuración desactiva la ejecución paralela

assumeTrue permite omitir una prueba cuando no se cumple una condición

Se usa al comprobar la entrada cuando existe una consola nativa

@SuppressWarnings permite probar los adaptadores antiguos sin generar advertencias por ese uso intencional

### Comprobaciones utilizadas

assertEquals compara valores

assertTrue y assertFalse comprueban condiciones

assertSame comprueba que se use el mismo objeto

assertNotSame comprueba que sean objetos diferentes

assertThrows comprueba el error esperado

assertArrayEquals compara arreglos

assertAll reúne varias comprobaciones

### ContenidoAudiovisualTest

9 casos sobre datos comunes identificadores y tipos de contenido

También revisa que los cambios se conserven al serializar

### PersonasTest

5 casos sobre Actor Artista Investigador Influencer y Temporada

Revisa cambios y nombres con caracteres Unicode

### RelacionesTest

4 casos sobre actores y artistas creados internamente

También revisa referencias compartidas y ejemplos independientes

### CatalogoContenidosTest

8 casos sobre listas búsquedas títulos e identificadores

Comprueba que los datos vacíos no cambien el catálogo

### CompatibilidadTest

3 casos sobre clases métodos y archivos antiguos

Comprueba que las relaciones compartidas se conserven

### AnalizadorCsvTest

15 casos sobre campos comillas separadores y saltos de línea

También revisa errores de formato y lectura

### ConversorContenidoCsvTest

39 casos sobre columnas datos obligatorios números y relaciones

Comprueba el registro y reemplazo de creadores

### LectorContenidoCsvTest

6 casos sobre UTF-8 BOM líneas vacías y errores

También revisa conversores alternativos y mensajes con el número de registro

### FuenteContenidosConComplementosTest

3 casos sobre la unión de contenidos y los errores de la fuente

Comprueba que no se modifique la lista original

### ArchivoEstadoTest

4 casos sobre guardado lectura reemplazo y rutas inválidas

También revisa temporales y que un fallo de escritura conserve el archivo anterior

### ContenidoControladorTest

5 casos sobre la coordinación de lectura vista y guardado

Comprueba errores y dependencias requeridas

### MenuControladorTest

26 casos sobre las opciones del menú

Revisa búsquedas cambios eliminaciones recargas rutas y guardados

También revisa acciones incompletas y final de entrada

### ContenidoVistaTest

4 casos sobre listas vacías mensajes menú y errores

Comprueba que la vista use el formateador

### FormateadorTextoContenidoTest

4 casos sobre formatos tipos nuevos y subclases

Comprueba la prioridad del formato más específico

### EntradaConsolaTest

13 casos sobre números válidos e inválidos

También revisa el final de entrada y los errores de lectura

### MainContenidoAudiovisualTest

7 casos sobre el arranque y sus argumentos

Usa procesos separados para revisar códigos de salida y errores sin alterar los datos del proyecto

### Clases de apoyo

Fixtures crea datos y catálogos para las pruebas

copiar guarda y recupera un objeto en memoria

ContenidoNuevo y PeliculaEspecial ayudan a probar tipos nuevos

ConsolaPrueba prepara respuestas y captura la salida normal y los errores

### Configuración de compilación

test/pom.xml toma la aplicación desde src y las pruebas desde test

Los recursos se copian desde test/resources

maven-compiler-plugin 3.16.0 compila las pruebas con Java 17

Activa las advertencias y hace fallar la compilación si aparecen

maven-surefire-plugin 3.6.1 ejecuta JUnit y falla si no encuentra pruebas

jacoco-maven-plugin 0.8.16 mide el código y revisa la cobertura durante verify

### Ejecutar todas las comprobaciones

Desde la carpeta principal y con JAVA_HOME configurado ejecuta

```powershell
cd test
.\mvnw.cmd clean verify
```

clean elimina la salida anterior

verify compila ejecuta las pruebas y revisa la cobertura

Los siguientes comandos se ejecutan dentro de test

Para ejecutar solo las pruebas usa

```powershell
.\mvnw.cmd test
```

Para probar una clase usa

```powershell
.\mvnw.cmd "-Dtest=CatalogoContenidosTest" test
```

Para probar un método usa

```powershell
.\mvnw.cmd "-Dtest=CatalogoContenidosTest#actualizaYEliminaPorIdentificador" test
```

En Linux o macOS usa

```sh
sh ./mvnw clean verify
```

### Informes generados

test/target/surefire-reports guarda los resultados de JUnit

test/target/site/jacoco/index.html muestra la cobertura

test/target/site/jacoco/jacoco.xml permite leer esos datos desde otras herramientas

### Mínimos de cobertura

verify exige al menos 95 por ciento de líneas y 85 por ciento de ramas

También exige que ninguna clase ejecutable medida quede sin probar

No se excluyen partes del código de producción para subir el resultado

### Resultados registrados

Los informes guardados con JDK 26.0.2.1 muestran 16 clases de pruebas y 155 casos aprobados

No hubo fallos errores ni casos omitidos

Los casos parametrizados se cuentan por separado

Se cubrieron 685 de 691 líneas con un resultado de 99,13 por ciento

Se cubrieron 170 de 174 ramas con un resultado de 97,70 por ciento

JaCoCo midió 27 clases y todas fueron ejecutadas

Los archivos Java también incluyen interfaces que no se cuentan de la misma forma

Una ejecución nueva genera sus propios resultados

### Alcance de las comprobaciones

Se prueban clases por separado y recorridos completos del menú y los archivos

La cobertura alta no descarta todos los errores posibles

No se simulan todos los fallos del sistema de archivos ni una consola nativa real

Los procesos separados de arranque se comprueban pero no suman cobertura al proceso principal

## Análisis y reflexión

Las clases organizan los datos y sus relaciones

MVC permite ubicar la tarea de cada parte

Las validaciones ayudan a informar errores

Los archivos permiten cargar y guardar datos sin una base de datos

Una mejora pendiente es recuperar el estado guardado al iniciar

También se pueden agregar tipos al CSV y más opciones de edición

La aplicación fue compilada y ejecutada con Java 8
