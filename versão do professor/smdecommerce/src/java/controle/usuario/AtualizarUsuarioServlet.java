package controle.usuario;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import modelo.usuario.UsuarioDAO;

/**
 *
 * @author Leonardo Oliveira Moreira
 *
 * Classe de controle utilizada para atualizar um usuário existente
 */
public class AtualizarUsuarioServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // entrada
        int id = Integer.parseInt(request.getParameter("id"));
        String nome = request.getParameter("nome");
        String endereco = request.getParameter("endereco");
        String email = request.getParameter("email");
        String login = request.getParameter("login");
        String senha = request.getParameter("senha");
        // processamento
        UsuarioDAO usuarioDAO = new UsuarioDAO();
        boolean sucesso = usuarioDAO.atualizar(nome, endereco, email, login, senha, id);
        if (sucesso) {
            HttpSession sessao = request.getSession();
            sessao.setAttribute("usuario", usuarioDAO.obterPorId(id));
            request.setAttribute("mensagem", "Usuário atualizado com sucesso");
        } else {
            request.setAttribute("mensagem", "Não foi possível atualizar o usuário");
        }
        // saída
        request.getRequestDispatcher("/secure/UsuarioForm?id=" + id).forward(request, response);
    }

}
