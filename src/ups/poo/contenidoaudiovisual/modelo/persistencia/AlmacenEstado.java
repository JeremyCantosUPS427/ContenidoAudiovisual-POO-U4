package ups.poo.contenidoaudiovisual.modelo.persistencia;

import java.io.IOException;
import java.nio.file.Path;
import ups.poo.contenidoaudiovisual.modelo.CatalogoContenidos;

@FunctionalInterface
public interface AlmacenEstado {
    void guardarEstado(Path archivoDestino, CatalogoContenidos catalogo) throws IOException;
}
