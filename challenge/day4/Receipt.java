
import java.util.List;

/**
 * Receipts and names: the text a customer sees.
 *
 * Tasks 1 to 6 are in this file, one comment above each
 * method. Keep every name and type as it is: the checks call
 * them.
 */
public class Receipt {
  /** The top of every receipt. %s is the station code. */
  static final String HEADER = """
      Tapri Counter
      Station: %s
      """;

  public static void main(String[] args) {
    System.out.println(cleanName("  aNJali "));
    System.out.println(station("NDLS-2026-0042"));
    System.out.println(
        tidyOrder("masala chai , cutting chai,bun maska "));
    System.out.print(receipt("NDLS", List.of(
        line("Masala chai", 2, 40), line("Bun maska", 1, 50))));
  }

  /**
   * Task 1: clean up a customer's name
   *
   * Return the name without the spaces around it, its first
   * letter in upper case and every other letter in lower case.
   * A one-letter name is that letter in upper case. A name
   * that is empty or only spaces returns "Guest".
   *
   * Returns: a String
   * Example: cleanName(" aNJali ") returns "Anjali",
   * cleanName("MEERA") returns "Meera",
   * cleanName(" k ") returns "K",
   * cleanName(" ") returns "Guest"
   *
   * Careful: cutting the first letter out of empty text throws
   * a StringIndexOutOfBoundsException. Check for it first.
   *
   * Stuck? Press "What do I do next?" under this task.
   */
  static String cleanName(String raw) {
    if (raw.isBlank()){
      return "Guest";
    }else if (raw.length() != 1){
      return (raw[0].toUpperCase() + raw[1, length].toLowerCase());
    }else {
      return (raw.toUpperCase());
    }
  }

  /**
   * Task 2: read the station code from a ticket
   *
   * Return everything before the first dash of the ticket
   * number. A ticket number with no dash is returned whole.
   *
   * Returns: a String
   * Example: station("SBC-2026-0042") returns "SBC",
   * station("NDLS-2026-7") returns "NDLS",
   * station("CSMT") returns "CSMT"
   *
   * Careful: looking for a character that is not there gives
   * -1, and cutting up to -1 throws.
   *
   * Stuck? Press "What do I do next?" under this task.
   */
  static String station(String ticketId) {
    throw new UnsupportedOperationException(
        "TODO: return the station code");
  }

  /**
   * Task 3: tidy a messy order
   *
   * Split the order at every comma, remove the spaces around
   * each item, and join the items back with ", " between them.
   * One item with no comma comes back stripped. An order that
   * is empty or only spaces returns "".
   *
   * Returns: a String
   * Example: tidyOrder(
   * "masala chai , cutting chai,bun maska ")
   * returns "masala chai, cutting chai, bun maska";
   * tidyOrder(" bun maska") returns "bun maska"
   *
   * Careful: changing the variable of a for-each loop does not
   * change the array. Put each stripped part back by index.
   *
   * Stuck? Press "What do I do next?" under this task.
   */
  static String tidyOrder(String order) {
    throw new UnsupportedOperationException(
        "TODO: return the tidy order");
  }

  /**
   * Task 4: format one receipt line
   *
   * Return one line: the item padded with spaces on the right
   * to 14 characters, a space, "x" and the quantity, two
   * spaces, then the rupee sign and qty times price.
   *
   * Returns: a String
   * Example: line("Masala chai", 2, 40) returns
   * "Masala chai x2 ₹80";
   * line("Cutting chai", 10, 25) returns
   * "Cutting chai x10 ₹250"
   *
   * Stuck? Press "What do I do next?" under this task.
   */
  static String line(String item, int qty, int price) {
    throw new UnsupportedOperationException(
        "TODO: return the receipt line");
  }

  /**
   * Task 5: build the whole receipt
   *
   * Return the receipt as one String: HEADER with the station
   * filled in, then each line followed by "\n", then 24 dashes
   * and "\n". With no lines it is the header and the dashes.
   * Build it with a StringBuilder.
   *
   * Returns: a String
   * Example: receipt("SBC",
   * List.of("Bun maska x1 ₹50"))
   * returns "Tapri Counter\nStation: SBC\n"
   * + "Bun maska x1 ₹50\n"
   * + "------------------------\n"
   *
   * Stuck? Press "What do I do next?" under this task.
   */
  static String receipt(String station, List<String> lines) {
    throw new UnsupportedOperationException(
        "TODO: return the receipt");
  }

  /**
   * Task 6 (interview question): predict == and equals
   *
   * What does this code print? Return the lines you expect,
   * one string per line, in order, each "true" or "false".
   * The check runs the same code and compares.
   *
   * String a = "SBC";
   * String b = "SBC";
   * String c = new String("SBC");
   * String prefix = "S";
   * String d = prefix + "BC";
   * System.out.println(a == b);
   * System.out.println(a == c);
   * System.out.println(a.equals(c));
   * System.out.println(a == "S" + "BC");
   * System.out.println(a == d);
   * System.out.println(a.equals(d));
   *
   * Returns: a List of String, for example
   * List.of("true", "false")
   *
   * Kabir will ask: how many String objects hold the text SBC
   * here, and which variables share one?
   *
   * Stuck? Press "What do I do next?" under this task.
   */
  static List<String> predictComparisons() {
    return List.of(); // Replace with your prediction.
  }
}
