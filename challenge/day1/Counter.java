
import java.util.List;

/**
 * Tapri Counter: the program every station counter runs.
 *
 * Tasks 1 to 5 are in this file, one comment above each method.
 * Keep every name and type as it is: the checks call them.
 */
public class Counter {
  /** Today's menu, in the order it is shown. */
  static final List<String> ITEMS = List.of("Masala chai", "Cutting chai", "Bun maska");
  /** The price of each item in ITEMS, in rupees, same order. */
  static final int[] PRICES = { 40, 25, 50 };

  /**
   * Task 1: print the welcome line
   *
   * Print exactly one line, Tapri Counter is open, and end it
   * with a line break. Print nothing else. The capital letters
   * and spaces must match.
   *
   * Prints: one line, ending with a line break
   * Example: java Counter.java shows
   * Tapri Counter is open
   *
   * Stuck? Press "What do I do next?" under this task.
   */
  public static void main(String[] args) {
    // Write your code here.
    System.out.println("Tapri Counter is open");
  }

  /**
   * Task 2: greet a station by its code
   *
   * Return the text Welcome to Tapri, then a comma and a
   * space, then the station code. Return it; do not print it.
   *
   * Returns: a String
   * Example: greeting("SBC") returns "Welcome to Tapri, SBC"
   * greeting("NDLS") returns
   * "Welcome to Tapri, NDLS"
   *
   * Stuck? Press "What do I do next?" under this task.
   */
  static String greeting(String station) {
    throw new UnsupportedOperationException(
        "TODO: return the greeting");
  }

  /**
   * Task 3: build one menu line
   *
   * Return one menu line: the item, a colon and a space, the
   * rupee sign, then the price, with no space between the
   * rupee sign and the price. Return it; do not print it.
   *
   * Returns: a String
   * Example: priceLine("Masala chai", 40) returns
   * "Masala chai: ₹40"
   * priceLine("Parle-G", 10) returns "Parle-G: ₹10"
   *
   * Stuck? Press "What do I do next?" under this task.
   */
  static String priceLine(String item, int price) {
    throw new UnsupportedOperationException(
        "TODO: return the price line");
  }

  /**
   * Task 4: print the whole menu
   *
   * Print one line per item, in the order of ITEMS: the
   * priceLine of the item and its price from PRICES. Each line
   * ends with a line break. Print nothing else, no title and
   * no empty line. ITEMS.get(0) and PRICES[0] are the first
   * item and its price.
   *
   * Prints: three lines, each ending with a line break
   * Example: Masala chai: ₹40
   * Cutting chai: ₹25
   * Bun maska: ₹50
   *
   * Stuck? Press "What do I do next?" under this task.
   */
  static void printMenu() {
    // Write your code here.
  }

  /**
   * Task 5 (interview question): predict what this prints
   *
   * What does this code leave on the screen? Return the lines
   * you expect, one string per line, in order, without the
   * line breaks. The check runs the same code and compares.
   *
   * System.out.print("Chai");
   * System.out.println(" is ready");
   * System.out.print("Bun");
   * System.out.print(" maska");
   * System.out.println();
   * System.out.println("Done");
   *
   * Returns: a List of String, for example
   * List.of("first line", "second line")
   *
   * Kabir will ask: six calls run, so how many lines end up
   * on the screen?
   *
   * Stuck? Press "What do I do next?" under this task.
   */
  static List<String> predictOutput() {
    return List.of(); // Replace with your prediction.
  }
}
