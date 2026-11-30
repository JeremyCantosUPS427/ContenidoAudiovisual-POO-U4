package ups.poo.contenidoaudiovisual.modelo.persistencia;

import java.io.IOException;
import java.io.PushbackReader;
import java.util.ArrayList;
import java.util.List;

/** Interpreta la sintaxis CSV sin conocer las entidades del sistema. */
final class AnalizadorCsv {
    /** Acepta comas, saltos de línea y comillas dobles escapadas dentro de campos entrecomillados. */
    List<String> leerRegistro(PushbackReader lector) throws IOException {
        List<String> campos = new ArrayList<>();
        StringBuilder campo = new StringBuilder();
        boolean entreComillas = false;
        boolean comillasCerradas = false;
        boolean registroIniciado = false;
        int codigoCaracter;
        while ((codigoCaracter = lector.read()) != -1) {
            registroIniciado = true;
            char caracterActual = (char) codigoCaracter;
            if (entreComillas) {
                if (caracterActual == '"') {
                    int siguienteCaracter = lector.read();
                    if (siguienteCaracter == '"') {
                        campo.append('"');
                    } else {
                        entreComillas = false;
                        comillasCerradas = true;
                        if (siguienteCaracter != -1) {
                            lector.unread(siguienteCaracter);
                        }
                    }
                } else {
                    campo.append(caracterActual);
                }
            } else if (caracterActual == ',' || caracterActual == '\n' || caracterActual == '\r') {
                campos.add(campo.toString().trim());
                campo.setLength(0);
                comillasCerradas = false;
                if (caracterActual != ',') {
                    if (caracterActual == '\r') {
                        int siguienteCaracter = lector.read();
                        if (siguienteCaracter != '\n' && siguienteCaracter != -1) {
                            lector.unread(siguienteCaracter);
                        }
                    }
                    return campos;
                }
            } else if (comillasCerradas) {
                if (caracterActual != ' ' && caracterActual != '\t') {
                    throw new IllegalArgumentException("Texto inesperado después del cierre de comillas");
                }
            } else if (caracterActual == '"') {
                if (campo.length() != 0) {
                    throw new IllegalArgumentException("Las comillas deben comenzar al inicio del campo");
                }
                entreComillas = true;
            } else {
                campo.append(caracterActual);
            }
        }
        if (entreComillas) {
            throw new IllegalArgumentException("Campo entre comillas sin cerrar");
        }
        if (!registroIniciado) {
            return null;
        }
        campos.add(campo.toString().trim());
        return campos;
    }
}
