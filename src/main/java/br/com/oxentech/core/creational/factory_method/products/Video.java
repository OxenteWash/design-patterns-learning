package br.com.oxentech.core.creational.factory_method.products;

public class Video implements Media{
    @Override
    public void consume() {
        System.out.println("Video watched");
    }
}
