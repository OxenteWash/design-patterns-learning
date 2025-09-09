package br.com.oxentech.core.creational.factory_method;

import br.com.oxentech.core.creational.factory_method.factories.PdfFactory;
import br.com.oxentech.core.creational.factory_method.factories.PhotoFactory;
import br.com.oxentech.core.creational.factory_method.factories.VideoFactory;
import br.com.oxentech.core.creational.factory_method.products.Pdf;
import br.com.oxentech.core.creational.factory_method.products.Photo;
import br.com.oxentech.core.creational.factory_method.products.Video;

public class UsingPattern {

    private static void creatingVideoAndConsuming(){
        VideoFactory videoFactory = new VideoFactory();
        Video video = videoFactory.createMedia();
        video.consume();
    }
    private static void creatingPdfAndConsuming(){
        PdfFactory pdfFactory = new PdfFactory();
        Pdf pdf = pdfFactory.createMedia();
        pdf.consume();
    }
    private static void creatingPhotoAndConsuming(){
        PhotoFactory photoFactory = new PhotoFactory();
        Photo photo = photoFactory.createMedia();
        photo.consume();
    }

    public static void executingMethodFactoryPattern(){
        creatingVideoAndConsuming();
        creatingPdfAndConsuming();
        creatingPhotoAndConsuming();
    }
}
