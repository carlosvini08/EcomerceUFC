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
 * Classe de controle utilizada para inserir uma nova categoria ou atualizar uma
 * categoria existente
 */
public class SalvarCategoriaServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        CategoriaDAO categoriaDAO = new CategoriaDAO();
        boolean sucesso = false;
        if (request.getParameter("id") == null || request.getParameter("id").trim().length() == 0) {
            // inserir
            String descricao = request.getParameter("descricao");
            sucesso = categoriaDAO.inserir(descricao);
        } else {
            // atualizar
            int id = Integer.parseInt(request.getParameter("id"));
            String descricao = request.getParameter("descricao");
            sucesso = categoriaDAO.atualizar(descricao, id);
        }
        if (sucesso) {
            request.setAttribute("mensagem", "Categoria salva com sucesso");
        } else {
            request.setAttribute("mensagem", "Não foi possível salvar a categoria");
        }
        request.getRequestDispatcher("/admin/ListarCategoriaForm").forward(request, response);
    }
}
