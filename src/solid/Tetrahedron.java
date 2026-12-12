package solid;

import transforms.Point3D;

public class Tetrahedron extends Solid {

    public Tetrahedron() {
        vb.add(new Point3D(1, 1, 1));
        vb.add(new Point3D(1, -1, -1));
        vb.add(new Point3D(-1, 1, -1));
        vb.add(new Point3D(-1, -1, 1));

        addIndices(
                0, 1,
                0, 2,
                0, 3,
                1, 2,
                1, 3,
                2, 3
        );
    }
}
