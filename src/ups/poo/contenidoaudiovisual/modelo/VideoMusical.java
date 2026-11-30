package ups.poo.contenidoaudiovisual.modelo;

import java.util.Arrays;

public class VideoMusical extends ContenidoAudiovisual {
    private static final long serialVersionUID = 1L;

    private String estudio;
    private final Artista[] artistas;

    public VideoMusical(String titulo, int duracionEnMinutos, String genero, String estudio,
                        String plataforma, String[] nombresArtistas) {
        super(titulo, duracionEnMinutos, genero, plataforma);
        this.estudio = estudio;
        this.artistas = Arrays.stream(nombresArtistas)
                .map(Artista::new)
                .toArray(Artista[]::new);
    }

    public Artista[] getArtistas() {
        return artistas.clone();
    }

    public String getEstudio() {
        return estudio;
    }

    public void setEstudio(String estudio) {
        this.estudio = estudio;
    }

    @Override
    public String getTipo() {
        return "VIDEO MUSICAL";
    }
}
