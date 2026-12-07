package controle.carrinho;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import modelo.carrinho.CarrinhoCookie;
import modelo.produto.Produto;
import modelo.produto.ProdutoDAO;

/**
 * 
 * @author Leonardo Oliveira Moreira
 * 
 * Classe de controle para adicionar um item no carrinho de compras
 */
public class CarrinhoAdicionarItemServlet extends HttpServlet {

    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int produtoId = Integer.parseInt(request.getParameter("produtoId"));
        int quantidade = Integer.parseInt(request.getParameter("quantidade"));
        ProdutoDAO produtoDAO = new ProdutoDAO();
        Produto produto = produtoDAO.obterPorId(produtoId);
        CarrinhoCookie.adicionar(request, response, produto, quantidade);
        request.getSession().setAttribute("mensagem", "Produto adicionado ao carrinho");
        response.sendRedirect(request.getContextPath() + "/Inicio");
    }

}
