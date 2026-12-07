package controle.categoria;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import modelo.categoria.CategoriaDAO;

/**
 *
 * @author Leonardo Oliveira Moreira
 * 
 * Classe de controle utilizada para remover uma categoria existente
 */
public class ExcluirCategoriaServlet extends HttpServlet {

    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // entrada
        int id = Integer.parseInt(request.getParameter("id"));
        // processamento
        CategoriaDAO categoriaDAO = new CategoriaDAO();
        boolean sucesso = categoriaDAO.excluir(id);
        if (sucesso) {
            request.setAttribute("mensagem", "Categoria removida com sucesso");
        } else {
            request.setAttribute("mensagem", "Não foi possível remover a categoria");
        }
        // saída
        request.getRequestDispatcher("/admin/ListarCategoriaForm").forward(request, response);
    }

}
