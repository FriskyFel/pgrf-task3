package controller;

import rasterize.LineRasterizer;
import rasterize.LineRasterizerTrivial;
import renderer.WireRenderer;
import solid.Axis;
import solid.Cone;
import solid.Cube;
import solid.Curve;
import solid.Cylinder;
import solid.Icosahedron;
import solid.Polyline;
import solid.Prism;
import solid.Pyramid;
import solid.Solid;
import solid.Sphere;
import solid.Tetrahedron;
import solid.Torus;
import solid.TorusKnot;
import solid.VivianiCurve;
import transforms.Camera;
import transforms.Cubic;
import transforms.Mat4;
import transforms.Mat4OrthoRH;
import transforms.Mat4PerspRH;
import transforms.Mat4RotX;
import transforms.Mat4RotY;
import transforms.Mat4RotZ;
import transforms.Mat4Scale;
import transforms.Mat4Transl;
import transforms.Point3D;
import transforms.Vec3D;
import view.Panel;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

public class Controller3D {
    private final Panel panel;
    private LineRasterizer lineRasterizer;

    private WireRenderer renderer;

    private final List<Solid> solids = new ArrayList<>();
    private final List<Solid> axes = new ArrayList<>();
    private final List<Solid> curves = new ArrayList<>();

    private Camera camera;
    private Mat4 proj;
    private boolean perspective = true;

    private final double step = 0.5;
    private int lastX, lastY;

    private int selected = -1;
    private char mode = 't';
    private int axis = 0;

    public Controller3D(Panel panel) {
        this.panel = panel;

        lineRasterizer = new LineRasterizerTrivial(panel.getRaster());
        renderer = new WireRenderer(lineRasterizer, panel.getRaster().getWidth(), panel.getRaster().getHeight());

        camera = new Camera()
                .withPosition(new Vec3D(0, -14, 10))
                .withAzimuth(Math.toRadians(90))
                .withZenith(Math.toRadians(-35))
                .withFirstPerson(true);

        renderer.setView(camera.getViewMatrix());

        updateProj();

        initSolids();
        initListeners();

        drawScene();
    }

    private void initSolids() {
        axes.add(new Axis(3, 0, 0, 0xFF0000));
        axes.add(new Axis(0, 3, 0, 0x00FF00));
        axes.add(new Axis(0, 0, 3, 0x0000FF));

        Solid tetrahedron = new Tetrahedron();
        tetrahedron.setModel(new Mat4Transl(-4, -5, 1));
        solids.add(tetrahedron);

        Solid pyramid = new Pyramid();
        pyramid.setModel(new Mat4Transl(0, -5, 0));
        solids.add(pyramid);

        Solid cube = new Cube();
        cube.setModel(new Mat4Scale(2).mul(new Mat4Transl(3, -6, 0)));
        solids.add(cube);

        Point3D p1 = cube.getVb().get(0).mul(cube.getModel());
        Point3D p2 = new Point3D(1.5, -0.5, 1.5).mul(cube.getModel());
        Point3D p3 = new Point3D(-0.5, 1.5, -0.5).mul(cube.getModel());
        Point3D p4 = cube.getVb().get(6).mul(cube.getModel());

        Point3D r1 = new Point3D(p2.getX() - p1.getX(), p2.getY() - p1.getY(), p2.getZ() - p1.getZ(), 0);
        Point3D r4 = new Point3D(p4.getX() - p3.getX(), p4.getY() - p3.getY(), p4.getZ() - p3.getZ(), 0);

        curves.add(new Polyline(0x808080, p1, p2, p3, p4));
        curves.add(new Curve(Cubic.BEZIER, p1, p2, p3, p4, 40, 0x00FFFF));
        curves.add(new Curve(Cubic.FERGUSON, p1, p4, r1, r4, 40, 0xFF00FF));
        curves.add(new Curve(Cubic.COONS, p1, p2, p3, p4, 40, 0xFFA500));

        Solid cone = new Cone(20);
        cone.setModel(new Mat4Transl(-8, 0, 0));
        solids.add(cone);

        Solid cylinder = new Cylinder(20);
        cylinder.setModel(new Mat4Transl(-4.5, 0, 0));
        solids.add(cylinder);

        Solid icosahedron = new Icosahedron();
        icosahedron.setModel(new Mat4Scale(0.6).mul(new Mat4Transl(4.5, 0, 1.2)));
        solids.add(icosahedron);

        Solid prism = new Prism();
        prism.setModel(new Mat4Transl(8, 0, 0));
        solids.add(prism);

        Solid torus = new Torus(1, 0.4, 24, 10);
        torus.setModel(new Mat4Transl(-4, 5, 0.5));
        solids.add(torus);

        Solid sphere = new Sphere(1, 16, 10);
        sphere.setModel(new Mat4Transl(0, 5, 1));
        solids.add(sphere);

        Solid torusKnot = new TorusKnot(2, 3, 120, 6, 0.15);
        torusKnot.setModel(new Mat4Transl(4, 5, 1));
        solids.add(torusKnot);

        Solid viviani = new VivianiCurve(0.7, 100, 0x80FF80);
        viviani.setModel(new Mat4Transl(-8, 5, 1.4));
        curves.add(viviani);
    }

