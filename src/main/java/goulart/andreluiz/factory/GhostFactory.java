package goulart.andreluiz.factory;

import goulart.andreluiz.entity.*;

public class GhostFactory {

    private GhostFactory() {
    }

    public static Ghost of( int x, int y ) {
        return new Ghost( x, y );
    }
}
