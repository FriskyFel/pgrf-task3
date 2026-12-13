package solid;

import transforms.Point3D;

public class Torus extends Solid {

    public Torus(double bigR, double smallR, int segments, int rings) {
        for (int i = 0; i < segments; i++) {
            double u = 2 * Math.PI * i / segments;
            for (int j = 0; j < rings; j++) {
                double v = 2 * Math.PI * j / rings;
                double x = (bigR + smallR * Math.cos(v)) * Math.cos(u);
                double y = (bigR + smallR * Math.cos(v)) * Math.sin(u);
                double z = smallR * Math.sin(v);
                vb.add(new Point3D(x, y, z));
            }
        }

        for (int i = 0; i < segments; i++) {
            for (int j = 0; j < rings; j++) {
                int current = i * rings + j;
                int nextRing = i * rings + (j + 1) % rings;
                int nextSegment = ((i + 1) % segments) * rings + j;
                addIndices(current, nextRing);
                addIndices(current, nextSegment);
            }
        }
    }
}
