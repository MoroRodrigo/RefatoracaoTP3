package br.com.ecommerce.service;

/**
 * Classe responsável por centralizar regras de desconto.
 */
public class DiscountPolicy {

    public static double calculateDiscount(double amount, double rate) {
        return amount * rate;
    }

}