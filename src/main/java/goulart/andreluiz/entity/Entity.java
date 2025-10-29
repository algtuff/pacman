package goulart.andreluiz.entity;

import goulart.andreluiz.Position;

import java.awt.Graphics2D;

public interface Entity {
    Position getPosition();

    void draw( Graphics2D g2d );
}
