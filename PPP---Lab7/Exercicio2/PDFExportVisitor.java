package Exercicio2;

class PDFExportVisitor implements DocumentVisitor {
    public void visit(Paragraph p) {
        System.out.println("[PDF] Parágrafo");
    }

    public void visit(Image i) {
        System.out.println("[PDF] Imagem");
    }

    public void visit(Table t) {
        System.out.println("[PDF] Tabela");
    }
}
