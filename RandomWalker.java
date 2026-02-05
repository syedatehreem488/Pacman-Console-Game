import java.util.Random;

// ===== Random walker (Ghosts) - Inheritance & Polymorphism ===== //

class RandomWalker extends Walker {
    private final Random rand = new Random();

    public RandomWalker(int x, int y, char symbol) {
        super(x, y, symbol);
    }

    @Override
    public void move(char[][] maze) {
        int move = rand.nextInt(4); // pick random direction
        int nx = x, ny = y;

        switch (move) {
            case 0: ny++; break; // down
            case 1: ny--; break; // up
            case 2: nx--; break; // left
            case 3: nx++; break; // right
        }

        // If obstacle, reverses the move
        if (!isWalkable(maze, nx, ny)) {
            // reverse direction
            switch (move) {
                case 0: ny = y - 1; break; // reverse down → up
                case 1: ny = y + 1; break; // reverse up → down
                case 2: nx = x + 1; break; // reverse left → right
                case 3: nx = x - 1; break; // reverse right → left
            }
            // Only update if reversed cell is walkable
            if (isWalkable(maze, nx, ny)) {
                x = nx;
                y = ny;
            }
            // else: stay in place
        } else {
            // normal move
            x = nx;
            y = ny;
        }
    }
    private boolean isWalkable(char[][] maze, int nx, int ny) {
        return ny >= 0 && ny < maze.length && nx >= 0 && nx < maze[0].length && maze[ny][nx] != '#';
    }
}
