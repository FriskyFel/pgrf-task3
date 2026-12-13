package solid;

import transforms.Point3D;

public class Polyline extends Solid {

    public Polyline(int color, Point3D... points) {
        for (Point3D p : points) {
            vb.add(p);
        }
        for (int i = 0; i < points.length - 1; i++) {
            addIndices(i, i + 1);
        }

        this.color = color;
    }
}
