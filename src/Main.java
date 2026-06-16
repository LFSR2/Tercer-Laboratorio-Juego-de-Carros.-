import java.io.File;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import vista.PilotoVista;

public class Main {
    
    // variable para mantener el audio reproduciendose
    private static Clip musicaClip;

    public static void main(String[] args) {
       
        reproducirMusicaInfinita();

        // primero sale la interfas de registrar usuario
        PilotoVista inicio = new PilotoVista();
        inicio.setVisible(true);
    }

    // metodo  para reproducir la musica en bucle
    private static void reproducirMusicaInfinita() {
        try {
            String rutaProyecto = System.getProperty("user.dir");
            File archivoMusica = new File(rutaProyecto + File.separator + "musica.wav");
            
            if (archivoMusica.exists()) {
                musicaClip = AudioSystem.getClip();
                musicaClip.open(AudioSystem.getAudioInputStream(archivoMusica));
                
                // esto hace que se repita de forma continua
                musicaClip.loop(Clip.LOOP_CONTINUOUSLY); 
                musicaClip.start();
            } else {
                // este busaca la ruta exacta en donde NetBeans está buscando el archivo waw
                System.out.println("Oye, no encontré el archivo musica.wav en: " + archivoMusica.getAbsolutePath());
            }
        } catch (Exception e) {
            System.out.println("Error al cargar o reproducir el archivo de música: " + e.getMessage());
        }
    }
}