package edu.ntnu.idatt2003.mappevurderingprog2;

public class JuliaTransform implements Transform2D{
    private final Complex point;
    private final int sign;

    public JuliaTransform(Complex point, int sign){
        this.point = point;
        this.sign = sign;
    }

    @Override
    public Vector2D transform(Vector2D point) {
        double x = point.getX0();
        double y = point.getX1();

        double newX = x * x - y * y + this.point.getX0();
        double newY = 2 * x * y + this.point.getX1();

        if (sign == -1) {
            newX = -newX;
            newY = -newY;
        }

        return new Vector2D(newX, newY);
    }
}

