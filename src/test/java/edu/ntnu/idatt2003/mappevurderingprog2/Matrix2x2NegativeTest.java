package edu.ntnu.idatt2003.mappevurderingprog2;

import edu.ntnu.idatt2003.mappevurderingprog2.models.Matrix2x2;
import edu.ntnu.idatt2003.mappevurderingprog2.models.Vector2D;
import org.junit.jupiter.api.Test;

public class Matrix2x2NegativeTest {
  @Test
  public void matrix2x2ConstructorNegativeTest() {
    Matrix2x2 matrix1 = new Matrix2x2(0, 0, 0, 0);
    assert matrix1.getA00() != 1;
    assert matrix1.getA01() != 1;
    assert matrix1.getA10() != 1;
    assert matrix1.getA11() != 1;
  }

  @Test
  public void matrix2x2GetA00NegativeTest() {
    Matrix2x2 matrix1 = new Matrix2x2(1, 1, 1, 1);
    assert matrix1.getA00() != 0;
  }

  @Test
  public void matrix2x2GetA01NegativeTest() {
    Matrix2x2 matrix1 = new Matrix2x2(1, 1, 1, 1);
    assert matrix1.getA01() != 0;
  }

  @Test
  public void matrix2x2GetA10NegativeTest() {
    Matrix2x2 matrix1 = new Matrix2x2(1, 1, 1, 1);
    assert matrix1.getA10() != 0;
  }

  @Test
  public void matrix2x2GetA11NegativeTest() {
    Matrix2x2 matrix1 = new Matrix2x2(1, 1, 1, 1);
    assert matrix1.getA11() != 0;
  }

  @Test
  public void matrix2x2MultiplyNegativeTest() {
    try {
      Matrix2x2 matrix1 = new Matrix2x2(1, 1, 1, 1);
      Vector2D result = matrix1.multiply(null);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }
}