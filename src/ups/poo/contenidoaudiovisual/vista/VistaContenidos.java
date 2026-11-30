package ups.poo.contenidoaudiovisual.vista;

import java.util.List;
import ups.poo.contenidoaudiovisual.modelo.ContenidoAudiovisual;

public interface VistaContenidos {
    void mostrarContenidos(List<ContenidoAudiovisual> contenidos);

    void mostrarMensaje(String mensaje);

    void mostrarError(String mensaje);
}
