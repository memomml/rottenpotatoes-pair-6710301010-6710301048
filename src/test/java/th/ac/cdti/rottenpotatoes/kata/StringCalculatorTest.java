package th.ac.cdti.rottenpotatoes.kata;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class StringCalculatorTest {

  @Test
  void emptyStringReturnsZero() {
    assertThat(StringCalculator.add("")).isZero();
  }

  @Test
  void singleNumberReturnsItsValue() {
    assertThat(StringCalculator.add("1")).isEqualTo(1);
  }

  @Test
  void twoCommaSeparatedNumbersReturnTheirSum() {
    assertThat(StringCalculator.add("1,2")).isEqualTo(3);
  }

  @Test
  void multipleCommaSeparatedNumbersReturnTheirSum() {
    assertThat(StringCalculator.add("1,2,3,4")).isEqualTo(10);
  }

  @Test
  void newlineAndCommaDelimitersAreSupported() {
    assertThat(StringCalculator.add("1\n2,3")).isEqualTo(6);
  }

  @Test
  void rejectsNegativeNumbersListingAllOfThem() {
    assertThatThrownBy(() -> StringCalculator.add("1,-2,-3"))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessage("negatives not allowed: -2, -3");
  }
}
