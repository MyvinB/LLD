package ConnectFour;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class ConnectFour {
    /*Connect Four is a two-player connection game where the players take turns placing their pieces in a 7x6 grid. The first player to connect four of their pieces in a row, column, or diagonal wins*/
    /*
    1.Primary Capabilities: Draw condition,
    2.Error Handling: Play out of turn or play out of
    3.Scope Boundaries: NO UI only backed

    Requirements:
    1.Two players take turns dropping disc into a 7 columns 6 row board.
    2.A dig falls to the lowest available tow in chosen column.
    3.The game ends when:
        - A players gets four disc in a row.(Vertical horizontal, or diagonal). They win.
        - The board is full its a draw.
    4.Invalid moves shold be rejected clearly:
        - Dropping in a full column
        - Moving out of turn.
        - Moving after the game is over.

    Out of scope:
    - UI Support
    - Concurrent games

    Entities:
    - Game
    - Board
    - Player
    - Disc
     */

    /*
    Implementation
    1. Defining the core logic.
    2. Consider the edge cases.
     */


    /*

   Extension
   1. How would you support a different board sizes
   2. How would you add an undo or move history?
   3. How would you add a computer opon
     */
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        Player p1 = new Player(DiscColor.BLUE);
        Player p2 = new Player(DiscColor.RED);
        Game game = new Game(p1,p2,6,7);
        game.startGame();
        while(game.getGameState()==GameState.IN_PROGRESS){
            Player current = game.getCurrentPlayer();
            System.out.println("Enter your column "+game.getCurrentPlayer()+" with "+ current.color);
            int column =  sc.nextInt();
            game.makeMove(current,column);
            game.visualise();
        }
        System.out.println(game.getGameState()+" "+game.getWinner());

    }
}
