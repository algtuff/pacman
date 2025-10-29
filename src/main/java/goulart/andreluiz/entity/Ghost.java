package goulart.andreluiz.entity;

import goulart.andreluiz.*;
import goulart.andreluiz.drawer.*;

import java.awt.*;
import java.util.List;
import java.util.Random;

public class Ghost implements Entity, MovingEntity {
    private final Position position;
    private final Color color;
    private final GhostDrawer ghostDrawer;
    private boolean dead = false;
    private Direction direction = Direction.NONE;
    private int iteration = 0;

    public Ghost( int x, int y ) {
        this.position = Position.of( x, y );
        this.color = getRandomColor();
        this.ghostDrawer = new GhostDrawer( this );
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
        ghostDrawer.draw( g2d );
    }

    private void dealWithCollision( List<Entity> entities, Entity entity ) {
        if ( entity instanceof Block ) {
            changeDirection( entities );
            move( entities );
            return;
        }

        if ( entity instanceof Ghost
            || entity instanceof Food
            || entity instanceof PowerBlock
            || entity instanceof FakeBlock ) {
            move();
        }
    }

    public void move( List<Entity> entities ) {
        Entity collisionEntity = willCollide( entities );
        if ( collisionEntity == null ) {
            move();
            return;
        }
        dealWithCollision( entities, collisionEntity );
    }

    public boolean foundPacman( Pacman pacman ) {
        return this.position.getX() == pacman.getPosition().getX()
            && this.position.getY() == pacman.getPosition().getY();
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

    private void changeDirection( List<Entity> entities ) {
        Random rand = new Random();
        Direction[] directions = Direction.values();
        direction = directions[rand.nextInt( directions.length - 1 )];
    }

    private Color getRandomColor() {
        int r = (int) ( Math.random() * 256 );
        int g = (int) ( Math.random() * 256 );
        int b = (int) ( Math.random() * 256 );
        return new Color( r, g, b );
    }

    private void deadMove() {
        if ( ++iteration < 4 ) {
            return;
        }
        iteration = 0;
        goGoHome();
        if ( isAtHome() ) {
            dead = false;
        }
    }

    public void continueMoving( List<Entity> entities ) {
        if ( dead ) {
            deadMove();
            return;
        }
        if ( mustChangeDirection() || direction == Direction.NONE ) {
            changeDirection( entities );
        }
        move( entities );
    }

    private boolean mustChangeDirection() {
        return Math.random() < 0.02;
    }

    private Entity willCollide( List<Entity> entities ) {
        final Position nextPos = getNextPosition( direction );
        return entities.stream()
            .filter( block -> block.getPosition().getX() == nextPos.getX()
                && block.getPosition().getY() == nextPos.getY() )
            .findFirst()
            .orElse( null );
    }

    private Position getNextPosition( Direction direction ) {
        return switch ( direction ) {
            case UP -> Position.of( position.getX() - 1, position.getY() );
            case DOWN -> Position.of( position.getX() + 1, position.getY() );
            case LEFT -> Position.of( position.getX(), position.getY() - 1 );
            case RIGHT -> Position.of( position.getX(), position.getY() + 1 );
            default -> Position.of( position.getX(), position.getY() );
        };
    }

    public void goTeleportationHome() {
        position.setX( GameConstants.GHOST_START_X );
        position.setY( GameConstants.GHOST_START_Y );
        direction = Direction.NONE;
    }

    public Color getColor() {
        return color;
    }

    public Direction getDirection() {
        return direction;
    }

    public void die() {
        this.dead = true;
    }

    public boolean isDead() {
        return dead;
    }

    private void goGoHome() {
        int positionX = position.getX();
        int positionY = position.getY();
        if ( positionX < GameConstants.GHOST_START_X ) {
            position.moveDown();
            return;
        }
        if ( positionX > GameConstants.GHOST_START_X ) {
            position.moveUp();
            return;
        }
        if ( positionY < GameConstants.GHOST_START_Y ) {
            position.moveRight();
            return;
        }
        if ( positionY > GameConstants.GHOST_START_Y ) {
            position.moveLeft();
        }
    }

    private boolean isAtHome() {
        return position.getX() == GameConstants.GHOST_START_X
            && position.getY() == GameConstants.GHOST_START_Y;
    }
}
