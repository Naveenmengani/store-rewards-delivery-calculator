import java.util.Locale;
import java.util.Scanner;

public class UserInterface {
    private static String read(Scanner input, String label) {
        System.out.print(label + " > ");
        if (!input.hasNextLine()) throw new IllegalArgumentException("Missing " + label);
        String value = input.nextLine().strip();
        if (value.isEmpty()) throw new IllegalArgumentException("Missing " + label);
        return value;
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            CustomerDetails customer = new CustomerDetails(
                    read(input, "Customer name"), read(input, "Phone"), read(input, "Street"),
                    Double.parseDouble(read(input, "Bill amount")),
                    Integer.parseInt(read(input, "Distance in km")));
            System.out.printf(Locale.ROOT, "%n%s | %s | %s%n", customer.customerName(),
                    customer.phoneNumber(), customer.streetName());
            System.out.printf(Locale.ROOT, "Bonus points = %.2f%nDelivery charge = %.2f%n",
                    customer.calculateBonusPoints(), customer.calculateDeliveryPoints());
        } catch (NumberFormatException ex) {
            System.err.println("Please enter a valid number.");
        } catch (IllegalArgumentException ex) {
            System.err.println(ex.getMessage());
        }
    }
}
