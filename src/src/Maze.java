import java.awt.*;
import java.util.*;
import javax.swing.JPanel;
public class Maze extends JPanel {
    private int rows = 15;
    private int cols = 21;
    private Cell[][] maze = new Cell[rows][cols];
    private Random rand = new Random();
    private Points p;
    public Maze(){
        setBackground(Color.BLACK);
        make();
    }
    private void make(){
        for(int r = 0; r<rows; r++){
            for(int c = 0; c<cols; c++){
                maze[r][c] = new Cell();
            }
        }
        visit(0,0);
        p = new Points(rows,cols);
    }
    private void visit(int r, int c){
        maze[r][c].visited = true;
        ArrayList<Integer> dirs = new ArrayList<Integer>();
        dirs.add(0);
        dirs.add(1);
        dirs.add(2);
        dirs.add(3);
        Collections.shuffle(dirs,rand);
        for(int d : dirs){
            int nr = r;
            int nc = c;
            if(d == 0)
                nr--;
            if(d == 1)
                nc++;
            if(d == 2)
                nr++;

            if(d == 3)
                nc--;
            if(nr >= 0 && nr < rows && nc >= 0 && nc < cols && !maze[nr][nc].visited){
                open(r,c,nr,nc);
                visit(nr,nc);
            }
        }
    }
    private void open(int r, int c, int nr, int nc){
        if(nr < r){
            maze[r][c].top = false;
            maze[nr][nc].bottom = false;
        }
        else if(nr > r){
            maze[r][c].bottom = false;
            maze[nr][nc].top = false;
        }
        else if(nc < c){
            maze[r][c].left = false;
            maze[nr][nc].right = false;
        }
        else{
            maze[r][c].right = false;
            maze[nr][nc].left = false;
        }
    }
    public boolean canMove(int r, int c, int d){
        if(r < 0 || r >= rows || c < 0 || c >= cols)
            return false;
        Cell a = maze[r][c];
        if(d == 0)
            return !a.top;
        if(d == 1)
            return !a.right;
        if(d == 2)
            return !a.bottom;
        if(d == 3)
            return !a.left;
        return false;
    }
    public int getRows(){
        return rows;
    }
    public int getCols(){
        return cols;
    }
    public Points getPoints(){
        return p;
    }
    @Override
    public void paint(Graphics g){
        super.paint(g);
        int w = getWidth() / cols;
        int h = getHeight() / rows;
        int wall = Math.max(3,Math.min(w,h) / 8);
        g.setColor(Color.BLUE);
        for(int r = 0; r < rows; r++){
            for(int c = 0; c < cols; c++){
                int x = c * w;
                int y = r * h;
                Cell a = maze[r][c];
                if(a.top)
                    g.fillRect(x,y,w+wall,wall);
                if(a.left)
                    g.fillRect(x,y,wall,h+wall);
                if(a.right)
                    g.fillRect(x+w-wall,y,wall,h+wall);
                if(a.bottom)
                    g.fillRect(x,y+h-wall,w+wall,wall);
            }
        }
        p.draw(g,w,h,wall);
    }
    private class Cell {
        boolean top = true;
        boolean right = true;
        boolean bottom = true;
        boolean left = true;
        boolean visited = false;
    }
}
