package ups.poo.contenidoaudiovisual.modelo;

import java.io.Serializable;

public class Actor implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String nombre;

    public Actor(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
}
