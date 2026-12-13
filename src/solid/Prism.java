package solid;

import transforms.Point3D;

public class Prism extends Solid {

    public Prism() {
        double[][] base = {
                {-1, -1},
                {1, -1},
                {1, -0.3},
                {0, -0.3},
                {0, 0.4},
                {0.6, 1},
                {-1, 1}
        };

        for (double[] p : base) {
            vb.add(new Point3D(p[0], p[1], 0));
        }
        for (double[] p : base) {
            vb.add(new Point3D(p[0], p[1], 2));
        }

        int n = base.length;
        for (int i = 0; i < n; i++) {
            int next = (i + 1) % n;
            addIndices(i, next);
            addIndices(i + n, next + n);
            addIndices(i, i + n);
        }
    }
}
