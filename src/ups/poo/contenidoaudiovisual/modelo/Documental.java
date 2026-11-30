package ups.poo.contenidoaudiovisual.modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Documental extends ContenidoAudiovisual {
    private static final long serialVersionUID = 1L;

    private String estudio;
    private final ArrayList<Investigador> investigadores;

    public Documental(String titulo, int duracionEnMinutos, String genero, String estudio, String plataforma) {
        super(titulo, duracionEnMinutos, genero, plataforma);
        this.estudio = estudio;
        this.investigadores = new ArrayList<>();
    }

    public void agregarInvestigador(Investigador... nuevosInvestigadores) {
        Collections.addAll(investigadores, nuevosInvestigadores);
    }

    public List<Investigador> getInvestigadores() {
        return Collections.unmodifiableList(investigadores);
    }

    public String getEstudio() {
        return estudio;
    }

    public void setEstudio(String estudio) {
        this.estudio = estudio;
    }

    @Override
    public String getTipo() {
        return "DOCUMENTAL";
    }
}
