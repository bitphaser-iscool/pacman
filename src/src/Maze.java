import java.awt.Color;
import java.awt.Graphics;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;
import javax.swing.JPanel;

public class Maze extends JPanel {
    private static final int COLUMNS = 21;
    private static final int ROWS = 15;
    private final Cell[][] cells = new Cell[ROWS][COLUMNS];
    private final Random random = new Random();
    private Points points;
    public Maze() {
        setBackground(Color.BLACK);
        makeMaze();
    }
    private void makeMaze() {
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLUMNS; col++) {
                cells[row][col] = new Cell();
            }
        }
        visit(0, 0);
        points = new Points(ROWS, COLUMNS);
    }
    private void visit(int row, int col) {
        cells[row][col].visited = true;
        ArrayList<Integer> directions = new ArrayList<Integer>();
        directions.add(0);
        directions.add(1);
        directions.add(2);
        directions.add(3);
        Collections.shuffle(directions, random);
        for (int direction : directions) {
            int nextRow = row;
            int nextCol = col;

            if (direction == 0) nextRow--;
            if (direction == 1) nextCol++;
            if (direction == 2) nextRow++;
            if (direction == 3) nextCol--;

            if (nextRow >= 0 && nextRow < ROWS && nextCol >= 0
                    && nextCol < COLUMNS && !cells[nextRow][nextCol].visited) {
                openWall(row, col, nextRow, nextCol);
                visit(nextRow, nextCol);
            }
        }
    }
    private void openWall(int row, int col, int nextRow, int nextCol) {
        if (nextRow < row) {
            cells[row][col].top = false;
            cells[nextRow][nextCol].bottom = false;
        } else if (nextRow > row) {
            cells[row][col].bottom = false;
            cells[nextRow][nextCol].top = false;
        } else if (nextCol < col) {
            cells[row][col].left = false;
            cells[nextRow][nextCol].right = false;
        } else {
            cells[row][col].right = false;
            cells[nextRow][nextCol].left = false;
        }
    }
    @Override
    public void paint(Graphics window) {
        super.paint(window);
        int cellWidth = getWidth() / COLUMNS;
        int cellHeight = getHeight() / ROWS;
        int wallSize = Math.max(3, Math.min(cellWidth, cellHeight) / 8);
        window.setColor(Color.BLUE);
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLUMNS; col++) {
                int x = col * cellWidth;
                int y = row * cellHeight;
                Cell cell = cells[row][col];
                if (cell.top) window.fillRect(x, y, cellWidth + wallSize, wallSize);
                if (cell.left) window.fillRect(x, y, wallSize, cellHeight + wallSize);
                if (cell.right) window.fillRect(x + cellWidth - wallSize, y,
                        wallSize, cellHeight + wallSize);
                if (cell.bottom) window.fillRect(x, y + cellHeight - wallSize,
                        cellWidth + wallSize, wallSize);
            }
        }
        points.draw(window, cellWidth, cellHeight, wallSize);
    }
    private class Cell {
        boolean top = true;
        boolean right = true;
        boolean bottom = true;
        boolean left = true;
        boolean visited = false;
    }
}
