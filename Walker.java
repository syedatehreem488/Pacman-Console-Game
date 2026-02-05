
// ===== Base walker class (Abstraction) ===== //

abstract class Walker {
    protected int x, y;
    protected final char symbol; //P for Pacman, G for Ghost1 , H for Ghost 2

    //Constructor for walker
    public Walker(int x, int y, char symbol) {
        this.x = x;
        this.y = y;
        this.symbol = symbol;
    }

    //Moving around in maze
    public abstract void move(char[][] maze);

    //Getter of position
    public int[] getPosition() {
        return new int[]{x, y};
    }

    //Getter of Symbol
    public char getSymbol() {
        return symbol;
    }
}