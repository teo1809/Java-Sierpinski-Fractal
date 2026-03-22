import java.awt.*;
import java.awt.event.*;
public class Sierpinski extends Frame {
    public Sierpinski() {
        setTitle("Triunghiul lui Sierpinski");
        setSize(600, 600);
        setVisible(true);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
                System.exit(0);
            }
        });
    }
    public void paint(Graphics g) {

        g.setColor(Color.WHITE);
        g.fillRect(0, 0, getWidth(), getHeight());

        g.setColor(Color.BLACK);

        int L = 500;
        int x1 = getWidth() / 2;
        int y1 = 50;

        int h = (int)(L * Math.sqrt(3) / 2);

        int x2 = x1 - L/2;
        int y2 = y1 + h;

        int x3 = x1 + L/2;
        int y3 = y1 + h;

        int depth = 7;

        sierpinski(g, x1, y1, x2, y2, x3, y3, depth);
    }
    void sierpinski(Graphics g,
                    int x1, int y1,
                    int x2, int y2,
                    int x3, int y3,
                    int depth) {

        if (depth == 0) {
            int[] xs = { x1, x2, x3 };
            int[] ys = { y1, y2, y3 };
            g.fillPolygon(xs, ys, 3);
        } else {
            int xa = (x1 + x2) / 2;
            int ya = (y1 + y2) / 2;

            int xb = (x2 + x3) / 2;
            int yb = (y2 + y3) / 2;

            int xc = (x3 + x1) / 2;
            int yc = (y3 + y1) / 2;

            sierpinski(g, x1, y1, xa, ya, xc, yc, depth - 1);
            sierpinski(g, xa, ya, x2, y2, xb, yb, depth - 1);
            sierpinski(g, xc, yc, xb, yb, x3, y3, depth - 1);
        }
    }
    public static void main(String[] args) {
        new Sierpinski();
    }
}
