package ups.poo.contenidoaudiovisual.aplicacion;

import java.io.Console;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.nio.file.Paths;
import ups.poo.contenidoaudiovisual.controlador.ContenidoControlador;
import ups.poo.contenidoaudiovisual.modelo.FabricaContenidosEjemplo;
import ups.poo.contenidoaudiovisual.modelo.persistencia.ArchivoEstado;
import ups.poo.contenidoaudiovisual.modelo.persistencia.ConversorContenidoCsv;
import ups.poo.contenidoaudiovisual.modelo.persistencia.FuenteContenidos;
import ups.poo.contenidoaudiovisual.modelo.persistencia.FuenteContenidosConComplementos;
import ups.poo.contenidoaudiovisual.modelo.persistencia.LectorContenidoCsv;
import ups.poo.contenidoaudiovisual.vista.ContenidoVista;
import ups.poo.contenidoaudiovisual.vista.EntradaConsola;
import ups.poo.contenidoaudiovisual.vista.FormateadorTextoContenido;

public class MainContenidoAudiovisual {
    private static final Path CSV_PREDETERMINADO = Paths.get("datos", "contenidos.csv");
    private static final Path ESTADO_PREDETERMINADO = Paths.get("datos", "estado_contenidos.dat");

    public static void main(String[] argumentos) {
        Path archivoCsv = argumentos.length > 0 ? Paths.get(argumentos[0]) : CSV_PREDETERMINADO;
        Path archivoEstado = argumentos.length > 1 ? Paths.get(argumentos[1]) : ESTADO_PREDETERMINADO;
        ContenidoVista vista = new ContenidoVista(
                System.out, System.err, new FormateadorTextoContenido());
        LectorContenidoCsv lectorCsv = new LectorContenidoCsv(new ConversorContenidoCsv());
        FuenteContenidos fuenteContenidos = new FuenteContenidosConComplementos(
                lectorCsv, FabricaContenidosEjemplo::crearComplementarios);
        ArchivoEstado persistenciaEstado = new ArchivoEstado();
        ContenidoControlador controlador = new ContenidoControlador(fuenteContenidos, persistenciaEstado, vista);
        Console consola = System.console();
        Reader lectorEntrada = consola == null
                ? new InputStreamReader(System.in, StandardCharsets.UTF_8) : consola.reader();
        EntradaConsola entrada = new EntradaConsola(lectorEntrada, System.out, System.err);
        if (!controlador.ejecutarMenu(entrada, vista, archivoCsv, archivoEstado)) {
            System.exit(1);
        }
    }
}
