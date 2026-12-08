package th.ac.cdti.rottenpotatoes.kata;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class StringCalculatorTest {

  @Test
  void emptyStringReturnsZero() {
    assertThat(StringCalculator.add("")).isZero();
  }
}
