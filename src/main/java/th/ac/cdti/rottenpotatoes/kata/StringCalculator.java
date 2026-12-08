package th.ac.cdti.rottenpotatoes.kata;

/** Utility that sums delimited non-negative integers from a string. */
public final class StringCalculator {

  private StringCalculator() {}

  /**
   * Adds the numbers in the input string.
   *
   * @param input delimited integers
   * @return the sum, or {@code 0} when empty
   */
  public static int add(String input) {
    if (input.isEmpty()) {
      return 0;
    }
    String[] parts = input.split(",");
    if (parts.length == 2) {
      return Integer.parseInt(parts[0]) + Integer.parseInt(parts[1]);
    }
    return Integer.parseInt(parts[0]);
  }
}
