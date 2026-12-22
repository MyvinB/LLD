package ConnectFour;

import java.util.Stack;

public class Game {
    private Player player1;
    private Player player2;
    private Player currentPlayer;
    private Board board;
    private Player winner;
    private GameState gameState;
    private Stack<Move> moveHistory;

    Game(Player player1, Player player2, int row, int col){
        this.player1 = player1;
        this.player2 = player2;
        this.board = new Board(row,col);
        this.moveHistory = new Stack<>();
    }

    public void startGame(){
        this.gameState = GameState.IN_PROGRESS;
        //Start with first player
        this.currentPlayer = player1;
    }
    /*
    * Place the disc
    *check win
    * if not check for draw
    * switch turns
    *
    * Edge Cases
    * - game is already over
    * - wrong player turn
    *
    * Boars
    * - column index is out of bounds
    * - columnn
    * */
    public Boolean makeMove(Player player, int column){
        if(gameState!=GameState.IN_PROGRESS) return false;
        if(player!=currentPlayer) return false;
        int row = board.placeDisc(column,player.getColor());
        moveHistory.push(new Move(player,row,column));
        if(row==-1) return false;
        if(board.checkWin(player.getColor(),column,row)){
            winner = player;
            gameState = GameState.WON;
        }else if(board.isFull()){
            gameState = GameState.DRAW;
        }else{
            currentPlayer = (player==player1)?player2:player1;
        }
        return true;
    }

    public boolean undoLastMove(){
        if(moveHistory.isEmpty()) return false;
        Move last = moveHistory.pop();
        board.clearCell(last.row,last.col);
        currentPlayer = last.player;
        gameState = GameState.IN_PROGRESS;
        winner = null;
        return true;
    }

    public Player getCurrentPlayer(){
        return this.currentPlayer;
    }

    public GameState getGameState(){
        return this.gameState;
    }

    public Player getWinner(){
        return this.winner;
    }

    public Board getBoard(){
        return this.board;
    }

    // Coded by Gemini
    public void visualise() {
        DiscColor[][] grid = board.getGrid();
        int rows = board.getRow();
        int cols = board.getColumn();

        System.out.println();
        for (int r = 0; r < rows; r++) {
            System.out.print("| ");
            for (int c = 0; c < cols; c++) {
                DiscColor cell = grid[r][c];
                if (cell == null) {
                    System.out.print(". ");
                } else if (cell == DiscColor.RED) {
                    System.out.print("R ");
                } else {
                    System.out.print("B ");
                }
            }
            System.out.println("|");
        }

        System.out.print("+");
        for (int c = 0; c < cols; c++) {
            System.out.print("--");
        }
        System.out.println("-+");

        System.out.print("  ");
        for (int c = 0; c < cols; c++) {
            System.out.print(c + " ");
        }
        System.out.println();

        System.out.println("State: " + gameState);
        if (gameState == GameState.IN_PROGRESS && currentPlayer != null) {
            System.out.println("Turn: " + formatPlayer(currentPlayer));
        } else if (gameState == GameState.WON && winner != null) {
            System.out.println("Winner: " + formatPlayer(winner));
        } else if (gameState == GameState.DRAW) {
            System.out.println("It's a draw!");
        }
        System.out.println();
    }

    // Coded by Gemini
    private String formatPlayer(Player player) {
        String label = player.getName() != null ? player.getName() : "Player";
        return label + " (" + player.getColor() + ")";
    }

}
