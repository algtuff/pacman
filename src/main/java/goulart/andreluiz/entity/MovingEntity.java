package goulart.andreluiz.entity;

import goulart.andreluiz.Direction;

import java.util.List;

public interface MovingEntity {

    void stop();

    void continueMoving( List<Entity> entities );
}
