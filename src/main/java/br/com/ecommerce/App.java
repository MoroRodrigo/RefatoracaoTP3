package br.com.ecommerce;

import br.com.ecommerce.model.*;
import br.com.ecommerce.service.*;
import br.com.ecommerce.util.InvoicePrinter;

public class App {

    public static void main(String[] args) {

        Client client = new Client("João", "joao@email.com");

        Order order = new Order(client);

        order.addItem(new Item("Notebook", 1, 3500.0));
        order.addItem(new Item("Mouse", 2, 80.0));

        InvoicePrinter.print(order);

        order.sendConfirmationEmail();
    }
}