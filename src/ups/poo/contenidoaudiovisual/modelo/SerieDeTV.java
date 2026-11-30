package ups.poo.contenidoaudiovisual.modelo;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamField;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SerieDeTV extends ContenidoAudiovisual {
    private static final long serialVersionUID = 1L;

    // Los nombres del archivo permanecen estables aunque se limpien los del modelo.
    private static final ObjectStreamField[] serialPersistentFields = {
            new ObjectStreamField("estudio", String.class),
            new ObjectStreamField("listatemporadas", ArrayList.class)
    };

    private String estudio;
    private ArrayList<Temporada> temporadas;

    public SerieDeTV(String titulo, int duracionEnMinutos, String genero, String estudio, String plataforma) {
        super(titulo, duracionEnMinutos, genero, plataforma);
        this.estudio = estudio;
        this.temporadas = new ArrayList<>();
    }

    public void agregarTemporada(Temporada... nuevasTemporadas) {
        Collections.addAll(temporadas, nuevasTemporadas);
    }

    public List<Temporada> getTemporadas() {
        return Collections.unmodifiableList(temporadas);
    }

    public String getEstudio() {
        return estudio;
    }

    public void setEstudio(String estudio) {
        this.estudio = estudio;
    }

    @Override
    public String getTipo() {
        return "SERIE DE TV";
    }

    private void readObject(ObjectInputStream entrada) throws IOException, ClassNotFoundException {
        ObjectInputStream.GetField campos = entrada.readFields();
        estudio = (String) campos.get("estudio", null);
        temporadas = new ArrayList<>();
        ArrayList<?> temporadasGuardadas = (ArrayList<?>) campos.get("listatemporadas", new ArrayList<>());
        for (Object temporada : temporadasGuardadas) {
            temporadas.add((Temporada) temporada);
        }
    }

    private void writeObject(ObjectOutputStream salida) throws IOException {
        ObjectOutputStream.PutField campos = salida.putFields();
        campos.put("estudio", estudio);
        campos.put("listatemporadas", temporadas);
        salida.writeFields();
    }
}
