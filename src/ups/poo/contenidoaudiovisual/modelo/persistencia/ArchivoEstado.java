package ups.poo.contenidoaudiovisual.modelo.persistencia;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Objects;
import ups.poo.contenidoaudiovisual.modelo.CatalogoContenidos;

/** Guarda el catálogo completo y sus relaciones mediante serialización. */
public class ArchivoEstado implements AlmacenEstado {
    @Override
    public void guardarEstado(Path archivoDestino, CatalogoContenidos catalogo) throws IOException {
        Objects.requireNonNull(archivoDestino, "La ruta de destino es obligatoria");
        Objects.requireNonNull(catalogo, "El catálogo es obligatorio");
        Path destino = archivoDestino.toAbsolutePath().normalize();
        Path directorio = destino.getParent();
        if (directorio == null) {
            throw new IOException("Debe indicar una ruta de archivo para guardar el estado");
        }
        Files.createDirectories(directorio);
        Path temporal = Files.createTempFile(directorio, "estado-", ".tmp");
        try {
            escribirCatalogo(temporal, catalogo);
            reemplazarArchivo(temporal, destino);
        } catch (IOException | RuntimeException error) {
            eliminarTemporal(temporal, error);
            throw error;
        }
    }

    private void escribirCatalogo(Path archivo, CatalogoContenidos catalogo) throws IOException {
        try (ObjectOutputStream salida = new ObjectOutputStream(Files.newOutputStream(archivo))) {
            salida.writeObject(catalogo);
        }
    }

    private void reemplazarArchivo(Path temporal, Path destino) throws IOException {
        try {
            Files.move(temporal, destino, StandardCopyOption.ATOMIC_MOVE,
                    StandardCopyOption.REPLACE_EXISTING);
        } catch (AtomicMoveNotSupportedException error) {
            Files.move(temporal, destino, StandardCopyOption.REPLACE_EXISTING);
        }
    }

    private void eliminarTemporal(Path temporal, Exception errorOriginal) {
        try {
            Files.deleteIfExists(temporal);
        } catch (IOException errorLimpieza) {
            errorOriginal.addSuppressed(errorLimpieza);
        }
    }
}
