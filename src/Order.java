import java.util.ArrayList;
import java.util.List;

public class Order {

    private final String orderId;
    private final String customerName;
    private final List<OrderItem> items;
    private OrderStatus status;
    private String paymentMethodName;
    private double paymentFee;
    private  double amountPaid;



    public Order (String orderId, String customerName) {
        if(customerName==null||customerName.isBlank()){
            throw new IllegalArgumentException("Sorry, Customer Name cannot be null or blank");
        }
        this.orderId = orderId;
        this.customerName = customerName.trim();
        this.items = new ArrayList<>();
        status = OrderStatus.PENDING;
        this.paymentMethodName = "";
        this.paymentFee=0.00;
        this.amountPaid=0.00;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    public String getCustomerName() {
        return customerName;
    }

    public List<OrderItem> getItems() {
        return List.copyOf(items);
    }

    public String getOrderId() {
        return orderId;
    }

    public double getPaymentFee() {
        return paymentFee;
    }

    public String getPaymentMethodName() {
        return paymentMethodName;
    }

    public OrderStatus getStatus() {
        return status;
    }



    public OrderItem addItem(Product product, int quantity){
        if(status!=OrderStatus.PENDING){
            throw new IllegalStateException("-Items can only be changed while the order is PENDING.\n-Current status: "+status);
        }if(product==null){
            throw new IllegalArgumentException("Sorry, Product cannot be null");
        }if(quantity<1||quantity>50){
            throw new IllegalArgumentException("Sorry, quantity must be between 1 and 50");
        }for(OrderItem item:items){
            if(item.getProduct().getId().equalsIgnoreCase(product.getId())){
                item.increaseQuantity(quantity);
                return item;
            }
        }
        OrderItem newItem  = new OrderItem(product, quantity);
        items.add(newItem );
        return newItem ;

    }

    public void removeItem(String productId) {

        if (status != OrderStatus.PENDING) {
            throw new IllegalStateException(
                    "Items can only be removed from the order while the order is PENDING."
            );
        }

        if (productId == null || productId.isBlank()) {
            throw new IllegalArgumentException(
                    "Sorry, Product Id cannot be null or blank"
            );
        }

        productId = productId.trim();

        String finalProductId = productId;

        boolean removed = items.removeIf(
                item -> item.getProduct().getId()
                        .equalsIgnoreCase(finalProductId)
        );

        if (!removed) {
            throw new IllegalArgumentException(
                    "Product " + productId +
                            " is not in order " + orderId + "."
            );
        }
    }
    public double calculateTotal(){
        double total=0.0;
        for(OrderItem item:items){
            total+=item.getTotal();
        }
        return total;
    }

    public boolean pay(PaymentMethod method){
        if(method==null){
            throw new IllegalArgumentException("Sorry, Payment Method cannot be null");
        }
        validateStatusTransition(OrderStatus.PAID);
        if(items.isEmpty()){
            throw new IllegalStateException("cannot pay for an empty order.");
        }
        double total=calculateTotal();
        double fee=method.calculateFee(total);
        double chargedAmount=total+fee;
        boolean isPay=method.pay(chargedAmount);
        if(isPay){
            paymentMethodName=method.getName();
            paymentFee=fee;
            amountPaid=chargedAmount;
            status=OrderStatus.PAID;
            return true;
        }else {

            return false;
        }
    }

    public void ship(){
        validateStatusTransition(OrderStatus.SHIPPED);
        status=OrderStatus.SHIPPED;
    }

    public void deliver(){
        validateStatusTransition(OrderStatus.DELIVERED);
        status=OrderStatus.DELIVERED;
    }

    public double cancel(){
        validateStatusTransition(OrderStatus.CANCELLED);
        double refund=0.00;
        if (status == OrderStatus.PENDING){
            refund=0.00;
        }
        else if (status == OrderStatus.PAID){
            refund=calculateTotal();
        }
        status=OrderStatus.CANCELLED;
        return refund;
    }


    private void validateStatusTransition(OrderStatus newStatus) {
        if (!status.canMoveTo(newStatus)) {
            throw new IllegalStateException(
                    "Cannot move order " + orderId +
                            " from " + status + " to " + newStatus + "."
            );
        }
    }
}
