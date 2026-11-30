package ups.poo.contenidoaudiovisual.vista;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintStream;
import java.io.Reader;
import java.util.Objects;

/** Lee datos de consola y valida su formato sin conocer las reglas del catálogo. */
public final class EntradaConsola implements EntradaUsuario {
    private final BufferedReader lector;
    private final PrintStream salida;
    private final PrintStream errores;

    public EntradaConsola(Reader lector, PrintStream salida, PrintStream errores) {
        this.lector = new BufferedReader(Objects.requireNonNull(lector, "El lector de entrada es obligatorio"));
        this.salida = Objects.requireNonNull(salida, "La salida es obligatoria");
        this.errores = Objects.requireNonNull(errores, "La salida de errores es obligatoria");
    }

    @Override
    public String solicitarTexto(String mensaje) throws IOException {
        salida.print(mensaje + " ");
        salida.flush();
        return lector.readLine();
    }

    @Override
    public Integer solicitarEntero(String mensaje) throws IOException {
        while (true) {
            String texto = solicitarTexto(mensaje);
            if (texto == null) {
                return null;
            }
            try {
                return Integer.valueOf(texto.trim());
            } catch (NumberFormatException error) {
                errores.println("Ingrese un número entero válido.");
            }
        }
    }
}
