public class PickupPointShipment extends ShipmentOrder {
    private String lockerSize;
    private boolean fragile;

    public PickupPointShipment(String orderNumber, String customerName, double distanceKm, double baseFee, boolean insured, String lockerSize, boolean fragile) {
        super(orderNumber, customerName, distanceKm, baseFee, insured);
        this.lockerSize = lockerSize;
        this.fragile = fragile;
    }

    @Override
    public String getShipmentType() {
        return "Pickup point";
    }

    @Override
    protected double calculateBasePrice() {
        return getBaseFee() + (getDistanceKm() * 0.75);
    }

    @Override
    protected double calculateAdditionalFee() {
        double fee = 0.0;
        if ("S".equals(lockerSize)) {
            fee += 5.0;
        } else if ("M".equals(lockerSize)) {
            fee += 10.0;
        } else if ("L".equals(lockerSize)) {
            fee += 18.0;
        }

        if (fragile) {
            fee += 12.0;
        }
        return fee;
    }

    @Override
    protected void validateSpecificRules() {
        if (!"S".equals(lockerSize) && !"M".equals(lockerSize) && !"L".equals(lockerSize)) {
            throw new IllegalArgumentException("Niepoprawny rozmiar skrytki. Oczekiwano 'S', 'M' lub 'L'. Otrzymano: " + lockerSize);
        }
    }
}