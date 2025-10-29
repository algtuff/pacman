package goulart.andreluiz.factory;

import goulart.andreluiz.entity.*;

public class PacmanFactory {

    private PacmanFactory() {
    }

    public static Pacman of( int x, int y ) {
        return new Pacman( x, y );
    }
}
