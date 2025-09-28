import java.util.Arrays;

public class Order {

    String customer;
    Product[] basket;

    public Order(String customer, Product[] basket) {
        this.customer = customer;
        this.basket = basket;
    }

    @Override
    public String toString() {
        return "Заказчик: " + customer + "; заказ: " + Arrays.toString(basket);
    }

    @Override
    public boolean equals(Object object) {
        if (this == object)
            return true;
        if (object == null || getClass() != object.getClass())
            return false;
        Order order = (Order) object;
        return order.customer.equals(customer) && Arrays.equals(order.basket, basket);
    }
}