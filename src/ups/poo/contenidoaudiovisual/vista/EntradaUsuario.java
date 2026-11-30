package ups.poo.contenidoaudiovisual.vista;

import java.io.IOException;

public interface EntradaUsuario {
    /** Devuelve null cuando se alcanza el final de la entrada. */
    String solicitarTexto(String mensaje) throws IOException;

    /** Reintenta entradas no numéricas; devuelve null cuando termina la entrada. */
    Integer solicitarEntero(String mensaje) throws IOException;
}
