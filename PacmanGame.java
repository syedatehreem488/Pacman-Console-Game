import java.util.*;


//PacMan Game-----Controls: U (up), L (left), D (down), R (right), Q (quit)//

public class PacmanGame extends World{
    public static void main(String[] args) {
        World world = new World();
        world.printPositions("Initial Position");

        world.gameLoop();

    }
}
