package goulart.andreluiz;

public class Position {

    private int x;
    private int y;
    private int fractionY;
    private int fractionX;

    private Position() {
    }

    public static Position of( int x, int y ) {
        Position p = new Position();
        p.x = x;
        p.y = y;
        return p;
    }

    public void moveUp() {
        this.fractionX = fractionX - GameConstants.FRACTION;
        this.fractionY = 0;
        if ( this.fractionX <= -GameConstants.TILE ) {
            this.x--;
            this.fractionX = 0;
        }
    }

    public void moveDown() {
        this.fractionX = fractionX + GameConstants.FRACTION;
        this.fractionY = 0;
        if ( this.fractionX >= GameConstants.TILE ) {
            this.x++;
            this.fractionX = 0;
        }
    }

    public void moveLeft() {
        this.fractionY = fractionY - GameConstants.FRACTION;
        this.fractionX = 0;
        if ( this.fractionY <= -GameConstants.TILE ) {
            this.y--;
            this.fractionY = 0;
        }
    }

    public void moveRight() {
        this.fractionY = fractionY + GameConstants.FRACTION;
        this.fractionX = 0;
        if ( this.fractionY >= GameConstants.TILE ) {
            this.y++;
            this.fractionY = 0;
        }
    }

    public int getX() {
        return x;
    }

    public void setX( int x ) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY( int y ) {
        this.y = y;
    }

    public int getPaintX() {
        return ( x * GameConstants.TILE ) + fractionX;
    }

    public int getPaintY() {
        return ( y * GameConstants.TILE ) + fractionY;
    }
}
