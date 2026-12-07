package controle.venda;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import modelo.venda.VendaDAO;

/**
 * Classe de controle que exclui uma compra de qualquer cliente (administrador)
 */
@WebServlet("/admin/ExcluirCompra")
public class ExcluirCompraServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id;
        try {
            id = Integer.parseInt(request.getParameter("id"));
        } catch (RuntimeException ex) {
            request.getSession().setAttribute("mensagem", "Compra inválida");
            request.getSession().setAttribute("tipoMensagem", "erro");
            response.sendRedirect(request.getContextPath() + "/admin/ListarCompras");
            return;
        }

        boolean sucesso = new VendaDAO().excluir(id);
        request.getSession().setAttribute("mensagem", sucesso ? "Compra excluída com sucesso" : "Erro ao excluir a compra");
        request.getSession().setAttribute("tipoMensagem", sucesso ? "sucesso" : "erro");
        response.sendRedirect(request.getContextPath() + "/admin/ListarCompras");
    }
}
