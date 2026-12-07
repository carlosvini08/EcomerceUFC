package controle.carrinho;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import modelo.carrinho.CarrinhoCookie;

/**
 * Classe de controle para remover um item do carrinho de compras
 */
@WebServlet("/CarrinhoRemoverItem")
public class CarrinhoRemoverItemServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int produtoId;
        try {
            produtoId = Integer.parseInt(request.getParameter("produtoId"));
        } catch (RuntimeException ex) {
            response.sendRedirect(request.getContextPath() + "/carrinho.jsp");
            return;
        }
        CarrinhoCookie.remover(request, response, produtoId);
        request.getSession().setAttribute("mensagem", "Produto removido do carrinho");
        request.getSession().setAttribute("tipoMensagem", "sucesso");
        response.sendRedirect(request.getContextPath() + "/carrinho.jsp");
    }
}
