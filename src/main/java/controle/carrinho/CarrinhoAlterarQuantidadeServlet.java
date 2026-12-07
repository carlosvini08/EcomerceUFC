package controle.carrinho;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import modelo.carrinho.CarrinhoCookie;

/**
 * Classe de controle para alterar a quantidade de um item do carrinho
 */
@WebServlet("/CarrinhoAlterarQuantidade")
public class CarrinhoAlterarQuantidadeServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int produtoId;
        int quantidade;
        try {
            produtoId = Integer.parseInt(request.getParameter("produtoId"));
            quantidade = Integer.parseInt(request.getParameter("quantidade"));
        } catch (RuntimeException ex) {
            request.getSession().setAttribute("mensagem", "Quantidade inválida");
            request.getSession().setAttribute("tipoMensagem", "erro");
            response.sendRedirect(request.getContextPath() + "/carrinho.jsp");
            return;
        }
        if (quantidade < 0) {
            quantidade = 0;
        }
        CarrinhoCookie.alterarQuantidade(request, response, produtoId, quantidade);
        request.getSession().setAttribute("mensagem", "Carrinho atualizado");
        request.getSession().setAttribute("tipoMensagem", "sucesso");
        response.sendRedirect(request.getContextPath() + "/carrinho.jsp");
    }
}
