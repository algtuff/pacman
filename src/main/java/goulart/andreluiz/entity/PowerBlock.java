package goulart.andreluiz.entity;

import goulart.andreluiz.GameConstants;
import goulart.andreluiz.Position;

import java.awt.*;

import static goulart.andreluiz.GameConstants.TILE;

public class PowerBlock implements Entity {

    private static final int RADIUS = TILE / 3;
    private final Position position;

    public PowerBlock( int x, int y ) {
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

        drawPowerPill( g2d, row, column );
    }

    private void drawPowerPill( Graphics2D g2d, int row, int column ) {
        final int diameter = RADIUS * 2;
        final int rowPosition = row + ( TILE - diameter ) / 2;
        final int columnPosition = column + ( TILE - diameter ) / 2;

        g2d.setColor( GameConstants.PELLET_COLOR );
        g2d.fillOval( rowPosition, columnPosition, diameter, diameter );

    }
}
