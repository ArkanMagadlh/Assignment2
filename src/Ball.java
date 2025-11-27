import biuoop.DrawSurface;
import java.awt.Color;

public class Ball {
    private Point center;
    private int r;
    private Color color;
    private Velocity velocity;

    // === Constructors ===
    public Ball(Point center, int r, Color color) {
        this.center = center;
        this.r = r;
        this.color = color;
        this.velocity = new Velocity(0, 0);
    }

    public Ball(int x, int y, int r, Color color) {
        this(new Point(x, y), r, color);
    }

    // === Getters ===
    public int getX() {
        return (int) this.center.getX();
    }

    public int getY() {
        return (int) this.center.getY();
    }

    public int getSize() {
        return this.r;
    }

    public Color getColor() {
        return this.color;
    }

    // === Velocity setters/getters ===
    public void setVelocity(Velocity v) {
        this.velocity = v;
    }

    public void setVelocity(double dx, double dy) {
        this.velocity = new Velocity(dx, dy);
    }

    public Velocity getVelocity() {
        return this.velocity;
    }

    // === Draw the ball ===
    public void drawOn(DrawSurface surface) {
        surface.setColor(this.color);
        surface.fillCircle(this.getX(), this.getY(), this.r);
    }

    // === Movement (simple 200x200 default world) ===
    public void moveOneStep() {
        moveOneStepInBounds(0, 0, 200, 200);
    }

    // === Movement within specific rectangular frame ===
    public void moveOneStepInBounds(int left, int top, int right, int bottom) {
        double x = this.center.getX();
        double y = this.center.getY();
        double dx = this.velocity.getDx();
        double dy = this.velocity.getDy();

        // Bounce horizontally
        if (x + r + dx > right) {
            dx = -dx;
            x = right - r;
        } else if (x - r + dx < left) {
            dx = -dx;
            x = left + r;
        }

        // Bounce vertically
        if (y + r + dy > bottom) {
            dy = -dy;
            y = bottom - r;
        } else if (y - r + dy < top) {
            dy = -dy;
            y = top + r;
        }

        // Update velocity and position
        this.velocity = new Velocity(dx, dy);
        this.center = this.velocity.applyToPoint(new Point(x, y));
    }
}
