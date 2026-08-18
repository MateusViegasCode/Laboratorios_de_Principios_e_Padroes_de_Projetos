package Exercicio2;

import java.util.Arrays;
import java.util.List;

public class MainQuestao2 {
    public static void main(String[] args) {
        List<DocumentElement> documento = Arrays.asList(
            new Paragraph("Olá mundo"),
            new Image("img.png", "Logo"),
            new Table()
        );

        DocumentVisitor html = new HTMLExportVisitor();
        DocumentVisitor pdf = new PDFExportVisitor();
        WordCountVisitor words = new WordCountVisitor();

        for (DocumentElement doc : documento) {
            doc.accept(html);
            doc.accept(pdf);
            doc.accept(words);
        }

        System.out.println("Total de palavras: " + words.count);
    }
}