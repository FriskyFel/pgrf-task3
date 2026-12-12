package controller;

import rasterize.LineRasterizer;
import rasterize.LineRasterizerTrivial;
import renderer.WireRenderer;
import solid.Axis;
import solid.Cube;
import solid.Pyramid;
import solid.Solid;
import solid.Tetrahedron;
import transforms.Camera;
import transforms.Mat4;
import transforms.Mat4PerspRH;
import transforms.Mat4Scale;
import transforms.Mat4Transl;
import transforms.Vec3D;
import view.Panel;

import java.util.ArrayList;
import java.util.List;

public class Controller3D {
    private final Panel panel;
    private LineRasterizer lineRasterizer;

    private WireRenderer renderer;

    private final List<Solid> solids = new ArrayList<>();
    private final List<Solid> axes = new ArrayList<>();

    private Camera camera;
    private Mat4 proj;

    public Controller3D(Panel panel) {
        this.panel = panel;

        lineRasterizer = new LineRasterizerTrivial(panel.getRaster());
        renderer = new WireRenderer(lineRasterizer, panel.getRaster().getWidth(), panel.getRaster().getHeight());

        camera = new Camera()
                .withPosition(new Vec3D(10, 8, 6))
                .withAzimuth(Math.PI * 1.21)
                .withZenith(-Math.PI * 0.14)
                .withFirstPerson(true);

        renderer.setView(camera.getViewMatrix());

        proj = new Mat4PerspRH(
                Math.toRadians(60),
                panel.getRaster().getHeight() / (double) panel.getRaster().getWidth(),
                0.1,
                100
        );

        renderer.setProj(proj);

        initSolids();

        drawScene();
    }

    private void initSolids() {
        axes.add(new Axis(3, 0, 0, 0xFF0000));
        axes.add(new Axis(0, 3, 0, 0x00FF00));
        axes.add(new Axis(0, 0, 3, 0x0000FF));

        Solid tetrahedron = new Tetrahedron();
        tetrahedron.setModel(new Mat4Transl(0, 4, 1));
        solids.add(tetrahedron);

        Solid pyramid = new Pyramid();
        pyramid.setModel(new Mat4Transl(4, -2, 0));
        solids.add(pyramid);

        Solid cube = new Cube();
        cube.setModel(new Mat4Scale(2).mul(new Mat4Transl(-3, -3, 0)));
        solids.add(cube);
    }

    private void drawScene() {
        panel.getRaster().clear();

        renderer.render(solids);
        for (Solid axis : axes) {
            renderer.renderAxis(axis);
        }

        panel.repaint();
    }
}
