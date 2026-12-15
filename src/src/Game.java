import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;
public class Game extends Maze implements ActionListener {
    PacMan pm;
    ArrayList<Ghost> gs = new ArrayList<Ghost>();
    boolean[][] pw;
    int n;
    int m;
    int pts = 0;
    int lv = 3, ps = 90;
    int cnt;
    String msg = "GET ALL THE COINS!!";
    public Game(){
        n = getRows();
        m = getCols();
        pm = new PacMan(this,n - 1,m / 2,0.1);
        for(int i = 0; i < 4; i++)
            gs.add(new Ghost(this,i,n / 2,m / 2,0.08));
        pw = new boolean[n][m];
        pw[0][0] = pw[0][m - 1] = pw[n - 1][0] = pw[n - 1][m - 1] = true;
        cnt = n * m / 2;
        //rem some dots befor start
        for(int i = 0; i < n; i++)
            for(int j = 0; j < m; j++)
                if((i + j) % 2 == 1)
                    getPoints().eatPoint(i,j);
        String[] ks = {"UP", "RIGHT", "DOWN", "LEFT", "W", "D", "S", "A"};
        for(int i = 0; i < 8; i++){
            final int d = i % 4;
            getInputMap(WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke(ks[i]),ks[i]);
            getActionMap().put(ks[i],new AbstractAction(){
                public void actionPerformed(ActionEvent e){
                    pm.nx = d;
                }
            });
        }
        new javax.swing.Timer(15,this).start();
    }
    public void actionPerformed(ActionEvent e){
        ((JFrame) SwingUtilities.getWindowAncestor(this)).setTitle("Score " + pts + " Lives " + lv);
        if(ps>0){
            if(--ps == 0)
                msg = null;
            repaint();
            return;
        }
        if(msg != null)
            return;
        pm.move();
        int r = pm.r, c = pm.c;
        if(getPoints().eatPoint(r,c)){
            pts += 10;
            cnt--;
        }
        if(pw[r][c]){
            pts += 40;
            for(Ghost g : gs)
                g.ft = 600;
        }
        if(cnt == 0){
            msg = "YOU WIN!";
            repaint();
            return;
        }
        for(Ghost g:gs)
            g.move();
        hit();
        repaint();
    }
    void hit(){
        for(Ghost g:gs){
            if(g.r != pm.r || g.c != pm.c)
                continue;
            if(g.ft > 0){
                g.reset();
                pts += 200;
                continue;
            }
            if(--lv < 0)
                msg = "GAME OVER";
            else{
                msg = "READY!";
                ps = 90;
                pm.reset();
                for(Ghost x:gs)
                    x.reset();
            }
            return;
        }
    }
    @Override
    public void paint(Graphics g){
        super.paint(g);
        int w = getWidth() / m;
        int h = getHeight() / n;
        int k = Math.min(w,h)/2;
        g.setColor(Color.YELLOW);
        for(int i = 0; i < n; i++)
            for(int j = 0; j < m; j++)
                if(pw[i][j])
                    g.fillOval(j * w + (w - k) / 2,i * w + (h - k) / 2,k,k);
        pm.draw(g,w,h);
        for(Ghost x : gs)
            x.draw(g,w,h);
        if(msg != null){
            g.setFont(new Font("Monospaced",Font.BOLD,h));
            g.setColor(Color.YELLOW);
            g.drawString(msg,(getWidth() - g.getFontMetrics().stringWidth(msg)) / 2,
                    getHeight() / 2);
        }
    }
}
