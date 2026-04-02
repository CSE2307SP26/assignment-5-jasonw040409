import java.awt.Color;
import java.awt.event.KeyEvent;
//
import edu.princeton.cs.introcs.StdDraw;
public class Player {
    private double x;
    private double y;
    private double speed;
    
    public Player(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        this.speed = speed;
    }
    
    public void move() {
        if(StdDraw.isKeyPressed(KeyEvent.VK_LEFT)) {
            x = x - speed;
        }
        if(StdDraw.isKeyPressed(KeyEvent.VK_RIGHT)) {
            x = x + speed;
        }
        if(StdDraw.isKeyPressed(KeyEvent.VK_UP)) {
            y = y + speed;
        }
        if(StdDraw.isKeyPressed(KeyEvent.VK_DOWN)) {
            y = y - speed;
        }
    }
    public void edgeLimit() {
        if (x > 1) {
            x = 1;
        }
        if (x < 0) {
            x = 0;
        }
        if (y > 1) {
            y = 1;
        }
        if (y < 0) {
            y = 0;
        }
    }
}
