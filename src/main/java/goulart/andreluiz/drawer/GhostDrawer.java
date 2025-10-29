package goulart.andreluiz.drawer;

import goulart.andreluiz.*;
import goulart.andreluiz.entity.*;

import java.awt.*;

import static goulart.andreluiz.Direction.DOWN;
import static goulart.andreluiz.Direction.LEFT;
import static goulart.andreluiz.Direction.RIGHT;
import static goulart.andreluiz.Direction.UP;

public class GhostDrawer {

    private final Ghost ghost;

    public GhostDrawer( Ghost ghost ) {
        this.ghost = ghost;
    }

    public void draw( Graphics2D g2d ) {
        int row = ghost.getPosition().getPaintY();
        int column = ghost.getPosition().getPaintX();
        int width = GameConstants.TILE;
        int height = GameConstants.TILE;

        if ( !ghost.isDead() ) {
            drawHead( g2d, row, column, width, height );
            drawBody( g2d, row, column, width, height );
            drawFringes( g2d, row, column, width, height );
        }
        drawEyes( g2d, row, column, width, height );
    }

    private void drawHead( Graphics2D g2d, int row, int column, int width, int height ) {
        g2d.setColor( ghost.getColor() );
        g2d.fillArc( row, column, width, height, 0, 180 );
    }

    private void drawBody( Graphics2D g2d, int row, int column, int width, int height ) {
        g2d.fillRect( row, column + height / 4, width, height * 3 / 4 );
    }

    private void drawEyes( Graphics2D g2d, int row, int column, int width, int height ) {
        int eyeW = width / 4;
        int eyeH = height / 4;
        int eyeY = column + height / 3;
        int leftEyeX = row + width / 4 - eyeW / 2;
        int rightEyeX = row + 3 * width / 4 - eyeW / 2;

        g2d.setColor( Color.WHITE );
        g2d.fillOval( leftEyeX, eyeY, eyeW, eyeH );
        g2d.fillOval( rightEyeX, eyeY, eyeW, eyeH );

        // Pupilas direcionadas
        int pupilW = eyeW / 2;
        int pupilH = eyeH / 2;
        int dx = 0, dy = 0;
        switch ( ghost.getDirection() ) {
            case LEFT:
                dx = -eyeW / 4;
                break;
            case RIGHT:
                dx = eyeW / 4;
                break;
            case UP:
                dy = -eyeH / 4;
                break;
            case DOWN:
                dy = eyeH / 4;
                break;
            default:
                break;
        }
        g2d.setColor( Color.BLUE );
        g2d.fillOval( leftEyeX + eyeW / 4 + dx, eyeY + eyeH / 4 + dy, pupilW, pupilH );
        g2d.fillOval( rightEyeX + eyeW / 4 + dx, eyeY + eyeH / 4 + dy, pupilW, pupilH );
    }

    private void drawFringes( Graphics2D g2d, int row, int column, int width, int height ) {
        g2d.setColor( ghost.getColor() );
        int fringeCount = 4;
        int fringeW = width / fringeCount;
        int fringeH = height / 4;
        for ( int i = 0; i < fringeCount; i++ ) {
            int fx = row + i * fringeW;
            int fy = column + height - fringeH / 2;
            g2d.fillOval( fx, fy, fringeW, fringeH );
        }
    }
}
