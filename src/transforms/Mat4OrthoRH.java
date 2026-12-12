package transforms;

public class Mat4OrthoRH extends Mat4Identity {

    public Mat4OrthoRH(double w, double h, double zn, double zf) {
        mat[0][0] = 2.0 / w;
        mat[1][1] = 2.0 / h;
        mat[2][2] = 1.0 / (zn - zf);
        mat[3][2] = zn / (zn - zf);
    }
}
