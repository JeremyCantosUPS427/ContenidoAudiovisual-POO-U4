package ups.poo.contenidoaudiovisual.modelo;

import java.io.Serializable;

public class Influencer implements Serializable {
    private static final long serialVersionUID = 1L;

    private String nombre;
    private String nacionalidad;

    public Influencer(String nombre, String nacionalidad) {
        this.nombre = nombre;
        this.nacionalidad = nacionalidad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }
}
