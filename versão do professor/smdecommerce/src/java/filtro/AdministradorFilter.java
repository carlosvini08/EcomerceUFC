package filtro;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import modelo.usuario.Usuario;

/**
 *
 * @author Leonardo Oliveira Moreira
 *
 * Classe que implementa o filtro de segurança da aplicação por meio da
 * identificação da sessão de usuário do tipo administrador
 */
public class AdministradorFilter implements Filter {
    
    @Override
    public void doFilter(ServletRequest request, ServletResponse response,
            FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpSession sessao = req.getSession();
        Usuario usuario = (Usuario) sessao.getAttribute("usuario");
        boolean sucesso = (usuario != null && usuario instanceof Usuario && usuario.getAdministrador() == true);
        if (sucesso) {
            chain.doFilter(request, response);
        } else {
            request.setAttribute("mensagem", "Você não tem permissão para acessar este recurso");
            request.getRequestDispatcher("/index.jsp").forward(request, response);
        }
    }
    
}
