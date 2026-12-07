package controle.carrinho;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import modelo.carrinho.CarrinhoCookie;
import modelo.produto.Produto;
import modelo.produto.ProdutoDAO;

/**
 * Classe de controle para adicionar um item no carrinho de compras
 */
@WebServlet("/CarrinhoAdicionarItem")
public class CarrinhoAdicionarItemServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int produtoId;
        try {
            produtoId = Integer.parseInt(request.getParameter("produtoId"));
        } catch (RuntimeException ex) {
            mensagem(request, response, "Produto inválido", "erro");
            return;
        }

        int quantidade;
        try {
            quantidade = Integer.parseInt(request.getParameter("quantidade"));
        } catch (RuntimeException ex) {
            quantidade = 1;
        }
        if (quantidade < 1) {
            quantidade = 1;
        }

        Produto produto = new ProdutoDAO().obter(produtoId);
        if (produto == null || produto.getQuantidade() < 1) {
            mensagem(request, response, "Produto indisponível no estoque", "erro");
            return;
        }
        if (quantidade > produto.getQuantidade()) {
            quantidade = produto.getQuantidade();
        }

        CarrinhoCookie.adicionar(request, response, produto, quantidade);
        mensagem(request, response, "Produto adicionado ao carrinho", "sucesso");
    }

    private void mensagem(HttpServletRequest request, HttpServletResponse response, String texto, String tipo) throws IOException {
        request.getSession().setAttribute("mensagem", texto);
        request.getSession().setAttribute("tipoMensagem", tipo);
        response.sendRedirect(request.getContextPath() + "/Inicio");
    }
}
