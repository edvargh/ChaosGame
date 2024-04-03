package edu.ntnu.idatt2003.mappevurderingprog2;

import edu.ntnu.idatt2003.mappevurderingprog2.models.Matrix2x2;
import edu.ntnu.idatt2003.mappevurderingprog2.models.Vector2D;
import org.junit.jupiter.api.Test;

public class Matrix2x2PositiveTest {

  @Test
  public void matrix2x2ConstructorPositiveTest() {
    Matrix2x2 matrix1 = new Matrix2x2(1, 1, 1, 1);
    System.out.println(matrix1.getA00() + " " + matrix1.getA01() + " " + matrix1.getA10() + " " + matrix1.getA11());
  }

  @Test
  public void matrix2x2GetA00PositiveTest() {
    Matrix2x2 matrix1 = new Matrix2x2(1, 1, 1, 1);
    System.out.println(matrix1.getA00());
  }

  @Test
  public void matrix2x2GetA01PositiveTest() {
    Matrix2x2 matrix1 = new Matrix2x2(1, 1, 1, 1);
    System.out.println(matrix1.getA01());
  }

  @Test
  public void matrix2x2GetA10PositiveTest() {
    Matrix2x2 matrix1 = new Matrix2x2(1, 1, 1, 1);
    System.out.println(matrix1.getA10());
  }

  @Test
  public void matrix2x2GetA11PositiveTest() {
    Matrix2x2 matrix1 = new Matrix2x2(1, 1, 1, 1);
    System.out.println(matrix1.getA11());
  }

  @Test
  public void matrix2x2MultiplyPositiveTest() {
    Matrix2x2 matrix1 = new Matrix2x2(1, 1, 1, 1);
    Vector2D vector1 = new Vector2D(1, 1);
    Vector2D result = matrix1.multiply(vector1);
    System.out.println(result.getX0() + " " + result.getX1());
  }
}