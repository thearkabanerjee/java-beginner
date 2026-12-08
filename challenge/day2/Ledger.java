
import java.util.List;

/**
 * The counter's numbers: prices, milk, and what the network
 * takes in a year.
 *
 * Tasks 1 to 5 are in this file, one comment above each.
 * Keep every name and type as it is: the checks call them.
 */
public class Ledger {
  /**
   * Task 1: make the menu prices constants
   *
   * Make each of these three prices a constant: final, still
   * static and still an int, with its real price in rupees.
   *
   * Values: MASALA_CHAI 40, CUTTING_CHAI 25, BUN_MASKA 50
   * Example: Ledger.MASALA_CHAI is 40, and assigning it a
   * new value later no longer compiles
   *
   * Stuck? Press "What do I do next?" under this task.
   */
  static final int MASALA_CHAI = 40;
  static final int CUTTING_CHAI = 25;
  static final int BUN_MASKA = 50;

  /** The rupee sign, as a single character. */
  static final char RUPEE = '₹';

  /** Milk for one cup of chai, in litres (125 ml). */
  static final double MILK_PER_CUP = 0.125;

  public static void main(String[] args) {
    System.out.println("Masala chai " + priceTag(MASALA_CHAI));
    System.out.println(
        "Milk for 80 cups: " + milkLitres(80) + " litres");
    System.out.println("A year at SBC: "
        + yearlyPaise(2_000, 4000, 365) + " paise");
  }

  /**
   * Task 2: litres of milk for some cups
   *
   * Return the litres of milk for that many cups, using
   * MILK_PER_CUP (0.125 litres a cup). No cups need no milk.
   *
   * Returns: a double, in litres
   * Example: milkLitres(8) returns 1.0, milkLitres(3)
   * returns 0.375, milkLitres(0) returns 0.0
   *
   * Stuck? Press "What do I do next?" under this task.
   */
  static double milkLitres(int cups) {
    throw new UnsupportedOperationException(
        "TODO: return the litres of milk");
  }

  /**
   * Task 3: put the rupee sign in front of a price
   *
   * Return the price as text: RUPEE, then the digits of the
   * price, with nothing between them.
   *
   * Returns: a String
   * Example: priceTag(40) returns "₹40", priceTag(0)
   * returns "₹0"
   *
   * Careful: RUPEE is a char, and a char plus an int is a
   * number. If you see 8417, the two were added.
   *
   * Stuck? Press "What do I do next?" under this task.
   */
  static String priceTag(int price) {
    throw new UnsupportedOperationException(
        "TODO: return the price tag");
  }

  /**
   * Task 4: a year of takings without overflowing
   *
   * Return cupsPerDay times pricePaise times days, without
   * overflowing an int on the way.
   *
   * Returns: a long, in paise
   * Example: yearlyPaise(500_000, 4000, 365) returns
   * 730_000_000_000L; yearlyPaise(20, 4000, 1)
   * returns 80_000L
   *
   * Careful: two ints multiply as an int, even when the
   * answer goes into a long. One counter for a year,
   * yearlyPaise(2_000, 4000, 365), is 2_920_000_000L: already
   * too big for an int.
   *
   * Stuck? Press "What do I do next?" under this task.
   */
  static long yearlyPaise(int cupsPerDay, int pricePaise,
      int days) {
    throw new UnsupportedOperationException(
        "TODO: return the takings in paise");
  }

  /**
   * Task 5 (interview question): predict what this prints
   *
   * What does this code print? Return the lines you expect,
   * one string per line, in order, written exactly as Java
   * prints them (digits, a minus sign when negative, no
   * underscores). The check runs the same code and compares.
   *
   * int max = Integer.MAX_VALUE;
   * System.out.println(max);
   * System.out.println(max + 1);
   * System.out.println(max * 2);
   * System.out.println(max + 1L);
   * long wrong = max * 2;
   * System.out.println(wrong);
   *
   * Returns: a List of String, for example
   * List.of("7", "-7")
   *
   * Kabir will ask: why does the long on the last line not
   * save the answer?
   *
   * Stuck? Press "What do I do next?" under this task.
   */
  static List<String> predictOverflow() {
    return List.of(); // Replace with your prediction.
  }
}
