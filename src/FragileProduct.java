public class FragileProduct extends Product {
    private final double packagingFee;
    public FragileProduct(String id, String name, double basePrice, double packagingFee) {
        super(id, name, basePrice);
        if (!Double.isFinite(packagingFee) || packagingFee < 0) {
            throw new IllegalArgumentException("Packaging fee must be 0 or more.");
        }
        this.packagingFee = packagingFee;
    }
    public double getPackagingFee() {
        return packagingFee;
    }

    @Override
    public double calculateItemTotal(int quantity) {
        validateQuantity(quantity);
        return (getBasePrice()+getPackagingFee())*quantity;
    }

    @Override
    public String getPricingNote() {
        return String.format(
                java.util.Locale.US,
                "+ %.2f packaging fee per unit",
                packagingFee
        );
    }
}
