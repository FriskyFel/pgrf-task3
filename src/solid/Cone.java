package solid;

import transforms.Point3D;

public class Cone extends Solid {

    public Cone(int segments) {
        for (int i = 0; i < segments; i++) {
            double angle = 2 * Math.PI * i / segments;
            vb.add(new Point3D(Math.cos(angle), Math.sin(angle), 0));
        }
        vb.add(new Point3D(0, 0, 2));

        int top = segments;
        for (int i = 0; i < segments; i++) {
            addIndices(i, (i + 1) % segments);
            addIndices(i, top);
        }
    }
}
