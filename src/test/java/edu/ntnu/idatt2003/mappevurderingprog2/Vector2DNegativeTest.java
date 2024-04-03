package edu.ntnu.idatt2003.mappevurderingprog2;

import edu.ntnu.idatt2003.mappevurderingprog2.models.Vector2D;
import org.junit.jupiter.api.Test;

public class Vector2DNegativeTest {
  @Test
  public void vector2DConstructorNegativeTest() {
    Vector2D vector1 = new Vector2D(0, 0);
    assert vector1.getX0() != 1;
    assert vector1.getX1() != 1;
  }

  @Test
  public void getX0NegativeTest() {
    Vector2D vector1 = new Vector2D(1, 1);
    assert vector1.getX0() != 0;
  }

  @Test
  public void getX1NegativeTest() {
    Vector2D vector1 = new Vector2D(1, 1);
    assert vector1.getX1() != 0;
  }

  @Test
  public void addNegativeTest() {
    try {
      Vector2D vector1 = new Vector2D(2, 2);
      Vector2D result = vector1.add(null);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void subtractNegativeTest() {
    try {
      Vector2D vector1 = new Vector2D(3, 1);
      Vector2D result = vector1.subtract(null);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }
}