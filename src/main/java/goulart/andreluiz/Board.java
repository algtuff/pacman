package goulart.andreluiz;

import javax.swing.*;

public class Board extends JFrame {
    public Board() {
        initUI();
    }

    private void initUI() {
        setTitle("Pacman");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        add(new GameBoard());
        pack();
    }
}

