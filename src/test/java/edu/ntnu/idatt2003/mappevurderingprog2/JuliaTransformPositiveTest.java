package edu.ntnu.idatt2003.mappevurderingprog2;

import edu.ntnu.idatt2003.mappevurderingprog2.models.Complex;
import edu.ntnu.idatt2003.mappevurderingprog2.models.JuliaTransform;
import edu.ntnu.idatt2003.mappevurderingprog2.models.Vector2D;
import java.util.Vector;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
public class JuliaTransformPositiveTest {

  @Test
  public void juliaTransformConstructorPositiveTest() {
    Complex complex = new Complex(1, 1);
    int i = 1;
    JuliaTransform juliaTransform = new JuliaTransform(complex, i);
    System.out.println(juliaTransform.getPoint().getRealPart() + " " + juliaTransform.getPoint().getImaginaryPart() + " " + juliaTransform.getSign());
  }

  @Test
  public void getPointPositiveTest() {
    Complex complex = new Complex(1, 1);
    int i = 1;
    JuliaTransform juliaTransform = new JuliaTransform(complex, i);
    System.out.println(juliaTransform.getPoint().getRealPart() + " " + juliaTransform.getPoint().getImaginaryPart());
  }

  @Test
  public void getSignPositiveTest() {
    Complex complex = new Complex(1, 1);
    int i = 1;
    JuliaTransform juliaTransform = new JuliaTransform(complex, i);
    System.out.println(juliaTransform.getSign());
  }

  @Test
  public void transformPositiveTest() {
    Complex complexToTransform = new Complex(1, 1);
    Complex juliaPoint = new Complex(0.5, -0.5);
    int sign = 1;
    JuliaTransform juliaTransform = new JuliaTransform(juliaPoint, sign);
    Vector2D result = juliaTransform.transform(complexToTransform);

    Assertions.assertNotNull(result);
    Assertions.assertTrue(result instanceof Complex);
  }
}