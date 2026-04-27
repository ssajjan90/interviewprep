package com.interviewprep.patterns.structural.facade;

public class FacadeExample {
    public static void main(String[] args) {
        OrderFacade facade = new OrderFacade();
        facade.placeOrder("user-1", "item-9");
    }
}

class InventoryService { boolean reserve(String item){ System.out.println("Inventory reserved"); return true; } }
class PaymentService { boolean charge(String user){ System.out.println("Payment charged"); return true; } }
class ShippingService { void ship(String item){ System.out.println("Shipped " + item); } }

class OrderFacade {
    private final InventoryService inventory = new InventoryService();
    private final PaymentService payment = new PaymentService();
    private final ShippingService shipping = new ShippingService();

    void placeOrder(String user, String item) {
        if (inventory.reserve(item) && payment.charge(user)) {
            shipping.ship(item);
        }
    }
}
