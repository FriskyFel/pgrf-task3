package clip;

import model.Point2D;
import model.Polygon;

import java.util.ArrayList;
import java.util.List;

public class SutherlandHodgmanClipper {

    private final Polygon clipPolygon;
    private final List<Point2D> clipVertices;

    public SutherlandHodgmanClipper(Polygon clipPolygon) {
        this.clipPolygon = clipPolygon;
        this.clipVertices = toCounterClockwise(clipPolygon);
    }

    public Polygon clip(Polygon subject) {
        List<Point2D> in = new ArrayList<>();
        for (int i = 0; i < subject.size(); i++) {
            in.add(subject.getPoint(i));
        }

        int clipSize = clipVertices.size();

        for (int e = 0; e < clipSize && !in.isEmpty(); e++) {
            Point2D a = clipVertices.get(e);
            Point2D b = clipVertices.get((e + 1) % clipSize);

            List<Point2D> out = new ArrayList<>();
            Point2D v1 = in.get(in.size() - 1);

            for (Point2D v2 : in) {
                if (isInside(v2, a, b)) {
                    if (!isInside(v1, a, b)) {
                        out.add(intersection(v1, v2, a, b));
                    }
                    out.add(v2);
                } else if (isInside(v1, a, b)) {
                    out.add(intersection(v1, v2, a, b));
                }
                v1 = v2;
            }

            in = out;
        }

        Polygon result = new Polygon();
        for (Point2D p : in) {
            result.addPoint(p);
        }
        return result;
    }

    private static List<Point2D> toCounterClockwise(Polygon polygon) {
        List<Point2D> vertices = new ArrayList<>();
        for (int i = 0; i < polygon.size(); i++) {
            vertices.add(polygon.getPoint(i));
        }

        if (signedArea(polygon) < 0) {
            List<Point2D> reversed = new ArrayList<>();
            for (int i = vertices.size() - 1; i >= 0; i--) {
                reversed.add(vertices.get(i));
            }
            return reversed;
        }
        return vertices;
    }

    private boolean isInside(Point2D p, Point2D a, Point2D b) {
        return cross(a, b, p) >= 0;
    }

    private Point2D intersection(Point2D v1, Point2D v2, Point2D a, Point2D b) {
        double d1 = cross(a, b, v1);
        double d2 = cross(a, b, v2);
        double t = d1 / (d1 - d2);

        double x = v1.getX() + t * (v2.getX() - v1.getX());
        double y = v1.getY() + t * (v2.getY() - v1.getY());

        return new Point2D((int) Math.round(x), (int) Math.round(y));
    }

    private static double cross(Point2D a, Point2D b, Point2D p) {
        return (double) (b.getX() - a.getX()) * (p.getY() - a.getY())
                - (double) (b.getY() - a.getY()) * (p.getX() - a.getX());
    }

    public static double signedArea(Polygon polygon) {
        double area = 0;
        int n = polygon.size();
        for (int i = 0; i < n; i++) {
            Point2D a = polygon.getPoint(i);
            Point2D b = polygon.getPoint((i + 1) % n);
            area += (double) a.getX() * b.getY() - (double) b.getX() * a.getY();
        }
        return area / 2;
    }

    public Polygon getClipPolygon() {
        return clipPolygon;
    }
}
