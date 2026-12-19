public record CustomerDetails(String customerName, String phoneNumber, String streetName,
                              double billAmount, int distance) implements BonusPoints, DoorDelivery {
    public CustomerDetails {
        if (!Double.isFinite(billAmount) || billAmount < 0 || distance < 0) {
            throw new IllegalArgumentException("Enter a non-negative bill and distance.");
        }
    }

    @Override
    public double calculateBonusPoints() {
        return billAmount >= 250 ? billAmount / 10 : 0;
    }

    @Override
    public double calculateDeliveryPoints() {
        int rate = distance < 15 ? 2 : distance <= 25 ? 5 : 8;
        return (double) rate * distance;
    }
}
