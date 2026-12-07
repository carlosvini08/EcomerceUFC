package controle.relatorio;

import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import modelo.venda.Venda;
import modelo.venda.VendaDAO;
import util.RelatorioPdf;

/**
 * Classe de controle que gera o relatório (PDF) de vendas efetivadas
 */
@WebServlet("/admin/RelatorioVendas")
public class RelatorioVendasServlet extends HttpServlet {

    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        List<Venda> vendas = new VendaDAO().listar();
        List<String> linhas = new ArrayList<>();
        for (Venda venda : vendas) {
            linhas.add("Venda #" + venda.getId() + " - " + venda.getDataHora().format(formato)
                    + " - " + venda.getUsuarioNome()
                    + " - Total: $ " + String.format(Locale.US, "%.2f", venda.getTotal()));
        }
        if (linhas.isEmpty()) {
            linhas.add("Nenhuma venda registrada.");
        }
        RelatorioPdf.gerar(response, "relatorio_vendas.pdf", "Relatorio de Vendas", linhas);
    }
}
