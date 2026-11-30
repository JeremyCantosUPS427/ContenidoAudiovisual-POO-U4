package ups.poo.contenidoaudiovisual.modelo;

import java.util.Arrays;
import java.util.List;

/** Crea los ejemplos que complementan los contenidos leídos del CSV. */
public final class FabricaContenidosEjemplo {
    private FabricaContenidosEjemplo() {
    }

    public static List<ContenidoAudiovisual> crearComplementarios() {
        return Arrays.asList(crearVideoMusical(), crearReel());
    }

    private static VideoMusical crearVideoMusical() {
        String[] artistas = {"Antonio Romero Mongue", "Rafael Ruiz Perdigones"};
        return new VideoMusical("Macarena", 3, "POP", "Estudio Bola S.L.", "Spotify", artistas);
    }

    private static ReelTikTok crearReel() {
        ReelTikTok reel = new ReelTikTok("Regalo 1 Millón de Dolares", 3, "entretenimiento",
                "Premio a ganador de concurso", "Tiktok-Lite");
        reel.agregarInfluencer(new Influencer("MrBeast", "Americana"));
        return reel;
    }
}
