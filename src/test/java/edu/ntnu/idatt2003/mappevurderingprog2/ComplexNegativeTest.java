package edu.ntnu.idatt2003.mappevurderingprog2;

import edu.ntnu.idatt2003.mappevurderingprog2.models.Complex;
import org.junit.jupiter.api.Test;

public class ComplexNegativeTest {

  @Test
  public void complexConstructorNegativeTest() {
    Complex complex1 = new Complex(1, 1);
    assert complex1.getRealPart() != 2;
  }

  @Test
  public void getRealPartNegativeTest() {
    Complex complex1 = new Complex(2, 1);
    assert complex1.getRealPart() != 1;
  }

  @Test
  public void getImaginaryPartNegativeTest() {
    Complex complex1 = new Complex(1, 2);
    assert complex1.getImaginaryPart() != 1;
  }

  @Test
  public void sqrtNegativeTest() {
    Complex complex1 = new Complex(4, 4);
    Complex result = complex1.sqrt();
    assert result.getRealPart() != 2;
    assert result.getImaginaryPart() != 2;
  }
}