package ups.poo.contenidoaudiovisual.modelo.persistencia;

import ups.poo.contenidoaudiovisual.modelo.ContenidoAudiovisual;

@FunctionalInterface
public interface CreadorContenidoCsv {
    /** Devuelve un contenido no nulo; rechaza relaciones inválidas con IllegalArgumentException. */
    ContenidoAudiovisual crear(RegistroContenidoCsv registro);
}
