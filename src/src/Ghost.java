import java.awt.*;
import java.util.*;
import javax.imageio.ImageIO;
public class Ghost {
    static int[] dr = {-1, 0, 1, 0}, dc = {0, 1, 0, -1};
    static Image img;
    static Random rnd = new Random();
    Maze mz;
    int id;
    int sr;
    int sc;
    int r;
    int c;
    int d = -1;
    int ft = 0;
    double sp, f = 0;
    Ghost(Maze mz, int id, int sr, int sc, double sp){
        this.mz = mz;
        this.id = id;
        this.sr = sr;
        this.sc = sc;
        this.sp = sp;
        reset();
    }
    void reset(){
        r = sr;
        c = sc;
        d = -1;
    }
    void move(){
        if(ft > 0)
            ft--;
        f += ft > 0 ? sp / 2 : sp;
        if(f < 1)
            return;
        f--;
        ArrayList<Integer> a = new ArrayList<Integer>();
        for(int k = 0; k < 4; k++)
            if(mz.canMove(r,c,k) && (d == -1 || k != d + 2 % 4))
                a.add(k);
        if(a.isEmpty())
            a.add((d + 2) % 4);
        d = a.get(rnd.nextInt(a.size()));
        r += dr[d];
        c += dc[d];
    }
    void draw(Graphics g, int w, int h){
        if(img == null)
            try{
                img = ImageIO.read(Ghost.class.getResource("ghosts.png"));
            }
            catch(Exception e){}
        int s = Math.min(w,h) * 4 / 5;
        int x = c * w + (w - s) / 2;
        int y = r * h + (h - s) / 2;
        int sx = ft > 0 ? 384 : 0;
        int sy = id * 64;
        g.drawImage(img, x, y, x + s, y + s, sx, sy, sx + 64, sy + 64, null);
        g.drawImage(img,x,y,x + s,y + s,sx,sy,sx + 64,sy + 64,null);
    }
}
