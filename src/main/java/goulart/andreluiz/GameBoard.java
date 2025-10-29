package goulart.andreluiz;

import goulart.andreluiz.controller.GameController;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import static goulart.andreluiz.GameConstants.WINDOW_HEIGHT;
import static goulart.andreluiz.GameConstants.WINDOW_WIDTH;

public class GameBoard extends JPanel implements ActionListener, KeyListener {

    // height reserved for the HUD (score / lives / level)

    private final GameController gameController;

    public GameBoard() {
        configureBoardSize();
        configureProperties();
        Timer timer = new Timer( GameConstants.GAME_SPEED, this );
        timer.start();
        gameController = new GameController();
    }

    private void configureBoardSize() {
        // reserve extra space at bottom for HUD
        setPreferredSize( new Dimension( WINDOW_WIDTH, WINDOW_HEIGHT + GameConstants.HUD_HEIGHT ) );
        revalidate();
    }

    private void configureProperties() {
        setBackground( Color.BLACK );
        setFocusable( true );
        addKeyListener( this );
        setBorder( BorderFactory.createLineBorder( Color.BLACK, 10 ) );
    }

    @Override
    protected void paintComponent( Graphics g ) {
        super.paintComponent( g );
        Graphics2D g2 = (Graphics2D) g.create();
        try {
            // draw game entities in the main board area
            gameController.drawEntities( g2 );

            // draw HUD in the reserved bottom area
            int hudY = WINDOW_HEIGHT;
            int hudW = WINDOW_WIDTH;

            // background for HUD (slightly lighter than game background)
            g2.setColor( new Color( 30, 30, 30 ) );
            g2.fillRect( 0, hudY, hudW, GameConstants.HUD_HEIGHT );

            // draw a thin separator line
            g2.setColor( Color.DARK_GRAY );
            g2.drawLine( 0, hudY, hudW, hudY );

            // prepare text
            g2.setRenderingHint( RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON );
            g2.setColor( Color.WHITE );
            Font font = g2.getFont().deriveFont( Font.BOLD, 14f );
            g2.setFont( font );

            if ( gameController.getLives() == 0 ) {
                String gameOverText = "GAME OVER! " +
                    "Your Score: " + gameController.getScore() + " - " +
                    "Press 'R' to Restart";
                FontMetrics fm = g2.getFontMetrics();
                int textWidth = fm.stringWidth( gameOverText );
                int x = ( hudW - textWidth ) / 2;
                int y = hudY + ( GameConstants.HUD_HEIGHT + fm.getAscent() ) / 2 - 4;
                g2.drawString( gameOverText, x, y );
                return;
            }

            String scoreText = "Score: " + gameController.getScore();
            String livesText = "Lives: " + gameController.getLives();
            String levelText = "Level: " + gameController.getLevel();

            int padding = 12;
            FontMetrics fm = g2.getFontMetrics();

            // left: score
            int x = padding;
            int y = hudY + ( GameConstants.HUD_HEIGHT + fm.getAscent() ) / 2 - 4;
            g2.drawString( scoreText, x, y );

            // center: level
            String center = levelText;
            int centerX = ( hudW - fm.stringWidth( center ) ) / 2;
            g2.drawString( center, centerX, y );

            // right: lives
            String right = livesText;
            int rightX = hudW - padding - fm.stringWidth( right );
            g2.drawString( right, rightX, y );


        } finally {
            g2.dispose();
        }
    }

    @Override
    public void actionPerformed( ActionEvent e ) {
        gameController.updateGame();
        repaint();
    }

    private Direction getDirectionFromKeyCode( int keyCode ) {
        return switch ( keyCode ) {
            case KeyEvent.VK_UP -> Direction.UP;
            case KeyEvent.VK_DOWN -> Direction.DOWN;
            case KeyEvent.VK_LEFT -> Direction.LEFT;
            case KeyEvent.VK_RIGHT -> Direction.RIGHT;
            default -> Direction.NONE;
        };
    }

    @Override
    public void keyPressed( KeyEvent e ) {
        Direction direction = getDirectionFromKeyCode( e.getKeyCode() );
        gameController.changePacmanDirection( direction );
    }

    @Override
    public void keyReleased( KeyEvent e ) {
        if ( e.getKeyChar() == 'r' || e.getKeyChar() == 'R' ) {
            gameController.restartGame();
        }
    }

    @Override
    public void keyTyped( KeyEvent e ) {
    }

}
