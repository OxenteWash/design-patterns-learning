package br.com.oxentech.core.creational.factory_method.factories;

import br.com.oxentech.core.creational.factory_method.products.Photo;

public class PhotoFactory implements MediaFactory {
    @Override
    public Photo createMedia() {
        return new Photo();
    }
}
