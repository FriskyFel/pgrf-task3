package transforms;

public class Mat4 {
    protected final double[][] mat = new double[4][4];

    public Mat4() {
    }

    public Mat4(Point3D p1, Point3D p2, Point3D p3, Point3D p4) {
        Point3D[] rows = {p1, p2, p3, p4};
        for (int i = 0; i < 4; i++) {
            mat[i][0] = rows[i].getX();
            mat[i][1] = rows[i].getY();
            mat[i][2] = rows[i].getZ();
            mat[i][3] = rows[i].getW();
        }
    }

    public Mat4(double[] m) {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                mat[i][j] = m[i * 4 + j];
            }
        }
    }

    public Mat4 add(Mat4 m) {
        Mat4 result = new Mat4();
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                result.mat[i][j] = mat[i][j] + m.mat[i][j];
            }
        }
        return result;
    }

    public Mat4 mul(double d) {
        Mat4 result = new Mat4();
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                result.mat[i][j] = mat[i][j] * d;
            }
        }
        return result;
    }

    public Mat4 mul(Mat4 m) {
        Mat4 result = new Mat4();
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                double sum = 0;
                for (int k = 0; k < 4; k++) {
                    sum += mat[i][k] * m.mat[k][j];
                }
                result.mat[i][j] = sum;
            }
        }
        return result;
    }

    public double get(int row, int column) {
        return mat[row][column];
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 4; i++) {
            sb.append(String.format("%8.3f %8.3f %8.3f %8.3f%n", mat[i][0], mat[i][1], mat[i][2], mat[i][3]));
        }
        return sb.toString();
    }
}
