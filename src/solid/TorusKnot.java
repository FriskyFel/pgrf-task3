package solid;

import transforms.Point3D;
import transforms.Vec3D;

public class TorusKnot extends Solid {

    private final int p, q;

    public TorusKnot(int p, int q, int segments, int sides, double tubeRadius) {
        this.p = p;
        this.q = q;

        for (int i = 0; i < segments; i++) {
            double t = 2 * Math.PI * i / segments;
            Vec3D center = curve(t);
            Vec3D tangent = curve(t + 0.001).sub(curve(t - 0.001)).normalized().get();
            Vec3D normal = tangent.cross(new Vec3D(0, 0, 1)).normalized().get();
            Vec3D binormal = tangent.cross(normal);

            for (int j = 0; j < sides; j++) {
                double a = 2 * Math.PI * j / sides;
                Vec3D offset = normal.mul(Math.cos(a) * tubeRadius).add(binormal.mul(Math.sin(a) * tubeRadius));
                vb.add(new Point3D(center.add(offset)));
            }
        }

        for (int i = 0; i < segments; i++) {
            for (int j = 0; j < sides; j++) {
                int current = i * sides + j;
                int nextSide = i * sides + (j + 1) % sides;
                int nextSegment = ((i + 1) % segments) * sides + j;
                addIndices(current, nextSide);
                addIndices(current, nextSegment);
            }
        }
    }

    private Vec3D curve(double t) {
        double r = 2 + Math.cos(q * t);
        return new Vec3D(
                0.5 * r * Math.cos(p * t),
                0.5 * r * Math.sin(p * t),
                0.5 * Math.sin(q * t));
    }
}
