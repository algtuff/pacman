package goulart.andreluiz.entity;

import goulart.andreluiz.GameConstants;
import goulart.andreluiz.Position;

import java.awt.*;

public class Block implements Entity {
    private static final Color COLOR = Color.BLUE;
    private final Position position;

    public Block( int x, int y ) {
        this.position = Position.of( x, y );
    }

    @Override
    public Position getPosition() {
        return position;
    }

    @Override
    public void draw( Graphics2D g2d ) {
        if ( g2d == null ) {
            return;
        }
        int row = position.getPaintY();
        int column = position.getPaintX();

        g2d.setColor( COLOR );
        g2d.fillRect( row,
            column,
            GameConstants.TILE,
            GameConstants.TILE );
    }
}
