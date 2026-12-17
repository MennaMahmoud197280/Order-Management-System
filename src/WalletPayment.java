public class WalletPayment implements PaymentMethod{

    private String phoneNumber;
    private double balance;

    public WalletPayment(String phoneNumber,double balance) {
        if (phoneNumber == null || !phoneNumber.matches("01\\d{9}")) {
            throw new IllegalArgumentException("Invalid Phone Number");
        }
        if (!Double.isFinite(balance) || balance < 0) {
            throw new IllegalArgumentException(
                    "Balance must be 0 or more."
            );
        }
        this.balance = balance;
        this.phoneNumber = phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    @Override
    public String getName() {
        return "Wallet "+phoneNumber;
    }

    @Override
    public double calculateFee(double orderTotal) {
        return 0.00;
    }

    @Override
    public boolean pay(double amount) {
        if (!Double.isFinite(amount) || amount < 0) {
            return false;
        }
        if(amount<=balance){
            balance -= amount;
            return true;
        }
        return false;
    }
}
