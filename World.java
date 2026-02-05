import java.util.Scanner;

// ===== World (Composition of maze, pacman, ghosts, gameplay) ===== //

class World {
    private final char[][] maze;
    private final DirectedWalker pacman;
    private final RandomWalker[] ghosts;
    private int score = 0;
    private int lives = 3;

    private final Scanner scanner = new Scanner(System.in);

    public World() {
        maze = new char[][]{
                "############################".toCharArray(),// 0
                "#............##............#".toCharArray(),// 1
                "#.####.#####.##.#####.####.#".toCharArray(),// 2
                "#..##..................##..#".toCharArray(),// 3
                "#.####.#####.##.#####.####.#".toCharArray(),// 4
                "#..##....######....######..#".toCharArray(),// 5
                "#............##...........##".toCharArray(),// 6
                "##########.#.##...#####..###".toCharArray(),// 7
                "#............#.............#".toCharArray(),// 8
                "#.####.#.....##.#####....#.#".toCharArray(),// 9
                "#..##....##.###....######..#".toCharArray(),// 10
                "#.......#..................#".toCharArray(),// 11
                "############################".toCharArray() // 12
        };

        pacman = new DirectedWalker(1,1, 'P');
        ghosts = new RandomWalker[]{
                new RandomWalker(maze[0].length - 2, maze.length - 2, 'G'),
                new RandomWalker(maze[0].length - 9, maze.length - 2, 'H'),
                new RandomWalker(maze[0].length - 4, maze.length - 3, 'R'),
                new RandomWalker(maze[0].length - 7, maze.length - 5, 'I')
        };
        ensureWalkable(pacman);
        for (RandomWalker g : ghosts)
            ensureWalkable(g);
    }
    private void ensureWalkable(Walker w) {
        if (maze[w.y][w.x] == '#') { // Check if the current cell of the walker is a wall
            int[][] dirs = {{0,-1},{0,1},{-1,0},{1,0}}; // Possible directions: up, down, left, right
            for (int[] d : dirs) {
                // Try moving in each direction until finding a non-wall cell
                int nx = w.x + d[0];
                int ny = w.y + d[1];
                // Check if new coordinates are inside the maze boundaries AND not a wall
                if (ny >= 0 && ny < maze.length &&
                        nx >= 0 && nx < maze[0].length &&
                        maze[ny][nx] != '#') {
                    // Move the walker to that valid nearby position
                    w.x = nx;
                    w.y = ny;
                    return;
                }
            }
        }
    }

    public void gameLoop() {
        System.out.println("PacMan CMD — U/D/L/R to move, Q to quit.");
        while (true) {
            draw();
            if (!readInputAndSetDirection()) {
                System.out.println("Quit. Final Score: " + score);
                break;
            }
            updateGame();
            if (lives <= 0) {
                draw();
                System.out.println("Game Over! Final Score: " + score);
                break;
            }
            if (!isFoodRemaining()) {
                draw();
                System.out.println("You Win! Final Score: " + score);
                break;
            }
            if ( n % 15 == 0 )
                printPositions("Positions after 15 steps");
        }
    }

    private boolean readInputAndSetDirection() {
        System.out.print("Move (U/D/L/R or Q): ");
        String line = scanner.nextLine().trim().toUpperCase();
        if (line.isEmpty()) {
            pacman.setDirection(0, 0);
            return true;
        }
        char c = line.charAt(0);
        switch (c) {
            case 'U': pacman.setDirection(0, -1); return true;
            case 'D': pacman.setDirection(0, 1);  return true;
            case 'L': pacman.setDirection(-1, 0); return true;
            case 'R': pacman.setDirection(1, 0);  return true;
            case 'Q': return false;
            default:
                System.out.println("Invalid input. Use U/D/L/R or Q.");
                pacman.setDirection(0, 0);
                return true;
        }
    }

    int n=0;
    public void updateGame() {
        pacman.move(maze);
        n++;

        //when pacman moves
        if (maze[pacman.y][pacman.x] == '.') {
            maze[pacman.y][pacman.x] = ' ';
            score += 10;
        }

        //when pacman collides with ghost
        for (Walker g : ghosts) {
            if (pacman.x == g.x && pacman.y == g.y) {
                handleCollision();
                return;
            }
        }

        for (RandomWalker g : ghosts) {
            g.move(maze);
        }


    }
    public void printPositions(String label) {
        System.out.println(label);
        System.out.println("Pacman: (" + pacman.x + ", " + pacman.y + ")");
        for (Walker g : ghosts) {
            System.out.println(g.getSymbol() + ": (" + g.x + ", " + g.y + ")");
        }
    }


    private void handleCollision() {
        lives--;
        System.out.println("Pacman caught! Lives left: " + lives);
        resetPacman();
    }

    private void resetPacman() {
        pacman.x = 1;
        pacman.y = 1;
    }

    public void draw() {
        char[][] temp = new char[maze.length][maze[0].length];
        for (int i = 0; i < maze.length; i++) {
            System.arraycopy(maze[i], 0, temp[i], 0, maze[0].length);
        }

        temp[pacman.y][pacman.x] = pacman.getSymbol();
        for (Walker g : ghosts)
            temp[g.y][g.x] = g.getSymbol();

        for (char[] row : temp) {
            System.out.println(new String(row));
        }
        System.out.println("Score: " + score + " | Lives: " + lives);
    }

    private boolean isFoodRemaining() {
        for (int r = 0; r < maze.length; r++) {
            for (int c = 0; c < maze[0].length; c++) {
                if (maze[r][c] == '.')
                    return true;
            }
        }
        return false;
    }

}
