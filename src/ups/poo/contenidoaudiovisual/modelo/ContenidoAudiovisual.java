package ups.poo.contenidoaudiovisual.modelo;

import java.io.Serializable;

public abstract class ContenidoAudiovisual implements Serializable {
    private static final long serialVersionUID = 1L;

    private static int siguienteId = 1;
    private String titulo;
    private int duracionEnMinutos;
    private String genero;
    private String plataforma;
    private int id;

    public ContenidoAudiovisual(String titulo, int duracionEnMinutos, String genero, String plataforma) {
        this.id = siguienteId++;
        this.titulo = titulo;
        this.duracionEnMinutos = duracionEnMinutos;
        this.genero = genero;
        this.plataforma = plataforma;
    }

    public static int getSiguienteId() {
        return siguienteId;
    }

    public static void setSiguienteId(int siguienteId) {
        ContenidoAudiovisual.siguienteId = siguienteId;
    }

    /** @deprecated Use {@link #getSiguienteId()}. */
    @Deprecated
    public static int getContar() {
        return getSiguienteId();
    }

    /** @deprecated Use {@link #setSiguienteId(int)}. */
    @Deprecated
    public static void setContar(int siguienteId) {
        setSiguienteId(siguienteId);
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getDuracionEnMinutos() {
        return duracionEnMinutos;
    }

    public void setDuracionEnMinutos(int duracionEnMinutos) {
        this.duracionEnMinutos = duracionEnMinutos;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    /** Identifica el tipo con texto no nulo ni vacío, sin modificar el estado del contenido. */
    public abstract String getTipo();
}
