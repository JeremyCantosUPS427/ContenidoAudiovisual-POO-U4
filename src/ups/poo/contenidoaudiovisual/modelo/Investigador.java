package ups.poo.contenidoaudiovisual.modelo;

import java.io.Serializable;

public class Investigador implements Serializable {
    private static final long serialVersionUID = 1L;

    private String nombre;

    public Investigador(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
