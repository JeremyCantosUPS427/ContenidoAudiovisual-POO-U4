package ups.poo.contenidoaudiovisual.vista;

import java.util.List;
import ups.poo.contenidoaudiovisual.modelo.ContenidoAudiovisual;

@FunctionalInterface
public interface FormateadorContenido {
    /** Devuelve las líneas de presentación sin imprimirlas ni modificar el modelo. */
    List<String> formatear(ContenidoAudiovisual contenido);
}
