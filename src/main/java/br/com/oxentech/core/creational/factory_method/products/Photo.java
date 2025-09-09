package br.com.oxentech.core.creational.factory_method.products;

public class Photo implements Media {
    @Override
    public void consume() {
        System.out.println("Photo viewed");
    }
}
