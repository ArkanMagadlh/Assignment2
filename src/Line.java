public class Line {
    Point start;
    Point end;
    public Line(Point start, Point end) {
        this.start = start;
        this.end = end;
    }
    public Line(double x1, double y1, double x2, double y2) {
        this.start = new Point(x1, y1);
        this.end = new Point(x2, y2);
    }

    // Return the length of the line
    public double length() {
        return start.distance(end);
    }

    // Returns the middle point of the line
    public Point middle() {
        Point middle = new Point((start.x + end.x)/2, (start.y + end.y)/2);
        return middle;
    }

    // Returns the start point of the line
    public Point start() {
        return start;
    }

    // Returns the end point of the line
    public Point end() {
        return end;
    }

    // Returns true if the lines intersect, false otherwise
    public boolean isIntersecting(Line other) {
        double m1=((other.end.y-other.start.y)/(other.end.x-other.start.x));
        double b1=other.start.y-(other.start.x*m1);
        double m2=((end.y-start.y)/(end.x-start.x));
        double b2=start.y-(start.x*m2);
        Point intersection = new Point(((b2-b1)/(-m2+m1)),((b2-b1)/(-m2+m1))*m1+b1 );
        if (intersection.x < Math.min(start.x, end.x) || intersection.x > Math.max(start.x, end.x) ||
                intersection.x < Math.min(other.start.x, other.end.x) || intersection.x > Math.max(other.start.x, other.end.x) ||
                intersection.y < Math.min(start.y, end.y) || intersection.y > Math.max(start.y, end.y) ||
                intersection.y < Math.min(other.start.y, other.end.y) || intersection.y > Math.max(other.start.y, other.end.y)) {
            return false;
        }
        return true;

    }

    // Returns the intersection point if the lines intersect,
    // and null otherwise.
    public Point intersectionWith(Line other) {
        if(!isIntersecting(other)){
            return null;
        }

        double m1=((other.end.y-other.start.y)/(other.end.x-other.start.x));
        double b1=other.start.y-(other.start.x*m1);
        double m2=((end.y-start.y)/(end.x-start.x));
        double b2=start.y-(start.x*m2);
        Point intersection = new Point(((b2-b1)/(-m2+m1)),((b2-b1)/(-m2+m1))*m1+b1 );
        return intersection;
    }

    // equals -- return true is the lines are equal, false otherwise
    public boolean equals(Line other) {
        if(!isIntersecting(other)){
            return true;
        }
        return false;
    }

}
