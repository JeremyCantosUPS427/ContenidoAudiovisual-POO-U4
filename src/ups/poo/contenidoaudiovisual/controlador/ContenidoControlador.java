package ups.poo.contenidoaudiovisual.controlador;

import java.io.IOException;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Objects;
import ups.poo.contenidoaudiovisual.modelo.CatalogoContenidos;
import ups.poo.contenidoaudiovisual.modelo.ContenidoAudiovisual;
import ups.poo.contenidoaudiovisual.modelo.persistencia.AlmacenEstado;
import ups.poo.contenidoaudiovisual.modelo.persistencia.FuenteContenidos;
import ups.poo.contenidoaudiovisual.vista.EntradaUsuario;
import ups.poo.contenidoaudiovisual.vista.MenuContenidos;
import ups.poo.contenidoaudiovisual.vista.VistaContenidos;

/** Coordina la carga, la presentación y el guardado del estado del modelo. */
public class ContenidoControlador {
    private final FuenteContenidos fuenteContenidos;
    private final AlmacenEstado persistenciaEstado;
    private final VistaContenidos vista;
    private final CatalogoContenidos catalogo = new CatalogoContenidos();

    public ContenidoControlador(FuenteContenidos fuenteContenidos, AlmacenEstado persistenciaEstado,
                                VistaContenidos vista) {
        this.fuenteContenidos = Objects.requireNonNull(fuenteContenidos, "La fuente de contenidos es obligatoria");
        this.persistenciaEstado = Objects.requireNonNull(persistenciaEstado, "La persistencia del estado es obligatoria");
        this.vista = Objects.requireNonNull(vista, "La vista es obligatoria");
    }

    public boolean iniciar(Path archivoOrigen) {
        try {
            List<ContenidoAudiovisual> contenidosCargados = fuenteContenidos.leerContenidos(archivoOrigen);
            catalogo.reemplazarContenidos(contenidosCargados);
            vista.mostrarContenidos(catalogo.getContenidos());
            return true;
        } catch (IOException error) {
            vista.mostrarError("No se pudieron cargar los contenidos: " + error.getMessage());
            return false;
        }
    }

    public boolean iniciar(Path archivoOrigen, Path archivoEstado) {
        return iniciar(archivoOrigen) && guardarEstado(archivoEstado);
    }

    public List<ContenidoAudiovisual> getContenidos() {
        return catalogo.getContenidos();
    }

    public boolean guardarEstado(Path archivoDestino) {
        try {
            persistenciaEstado.guardarEstado(archivoDestino, catalogo);
            vista.mostrarMensaje("Estado guardado en: " + archivoDestino);
            return true;
        } catch (IOException error) {
            vista.mostrarError("No se pudo guardar el estado: " + error.getMessage());
            return false;
        }
    }

    public boolean ejecutarMenu(EntradaUsuario entrada, MenuContenidos menu,
                               Path archivoOrigen, Path archivoEstado) {
        Objects.requireNonNull(entrada, "La entrada de usuario es obligatoria");
        Objects.requireNonNull(menu, "El menú es obligatorio");
        Objects.requireNonNull(archivoOrigen, "La ruta de origen es obligatoria");
        Objects.requireNonNull(archivoEstado, "La ruta del estado es obligatoria");
        if (!iniciar(archivoOrigen)) {
            return false;
        }
        Path origenActual = archivoOrigen;
        Path destinoActual = archivoEstado;
        try {
            while (true) {
                menu.mostrarMenu();
                Integer opcion = entrada.solicitarEntero("Seleccione una opción:");
                if (opcion == null) {
                    return cerrarSesion(destinoActual);
                }
                switch (opcion) {
                    case 0:
                        if (cerrarSesion(destinoActual)) {
                            return true;
                        }
                        break;
                    case 1:
                        vista.mostrarContenidos(catalogo.getContenidos());
                        break;
                    case 2:
                        buscarDesdeMenu(entrada);
                        break;
                    case 3:
                        actualizarDesdeMenu(entrada);
                        break;
                    case 4:
                        eliminarDesdeMenu(entrada);
                        break;
                    case 5:
                        Path nuevoOrigen = solicitarRuta(entrada, "Ruta del CSV", origenActual);
                        if (nuevoOrigen != null && iniciar(nuevoOrigen)) {
                            origenActual = nuevoOrigen;
                        }
                        break;
                    case 6:
                        Path nuevoDestino = solicitarRuta(entrada, "Ruta del archivo de estado", destinoActual);
                        if (nuevoDestino != null && guardarEstado(nuevoDestino)) {
                            destinoActual = nuevoDestino;
                        }
                        break;
                    default:
                        vista.mostrarError("Opción no válida.");
                }
            }
        } catch (IOException error) {
            vista.mostrarError("No se pudo leer la entrada: " + error.getMessage());
            cerrarSesion(destinoActual);
            return false;
        }
    }

    private void buscarDesdeMenu(EntradaUsuario entrada) throws IOException {
        String consulta = entrada.solicitarTexto("Título o parte del título:");
        if (consulta == null) {
            return;
        }
        try {
            List<ContenidoAudiovisual> resultados = catalogo.buscarPorTitulo(consulta);
            if (resultados.isEmpty()) {
                vista.mostrarMensaje("No se encontraron contenidos.");
            } else {
                vista.mostrarContenidos(resultados);
            }
        } catch (IllegalArgumentException error) {
            vista.mostrarError(error.getMessage());
        }
    }

    private void actualizarDesdeMenu(EntradaUsuario entrada) throws IOException {
        Integer id = entrada.solicitarEntero("ID del contenido:");
        if (id == null) {
            return;
        }
        String titulo = entrada.solicitarTexto("Nuevo título:");
        if (titulo == null) {
            return;
        }
        try {
            if (catalogo.actualizarTitulo(id, titulo)) {
                vista.mostrarMensaje("Título actualizado.");
            } else {
                mostrarIdNoEncontrado(id);
            }
        } catch (IllegalArgumentException error) {
            vista.mostrarError(error.getMessage());
        }
    }

    private void eliminarDesdeMenu(EntradaUsuario entrada) throws IOException {
        Integer id = entrada.solicitarEntero("ID del contenido:");
        if (id == null) {
            return;
        }
        if (catalogo.eliminarContenido(id)) {
            vista.mostrarMensaje("Contenido eliminado.");
        } else {
            mostrarIdNoEncontrado(id);
        }
    }

    private void mostrarIdNoEncontrado(int id) {
        vista.mostrarError("No existe un contenido con ID " + id + ".");
    }

    private Path solicitarRuta(EntradaUsuario entrada, String descripcion, Path rutaActual) throws IOException {
        String texto = entrada.solicitarTexto(descripcion + " [Enter para usar " + rutaActual + "]:");
        if (texto == null) {
            return null;
        }
        try {
            return texto.trim().isEmpty() ? rutaActual : Paths.get(texto.trim());
        } catch (InvalidPathException error) {
            vista.mostrarError("La ruta indicada no es válida.");
            return null;
        }
    }

    private boolean cerrarSesion(Path archivoEstado) {
        if (!guardarEstado(archivoEstado)) {
            return false;
        }
        vista.mostrarMensaje("Sesión finalizada.");
        return true;
    }
}
