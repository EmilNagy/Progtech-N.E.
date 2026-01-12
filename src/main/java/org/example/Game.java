package org.example;

import java.util.Scanner;

public class Game {
    private final Board board;
    private final Player human;
    private final Player ai;

    public Game(int rows, int cols) {
        this.board = new Board(rows, cols);
        this.human = new Player('x', "Ember");
        this.ai = new Player('o', "Gep");
    }

    public void start() {
        Scanner scanner = new Scanner(System.in);
        board.placeInitial(human.getSymbol());
        board.print();

        while (!board.isGameOver()) {
            System.out.print("Add meg a lepesed (pl. b3): ");
            String move = scanner.nextLine();
            if (board.place(move, human.getSymbol())) {
                board.print();
                if (board.checkWin(human.getSymbol())) {
                    System.out.println("Nyertel!");
                    break;
                }
                String aiMove = board.randomMove();
                board.place(aiMove, ai.getSymbol());
                System.out.println("Gep lepett: " + aiMove);
                board.print();
                if (board.checkWin(ai.getSymbol())) {
                    System.out.println("A gep nyert!");
                    break;
                }
            } else {
                System.out.println("ervenytelen lepes.");
            }
        }
    }
}
