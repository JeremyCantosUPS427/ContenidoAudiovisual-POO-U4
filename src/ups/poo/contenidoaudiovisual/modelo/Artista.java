package ups.poo.contenidoaudiovisual.modelo;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamField;
import java.io.Serializable;

public class Artista implements Serializable {
    private static final long serialVersionUID = 1L;

    // El nombre del campo en el archivo conserva el formato de los estados anteriores.
    private static final ObjectStreamField[] serialPersistentFields = {
            new ObjectStreamField("Nombre", String.class)
    };

    private String nombre;

    public Artista(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    private void readObject(ObjectInputStream entrada) throws IOException, ClassNotFoundException {
        nombre = (String) entrada.readFields().get("Nombre", null);
    }

    private void writeObject(ObjectOutputStream salida) throws IOException {
        ObjectOutputStream.PutField campos = salida.putFields();
        campos.put("Nombre", nombre);
        salida.writeFields();
    }
}
