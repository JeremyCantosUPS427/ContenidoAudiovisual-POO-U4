package ups.poo.contenidoaudiovisual.modelo.persistencia;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import ups.poo.contenidoaudiovisual.modelo.ContenidoAudiovisual;
import ups.poo.contenidoaudiovisual.modelo.Documental;
import ups.poo.contenidoaudiovisual.modelo.Investigador;
import ups.poo.contenidoaudiovisual.modelo.Pelicula;
import ups.poo.contenidoaudiovisual.modelo.SerieDeTV;
import ups.poo.contenidoaudiovisual.modelo.Temporada;

/** Valida el esquema de contenidos y convierte sus campos en entidades del modelo. */
public final class ConversorContenidoCsv implements ConversorRegistroCsv {
    private enum Columna {
        TIPO("tipo"),
        TITULO("titulo"),
        DURACION("duracionEnMinutos"),
        GENERO("genero"),
        ESTUDIO("estudio"),
        PLATAFORMA("plataforma"),
        ACTORES("actores"),
        TEMPORADAS("temporadas"),
        INVESTIGADORES("investigadores");

        private final String nombre;

        Columna(String nombre) {
            this.nombre = nombre;
        }
    }

    private static final List<String> ENCABEZADO = Arrays.stream(Columna.values())
            .map(columna -> columna.nombre)
            .collect(Collectors.toList());

    private final Map<String, CreadorContenidoCsv> creadoresPorTipo = new LinkedHashMap<>();

    public ConversorContenidoCsv() {
        registrarTipo("PELICULA", this::crearPelicula);
        registrarTipo("SERIE", this::crearSerieDeTV);
        registrarTipo("DOCUMENTAL", this::crearDocumental);
    }

    /** Registra o reemplaza la creación de un tipo sin modificar el lector ni el controlador. */
    public void registrarTipo(String tipo, CreadorContenidoCsv creador) {
        String tipoNormalizado = validarTextoObligatorio(
                Objects.requireNonNull(tipo, "El tipo es obligatorio").trim(), "tipo");
        creadoresPorTipo.put(tipoNormalizado.toUpperCase(Locale.ROOT),
                Objects.requireNonNull(creador, "El creador de contenidos es obligatorio"));
    }

    @Override
    public void validarEncabezado(List<String> encabezado) {
        if (!ENCABEZADO.equals(encabezado)) {
            throw new IllegalArgumentException("Encabezado esperado: " + String.join(",", ENCABEZADO));
        }
    }

    @Override
    public ContenidoAudiovisual convertir(List<String> campos) {
        RegistroContenidoCsv registro = crearRegistro(campos);
        CreadorContenidoCsv creador = creadoresPorTipo.get(registro.getTipo());
        if (creador == null) {
            throw new IllegalArgumentException("Tipo desconocido: " + registro.getTipo()
                    + ". Use " + String.join(", ", creadoresPorTipo.keySet()));
        }
        ContenidoAudiovisual contenido = creador.crear(registro);
        if (contenido == null) {
            throw new IllegalArgumentException("El creador del tipo " + registro.getTipo()
                    + " no devolvió un contenido");
        }
        return contenido;
    }

    private RegistroContenidoCsv crearRegistro(List<String> campos) {
        if (campos.size() != ENCABEZADO.size()) {
            throw new IllegalArgumentException("Se esperaban " + ENCABEZADO.size()
                    + " columnas y se encontraron " + campos.size());
        }
        String tipo = validarTextoObligatorio(campos, Columna.TIPO).toUpperCase(Locale.ROOT);
        String titulo = validarTextoObligatorio(campos, Columna.TITULO);
        String genero = validarTextoObligatorio(campos, Columna.GENERO);
        String estudio = validarTextoObligatorio(campos, Columna.ESTUDIO);
        String plataforma = validarTextoObligatorio(campos, Columna.PLATAFORMA);
        int duracionEnMinutos = leerEnteroPositivo(
                valor(campos, Columna.DURACION), Columna.DURACION.nombre);

        return new RegistroContenidoCsv(tipo, titulo, duracionEnMinutos, genero, estudio, plataforma,
                valor(campos, Columna.ACTORES), valor(campos, Columna.TEMPORADAS),
                valor(campos, Columna.INVESTIGADORES));
    }

