package Exercicio2;

class Table implements DocumentElement {
    public void accept(DocumentVisitor v) {
        v.visit(this);
    }
}
