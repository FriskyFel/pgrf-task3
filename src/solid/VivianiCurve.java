package solid;

import transforms.Point3D;

public class VivianiCurve extends Solid {

    public VivianiCurve(double a, int segments, int color) {
        for (int i = 0; i < segments; i++) {
            double t = -2 * Math.PI + 4 * Math.PI * i / segments;
            double x = a * (1 + Math.cos(t));
            double y = a * Math.sin(t);
            double z = 2 * a * Math.sin(t / 2);
            vb.add(new Point3D(x, y, z));
        }
        for (int i = 0; i < segments; i++) {
            addIndices(i, (i + 1) % segments);
        }

        this.color = color;
    }
}
