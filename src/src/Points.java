import java.awt.Color;
import java.awt.Graphics;

public class Points {
    private final boolean[][] point;
    public Points(int rows, int columns) {
        point = new boolean[rows][columns];
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < columns; col++) {
                point[row][col] = true;
            }
        }
    }
    public void draw(Graphics window, int cellWidth, int cellHeight, int wallSize) {
        window.setColor(Color.YELLOW);
        int dotSize = Math.max(3, Math.min(cellWidth, cellHeight) / 5);
        for (int row = 0; row < point.length; row++) {
            for (int col = 0; col < point[row].length; col++) {
                if (point[row][col]) {
                    int x = col * cellWidth + (cellWidth - dotSize) / 2;
                    int y = row * cellHeight + (cellHeight - dotSize) / 2;
                    window.fillOval(x, y, dotSize, dotSize);
                }
            }
        }
    }
    public boolean eatPoint(int row, int col) {
        if (row >= 0 && row < point.length && col >= 0 && col < point[row].length && point[row][col]) {
            point[row][col] = false;
            return true;
        }
        return false;
    }
}
