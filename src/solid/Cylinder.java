package solid;

import transforms.Point3D;

public class Cylinder extends Solid {

    public Cylinder(int segments) {
        for (int i = 0; i < segments; i++) {
            double angle = 2 * Math.PI * i / segments;
            vb.add(new Point3D(Math.cos(angle), Math.sin(angle), 0));
        }
        for (int i = 0; i < segments; i++) {
            double angle = 2 * Math.PI * i / segments;
            vb.add(new Point3D(Math.cos(angle), Math.sin(angle), 2));
        }

        for (int i = 0; i < segments; i++) {
            int next = (i + 1) % segments;
            addIndices(i, next);
            addIndices(i + segments, next + segments);
            addIndices(i, i + segments);
        }
    }
}
