package th.ac.cdti.rottenpotatoes.kata;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Utility that sums delimited non-negative integers from a string. */
public final class StringCalculator {

  private StringCalculator() {}

  /**
   * Adds non-negative integers separated by commas or newlines.
   *
   * @param input delimited non-negative integers, or an empty string
   * @return the sum of the numbers, or {@code 0} when {@code input} is empty
   * @throws NullPointerException if {@code input} is null
   * @throws IllegalArgumentException if any number is negative, listing all negatives
   */
  public static int add(String input) {
    Objects.requireNonNull(input, "input");
    if (input.isEmpty()) {
      return 0;
    }
    List<String> negatives = new ArrayList<>();
    int sum = 0;
    for (String part : input.split("[,\n]")) {
      int value = Integer.parseInt(part);
      if (value < 0) {
        negatives.add(String.valueOf(value));
      }
      sum += value;
    }
    if (!negatives.isEmpty()) {
      throw new IllegalArgumentException(
          "negatives not allowed: " + String.join(", ", negatives));
    }
    return sum;
  }
}
