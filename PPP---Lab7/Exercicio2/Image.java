package Exercicio2;

class Image implements DocumentElement {
    String url, altText;

    Image(String url, String altText) {
        this.url = url;
        this.altText = altText;
    }

    public void accept(DocumentVisitor v) {
        v.visit(this);
    }
}
