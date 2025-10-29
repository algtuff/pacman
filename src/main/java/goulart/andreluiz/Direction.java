package goulart.andreluiz;

public enum Direction {
    LEFT(-1,0), RIGHT(1,0), UP(0,-1), DOWN(0,1), NONE(0,0);
    public final int dx;
    public final int dy;
    Direction(int dx,int dy){ this.dx=dx; this.dy=dy; }
    public static Direction fromKey(int keyCode) {
        switch (keyCode) {
            case java.awt.event.KeyEvent.VK_LEFT: return LEFT;
            case java.awt.event.KeyEvent.VK_RIGHT: return RIGHT;
            case java.awt.event.KeyEvent.VK_UP: return UP;
            case java.awt.event.KeyEvent.VK_DOWN: return DOWN;
            default: return NONE;
        }
    }
    public Direction opposite() {
        if (this==LEFT) return RIGHT;
        if (this==RIGHT) return LEFT;
        if (this==UP) return DOWN;
        if (this==DOWN) return UP;
        return NONE;
    }
}

