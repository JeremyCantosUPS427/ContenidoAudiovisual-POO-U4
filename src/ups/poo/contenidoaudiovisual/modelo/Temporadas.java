package ups.poo.contenidoaudiovisual.modelo;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamField;

/** @deprecated Use {@link Temporada}. Se conserva para leer estados anteriores. */
@Deprecated
public class Temporadas extends Temporada {
    private static final long serialVersionUID = 1L;

    private static final ObjectStreamField[] serialPersistentFields = {
            new ObjectStreamField("numero", int.class),
            new ObjectStreamField("episodios", int.class)
    };

    public Temporadas(int numero, int episodios) {
        super(numero, episodios);
    }

    private void readObject(ObjectInputStream entrada) throws IOException, ClassNotFoundException {
        ObjectInputStream.GetField campos = entrada.readFields();
        setNumero(campos.get("numero", 0));
        setEpisodios(campos.get("episodios", 0));
    }

    private void writeObject(ObjectOutputStream salida) throws IOException {
        ObjectOutputStream.PutField campos = salida.putFields();
        campos.put("numero", getNumero());
        campos.put("episodios", getEpisodios());
        salida.writeFields();
    }
}
