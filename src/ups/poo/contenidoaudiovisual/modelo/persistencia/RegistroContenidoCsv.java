package ups.poo.contenidoaudiovisual.modelo.persistencia;

/** Datos inmutables del esquema CSV que reciben los creadores de contenidos. */
public final class RegistroContenidoCsv {
    private final String tipo;
    private final String titulo;
    private final int duracionEnMinutos;
    private final String genero;
    private final String estudio;
    private final String plataforma;
    private final String campoActores;
    private final String campoTemporadas;
    private final String campoInvestigadores;

    RegistroContenidoCsv(String tipo, String titulo, int duracionEnMinutos, String genero,
                         String estudio, String plataforma, String campoActores,
                         String campoTemporadas, String campoInvestigadores) {
        this.tipo = tipo;
        this.titulo = titulo;
        this.duracionEnMinutos = duracionEnMinutos;
        this.genero = genero;
        this.estudio = estudio;
        this.plataforma = plataforma;
        this.campoActores = campoActores;
        this.campoTemporadas = campoTemporadas;
        this.campoInvestigadores = campoInvestigadores;
    }

    public String getTipo() {
        return tipo;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getDuracionEnMinutos() {
        return duracionEnMinutos;
    }

    public String getGenero() {
        return genero;
    }

    public String getEstudio() {
        return estudio;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public String getCampoActores() {
        return campoActores;
    }

    public String getCampoTemporadas() {
        return campoTemporadas;
    }

    public String getCampoInvestigadores() {
        return campoInvestigadores;
    }
}
