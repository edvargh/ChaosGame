package edu.ntnu.idatt2003.mappevurderingprog2;

import edu.ntnu.idatt2003.mappevurderingprog2.models.Vector2D;
import org.junit.jupiter.api.Test;

public class Vector2DPositiveTest {
  @Test
  public void vector2DConstructorPositiveTest() {
    Vector2D vector1 = new Vector2D(1, 1);
    System.out.println(vector1.getX0() + " " + vector1.getX1());
  }

  @Test
  public void getX0PositiveTest() {
    Vector2D vector1 = new Vector2D(1, 1);
    System.out.println(vector1.getX0());
  }

  @Test
  public void getX1PositiveTest() {
    Vector2D vector1 = new Vector2D(1, 1);
    System.out.println(vector1.getX1());
  }

  @Test
  public void addPositiveTest() {
    Vector2D vector1 = new Vector2D(2, 2);
    Vector2D vector2 = new Vector2D(1, 1);
    Vector2D result = vector1.add(vector2);
    System.out.println(result.getX0() + " " + result.getX1());
  }

  @Test
  public void subtractPositiveTest() {
    Vector2D vector1 = new Vector2D(3, 1);
    Vector2D vector2 = new Vector2D(1, 1);
    Vector2D result = vector1.subtract(vector2);
    System.out.println(result.getX0() + " " + result.getX1());
  }
}