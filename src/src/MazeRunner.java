import javax.swing.JFrame;

public class MazeRunner extends JFrame {
    private static final int WIDTH = 1000;
    private static final int HEIGHT = 800;

    public MazeRunner() {
        super("Random Maze");
        setSize(WIDTH, HEIGHT);
        getContentPane().add(new Maze());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        MazeRunner run = new MazeRunner();
    }
}
