package solid;

import transforms.Point3D;

public class Sphere extends Solid {

    public Sphere(double radius, int slices, int stacks) {
        vb.add(new Point3D(0, 0, radius));

        for (int i = 1; i < stacks; i++) {
            double theta = Math.PI * i / stacks;
            for (int j = 0; j < slices; j++) {
                double phi = 2 * Math.PI * j / slices;
                double x = radius * Math.sin(theta) * Math.cos(phi);
                double y = radius * Math.sin(theta) * Math.sin(phi);
                double z = radius * Math.cos(theta);
                vb.add(new Point3D(x, y, z));
            }
        }

        vb.add(new Point3D(0, 0, -radius));
        int bottom = vb.size() - 1;

        for (int i = 0; i < stacks - 1; i++) {
            for (int j = 0; j < slices; j++) {
                int current = 1 + i * slices + j;
                int next = 1 + i * slices + (j + 1) % slices;
                addIndices(current, next);

                if (i < stacks - 2) {
                    addIndices(current, current + slices);
                }
            }
        }

        for (int j = 0; j < slices; j++) {
            addIndices(0, 1 + j);
            addIndices(bottom, 1 + (stacks - 2) * slices + j);
        }
    }
}
