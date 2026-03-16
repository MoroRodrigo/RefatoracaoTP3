package br.com.ecommerce.model;

import br.com.ecommerce.service.DiscountPolicy;
import br.com.ecommerce.service.EmailService;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa um pedido realizado por um cliente.
 * Responsável por manter os itens do pedido
 * e calcular valores financeiros.
 */
public class Order {

    private Client client;

    private List<Item> items;

    private double discountRate = 0.1;

    public Order(Client client) {
        this.client = client;
        this.items = new ArrayList<>();
    }

    public void addItem(Item item) {
        items.add(item);
    }

    public Client getClient() {
        return client;
    }

    public List<Item> getItems() {
        return items;
    }

    public double calculateSubtotal() {

        double total = 0;

        for (Item item : items) {
            total += item.getSubtotal();
        }

        return total;
    }

    public double calculateDiscount() {
        return DiscountPolicy.calculateDiscount(calculateSubtotal(), discountRate);
    }

    public double calculateTotal() {
        return calculateSubtotal() - calculateDiscount();
    }

    /**
     * Método responsável por encapsular o envio de e-mail.
     * Assim evitamos que outras partes do sistema dependam
     * diretamente do EmailService.
     */
    public void sendConfirmationEmail() {

        String message = "Pedido recebido! Obrigado pela compra.";

        EmailService.sendEmail(client.getEmail(), message);
    }
}