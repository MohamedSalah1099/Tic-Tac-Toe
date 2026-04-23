package org.example;

import org.example.Player;
import org.example.Board;
import org.example.InputHandler;


public class Game {
    private Board board;
    private Player player1;
    private Player player2;
    private Player currentPlayer;

    public Game(){
        board = new Board();
        player1 = new Player("Player 1", 'X');
        player2 = new Player("Player 2",'O');
        currentPlayer = player1;
    }
    public void start(){
        while (true){
            board.printBoard();

            int row = InputHandler.getNumber("Enter row (0-2): ");
            int col = InputHandler.getNumber("Enter col (0-2): ");

            if(!board.placeMove(row , col , currentPlayer.getSymbol())){
                System.out.println("Invalid move. Try again");
                continue;
            }

            if(board.checkWin()){
                board.printBoard();
                System.out.println(currentPlayer.getName() + "wins!");
                break;
            }
            if(board.isFull()){
                board.printBoard();
                System.out.println("It's a draw!");
                break;
            }

            switchPlayer();
        }
    }

    private void switchPlayer(){
        currentPlayer=(currentPlayer == player1)? player2 : player1;
    }
}

