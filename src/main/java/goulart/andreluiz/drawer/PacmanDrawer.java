package goulart.andreluiz.drawer;

import goulart.andreluiz.*;
import goulart.andreluiz.entity.*;

import java.awt.*;

public class PacmanDrawer {

    private final Pacman pacman;
    public boolean mouthOpen = true;
    private int countToChangeMouth = 0;


    public PacmanDrawer( Pacman pacman ) {
        this.pacman = pacman;
    }

    public void draw( Graphics2D g2d ) {

        int row = pacman.getPosition().getPaintY();
        int column = pacman.getPosition().getPaintX();
        int width = GameConstants.TILE;
        int height = GameConstants.TILE;

        drawBody( g2d, row, column, width, height );
        drawMouth( g2d, row, column, width, height );
        drawEye( g2d, row, column, width, height );
    }


    private void drawBody( Graphics2D g2d, int row, int column, int width, int height ) {
        if ( pacman.isPoweredUp() ) {
            drawPowerBody( g2d, row, column, width, height );
            return;
        }
        if ( pacman.isAlive() ) {
            drawNormalBody( g2d, row, column, width, height );
            return;
        }
        drawDeathBody( g2d, row, column, width, height );
    }

    private void drawNormalBody( Graphics2D g2d, int row, int column, int width, int height ) {
        g2d.setColor( Color.YELLOW );
        g2d.fillArc( row, column, width, height, 0, 360 );
    }

    private void drawPowerBody( Graphics2D g2d, int row, int column, int width, int height ) {
        g2d.setColor( new Color( 0, 100, 0 ) );
        g2d.fillArc( row, column, width + 2, height + 2, 0, 360 );
    }

    private void drawDeathBody( Graphics2D g2d, int row, int column, int width, int height ) {
        g2d.setColor( new Color( 128, 128, 128, 150 ) );
        g2d.fillArc( row, column, width, height, 0, 360 );
    }

    private void drawMouth( Graphics2D g2d, int row, int column, int width, int height ) {
        g2d.setColor( Color.BLACK );
        final int mouthStart = getMouthStart();
        final int mouthAngle = getMouthAngle();
        g2d.fillArc( row, column, width + 1, height, mouthStart, mouthAngle );
        setMouthProperties();
    }

    private void setMouthProperties() {
        if ( ++countToChangeMouth >= 8 ) {
            countToChangeMouth = 0;
            mouthOpen = !mouthOpen;
        }
    }

    private int getMouthAngle() {
        return mouthOpen || pacman.getDirection() == Direction.NONE ? 45 : 5;
    }

    private int getMouthStart() {
        int mouthAngle = 45;
        return switch ( pacman.getDirection() ) {
            case LEFT -> 180 - mouthAngle / 2;
            case UP -> 90 - mouthAngle / 2;
            case DOWN -> 270 - mouthAngle / 2;
            default -> -mouthAngle / 2;
        };
    }

    private void drawEye( Graphics2D g2d, int row, int column, int width, int height ) {
        int eyeW = width / 4;
        int eyeH = height / 4;
        int eyeX = row + width / 2;
        int eyeY = column + height / 4;

        if ( !pacman.isAlive() ) {
            g2d.setColor( Color.BLACK );
            g2d.setStroke( new BasicStroke( 3 ) );
            g2d.drawLine( eyeX, eyeY, eyeX + eyeW, eyeY + eyeH );
            g2d.drawLine( eyeX + eyeW, eyeY, eyeX, eyeY + eyeH );
            return;
        }

        g2d.setColor( Color.RED );
        g2d.fillOval( eyeX, eyeY, eyeW, eyeH );

        int pupilW = eyeW / 2;
        int pupilH = eyeH / 2;
        g2d.setColor( Color.BLACK );
        g2d.fillOval( eyeX + pupilW / 2, eyeY + pupilH / 2, pupilW, pupilH );
    }

}
