package br.com.ecommerce.util;

import br.com.ecommerce.model.Item;
import br.com.ecommerce.model.Order;

/**
 * Classe utilitária responsável pela impressão da fatura.
 * Separar essa responsabilidade melhora a coesão do sistema.
 */
public class InvoicePrinter {

    public static void print(Order order) {

        System.out.println("Cliente: " + order.getClient().getName());

        for (Item item : order.getItems()) {

            System.out.println(
                    item.getQuantity() + "x " +
                            item.getProductName() +
                            " - R$" + item.getPrice()
            );

        }

        System.out.println("Subtotal: R$" + order.calculateSubtotal());
        System.out.println("Desconto: R$" + order.calculateDiscount());
        System.out.println("Total final: R$" + order.calculateTotal());
    }
}