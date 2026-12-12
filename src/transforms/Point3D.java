package transforms;

import java.util.Optional;

public class Point3D {
    private final double x, y, z, w;

    public Point3D() {
        this(0, 0, 0, 1);
    }

    public Point3D(double x, double y, double z) {
        this(x, y, z, 1);
    }

    public Point3D(double x, double y, double z, double w) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.w = w;
    }

    public Point3D(Vec3D v) {
        this(v.getX(), v.getY(), v.getZ(), 1);
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getZ() {
        return z;
    }

    public double getW() {
        return w;
    }

    public Point3D mul(Mat4 m) {
        return new Point3D(
                m.mat[0][0] * x + m.mat[1][0] * y + m.mat[2][0] * z + m.mat[3][0] * w,
                m.mat[0][1] * x + m.mat[1][1] * y + m.mat[2][1] * z + m.mat[3][1] * w,
                m.mat[0][2] * x + m.mat[1][2] * y + m.mat[2][2] * z + m.mat[3][2] * w,
                m.mat[0][3] * x + m.mat[1][3] * y + m.mat[2][3] * z + m.mat[3][3] * w);
    }

    public Point3D mul(double d) {
        return new Point3D(x * d, y * d, z * d, w * d);
    }

    public Point3D add(Point3D p) {
        return new Point3D(x + p.x, y + p.y, z + p.z, w + p.w);
    }

    public Optional<Vec3D> dehomog() {
        if (w == 0) {
            return Optional.empty();
        }
        return Optional.of(new Vec3D(x / w, y / w, z / w));
    }

    public Vec3D ignoreW() {
        return new Vec3D(x, y, z);
    }

    @Override
    public String toString() {
        return String.format("(%.2f, %.2f, %.2f, %.2f)", x, y, z, w);
    }
}
