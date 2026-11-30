package ups.poo.contenidoaudiovisual.modelo.persistencia;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import ups.poo.contenidoaudiovisual.modelo.ContenidoAudiovisual;

@FunctionalInterface
public interface FuenteContenidos {
    /** Devuelve una lista no nula de contenidos no nulos; admite solo lectura y propaga errores de carga. */
    List<ContenidoAudiovisual> leerContenidos(Path archivo) throws IOException;
}
