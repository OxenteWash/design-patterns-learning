package br.com.oxentech.core.creational.factory_method.factories;

import br.com.oxentech.core.creational.factory_method.products.Video;

public class VideoFactory implements MediaFactory{
    @Override
    public Video createMedia() {
        return new Video();
    }
}
