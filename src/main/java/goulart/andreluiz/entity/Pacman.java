package goulart.andreluiz.entity;

import goulart.andreluiz.Direction;
import goulart.andreluiz.GameConstants;
import goulart.andreluiz.Position;
import goulart.andreluiz.audio.*;
import goulart.andreluiz.drawer.*;
import javazoom.jl.decoder.*;

import java.awt.*;
import java.io.*;
import java.util.List;

public class Pacman implements Entity, MovingEntity {
    private final Position position;
    private final PacmanDrawer pacmanDrawer;
    private Direction direction = Direction.NONE;
    private boolean alive = true;
    private Direction directionToGo;
    private int score = 0;
    private boolean poweredUp = false;

    public Pacman( int x, int y ) {
        this.position = Position.of( x, y );
        this.pacmanDrawer = new PacmanDrawer( this );
    }

    @Override
    public Position getPosition() {
        return position;
    }

    public Direction getDirection() {
        return direction;
    }

    public boolean isPoweredUp() {
        return poweredUp;
    }

    @Override
    public void draw( Graphics2D g2d ) {
        if ( g2d == null ) {
            return;
        }
        pacmanDrawer.draw( g2d );
    }

    private void dealWithCollision( List<Entity> entities, Entity entity, Direction direction ) {
        if ( entity instanceof Block || entity instanceof FakeBlock ) {
            if ( this.direction != direction ) {
                directionToGo = direction;
                continueMoving( entities );
                return;
            }
            stop();
            return;
        }

        this.direction = direction;

        if ( entity instanceof Food ) {
            eat( entities, entity );
            return;
        }

        if ( entity instanceof PowerBlock ) {
            eatPower( entities, entity );
            return;
        }
        stop();
    }


    public void die() {
        stop();

        try {
            if ( alive ) {
                Mp3Player.getInstance().playMp3FromResource( "sounds/death.mp3" );
            }
        } catch ( IOException | JavaLayerException e ) {
            throw new RuntimeException( e );
        }

        alive = false;
    }

    private void eat( List<Entity> entities, Entity food ) {
        move();
        entities.remove( food );
        increaseScore( 10 );
        try {
            Mp3Player.getInstance().playMp3FromResource( "sounds/food.mp3" );
        } catch ( IOException | JavaLayerException e ) {
            throw new RuntimeException( e );
        }
    }

    private void eatPower( List<Entity> entities, Entity food ) {
        move();
        entities.remove( food );
        increaseScore( 50 );
        try {
            Mp3Player.getInstance().playMp3FromResource( "sounds/power.mp3" );
        } catch ( IOException | JavaLayerException e ) {
            throw new RuntimeException( e );
        }
        activatePowerMode();
    }

    private boolean canGo( List<Entity> entities, Direction direction ) {
        final Position nextPos = getNextPosition( direction );
        final Entity entity = entities.stream()
            .filter( block -> block.getPosition().getX() == nextPos.getX()
                && block.getPosition().getY() == nextPos.getY() )
            .findFirst()
            .orElse( null );
        return !( entity instanceof Block || entity instanceof FakeBlock );
    }


    public void move( List<Entity> entities, Direction direction ) {
        if ( !alive ) {
            return;
        }

        if ( directionToGo != null && canGo( entities, directionToGo ) ) {
            direction = directionToGo;
            directionToGo = null;
        }

        Entity collisionEntity = willCollide( entities, direction );
        if ( collisionEntity == null ) {
            this.direction = direction;
            move();
            return;
        }
        dealWithCollision( entities, collisionEntity, direction );
    }

    private void move() {
        if ( Direction.LEFT == direction ) {
            position.moveLeft();
            return;
        }
        if ( Direction.RIGHT == direction ) {
            position.moveRight();
            return;
        }
        if ( Direction.UP == direction ) {
            position.moveUp();
            return;
        }
        if ( Direction.DOWN == direction ) {
            position.moveDown();
            return;
        }
        stop();
    }


    @Override
    public void stop() {
        direction = Direction.NONE;
    }

    private Position getNextPosition( Direction dir ) {
        return switch ( dir ) {
            case UP -> Position.of( position.getX() - 1, position.getY() );
            case DOWN -> Position.of( position.getX() + 1, position.getY() );
            case LEFT -> Position.of( position.getX(), position.getY() - 1 );
            case RIGHT -> Position.of( position.getX(), position.getY() + 1 );
            default -> Position.of( position.getX(), position.getY() );
        };
    }

    private Entity willCollide( List<Entity> entities, Direction dir ) {
        final Position nextPos = getNextPosition( dir );
        return entities.stream()
            .filter( block -> block.getPosition().getX() == nextPos.getX()
                && block.getPosition().getY() == nextPos.getY() )
            .findFirst()
            .orElse( null );
    }

    @Override
    public void continueMoving( List<Entity> entities ) {
        move( entities, direction );
    }

    public boolean isAlive() {
        return alive;
    }

    public int getScore() {
        return score;
    }

    private void increaseScore( int points ) {
        score += points;
    }

    public void reborn() {
        alive = true;
    }

    private void activatePowerMode() {
        poweredUp = true;
        new Thread( () -> {
            try {
                Thread.sleep( 6000 );
            } catch ( InterruptedException e ) {
                throw new RuntimeException( e );
            }
            poweredUp = false;
        } ).start();
    }

    public void eatGhost() {
        increaseScore( GameConstants.GHOST_EAT_SCORE );
    }
}
