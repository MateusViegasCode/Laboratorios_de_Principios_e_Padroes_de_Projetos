package Exercicio2;

class Paragraph implements DocumentElement {
    String text;

    Paragraph(String text) {
        this.text = text;
    }

    public void accept(DocumentVisitor v) {
        v.visit(this);
    }
}
