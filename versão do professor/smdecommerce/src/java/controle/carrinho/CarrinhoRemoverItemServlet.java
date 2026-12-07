package controle.carrinho;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import modelo.carrinho.CarrinhoCookie;

/**
 * 
 * @author Leonardo Oliveira Moreira
 * 
 * Classe de controle para remover um item do carrinho de compras
 */
public class CarrinhoRemoverItemServlet extends HttpServlet {

    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int produtoId = Integer.parseInt(request.getParameter("produtoId"));
        CarrinhoCookie.remover(request, response, produtoId);
        request.getSession().setAttribute("mensagem", "Produto removido do carrinho");
        response.sendRedirect(request.getContextPath() + "/Inicio");
    }

}
