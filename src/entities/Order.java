package entities;

import java.util.ArrayList;
import java.util.List;

public class Order{
    public long orderId;
    public List<OrderItem> items = new ArrayList<>();
    public OrderStatus orderStatus;

    public Order(long orderId) {
        this.orderId = orderId;
        this.orderStatus = OrderStatus.PENDING;
    }

    public void addItem(OrderItem item){
        items.add(item);
    }

    public double total(){
        double sum = 0;

        for (OrderItem item : items) {
            sum += item.subTotal();
        }

        return sum;
    }

    public List<OrderItem> getItems(){
        return items;
    }

    public long getOrderId() {
        return orderId;
    }

    public OrderStatus getOrderStatus(){
        return orderStatus;
    }

    public void setOrderStatus(OrderStatus orderStatus) {
        this.orderStatus = orderStatus;
    }
}
