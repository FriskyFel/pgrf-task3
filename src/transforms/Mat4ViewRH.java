package transforms;

public class Mat4ViewRH extends Mat4Identity {

    public Mat4ViewRH(Vec3D e, Vec3D v, Vec3D u) {
        Vec3D z = v.mul(-1.0).normalized().orElse(new Vec3D(1, 0, 0));
        Vec3D x = u.cross(z).normalized().orElse(new Vec3D(1, 0, 0));
        Vec3D y = z.cross(x);

        mat[0][0] = x.getX();
        mat[1][0] = x.getY();
        mat[2][0] = x.getZ();
        mat[3][0] = -e.dot(x);

        mat[0][1] = y.getX();
        mat[1][1] = y.getY();
        mat[2][1] = y.getZ();
        mat[3][1] = -e.dot(y);

        mat[0][2] = z.getX();
        mat[1][2] = z.getY();
        mat[2][2] = z.getZ();
        mat[3][2] = -e.dot(z);
    }
}
