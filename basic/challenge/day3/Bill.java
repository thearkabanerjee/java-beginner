
import java.util.List;

/**
 * Bill arithmetic for the counter: splitting, averages and
 * GST.
 *
 * Tasks 1 to 5 are in this file, one comment above each
 * method. Keep every name and type as it is: the checks call
 * them.
 */
public class Bill {
  public static void main(String[] args) {
    System.out.println("₹130 for 4: ₹" + share(130, 4)
        + " each, ₹" + leftover(130, 4) + " left over");
    System.out.println("Average of ₹115 for 2 items: ₹"
        + averagePrice(115, 2));
    System.out.println("GST on ₹130: ₹" + gst(130));
  }

  /**
   * Task 1: split a bill in whole rupees (part 1 of 2)
   *
   * Return what each person pays in whole rupees when the bill
   * is split evenly. The part that does not divide evenly is
   * dropped: leftover, below, returns it.
   *
   * Returns: an int, in rupees
   * Example: share(130, 4) returns 32, share(120, 3)
   * returns 40, share(25, 30) returns 0
   *
   * Stuck? Press "What do I do next?" under this task.
   */
  static int share(int total, int people) {
    return (total / people);
  }

  /**
   * Task 1: split a bill in whole rupees (part 2 of 2)
   *
   * Return the whole rupees left over after the even split.
   * A bill that divides evenly leaves 0.
   *
   * Returns: an int, in rupees
   * Example: leftover(130, 4) returns 2, leftover(120, 3)
   * returns 0, leftover(25, 30) returns 25
   *
   * Stuck? Press "What do I do next?" under this task.
   */
  static int leftover(int total, int people) {
    return (total % people);
  }

  /**
   * Task 2: an average price that keeps its decimals
   *
   * Return total divided by items, keeping the decimal part.
   *
   * Returns: a double, in rupees
   * Example: averagePrice(115, 2) returns 57.5,
   * averagePrice(130, 4) returns 32.5,
   * averagePrice(120, 3) returns 40.0
   *
   * Careful: two ints divide as ints. Returning a double does
   * not bring back a half that was already dropped.
   *
   * Stuck? Press "What do I do next?" under this task.
   */
  static double averagePrice(int total, int items) {
    return ((double) total / items);
  }

  /**
   * Task 3: round 5% GST to the nearest rupee
   *
   * Return 5% of the amount, rounded to the nearest whole
   * rupee. Halves go up. Nothing sold gives 0.
   *
   * Returns: an int, in rupees
   * Example: gst(130) returns 7 (5% is 6.5), gst(50)
   * returns 3 (2.5), gst(25) returns 1 (1.25),
   * gst(40) returns 2
   *
   * Careful: a cast to int cuts 6.5 down to 6. That is the
   * one-rupee-short bug.
   *
   * Stuck? Press "What do I do next?" under this task.
   */
  static int gst(int amount) {
    return (int) Math.round(amount * 0.05);
  }

  /**
   * Task 4: predict what casts and double sums print
   *
   * What does this code print? Return the lines you expect,
   * one string per line, in order, written exactly as Java
   * prints them (7 for an int, 7.0 for a double, every digit
   * Java shows). The check runs the same code and compares.
   *
   * System.out.println((int) 57.9);
   * System.out.println((int) -57.9);
   * System.out.println(0.1 + 0.2);
   * byte b = 120;
   * b += 10;
   * System.out.println(b);
   * System.out.println(7 / 2 * 2.0);
   *
   * Returns: a List of String, for example
   * List.of("7", "7.0")
   *
   * Stuck? Press "What do I do next?" under this task.
   */
  static List<String> predictCasts() {
    return List.of("57", "-57", "0.30000000000000004", "-126", "6.0"); // Replace with your prediction.
  }

  /**
   * Task 5 (interview question): predict ++ before and after
   *
   * What does this code print? Return the lines you expect,
   * one string per line, in order. The check runs the same
   * code and compares.
   *
   * int token = 5;
   * System.out.println(token++);
   * System.out.println(token);
   * System.out.println(++token);
   * int next = token++ + ++token;
   * System.out.println(next);
   * System.out.println(token);
   *
   * Returns: a List of String, for example
   * List.of("7", "8")
   *
   * Kabir will ask: what is token after each line, and what
   * does each ++ give back?
   *
   * Stuck? Press "What do I do next?" under this task.
   */
  static List<String> predictTokens() {
    return List.of("5", "6", "7", "16", "9"); // Replace with your prediction.
  }
}
