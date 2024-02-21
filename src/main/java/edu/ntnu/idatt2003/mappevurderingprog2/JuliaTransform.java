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
        if (!(point instanceof Complex)) {
            throw new IllegalArgumentException("The point must be a complex number");
        }

        Complex newVector = (Complex) point.subtract(this.point);

        return newVector.sqrt();
    }
}

