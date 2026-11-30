package ups.poo.contenidoaudiovisual.modelo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.stream.Collectors;

/** Mantiene los contenidos que forman el estado actual del sistema. */
public class CatalogoContenidos implements Serializable {
    private static final long serialVersionUID = 1L;

    private final ArrayList<ContenidoAudiovisual> contenidos = new ArrayList<>();

    public List<ContenidoAudiovisual> getContenidos() {
        return Collections.unmodifiableList(contenidos);
    }

    public void reemplazarContenidos(List<? extends ContenidoAudiovisual> nuevosContenidos) {
        List<ContenidoAudiovisual> copia = new ArrayList<>(nuevosContenidos);
        contenidos.clear();
        contenidos.addAll(copia);
    }

    public List<ContenidoAudiovisual> buscarPorTitulo(String consulta) {
        String textoBuscado = textoNoVacio(consulta, "Ingrese un título para buscar.")
                .toLowerCase(Locale.ROOT);
        return contenidos.stream()
                .filter(contenido -> contenido.getTitulo() != null)
                .filter(contenido -> contenido.getTitulo().toLowerCase(Locale.ROOT).contains(textoBuscado))
                .collect(Collectors.toList());
    }

    public Optional<ContenidoAudiovisual> buscarPorId(int id) {
        return contenidos.stream().filter(contenido -> contenido.getId() == id).findFirst();
    }

    public boolean actualizarTitulo(int id, String nuevoTitulo) {
        String titulo = textoNoVacio(nuevoTitulo, "El título no puede estar vacío.");
        Optional<ContenidoAudiovisual> contenido = buscarPorId(id);
        if (!contenido.isPresent()) {
            return false;
        }
        contenido.get().setTitulo(titulo);
        return true;
    }

    public boolean eliminarContenido(int id) {
        return contenidos.removeIf(contenido -> contenido.getId() == id);
    }

    private String textoNoVacio(String texto, String mensajeError) {
        if (texto == null || texto.trim().isEmpty()) {
            throw new IllegalArgumentException(mensajeError);
        }
        return texto.trim();
    }
}
