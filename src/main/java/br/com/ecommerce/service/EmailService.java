package br.com.ecommerce.service;

/**
 * Serviço responsável pelo envio de e-mails.
 */
public class EmailService {

    public static void sendEmail(String to, String message) {

        System.out.println("Enviando e-mail para " + to);
        System.out.println("Mensagem: " + message);

    }

}