    private void initListeners() {
        panel.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_W:
                        camera = camera.forward(step);
                        break;
                    case KeyEvent.VK_S:
                        camera = camera.backward(step);
                        break;
                    case KeyEvent.VK_A:
                        camera = camera.left(step);
                        break;
                    case KeyEvent.VK_D:
                        camera = camera.right(step);
                        break;
                    case KeyEvent.VK_Q:
                        camera = camera.addAzimuth(Math.toRadians(5));
                        break;
                    case KeyEvent.VK_E:
                        camera = camera.addAzimuth(Math.toRadians(-5));
                        break;
                    case KeyEvent.VK_SHIFT:
                        camera = camera.up(step);
                        break;
                    case KeyEvent.VK_CONTROL:
                        camera = camera.down(step);
                        break;
                    case KeyEvent.VK_P:
                        perspective = !perspective;
                        updateProj();
                        break;
                    case KeyEvent.VK_T:
                        mode = 't';
                        break;
                    case KeyEvent.VK_R:
                        mode = 'r';
                        break;
                    case KeyEvent.VK_M:
                        mode = 'm';
                        break;
                    case KeyEvent.VK_X:
                        axis = 0;
                        break;
                    case KeyEvent.VK_Y:
                        axis = 1;
                        break;
                    case KeyEvent.VK_Z:
                        axis = 2;
                        break;
                    case KeyEvent.VK_RIGHT:
                        transformSelected(1);
                        break;
                    case KeyEvent.VK_LEFT:
                        transformSelected(-1);
                        break;
                }

                renderer.setView(camera.getViewMatrix());
                drawScene();
            }
        });

        panel.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                panel.requestFocusInWindow();
                lastX = e.getX();
                lastY = e.getY();
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                selected = -1;
                double best = 8;
                for (int i = 0; i < solids.size(); i++) {
                    double d = renderer.distance(solids.get(i), e.getX(), e.getY());
                    if (d < best) {
                        best = d;
                        selected = i;
                    }
                }
                drawScene();
            }
        });

        panel.addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                double dx = e.getX() - lastX;
                double dy = e.getY() - lastY;
                lastX = e.getX();
                lastY = e.getY();

                camera = camera
                        .addAzimuth(-Math.PI * dx / panel.getRaster().getWidth())
                        .addZenith(-Math.PI * dy / panel.getRaster().getHeight());

                renderer.setView(camera.getViewMatrix());
                drawScene();
            }
        });
    }

    private void transformSelected(int direction) {
        if (selected < 0) {
            return;
        }

        Solid solid = solids.get(selected);
        Point3D center = solid.getCenter().mul(solid.getModel());
        Mat4 toOrigin = new Mat4Transl(-center.getX(), -center.getY(), -center.getZ());
        Mat4 back = new Mat4Transl(center.getX(), center.getY(), center.getZ());

        Mat4 transform;
        if (mode == 't') {
            double d = 0.5 * direction;
            transform = new Mat4Transl(axis == 0 ? d : 0, axis == 1 ? d : 0, axis == 2 ? d : 0);
        } else if (mode == 'r') {
            double angle = Math.toRadians(10) * direction;
            if (axis == 0) {
                transform = new Mat4RotX(angle);
            } else if (axis == 1) {
                transform = new Mat4RotY(angle);
            } else {
                transform = new Mat4RotZ(angle);
            }
        } else {
            double s = direction > 0 ? 1.1 : 1 / 1.1;
            transform = new Mat4Scale(axis == 0 ? s : 1, axis == 1 ? s : 1, axis == 2 ? s : 1);
        }

        solid.setModel(solid.getModel().mul(toOrigin).mul(transform).mul(back));
    }

    private void updateProj() {
        double ratio = panel.getRaster().getHeight() / (double) panel.getRaster().getWidth();
        if (perspective) {
            proj = new Mat4PerspRH(Math.toRadians(60), ratio, 0.1, 100);
        } else {
            proj = new Mat4OrthoRH(20, 20 * ratio, 0.1, 100);
        }
        renderer.setProj(proj);
    }

    private void drawScene() {
        panel.getRaster().clear();

        for (int i = 0; i < solids.size(); i++) {
            if (i == selected) {
                renderer.render(solids.get(i), 0xFFFF00);
            } else {
                renderer.render(solids.get(i));
            }
        }
        renderer.render(curves);
        for (Solid axis : axes) {
            renderer.renderAxis(axis);
        }

        panel.repaint();
    }
}
