package controle.acesso;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import modelo.usuario.Usuario;
import modelo.usuario.UsuarioDAO;

/**
 *
 * @author Leonardo Oliveira Moreira
 *
 * Classe de controle utilizada para criar uma sessão de usuário
 */
public class LoginServlet extends HttpServlet {
  
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // entrada
        String login = request.getParameter("login");
        String senha = request.getParameter("senha");
        // processamento
        UsuarioDAO usuarioDAO = new UsuarioDAO();
        Usuario usuario = usuarioDAO.obterPorLogin(login);
        boolean sucesso = usuario != null && usuario.getSenha().equals(senha);
        // saída
        if (sucesso) {
            HttpSession sessao = request.getSession(true);
            sessao.setAttribute("usuario", usuario);
            request.getRequestDispatcher("/secure/principal.jsp").forward(request, response);
        } else {
            request.setAttribute("mensagem", "Login ou senha inválida");
            request.getRequestDispatcher("/index.jsp").forward(request, response);
        }
        
    }

}
