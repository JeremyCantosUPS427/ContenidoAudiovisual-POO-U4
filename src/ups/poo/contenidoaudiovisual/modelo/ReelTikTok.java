package ups.poo.contenidoaudiovisual.modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ReelTikTok extends ContenidoAudiovisual {
    private static final long serialVersionUID = 1L;

    private String descripcion;
    private ArrayList<Influencer> influencers;

    public ReelTikTok(String titulo, int duracionEnMinutos, String genero,
                      String descripcion, String plataforma) {
        super(titulo, duracionEnMinutos, genero, plataforma);
        this.descripcion = descripcion;
        this.influencers = new ArrayList<>();
    }

    public void agregarInfluencer(Influencer... nuevosInfluencers) {
        Collections.addAll(influencers, nuevosInfluencers);
    }

    public List<Influencer> getInfluencers() {
        return Collections.unmodifiableList(influencers);
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public String getTipo() {
        return "RELS DE TIKTOK";
    }

    protected final void reemplazarInfluencers(List<Influencer> nuevosInfluencers) {
        influencers = new ArrayList<>(nuevosInfluencers);
    }
}
