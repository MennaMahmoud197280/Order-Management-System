public class BulkProduct extends Product {

    private final int bulkThreshold;
    private final double discountPercent;


    public BulkProduct(String id, String name, double basePrice,int bulkThreshold, double discountPercent) {
        super(id, name, basePrice);
        if (bulkThreshold < 2) {
            throw new IllegalArgumentException(
                    "Bulk threshold must be at least 2"
            );
        }

        if (!Double.isFinite(discountPercent)||discountPercent <= 0 || discountPercent > 50) {
            throw new IllegalArgumentException(
                    "Discount must be greater than 0 and at most 50"
            );
        }
        this.bulkThreshold = bulkThreshold;
        this.discountPercent = discountPercent;
    }

    public int getBulkThreshold() {
        return bulkThreshold;
    }

    public double getDiscountPercent() {
        return discountPercent;
    }

    @Override
    public double calculateItemTotal(int quantity) {
        validateQuantity(quantity);
        double totalAmount=getBasePrice()*quantity;
        if(quantity>=getBulkThreshold()){
            double discount=totalAmount*(getDiscountPercent()/100);
            totalAmount=totalAmount-discount;
        }
        return totalAmount;
    }

    @Override
    public String getPricingNote() {
        return discountPercent + "% off when buying "
                + bulkThreshold + " or more";
    }
}
