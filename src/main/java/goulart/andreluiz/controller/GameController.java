package goulart.andreluiz.controller;

import goulart.andreluiz.*;
import goulart.andreluiz.audio.Mp3Player;
import goulart.andreluiz.entity.*;
import goulart.andreluiz.factory.*;
import goulart.andreluiz.service.BoardService;

import java.awt.*;
import java.util.*;
import java.util.List;

public class GameController {
    private final BoardService boardService;
    private List<Entity> entities;
    private List<Ghost> ghosts;
    private Pacman pacman;

    private int score;
    private int lives;
    private int level;

    private boolean isPlaying = true;

    public GameController() {
        this.boardService = new BoardService();
        initGameBoard();
        initMusic();
    }

    public int getScore() {
        return score;
    }

    public int getLives() {
        return lives;
    }

    public int getLevel() {
        return level;
    }

    public void loseLife() {
        if ( lives > 0 ) lives--;
    }

    public void nextLevel() {
        level++;
    }

    private void initGameBoard() {
        initStates();
        loadEntities();
        createGhosts();
        createPacman();
    }

    private void initStates() {
        isPlaying = true;
        lives = 3;
        score = 0;
        level = 1;
    }

    private void createPacman() {
        pacman = PacmanFactory.of( GameConstants.PACMAN_START_X, GameConstants.PACMAN_START_Y );
    }

    private void createGhosts() {
        ghosts = new ArrayList<>();
        for ( int i = 0; i < GameConstants.GHOST_NUMBER + level; i++ ) {
            ghosts.add( GhostFactory.of( GameConstants.GHOST_START_X, GameConstants.GHOST_START_Y ) );
        }
    }

    private void loadEntities() {
        entities = boardService.getBoardEntities();
    }

    private void initMusic() {
        try {
            Mp3Player.getInstance().playMp3FromResource( "sounds/start.mp3" );
        } catch ( Exception _ ) {
        }

    }

    public void changePacmanDirection( Direction direction ) {
        pacman.move( entities, direction );
    }

    private void updatePacman() {
        pacman.continueMoving( entities );
        this.score = pacman.getScore();
        if ( isPlaying && !pacman.isAlive() ) {
            isPlaying = false;
            loseLife();
        }
    }

    private void pacmanIsFound( Ghost ghost ) {
        if ( pacman.isPoweredUp() ) {
            ghost.die();
            pacman.eatGhost();
            return;
        }
        pacman.die();
    }

    private void updateGhosts() {
        for ( Ghost ghost : ghosts ) {
            if ( ghost.foundPacman( pacman ) ) {
                pacmanIsFound( ghost );
                continue;
            }
            ghost.continueMoving( entities );
        }
    }

    public void updateGame() {
        if ( lives == 0 ) {
            return;
        }

        updatePacman();
        updateGhosts();
        if ( isLevelComplete() ) {
            startNextLevel();
        }
    }

    private boolean isLevelComplete() {
        return entities.stream()
            .noneMatch( e -> e instanceof Food || e instanceof PowerBlock );
    }

    private void startNextLevel() {
        nextLevel();
        entities = boardService.getBoardEntities();
        createGhosts();
    }

    public void drawEntities( Graphics2D graphics2D ) {
        if ( graphics2D == null || this.entities == null ) {
            return;
        }
        entities.forEach( entity -> {
            drawEntity( graphics2D, entity );
        } );
        ghosts.forEach( ghost -> ghost.draw( graphics2D ) );
        pacman.draw( graphics2D );
    }

    private void drawEntity( Graphics2D graphics2D, Entity entity ) {
        if ( entity != null ) {
            entity.draw( graphics2D );
        }
    }

    public void restartGame() {
        if ( lives == 0 ) {
            initGameBoard();
            return;
        }
        isPlaying = true;
        pacman.reborn();
        sendGhostsToHome();
    }

    private void sendGhostsToHome() {
        for ( Ghost ghost : ghosts ) {
            ghost.goTeleportationHome();
        }
    }
}
