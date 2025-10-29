package goulart.andreluiz.service;

import goulart.andreluiz.GameConstants;
import goulart.andreluiz.entity.*;
import goulart.andreluiz.factory.BoardEntityFactory;

import java.util.ArrayList;
import java.util.List;

public class BoardService {

    private List<Entity> getEntities() {
        BoardEntityFactory boardEntityFactory = new BoardEntityFactory();
        List<Entity> entities = new java.util.ArrayList<>();
        for ( int row = 0; row < GameConstants.ROWS; row++ ) {
            for ( int column = 0; column < GameConstants.COLS; column++ ) {
                String line = GameConstants.BASE[row];
                char ch = charAtOrSpace( line, column );
                entities.add(
                    boardEntityFactory.create( ch, row, column ) );
            }
        }
        return entities;
    }

    private List<Entity> getOrderedEntities( List<Entity> entities ) {
        List<Entity> ordenatedEntities = new ArrayList<>();
        ordenatedEntities.addAll(
            entities.stream()
                .filter( e -> e instanceof Block || e instanceof FakeBlock )
                .toList()
        );
        ordenatedEntities.addAll(
            entities.stream()
                .filter( e -> e instanceof Food )
                .toList()
        );
        ordenatedEntities.addAll(
            entities.stream()
                .filter( e -> e instanceof PowerBlock )
                .toList()
        );
        return ordenatedEntities;
    }

    public List<Entity> getBoardEntities() {
        List<Entity> entities = getEntities();
        return getOrderedEntities( entities );
    }

    private char charAtOrSpace( String line, int column ) {
        if ( column < line.length() ) return line.charAt( column );
        return ' ';
    }

}
