package renderer;

import rasterize.LineRasterizer;
import solid.Solid;
import transforms.Mat4;
import transforms.Point3D;
import transforms.Vec3D;

import java.util.List;
import java.util.Optional;

public class WireRenderer {
    private int width, height;

    private LineRasterizer lineRasterizer;

    private Mat4 view;
    private Mat4 proj;

    public WireRenderer(LineRasterizer lineRasterizer, int width, int height) {
        this.width = width;
        this.height = height;
        this.lineRasterizer = lineRasterizer;
    }

    public void render(Solid solid) {
        render(solid, solid.getColor());
    }

    public void render(Solid solid, int color) {
        renderEdges(solid, solid.getModel().mul(view).mul(proj), color);
    }

    public void render(List<Solid> solids) {
        for (Solid solid : solids) {
            render(solid);
        }
    }

    public void renderAxis(Solid axis) {
        renderEdges(axis, view.mul(proj), axis.getColor());
    }

    private void renderEdges(Solid solid, Mat4 matrix, int color) {
        for (int i = 0; i < solid.getIb().size() - 1; i += 2) {
            int indexA = solid.getIb().get(i);
            int indexB = solid.getIb().get(i + 1);

            Point3D pA = solid.getVb().get(indexA).mul(matrix);
            Point3D pB = solid.getVb().get(indexB).mul(matrix);

            if (!isInside(pA) || !isInside(pB)) {
                continue;
            }

            Optional<Vec3D> dA = pA.dehomog();
            Optional<Vec3D> dB = pB.dehomog();
            if (!dA.isPresent() || !dB.isPresent()) {
                continue;
            }

            Vec3D vA = transformToWindow(dA.get());
            Vec3D vB = transformToWindow(dB.get());

            lineRasterizer.rasterize(
                    (int) Math.round(vA.getX()),
                    (int) Math.round(vA.getY()),
                    (int) Math.round(vB.getX()),
                    (int) Math.round(vB.getY()),
                    color
            );
        }
    }

    public double distance(Solid solid, int x, int y) {
        Mat4 matrix = solid.getModel().mul(view).mul(proj);
        double min = Double.MAX_VALUE;

        for (int i = 0; i < solid.getIb().size() - 1; i += 2) {
            Point3D pA = solid.getVb().get(solid.getIb().get(i)).mul(matrix);
            Point3D pB = solid.getVb().get(solid.getIb().get(i + 1)).mul(matrix);

            if (!isInside(pA) || !isInside(pB)) {
                continue;
            }

            Optional<Vec3D> dA = pA.dehomog();
            Optional<Vec3D> dB = pB.dehomog();
            if (!dA.isPresent() || !dB.isPresent()) {
                continue;
            }

            Vec3D vA = transformToWindow(dA.get());
            Vec3D vB = transformToWindow(dB.get());

            double ex = vB.getX() - vA.getX();
            double ey = vB.getY() - vA.getY();
            double lengthSq = ex * ex + ey * ey;
            double t = 0;
            if (lengthSq > 0) {
                t = ((x - vA.getX()) * ex + (y - vA.getY()) * ey) / lengthSq;
                t = Math.max(0, Math.min(1, t));
            }
            double px = vA.getX() + t * ex - x;
            double py = vA.getY() + t * ey - y;
            min = Math.min(min, Math.sqrt(px * px + py * py));
        }
        return min;
    }

    private boolean isInside(Point3D p) {
        double w = p.getW();
        return -w <= p.getX() && p.getX() <= w
                && -w <= p.getY() && p.getY() <= w
                && 0 <= p.getZ() && p.getZ() <= w;
    }

    private Vec3D transformToWindow(Vec3D v) {
        return v.mul(new Vec3D(1, -1, 1))
                .add(new Vec3D(1, 1, 0))
                .mul(new Vec3D((width - 1) / 2.0, (height - 1) / 2.0, 1));
    }

    public void setView(Mat4 view) {
        this.view = view;
    }

    public void setProj(Mat4 proj) {
        this.proj = proj;
    }
}
