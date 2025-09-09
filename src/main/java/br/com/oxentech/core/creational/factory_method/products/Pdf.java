package br.com.oxentech.core.creational.factory_method.products;

public class Pdf implements Media{
    @Override
    public void consume() {
        System.out.println("Book read");
    }
}
