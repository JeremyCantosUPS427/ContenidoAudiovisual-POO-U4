package ups.poo.contenidoaudiovisual.modelo;

import java.util.Arrays;

public class Pelicula extends ContenidoAudiovisual {
    private static final long serialVersionUID = 1L;

    private String estudio;
    private final Actor[] actores;

    public Pelicula(String titulo, int duracionEnMinutos, String genero, String estudio,
                    String plataforma, String[] nombresActores) {
        super(titulo, duracionEnMinutos, genero, plataforma);
        this.estudio = estudio;
        this.actores = Arrays.stream(nombresActores)
                .map(Actor::new)
                .toArray(Actor[]::new);
    }

    public Actor[] getActores() {
        return actores.clone();
    }

    public String getEstudio() {
        return estudio;
    }

    public void setEstudio(String estudio) {
        this.estudio = estudio;
    }

    @Override
    public String getTipo() {
        return "PELICULA";
    }
}
