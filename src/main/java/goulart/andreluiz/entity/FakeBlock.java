package goulart.andreluiz.entity;

import goulart.andreluiz.GameConstants;
import goulart.andreluiz.Position;

import java.awt.*;

public class FakeBlock implements Entity {
    private final Position position;

    public FakeBlock( int x, int y ) {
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
        g2d.setColor( Color.GREEN );

        int row = position.getPaintX();
        int column = position.getPaintY();

        g2d.fillRect( column,
            row,
            GameConstants.TILE,
            GameConstants.TILE );
    }
}
