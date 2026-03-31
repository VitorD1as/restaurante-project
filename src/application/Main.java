package application;

import entities.Order;
import entities.OrderItem;
import entities.OrderStatus;
import entities.Product;
import services.OrderServices;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        OrderServices service = new OrderServices();

        Product burger = new Product(9, "Hamburguer", 500);
        Product fries = new Product(5, "Fries", 500);
        Product soda = new Product(3, "Soda", 300);

        int option;

        do{
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Criar pedido");
            System.out.println("2 - Adicionar item ao pedido");
            System.out.println("3 - Alterar status do pedido");
            System.out.println("4 - Listar pedidos");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            option = sc.nextInt();

            switch(option){
                case 1:
                    System.out.println("Digite o ID do pedido: ");
                    long orderId = sc.nextLong();

                    service.createOrder(orderId);
                    System.out.println("Pedido criado!");
                    break;

                case 2:
                    System.out.println("ID do pedido:");
                    long id = sc.nextLong();

                    System.out.println("Produtos disponíveis:");
                    System.out.println("1 - Hamburguer");
                    System.out.println("2 - Batata Frita");
                    System.out.println("3 - Refrigerante");

                    int productOption = sc.nextInt();

                    Product selectedProduct = null;
                    if(productOption == 1) selectedProduct = burger;
                    if(productOption == 2) selectedProduct = fries;
                    if(productOption == 3) selectedProduct = soda;

                    if (selectedProduct == null) {
                        System.out.println("Produto inválido!");
                        break;
                    }

                    System.out.print("Quantidade: ");
                    int quantity = sc.nextInt();

                    service.addItem(id, selectedProduct, quantity);
                    System.out.println("Item adicionado!");
                    break;

                case 3:
                    System.out.print("ID do pedido: ");
                    long statusId = sc.nextLong();

                    System.out.println("Status disponíveis:");
                    System.out.println("1 - PENDING");
                    System.out.println("2 - PREPARING");
                    System.out.println("3 - READY");
                    System.out.println("4 - DELIVERED");
                    System.out.println("5 - CANCELED");

                    int statusOption = sc.nextInt();

                    OrderStatus status = null;

                    switch (statusOption) {
                        case 1 -> status = OrderStatus.PENDING;
                        case 2 -> status = OrderStatus.PREPARING;
                        case 3 -> status = OrderStatus.READY;
                        case 4 -> status = OrderStatus.DELIVERED;
                        case 5 -> status = OrderStatus.CANCELED;
                    }

                    if (status != null) {
                        service.changeStatus(statusId, status);
                        System.out.println("Status atualizado!");
                    }
                    break;

                case 4:

                    List<Order> orders = service.listOrders();

                    for (Order order : orders) {

                        System.out.println("\nPedido ID: " + order.getOrderId());
                        System.out.println("Status: " + order.getOrderStatus());

                        for (OrderItem item : order.getItems()) {

                            System.out.println(
                                    item.getProduct().getName()
                                            + " x" + item.getQuantity()
                                            + " = " + item.subTotal()
                            );
                        }

                        System.out.println("Total: " + order.total());
                    }

                    break;

                case 0:
                    System.out.println("Encerrando sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");

            }

        } while(option != 0);
    }
}