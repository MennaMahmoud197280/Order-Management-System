public class CardPayment implements PaymentMethod{

    private String cardHolderName;
    private String cardNumber;
    private double availableLimit;

    public CardPayment(String cardHolderName, String cardNumber, double availableLimit) {
        if (cardHolderName==null || cardHolderName.isBlank()){
            throw new IllegalArgumentException("Card Holder Name cannot be null or blank");
        }
        if (cardNumber == null || !cardNumber.matches("\\d{16}")) {
            throw new IllegalArgumentException("Card Number must be 16 digits.");
        }
        if (!Double.isFinite(availableLimit) || availableLimit <= 0) {
            throw new IllegalArgumentException(
                    "Available limit must be greater than 0."
            );
        }
        this.availableLimit = availableLimit;
        this.cardHolderName = cardHolderName;
        this.cardNumber = cardNumber;
    }

    public double getAvailableLimit() {
        return availableLimit;
    }

    public String getCardHolderName() {
        return cardHolderName;
    }


    @Override
    public String getName() {
        return "Card ending " +
                cardNumber.substring(cardNumber.length() - 4);
    }

    @Override
    public double calculateFee(double orderTotal) {
        return (0.02)*orderTotal;
    }

    @Override
    public boolean pay(double amount) {
        if (!Double.isFinite(amount) || amount < 0) {
            return false;
        }
        if(amount<=availableLimit){
            availableLimit -= amount;
            return true;
        }
        return false;
    }
}
