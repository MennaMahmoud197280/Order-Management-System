import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Store {
    private List<Product> catalog;
    private List<Order> orders;
    private int nextOrderNumber;

    public Store() {

        catalog = new ArrayList<>();
        orders = new ArrayList<>();
        nextOrderNumber = 1001;

        catalog.add(new RegularProduct("P1", "Wireless Mouse", 350));

        catalog.add(new BulkProduct("P2", "USB-C Cable", 120, 5, 10));

        catalog.add(new FragileProduct("P3", "Glass Vase", 480, 30));

        catalog.add(new BulkProduct("P4", "Notebook A5", 45, 10, 15));

        catalog.add(new RegularProduct("P5", "Desk Lamp", 900));

        catalog.add(new FragileProduct("P6", "Ceramic Mug Set", 260, 20));
    }

    public List<Product> getCatalog(){
            return List.copyOf(catalog);
    }

    public Product findProduct(String productId){

        if (productId == null) {
            throw new IllegalArgumentException("Product not found: null");
        }
        productId=productId.trim();
        for(Product p:catalog){
            if(p.getId().equalsIgnoreCase(productId)){
                return p;
            }
        }
            throw new  IllegalArgumentException("Product not found: "+productId);
    }

    public Order createOrder(String customerName){
        String id= "ORD-" + nextOrderNumber;
        Order order = new Order(id, customerName);
        orders.add(order);
        nextOrderNumber++;
        return order;
    }

    public Order findOrder(String orderId){
        if(orderId == null) {
            throw new IllegalArgumentException("Order not found: null");
        }
        orderId=orderId.trim();
        for(Order o:orders){
            if(o.getOrderId().equalsIgnoreCase(orderId)){
                return o;
            }
        }
        throw new  IllegalArgumentException("Order not found: "+orderId);
    }

    public List<Order> getAllOrders(){
        return Collections.unmodifiableList(orders);
    }


}
