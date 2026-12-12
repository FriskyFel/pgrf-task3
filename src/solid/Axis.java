package solid;

import transforms.Point3D;

public class Axis extends Solid {

    public Axis(double x, double y, double z, int color) {
        vb.add(new Point3D(0, 0, 0));
        vb.add(new Point3D(x, y, z));

        addIndices(0, 1);

        this.color = color;
    }
}
