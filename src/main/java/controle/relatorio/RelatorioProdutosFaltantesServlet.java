package controle.relatorio;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import modelo.produto.Produto;
import modelo.produto.ProdutoDAO;
import util.RelatorioPdf;

/**
 * Classe de controle que gera o relatório (PDF) de produtos em falta no estoque
 */
@WebServlet("/admin/RelatorioProdutosFaltantes")
public class RelatorioProdutosFaltantesServlet extends HttpServlet {

    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Produto> produtos = new ProdutoDAO().listarEmFalta();
        List<String> linhas = new ArrayList<>();
        for (Produto produto : produtos) {
            linhas.add("- " + produto.getId() + " - " + produto.getDescricao()
                    + " - $ " + String.format(Locale.US, "%.2f", produto.getPreco()));
        }
        if (linhas.isEmpty()) {
            linhas.add("Nenhum produto em falta no estoque.");
        }
        RelatorioPdf.gerar(response, "relatorio_produtos_faltantes.pdf",
                "Relatorio de Produtos Faltantes no Estoque", linhas);
    }
}