    private Pelicula crearPelicula(RegistroContenidoCsv registro) {
        exigirVacio(registro.getCampoTemporadas(), Columna.TEMPORADAS, registro.getTipo());
        exigirVacio(registro.getCampoInvestigadores(), Columna.INVESTIGADORES, registro.getTipo());
        // La película crea sus objetos Actor a partir de los nombres (composición).
        String[] nombresActores = leerNombresActores(registro.getCampoActores());
        return new Pelicula(registro.getTitulo(), registro.getDuracionEnMinutos(),
                registro.getGenero(), registro.getEstudio(), registro.getPlataforma(), nombresActores);
    }

    private SerieDeTV crearSerieDeTV(RegistroContenidoCsv registro) {
        exigirVacio(registro.getCampoActores(), Columna.ACTORES, registro.getTipo());
        exigirVacio(registro.getCampoInvestigadores(), Columna.INVESTIGADORES, registro.getTipo());
        Temporada[] temporadas = leerTemporadas(registro.getCampoTemporadas());
        SerieDeTV serie = new SerieDeTV(registro.getTitulo(), registro.getDuracionEnMinutos(),
                registro.getGenero(), registro.getEstudio(), registro.getPlataforma());
        serie.agregarTemporada(temporadas);
        return serie;
    }

    private Documental crearDocumental(RegistroContenidoCsv registro) {
        exigirVacio(registro.getCampoActores(), Columna.ACTORES, registro.getTipo());
        exigirVacio(registro.getCampoTemporadas(), Columna.TEMPORADAS, registro.getTipo());
        Investigador[] investigadores = leerInvestigadores(registro.getCampoInvestigadores());
        Documental documental = new Documental(registro.getTitulo(), registro.getDuracionEnMinutos(),
                registro.getGenero(), registro.getEstudio(), registro.getPlataforma());
        documental.agregarInvestigador(investigadores);
        return documental;
    }

    private String[] leerNombresActores(String campo) {
        return separarValores(campo, Columna.ACTORES.nombre);
    }

    private Temporada[] leerTemporadas(String campo) {
        return Arrays.stream(separarValores(campo, Columna.TEMPORADAS.nombre))
                .map(this::leerTemporada)
                .toArray(Temporada[]::new);
    }

    private Temporada leerTemporada(String valor) {
        String[] partes = valor.split(":", -1);
        if (partes.length != 2) {
            throw new IllegalArgumentException("Temporada inválida: " + valor
                    + ". Use numero:episodios, por ejemplo 1:12");
        }
        int numero = leerEnteroPositivo(partes[0].trim(), "numero de temporada");
        int episodios = leerEnteroPositivo(partes[1].trim(), "episodios");
        return new Temporada(numero, episodios);
    }

    private Investigador[] leerInvestigadores(String campo) {
        return Arrays.stream(separarValores(campo, Columna.INVESTIGADORES.nombre))
                .map(Investigador::new)
                .toArray(Investigador[]::new);
    }

    private String[] separarValores(String campo, String columna) {
        if (campo.isEmpty()) {
            return new String[0];
        }
        String[] valores = campo.split("\\|", -1);
        for (int indiceValor = 0; indiceValor < valores.length; indiceValor++) {
            valores[indiceValor] = validarTextoObligatorio(valores[indiceValor].trim(), columna);
        }
        return valores;
    }

    private String validarTextoObligatorio(String valor, String columna) {
        if (valor.isEmpty()) {
            throw new IllegalArgumentException("La columna " + columna + " no puede estar vacía");
        }
        return valor;
    }

    private String validarTextoObligatorio(List<String> campos, Columna columna) {
        return validarTextoObligatorio(valor(campos, columna), columna.nombre);
    }

    private int leerEnteroPositivo(String valor, String columna) {
        String mensajeError = "La columna " + columna + " debe contener un entero positivo: " + valor;
        int numero;
        try {
            numero = Integer.parseInt(valor);
        } catch (NumberFormatException error) {
            throw new IllegalArgumentException(mensajeError, error);
        }
        if (numero <= 0) {
            throw new IllegalArgumentException(mensajeError);
        }
        return numero;
    }

    private void exigirVacio(String valor, Columna columna, String tipo) {
        if (!valor.isEmpty()) {
            throw new IllegalArgumentException("La columna " + columna.nombre
                    + " no corresponde al tipo " + tipo);
        }
    }

    private String valor(List<String> campos, Columna columna) {
        return campos.get(columna.ordinal());
    }
}
