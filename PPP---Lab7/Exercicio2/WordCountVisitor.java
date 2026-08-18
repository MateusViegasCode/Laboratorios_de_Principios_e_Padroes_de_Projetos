package Exercicio2;

class WordCountVisitor implements DocumentVisitor {
    int count = 0;

    public void visit(Paragraph p) {
        count += p.text.split("\\s+").length;
    }

    public void visit(Image i) {
        count += i.altText.split("\\s+").length;
    }

    public void visit(Table t) {}
}
