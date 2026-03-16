package br.com.ecommerce.model;

/**
 * Representa um item dentro de um pedido.
 * Cada item possui nome, quantidade e preço unitário.
 */
public class Item {

    private String productName;
    private int quantity;
    private double price;

    public Item(String productName, int quantity, double price) {
        this.productName = productName;
        this.quantity = quantity;
        this.price = price;
    }

    public double getSubtotal() {
        return price * quantity;
    }

    public String getProductName() {
        return productName;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }
}