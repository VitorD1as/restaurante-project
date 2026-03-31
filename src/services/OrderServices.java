package services;

import entities.Order;
import entities.OrderItem;
import entities.OrderStatus;
import entities.Product;

import java.util.ArrayList;
import java.util.List;

public class OrderServices {
    private List<Order> orders = new ArrayList<>();

    public Order createOrder(long id){
        Order order = new Order(id);
        orders.add(order);
        return order;
    }

    public Order findOrder(long id){
        for (Order order : orders) {
            if(order.getOrderId() == id){
                return order;
            }
        }
        return null;
    }

    public void addItem(long orderId, Product product, int quantity){
        Order order = findOrder(orderId);

        if(order == null){
            System.out.println("Pedido não encontrado!");
            return;
        }

        if(order.getOrderStatus() == OrderStatus.CANCELED || order.getOrderStatus() == OrderStatus.DELIVERED){
            System.out.println("Não é possível adicionar item nesse pedido!");
            return;
        }

        OrderItem item = new OrderItem(product, quantity);
        order.addItem(item);
    }

    public void changeStatus(long orderId, OrderStatus orderStatus){
        Order order = findOrder(orderId);

        if(order != null){
            order.setOrderStatus(orderStatus);
        }
    }

    public List<Order> listOrders(){
        return orders;
    }
}

