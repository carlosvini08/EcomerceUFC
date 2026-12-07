package controle.usuario;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import modelo.usuario.UsuarioDAO;

/**
 *
 * @author Leonardo Oliveira Moreira
 * 
 * Classe de controle utilizada para remover um usuário existente
 */
public class RemoverUsuarioServlet extends HttpServlet {

    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // entrada
        int id = Integer.parseInt(request.getParameter("id"));
        // processamento
        UsuarioDAO usuarioDAO = new UsuarioDAO();
        boolean sucesso = usuarioDAO.excluir(id);
        if (sucesso) {
            request.setAttribute("mensagem", "Usuário removido com sucesso");
        } else {
            request.setAttribute("mensagem", "Não foi possível remover o usuário");
        }
        // saída
        request.getRequestDispatcher("/Logout").forward(request, response);
    }

    
}
