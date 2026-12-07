package controle.produto;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;
import modelo.categoria.Categoria;
import modelo.categoria.CategoriaDAO;
import modelo.produto.Produto;
import modelo.produto.ProdutoDAO;

/**
 *
 * @author Leonardo Oliveira Moreira
 *
 * Classe de controle utilizada para preparar um formulário para inclusão e
 * edição dos dados do cadastro de um produto
 */
public class ProdutoFormServlet extends HttpServlet {

    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        CategoriaDAO categoriaDAO = new CategoriaDAO();
        List<Categoria> categorias = categoriaDAO.listar();
        request.setAttribute("categorias", categorias);
        if (request.getParameter("id") != null) {
            int id = Integer.parseInt(request.getParameter("id"));
            ProdutoDAO produtoDAO = new ProdutoDAO();
            Produto produto = produtoDAO.obterPorId(id);
            request.setAttribute("produto", produto);
        }
        request.getRequestDispatcher("/admin/formProduto.jsp").forward(request, response);
    }

}
