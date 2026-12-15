import java.awt.*;
public class PacMan {
    static int[] dr = {-1, 0, 1, 0}, dc = {0, 1, 0, -1};
    Maze mz;
    int sr;
    int sc;
    int r;
    int c;
    int d = -1, nx = -1, fc = 1, t = 0;
    double sp, f = 0;
    PacMan(Maze mz, int sr, int sc, double sp){
        this.mz = mz;
        this.sr = sr;
        this.sc = sc;
        this.sp = sp;
        reset();
    }
    void reset(){
        r = sr;
        c = sc;
        d = -1;
        fc = 1;
    }
    void move(){
        f += sp;
        if(f < 1)
            return;
        f--;
        if(nx != -1 && mz.canMove(r,c,nx))
            d = nx;
        if(d == -1 || !mz.canMove(r,c,d))
            return;
        r += dr[d];
        c += dc[d];
        fc = d;
        t++;
    }
    void draw(Graphics g, int w, int h){
        int s = Math.min(w,h) * 3 / 4;
        int mo = t % 2 * 40;
        g.setColor(Color.YELLOW);
        g.fillArc(c * w + (w - s) / 2,r * h + (h - s) / 2,s,s,(450 - fc * 90) % 360 + mo,360 - 2 * mo);
    }
}
