package Exercicio2;

class HTMLExportVisitor implements DocumentVisitor {
    public void visit(Paragraph p) {
        System.out.println("<p>" + p.text + "</p>");
    }

    public void visit(Image i) {
        System.out.println("<img src='" + i.url + "' alt='" + i.altText + "'>");
    }

    public void visit(Table t) {
        System.out.println("<table></table>");
    }
}
