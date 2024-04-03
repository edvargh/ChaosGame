package edu.ntnu.idatt2003.mappevurderingprog2;

import edu.ntnu.idatt2003.mappevurderingprog2.models.Complex;
import edu.ntnu.idatt2003.mappevurderingprog2.models.JuliaTransform;
import edu.ntnu.idatt2003.mappevurderingprog2.models.Vector2D;
import org.junit.jupiter.api.Test;

public class JuliaTranformNegativeTest {
  @Test
  public void juliaTransformConstructorNegativeTest() {
    int i = 1;
    try {
      JuliaTransform juliaTransform = new JuliaTransform(null, i);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void getPointNegativeTest() {
    Complex complex = new Complex(1, 1);
    int i = 1;
    JuliaTransform juliaTransform = new JuliaTransform(complex, i);
    assert juliaTransform.getPoint().getRealPart() != 2;
    assert juliaTransform.getPoint().getImaginaryPart() != 2;
  }

  @Test
  public void getSignNegativeTest() {
    Complex complex = new Complex(1, 1);
    int i = 1;
    JuliaTransform juliaTransform = new JuliaTransform(complex, i);
    assert juliaTransform.getSign() != 2;
  }

  @Test
  public void transformNegativeTest1() {
    Complex juliaPoint = new Complex(0.5, -0.5);
    int sign = 1;
    JuliaTransform juliaTransform = new JuliaTransform(juliaPoint, sign);
    try {
      Vector2D result = juliaTransform.transform(null);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void transformNegativeTest2() {
    Vector2D complexToTransform = new Vector2D(1, 1);
    Complex juliaPoint = new Complex(0.5, -0.5);
    int sign = 1;
    JuliaTransform juliaTransform = new JuliaTransform(juliaPoint, sign);
    try {
      Vector2D result = juliaTransform.transform(complexToTransform);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }
}