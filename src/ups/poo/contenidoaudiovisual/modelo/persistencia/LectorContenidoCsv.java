package ups.poo.contenidoaudiovisual.modelo.persistencia;

import java.io.IOException;
import java.io.PushbackReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import ups.poo.contenidoaudiovisual.modelo.ContenidoAudiovisual;

/** Lee registros CSV y conserva el contexto de archivo y registro para los errores. */
public class LectorContenidoCsv implements FuenteContenidos {
    private final AnalizadorCsv analizador = new AnalizadorCsv();
    private final ConversorRegistroCsv conversor;

    public LectorContenidoCsv() {
        this(new ConversorContenidoCsv());
    }

    public LectorContenidoCsv(ConversorRegistroCsv conversor) {
        this.conversor = Objects.requireNonNull(conversor, "El conversor CSV es obligatorio");
    }

    @Override
    public List<ContenidoAudiovisual> leerContenidos(Path archivo) throws IOException {
        Objects.requireNonNull(archivo, "La ruta del CSV es obligatoria");
        List<ContenidoAudiovisual> contenidos = new ArrayList<>();
        try (PushbackReader lector = new PushbackReader(
                Files.newBufferedReader(archivo, StandardCharsets.UTF_8), 1)) {
            omitirMarcaBom(lector);
            boolean encabezadoLeido = false;
            int numeroRegistro = 1;
            while (true) {
                try {
                    List<String> campos = analizador.leerRegistro(lector);
                    if (campos == null) {
                        break;
                    }
                    if (campos.size() == 1 && campos.get(0).isEmpty()) {
                        numeroRegistro++;
                        continue;
                    }
                    if (!encabezadoLeido) {
                        conversor.validarEncabezado(campos);
                        encabezadoLeido = true;
                    } else {
                        ContenidoAudiovisual contenido = conversor.convertir(campos);
                        if (contenido == null) {
                            throw new IllegalArgumentException("El conversor no devolvió un contenido");
                        }
                        contenidos.add(contenido);
                    }
                } catch (IllegalArgumentException error) {
                    throw new IOException(archivo + ", registro " + numeroRegistro + ": " + error.getMessage(), error);
                }
                numeroRegistro++;
            }
            if (!encabezadoLeido) {
                throw new IOException(archivo + ": el archivo no contiene un encabezado CSV");
            }
        }
        return contenidos;
    }

    private void omitirMarcaBom(PushbackReader lector) throws IOException {
        int primerCaracter = lector.read();
        if (primerCaracter != -1 && primerCaracter != '\uFEFF') {
            lector.unread(primerCaracter);
        }
    }
}
