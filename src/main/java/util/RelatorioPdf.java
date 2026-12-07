package util;

import java.io.IOException;
import java.util.List;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;

/**
 * Função auxiliar que gera um relatório simples em PDF (texto puro) e o
 * escreve na resposta HTTP como anexo.
 */
public class RelatorioPdf {

    private RelatorioPdf() {
    }

    public static void gerar(HttpServletResponse response, String nomeArquivo, String titulo, List<String> linhas) throws IOException {
        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=\"" + nomeArquivo + "\"");

        try (PDDocument document = new PDDocument()) {
            PDPage page = new PDPage();
            document.addPage(page);
            PDPageContentStream conteudo = new PDPageContentStream(document, page);

            conteudo.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD), 16);
            conteudo.beginText();
            conteudo.newLineAtOffset(50, 760);
            conteudo.showText(titulo);
            conteudo.endText();

            conteudo.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA), 11);
            float y = 720;
            float espacamento = 15;
            for (String linha : linhas) {
                if (y < 60) {
                    conteudo.close();
                    page = new PDPage();
                    document.addPage(page);
                    conteudo = new PDPageContentStream(document, page);
                    conteudo.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA), 11);
                    y = 760;
                }
                conteudo.beginText();
                conteudo.newLineAtOffset(50, y);
                conteudo.showText(linha.length() > 100 ? linha.substring(0, 100) : linha);
                conteudo.endText();
                y -= espacamento;
            }
            conteudo.close();
            document.save(response.getOutputStream());
        }
    }
}
