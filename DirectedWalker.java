
//===== Directed walker (Pacman) - Inheritance & Polymorphism ===== //

class DirectedWalker extends Walker {
    // Input direction set per turn by the World
    private int dx = 0;
    private int dy = 0;

    //Constructor
    public DirectedWalker(int x, int y, char symbol) {
        super(x, y, symbol);
    }

    //Setter of Direction
    public void setDirection(int dx, int dy) {
        this.dx = dx;
        this.dy = dy;
    }

    @Override
    public void move(char[][] maze) {
        int nx = x + dx;
        int ny = y + dy;
        if (isWalkable(maze, nx, ny)) {
            x = nx; y = ny;
        }
    }
    private boolean isWalkable(char[][] maze, int nx, int ny) {
        return ny >= 0 && ny < maze.length && nx >= 0 && nx < maze[0].length && maze[ny][nx] != '#';
    }
}
