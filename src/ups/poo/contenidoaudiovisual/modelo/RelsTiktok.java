package ups.poo.contenidoaudiovisual.modelo;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamField;
import java.util.ArrayList;

/** @deprecated Use {@link ReelTikTok}. Se conserva para leer estados anteriores. */
@Deprecated
public class RelsTiktok extends ReelTikTok {
    private static final long serialVersionUID = 1L;

    private static final ObjectStreamField[] serialPersistentFields = {
            new ObjectStreamField("descripción", String.class),
            new ObjectStreamField("listainfluencers", ArrayList.class)
    };

    public RelsTiktok(String titulo, int duracionEnMinutos, String genero, String descripcion, String plataforma) {
        super(titulo, duracionEnMinutos, genero, descripcion, plataforma);
    }

    /** @deprecated Use {@link #agregarInfluencer(Influencer...)}. */
    @Deprecated
    public void AgregarInfluencer(Influencer... nuevosInfluencers) {
        agregarInfluencer(nuevosInfluencers);
    }

    /** @deprecated Use {@link #getDescripcion()}. */
    @Deprecated
    public String getTematica() {
        return getDescripcion();
    }

    /** @deprecated Use {@link #setDescripcion(String)}. */
    @Deprecated
    public void setTematica(String tematica) {
        setDescripcion(tematica);
    }

    private void readObject(ObjectInputStream entrada) throws IOException, ClassNotFoundException {
        ObjectInputStream.GetField campos = entrada.readFields();
        setDescripcion((String) campos.get("descripción", null));
        ArrayList<?> influencers = (ArrayList<?>) campos.get("listainfluencers", new ArrayList<>());
        ArrayList<Influencer> influencersRecuperados = new ArrayList<>();
        for (Object influencer : influencers) {
            influencersRecuperados.add((Influencer) influencer);
        }
        reemplazarInfluencers(influencersRecuperados);
    }

    private void writeObject(ObjectOutputStream salida) throws IOException {
        ObjectOutputStream.PutField campos = salida.putFields();
        campos.put("descripción", getDescripcion());
        campos.put("listainfluencers", new ArrayList<>(getInfluencers()));
        salida.writeFields();
    }
}
