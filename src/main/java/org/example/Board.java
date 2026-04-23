package org.example;

public class Board {
    private char[][] board;

    public Board (){
        board = new  char[3][3];
        initializeBoard();

    }
    private void initializeBoard(){
        for (int i=0; i < 3; i++){
            for (int j=0; j<3; j++){
                board[i][j]= ' ';
            }
        }
    }
    public void printBoard(){
        for(int i =0 ; i<3;i++){
          System.out.println(board[i][0] + " | " + board[i][1] + " | " + board[i][2]);
          if(i<2) System.out.println("--+---+--");
        }
    }

    public boolean placeMove(int row, int col, char symbol){
        if(row<0 || row >2 || col<0 || col>2) return false;
        if(board[row][col] != ' ') return false;

        board[row][col] = symbol;
        return true;
    }

    public boolean checkWin(){
        //Rows & Coloumns
       for (int i = 0; i<3; i++){
           if(board[i][0] != ' ' &&
              board[i][0]==board[i][1]&&
              board[i][1]==board[i][2]
             ) return true;

           if(board[0][i] != ' ' &&
              board[0][i]==board[1][i]&&
              board[0][i]==board[2][i]
             ) return true;
       }
       //Diagonals
       if(board[0][0] != ' ' &&
          board[0][0] == board [1][1]&&
          board[1][1] == board[2][2]
         ) return true;
       if (board [0][2] != ' ' &&
           board[0][2] == board [1][1] &&
           board[1][1] == board[2][0]
          )return true;
       return false;
    }
    public boolean isFull(){
        for(char[] row : board){
            for (char cell : row){
                if (cell == ' ') return false;
            }
        }
        return true;
    }


}
