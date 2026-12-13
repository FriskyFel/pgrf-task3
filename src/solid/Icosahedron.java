package solid;

import transforms.Point3D;

public class Icosahedron extends Solid {

    public Icosahedron() {
        double phi = (1 + Math.sqrt(5)) / 2;

        vb.add(new Point3D(-1, phi, 0));
        vb.add(new Point3D(1, phi, 0));
        vb.add(new Point3D(-1, -phi, 0));
        vb.add(new Point3D(1, -phi, 0));
        vb.add(new Point3D(0, -1, phi));
        vb.add(new Point3D(0, 1, phi));
        vb.add(new Point3D(0, -1, -phi));
        vb.add(new Point3D(0, 1, -phi));
        vb.add(new Point3D(phi, 0, -1));
        vb.add(new Point3D(phi, 0, 1));
        vb.add(new Point3D(-phi, 0, -1));
        vb.add(new Point3D(-phi, 0, 1));

        for (int i = 0; i < vb.size(); i++) {
            for (int j = i + 1; j < vb.size(); j++) {
                Point3D a = vb.get(i);
                Point3D b = vb.get(j);
                double dx = a.getX() - b.getX();
                double dy = a.getY() - b.getY();
                double dz = a.getZ() - b.getZ();
                double length = Math.sqrt(dx * dx + dy * dy + dz * dz);
                if (Math.abs(length - 2) < 0.001) {
                    addIndices(i, j);
                }
            }
        }
    }
}
