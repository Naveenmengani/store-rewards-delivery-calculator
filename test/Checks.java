public class Checks {
    private static CustomerDetails customer(double amount, int km) {
        return new CustomerDetails("A", "000", "Lane", amount, km);
    }
    public static void main(String[] args) {
        assert customer(249, 14).calculateBonusPoints() == 0;
        assert customer(250, 14).calculateBonusPoints() == 25;
        assert customer(250, 14).calculateDeliveryPoints() == 28;
        assert customer(250, 15).calculateDeliveryPoints() == 75;
        assert customer(250, 25).calculateDeliveryPoints() == 125;
        assert customer(250, 26).calculateDeliveryPoints() == 208;
        try {
            customer(-1, 5);
            throw new AssertionError("Negative amount accepted");
        } catch (IllegalArgumentException expected) {
            System.out.println("Rewards and distance checks passed");
        }
    }
}
