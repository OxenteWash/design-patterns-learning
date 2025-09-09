package br.com.oxentech.core.creational.factory_method.factories;

import br.com.oxentech.core.creational.factory_method.products.Pdf;

public class PdfFactory implements MediaFactory {

    @Override
    public Pdf createMedia() {
        return new Pdf();
    }
}
