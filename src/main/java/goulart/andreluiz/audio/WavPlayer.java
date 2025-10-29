package goulart.andreluiz.audio;

import javax.sound.sampled.*;
import java.io.IOException;
import java.io.InputStream;
import java.net.*;

public class WavPlayer {

    private static WavPlayer instance = null;

    private WavPlayer() {

    }

    public static WavPlayer getInstance() {
        if ( instance == null ) {
            instance = new WavPlayer();
        }
        return instance;
    }


    public void playWavResource( String resourcePath ) throws IOException, UnsupportedAudioFileException, LineUnavailableException {
        URL url = getClass().getClassLoader().getResource( resourcePath );
        if ( url == null ) {
            System.err.println( "Resource not found: " + resourcePath );
            return;
        }

        InputStream audioStream = url.openStream();
        if ( audioStream == null ) {
            System.err.println( "Resource not found: " + resourcePath );
            return;
        }

        AudioInputStream audioInputStream = AudioSystem.getAudioInputStream( audioStream );
        Clip clip = AudioSystem.getClip();
        clip.open( audioInputStream );
        clip.start();

        // Optional: Wait for the sound to finish playing
        clip.addLineListener( event -> {
            if ( event.getType() == LineEvent.Type.STOP ) {
                clip.close();
            }
        } );

    }
}
