package transforms;

public class Mat4RotZ extends Mat4Identity {

    public Mat4RotZ(double alpha) {
        mat[0][0] = Math.cos(alpha);
        mat[1][1] = Math.cos(alpha);
        mat[1][0] = -Math.sin(alpha);
        mat[0][1] = Math.sin(alpha);
    }
}
