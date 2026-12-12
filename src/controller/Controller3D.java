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
import transforms.Mat4OrthoRH;
import transforms.Mat4PerspRH;
import transforms.Mat4Scale;
import transforms.Mat4Transl;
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

    private Camera camera;
    private Mat4 proj;
    private boolean perspective = true;

    private final double step = 0.5;
    private int lastX, lastY;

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
        tetrahedron.setModel(new Mat4Transl(0, 4, 1));
        solids.add(tetrahedron);

        Solid pyramid = new Pyramid();
        pyramid.setModel(new Mat4Transl(4, -2, 0));
        solids.add(pyramid);

        Solid cube = new Cube();
        cube.setModel(new Mat4Scale(2).mul(new Mat4Transl(-3, -3, 0)));
        solids.add(cube);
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

        renderer.render(solids);
        for (Solid axis : axes) {
            renderer.renderAxis(axis);
        }

        panel.repaint();
    }
}
