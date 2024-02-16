package edu.ntnu.idatt2003.mappevurderingprog2;

public class Complex extends Vector2D{


  public Complex(double realPart, double imaginaryPart) {
    super(realPart, imaginaryPart);
  }

  public Complex sqrt() {
    double r = Math.sqrt(Math.pow(getX0(), 2) + Math.pow(getX1(), 2));
    double theta = Math.atan2(getX1(), getX0());
    return new Complex(Math.sqrt(r) * Math.cos(theta / 2), Math.sqrt(r) * Math.sin(theta / 2));
  }
}