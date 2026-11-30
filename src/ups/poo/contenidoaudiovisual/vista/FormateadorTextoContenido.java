package ups.poo.contenidoaudiovisual.vista;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.BiConsumer;
import ups.poo.contenidoaudiovisual.modelo.Actor;
import ups.poo.contenidoaudiovisual.modelo.Artista;
import ups.poo.contenidoaudiovisual.modelo.ContenidoAudiovisual;
import ups.poo.contenidoaudiovisual.modelo.Documental;
import ups.poo.contenidoaudiovisual.modelo.Influencer;
import ups.poo.contenidoaudiovisual.modelo.Investigador;
import ups.poo.contenidoaudiovisual.modelo.Pelicula;
import ups.poo.contenidoaudiovisual.modelo.ReelTikTok;
import ups.poo.contenidoaudiovisual.modelo.SerieDeTV;
import ups.poo.contenidoaudiovisual.modelo.Temporada;
import ups.poo.contenidoaudiovisual.modelo.VideoMusical;

/** Define el texto de cada contenido, sin escribir en consola ni acceder a archivos. */
public final class FormateadorTextoContenido implements FormateadorContenido {
    private final Map<Class<? extends ContenidoAudiovisual>,
            BiConsumer<ContenidoAudiovisual, List<String>>> formatosPorTipo = new LinkedHashMap<>();

    public FormateadorTextoContenido() {
        registrarFormato(Pelicula.class, this::formatearPelicula);
        registrarFormato(SerieDeTV.class, this::formatearSerie);
        registrarFormato(Documental.class, this::formatearDocumental);
        registrarFormato(VideoMusical.class, this::formatearVideoMusical);
        registrarFormato(ReelTikTok.class, this::formatearReel);
    }

    public <T extends ContenidoAudiovisual> void registrarFormato(
            Class<T> tipo, BiConsumer<T, List<String>> formatearDetalles) {
        Objects.requireNonNull(tipo, "El tipo de contenido es obligatorio");
        Objects.requireNonNull(formatearDetalles, "El formato es obligatorio");
        formatosPorTipo.put(tipo, (contenido, lineas) -> formatearDetalles.accept(tipo.cast(contenido), lineas));
    }

    @Override
    public List<String> formatear(ContenidoAudiovisual contenido) {
        Objects.requireNonNull(contenido, "El contenido es obligatorio");
        List<String> lineas = new ArrayList<>();
        lineas.add("CONTENIDO AUDIOVISUAL " + contenido.getId() + " (" + contenido.getTipo() + ")");
        BiConsumer<ContenidoAudiovisual, List<String>> formatearDetalles = buscarFormato(contenido);
        if (formatearDetalles == null) {
            formatearDatosGenerales(contenido, lineas);
        } else {
            formatearDetalles.accept(contenido, lineas);
        }
        lineas.add("");
        return lineas;
    }

    private BiConsumer<ContenidoAudiovisual, List<String>> buscarFormato(ContenidoAudiovisual contenido) {
        Class<?> tipoSeleccionado = null;
        BiConsumer<ContenidoAudiovisual, List<String>> formatoSeleccionado = null;
        for (Map.Entry<Class<? extends ContenidoAudiovisual>,
                BiConsumer<ContenidoAudiovisual, List<String>>> registro : formatosPorTipo.entrySet()) {
            Class<?> tipo = registro.getKey();
            if (tipo.isInstance(contenido)
                    && (tipoSeleccionado == null || tipoSeleccionado.isAssignableFrom(tipo))) {
                tipoSeleccionado = tipo;
                formatoSeleccionado = registro.getValue();
            }
        }
        return formatoSeleccionado;
    }

    private void formatearDatosGenerales(ContenidoAudiovisual contenido, List<String> lineas) {
        lineas.add("Título: " + contenido.getTitulo());
        lineas.add("Duración en minutos: " + contenido.getDuracionEnMinutos());
        lineas.add("Género: " + contenido.getGenero());
    }

    private void formatearPelicula(Pelicula pelicula, List<String> lineas) {
        lineas.add("Detalles de la película:");
        formatearDatosConEstudio(pelicula, pelicula.getEstudio(), lineas);
        lineas.add("ACTORES:");
        for (Actor actor : pelicula.getActores()) {
            lineas.add(actor.getNombre());
        }
    }

    private void formatearSerie(SerieDeTV serie, List<String> lineas) {
        lineas.add("Detalles de la Serie:");
        formatearDatosConEstudio(serie, serie.getEstudio(), lineas);
        lineas.add("Temporadas:");
        for (Temporada temporada : serie.getTemporadas()) {
            lineas.add("Temporada: " + temporada.getNumero());
            lineas.add(" -Contiene " + temporada.getEpisodios() + " Episodios");
        }
    }

    private void formatearDocumental(Documental documental, List<String> lineas) {
        lineas.add("Detalles del Documental:");
        formatearDatosConEstudio(documental, documental.getEstudio(), lineas);
        lineas.add("Investigadores:");
        for (Investigador investigador : documental.getInvestigadores()) {
            lineas.add("- " + investigador.getNombre());
        }
    }

    private void formatearVideoMusical(VideoMusical video, List<String> lineas) {
        lineas.add("Detalles del Video Musical:");
        formatearDatosConEstudio(video, video.getEstudio(), lineas);
        lineas.add("Artistas:");
        for (Artista artista : video.getArtistas()) {
            lineas.add(artista.getNombre());
        }
    }

    private void formatearReel(ReelTikTok reel, List<String> lineas) {
        lineas.add("Detalles del Rels de TikTok:");
        formatearDatosGenerales(reel, lineas);
        lineas.add("Descripción: " + reel.getDescripcion());
        for (Influencer influencer : reel.getInfluencers()) {
            lineas.add("Influencer: " + influencer.getNombre()
                    + " Nacionalidad: " + influencer.getNacionalidad());
        }
    }

    private void formatearDatosConEstudio(ContenidoAudiovisual contenido, String estudio, List<String> lineas) {
        formatearDatosGenerales(contenido, lineas);
        lineas.add("Estudio: " + estudio);
    }
}
