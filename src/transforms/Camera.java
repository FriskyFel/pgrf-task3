package transforms;

public class Camera {
    private final double azimuth, zenith, radius;
    private final boolean firstPerson;
    private final Vec3D pos, eye, viewVector;
    private final Mat4 view;

    public Camera() {
        this(new Vec3D(0, 0, 0), 0, 0, 1, true);
    }

    public Camera(Vec3D pos, double azimuth, double zenith, double radius, boolean firstPerson) {
        this.pos = pos;
        this.azimuth = azimuth;
        this.zenith = zenith;
        this.radius = radius;
        this.firstPerson = firstPerson;

        viewVector = new Vec3D(
                Math.cos(azimuth) * Math.cos(zenith),
                Math.sin(azimuth) * Math.cos(zenith),
                Math.sin(zenith));
        Vec3D upVector = new Vec3D(
                Math.cos(azimuth) * Math.cos(zenith + Math.PI / 2),
                Math.sin(azimuth) * Math.cos(zenith + Math.PI / 2),
                Math.sin(zenith + Math.PI / 2));

        if (firstPerson) {
            eye = pos;
        } else {
            eye = pos.add(viewVector.mul(-radius));
        }
        view = new Mat4ViewRH(eye, viewVector, upVector);
    }

    public Camera withPosition(Vec3D pos) {
        return new Camera(pos, azimuth, zenith, radius, firstPerson);
    }

    public Camera withAzimuth(double ang) {
        return new Camera(pos, ang, zenith, radius, firstPerson);
    }

    public Camera withZenith(double ang) {
        return new Camera(pos, azimuth, ang, radius, firstPerson);
    }

    public Camera withRadius(double radius) {
        return new Camera(pos, azimuth, zenith, radius, firstPerson);
    }

    public Camera withFirstPerson(boolean firstPerson) {
        return new Camera(pos, azimuth, zenith, radius, firstPerson);
    }

    public Camera addAzimuth(double ang) {
        return withAzimuth(azimuth + ang);
    }

    public Camera addZenith(double ang) {
        return withZenith(Math.max(-Math.PI / 2, Math.min(zenith + ang, Math.PI / 2)));
    }

    public Camera forward(double speed) {
        return withPosition(pos.add(viewVector.mul(speed)));
    }

    public Camera backward(double speed) {
        return forward(-speed);
    }

    public Camera right(double speed) {
        Vec3D dir = new Vec3D(Math.cos(azimuth - Math.PI / 2), Math.sin(azimuth - Math.PI / 2), 0);
        return withPosition(pos.add(dir.mul(speed)));
    }

    public Camera left(double speed) {
        return right(-speed);
    }

    public Camera up(double speed) {
        return withPosition(pos.add(new Vec3D(0, 0, speed)));
    }

    public Camera down(double speed) {
        return up(-speed);
    }

    public double getAzimuth() {
        return azimuth;
    }

    public double getZenith() {
        return zenith;
    }

    public double getRadius() {
        return radius;
    }

    public boolean getFirstPerson() {
        return firstPerson;
    }

    public Vec3D getPosition() {
        return pos;
    }

    public Vec3D getEye() {
        return eye;
    }

    public Vec3D getViewVector() {
        return viewVector;
    }

    public Mat4 getViewMatrix() {
        return view;
    }
}
