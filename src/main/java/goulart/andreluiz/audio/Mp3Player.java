package goulart.andreluiz.audio;

import javazoom.jl.decoder.*;
import javazoom.jl.player.Player;

import java.io.*;
import java.net.URL;

public class Mp3Player {

    private static Mp3Player instance = null;
    private Player player;

    private Mp3Player() {

    }

    public static Mp3Player getInstance() {
        if ( instance == null ) {
            instance = new Mp3Player();
        }
        return instance;
    }

    public void playMp3FromResource( String resourcePath ) throws IOException, JavaLayerException {
        URL url = getClass().getClassLoader().getResource( resourcePath );
        if ( url == null ) {
            System.err.println( "Resource not found: " + resourcePath );
            return;
        }

        InputStream is = url.openStream();

        player = new Player( is );

        new Thread( () -> {
            try {
                player.play();
            } catch ( JavaLayerException e ) {
                throw new RuntimeException( e );
            }
        } ).start();
    }
}
