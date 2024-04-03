package edu.ntnu.idatt2003.mappevurderingprog2;

import edu.ntnu.idatt2003.mappevurderingprog2.models.Complex;
import org.junit.jupiter.api.Test;

public class ComplexPositiveTest {

  @Test
  public void complexConstructorPositiveTest() {
    Complex complex1 = new Complex(1, 1);
    System.out.println(complex1.getRealPart() + " " + complex1.getImaginaryPart());
  }

  @Test
  public void getRealPartPositiveTest() {
    Complex complex1 = new Complex(2, 1);
    System.out.println(complex1.getRealPart());
  }

  @Test
  public void getImaginaryPartPositiveTest() {
    Complex complex1 = new Complex(1, 2);
    System.out.println(complex1.getImaginaryPart());
  }

  @Test
  public void sqrtPositiveTest() {
    Complex complex1 = new Complex(4, 4);
    Complex result = complex1.sqrt();
    System.out.println(result.getRealPart() + " " + result.getImaginaryPart());
  }
}