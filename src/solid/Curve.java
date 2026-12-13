package solid;

import transforms.Cubic;
import transforms.Mat4;
import transforms.Point3D;

public class Curve extends Solid {

    public Curve(Mat4 baseMat, Point3D p1, Point3D p2, Point3D p3, Point3D p4, int segments, int color) {
        Cubic cubic = new Cubic(baseMat, p1, p2, p3, p4);

        for (int i = 0; i <= segments; i++) {
            vb.add(cubic.compute((double) i / segments));
        }
        for (int i = 0; i < segments; i++) {
            addIndices(i, i + 1);
        }

        this.color = color;
    }
}
