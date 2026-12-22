package ConnectFour;

public class Board {
    private int rows;
    private int columns;
    private DiscColor[][] grid;

    Board(int row,int column){
        this.rows = row;
        this.columns = column;
        grid = new DiscColor[rows][columns];
    }


    public int getRow() {
        return rows;
    }

    public int getColumn() {
        return columns;
    }

    public DiscColor[][] getGrid() {
        return grid;
    }

    //Place it in column but it would return the row.
    /*
    Find the lowest empty row and place the disc and return the row it landed it
   Board
   column index is out of bounds
    columnn
     */
    public int placeDisc(int column, DiscColor color) {
        //edge case can place
        if (column < 0 || column >= getColumn())
            return -1;
        for (int row = rows - 1; row >= 0; row--) {
            if (grid[row][column] == null) {
                grid[row][column] = color;
                return row;
            }
        }
        return -1;
    }

    //column is full
    public boolean isFull(){
        for(int c=0;c<columns;c++){
            if(grid[0][c]==null){
                return false;
            }
        }
        return true;
    }

    /*
    Check for 4 in a row in all four directions return true if found or false others
    out of bounds colums
     */
    public boolean checkWin(DiscColor color, int column, int row) {
        if (column < 0 || column >= getColumn())
            return false;
        int[][] dir = new int[][]{
                {0, 1},//right
                {1, 0},//Up
                {1, 1},//Diagonal UP Right
                {-1, 1}, //Diagonal UP left
//
//                {1, -1},//Diagonal Down right
//                {0, -1},//left
//                {-1, 0},//Down
//                {-1, -1},//Diagonal DOWN Left
        };

        for (int i = 0; i < dir.length; i++) {
            int count = 1;
            count += countInDirection(row, column, dir[i][0], dir[i][1], color);
            count += countInDirection(row, column, -dir[i][0], -dir[i][1], color);
            if (count >= 4) return true;
        }

        return false;
    }

    private int countInDirection(int row,int column,int dr, int dc, DiscColor discColor){
        int r = row+dr;
        int c = column+dc;
        int count = 0;
        while (r >= 0 && r < getRow() && c >= 0 && c < getColumn() && grid[r][c] == discColor) {
            count++;
            r+=dr;
            c+=dc;
        }
        return count;
    }

    public void clearCell(int row,int col){
        if(grid[row][col]!=null){
            grid[row][col] = null;
        }
    }

}
