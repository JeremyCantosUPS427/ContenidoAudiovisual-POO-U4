package ups.poo.contenidoaudiovisual.modelo.persistencia;

import java.util.List;
import ups.poo.contenidoaudiovisual.modelo.ContenidoAudiovisual;

/** Recibe listas y campos no nulos, tal como los entrega el analizador CSV. */
public interface ConversorRegistroCsv {
    /** Rechaza encabezados incompatibles mediante IllegalArgumentException. */
    void validarEncabezado(List<String> encabezado);

    /** Crea una entidad no nula o rechaza los datos inválidos mediante IllegalArgumentException. */
    ContenidoAudiovisual convertir(List<String> campos);
}
