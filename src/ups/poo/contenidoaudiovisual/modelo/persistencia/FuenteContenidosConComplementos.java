package ups.poo.contenidoaudiovisual.modelo.persistencia;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;
import ups.poo.contenidoaudiovisual.modelo.ContenidoAudiovisual;

/** Combina una fuente de contenidos con un proveedor de contenidos adicionales. */
public class FuenteContenidosConComplementos implements FuenteContenidos {
    private final FuenteContenidos fuentePrincipal;
    private final Supplier<List<ContenidoAudiovisual>> proveedorComplementos;

    public FuenteContenidosConComplementos(FuenteContenidos fuentePrincipal,
            Supplier<List<ContenidoAudiovisual>> proveedorComplementos) {
        this.fuentePrincipal = Objects.requireNonNull(fuentePrincipal, "La fuente principal es obligatoria");
        this.proveedorComplementos = Objects.requireNonNull(
                proveedorComplementos, "El proveedor de complementos es obligatorio");
    }

    @Override
    public List<ContenidoAudiovisual> leerContenidos(Path archivo) throws IOException {
        List<ContenidoAudiovisual> contenidos = new ArrayList<>(fuentePrincipal.leerContenidos(archivo));
        contenidos.addAll(proveedorComplementos.get());
        return contenidos;
    }
}
