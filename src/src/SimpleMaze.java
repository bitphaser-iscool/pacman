//import java.awt.Canvas;
//import java.awt.Color;
//import java.awt.Graphics;
//import javax.swing.JFrame;
//
//public class SimpleMaze extends Canvas {
//    public SimpleMaze() {
//        setBackground(Color.BLACK);
//    }
//    private void wall(Graphics g, int x, int y, int width, int height) {
//        int left = x * getWidth() / 32;
//        int top = y * getHeight() / 18;
//        int right = (x + width) * getWidth() / 32;
//        int bottom = (y + height) * getHeight() / 18;
//        g.fillRect(left, top, right - left, bottom - top);
//    }
//
//    @Override
//    public void paint(Graphics g) {
//        g.setColor(Color.BLUE);
//        wall(g, 0, 0, 32, 1);
//        wall(g, 0, 17, 32, 1);
//        wall(g, 0, 0, 1, 18);
//        wall(g, 31, 0, 1, 18);
//        wall(g, 3, 3, 9, 1);
//        wall(g, 11, 3, 1, 4);
//        wall(g, 20, 3, 9, 1);
//        wall(g, 20, 3, 1, 4);
//        wall(g, 8, 9, 16, 1);
//        wall(g, 15, 9, 2, 5);
//        wall(g, 4, 6, 1, 6);
//        wall(g, 27, 6, 1, 6);
//        wall(g, 15, 0, 2, 6);
//        wall(g, 3, 14, 9, 1);
//        wall(g, 11, 12, 1, 3);
//        wall(g, 20, 14, 9, 1);
//        wall(g, 20, 12, 1, 3);
//    }
//
//    public static void main(String[] args) {
//        JFrame frame = new JFrame("Simple Maze");
//        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        frame.add(new SimpleMaze());
//        frame.setSize(1200, 800);
//        frame.setLocationRelativeTo(null);
//        frame.setVisible(true);
//    }
//}
