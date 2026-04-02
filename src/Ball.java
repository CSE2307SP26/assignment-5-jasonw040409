import java.awt.Color;
import edu.princeton.cs.introcs.StdDraw;

public class Ball {
    private double x;
    private double y;
    private double xVelocity;
    private double yVelocity;
    private double radius = 0.025;
    private double minVelocity = 0.005;
    private double maxVelocity = 0.01;
    
    public Ball(double x, double y, double xv, double yv, int radius) {
        this.x = Math.random();
        this.y = Math.random();
        this.xVelocity = Math.random() * (maxVelocity - minVelocity) + minVelocity;
        this.yVelocity = Math.random() * (maxVelocity - minVelocity) + minVelocity;
        this.radius = radius;

    }
    
    public void move() {
        x = x + xVelocity;
        y = y + yVelocity;
    }

    public void bounce(Ball other) {
        double distance = Math.sqrt(Math.pow(x - other.x, 2) + Math.pow(y - other.y, 2));
        if(distance < 2 * radius) {
            xVelocity = -xVelocity;
            yVelocity = -yVelocity;
        }
    }
    

    public void bounceEdge() {
        if(x + radius > 1 || x - radius < 0) { 
            xVelocity = -xVelocity;
        }
        if(y + radius > 1 || y - radius < 0) { 
            yVelocity = -yVelocity;
        }
    }
    public void draw() {
        StdDraw.setPenColor(Color.red);
        StdDraw.filledCircle(x, y, radius);
    }
}
