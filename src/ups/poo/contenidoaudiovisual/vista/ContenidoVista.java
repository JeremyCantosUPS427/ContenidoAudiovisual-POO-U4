package ups.poo.contenidoaudiovisual.vista;

import java.io.PrintStream;
import java.util.List;
import java.util.Objects;
import ups.poo.contenidoaudiovisual.modelo.ContenidoAudiovisual;

/** Escribe en consola los contenidos formateados y los mensajes de la aplicación. */
public class ContenidoVista implements VistaContenidos, MenuContenidos {
    private final PrintStream salida;
    private final PrintStream errores;
    private final FormateadorContenido formateador;

    public ContenidoVista() {
        this(System.out, System.err);
    }

    public ContenidoVista(PrintStream salida, PrintStream errores) {
        this(salida, errores, new FormateadorTextoContenido());
    }

    public ContenidoVista(PrintStream salida, PrintStream errores, FormateadorContenido formateador) {
        this.salida = Objects.requireNonNull(salida, "La salida de la vista es obligatoria");
        this.errores = Objects.requireNonNull(errores, "La salida de errores es obligatoria");
        this.formateador = Objects.requireNonNull(formateador, "El formateador es obligatorio");
    }

    @Override
    public void mostrarContenidos(List<ContenidoAudiovisual> contenidos) {
        if (contenidos.isEmpty()) {
            salida.println("No hay contenidos registrados.");
            return;
        }
        salida.println("CLASIFICACIÓN DE CONTENIDO AUDIOVISUAL\n");
        for (ContenidoAudiovisual contenido : contenidos) {
            mostrarDetalles(contenido);
        }
    }

    public void mostrarDetalles(ContenidoAudiovisual contenido) {
        for (String linea : formateador.formatear(contenido)) {
            salida.println(linea);
        }
    }

    @Override
    public void mostrarMensaje(String mensaje) {
        salida.println(mensaje);
    }

    @Override
    public void mostrarError(String mensaje) {
        errores.println(mensaje);
    }

    @Override
    public void mostrarMenu() {
        salida.println();
        salida.println("GESTIÓN DE CONTENIDOS AUDIOVISUALES");
        salida.println("1. Listar contenidos");
        salida.println("2. Buscar por título");
        salida.println("3. Cambiar título de un contenido");
        salida.println("4. Eliminar un contenido");
        salida.println("5. Cargar CSV (reemplazar el catálogo)");
        salida.println("6. Guardar estado");
        salida.println("0. Guardar y salir");
    }
}
