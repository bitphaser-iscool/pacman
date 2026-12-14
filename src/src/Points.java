import java.awt.*;
public class Points {
    private boolean[][] points;
    public Points(int r, int c) {
        points = new boolean[r][c];
        for (int i = 0; i<r; i++) {
            for (int j = 0;j<c; j++) {
                points[i][j] = true;
            }
        }
    }
    public void draw(Graphics g, int w, int h, int wall) {
        g.setColor(Color.YELLOW);
        int size = Math.max(3, Math.min(w,h) / 5);
        for (int i = 0; i <points.length; i++) {
            for (int j = 0; j <points[i].length; j++) {
                if (points[i][j]) {
                    int x = j*w+(w-size)/2;
                    int y = i*h+(h-size)/2;
                    g.fillOval(x,y,size,size);
                }
            }
        }
    }
    public boolean eatPoint(int r, int c) {
        if (r >= 0 && r < points.length && c >= 0 && c < points[r].length && points[r][c]) {
            points[r][c] = false;
            return true;
        }
        return false;
    }
}
