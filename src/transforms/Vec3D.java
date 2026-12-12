package transforms;

import java.util.Optional;

public class Vec3D {
    private final double x, y, z;

    public Vec3D() {
        this(0, 0, 0);
    }

    public Vec3D(double x, double y, double z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public Vec3D(Vec3D v) {
        this(v.x, v.y, v.z);
    }

    public Vec3D(Point3D p) {
        this(p.getX(), p.getY(), p.getZ());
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

    public Vec3D add(Vec3D v) {
        return new Vec3D(x + v.x, y + v.y, z + v.z);
    }

    public Vec3D sub(Vec3D v) {
        return new Vec3D(x - v.x, y - v.y, z - v.z);
    }

    public Vec3D mul(double d) {
        return new Vec3D(x * d, y * d, z * d);
    }

    public Vec3D mul(Vec3D v) {
        return new Vec3D(x * v.x, y * v.y, z * v.z);
    }

    public double dot(Vec3D v) {
        return x * v.x + y * v.y + z * v.z;
    }

    public Vec3D cross(Vec3D v) {
        return new Vec3D(
                y * v.z - z * v.y,
                z * v.x - x * v.z,
                x * v.y - y * v.x);
    }

    public double length() {
        return Math.sqrt(x * x + y * y + z * z);
    }

    public Optional<Vec3D> normalized() {
        double len = length();
        if (len == 0) {
            return Optional.empty();
        }
        return Optional.of(new Vec3D(x / len, y / len, z / len));
    }

    public Vec3D opposite() {
        return new Vec3D(-x, -y, -z);
    }

    @Override
    public String toString() {
        return String.format("(%.2f, %.2f, %.2f)", x, y, z);
    }
}
