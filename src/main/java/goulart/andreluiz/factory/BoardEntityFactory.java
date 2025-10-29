package goulart.andreluiz.factory;

import goulart.andreluiz.entity.*;

public class BoardEntityFactory {
    public BoardEntityFactory() {
    }

    public Entity create( char character, int x, int y ) {
        return switch ( character ) {
            case '#' -> new Block( x, y );
            case 'F' -> new FakeBlock( x, y );
            case '.' -> new Food( x, y );
            case 'o' -> new PowerBlock( x, y );
            default -> null;
        };
    }
}
