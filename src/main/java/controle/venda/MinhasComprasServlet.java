package controle.venda;

import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import modelo.usuario.Usuario;
import modelo.venda.Venda;
import modelo.venda.VendaDAO;

/**
 * Classe de controle que lista as compras efetivadas do cliente logado
 */
@WebServlet("/secure/MinhasCompras")
public class MinhasComprasServlet extends HttpServlet {

    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Usuario usuario = (Usuario) request.getSession().getAttribute("usuario");
        List<Venda> vendas = new VendaDAO().listarPorUsuario(usuario.getId());
        request.setAttribute("vendas", vendas);
        request.getRequestDispatcher("/secure/minhasCompras.jsp").forward(request, response);
    }
}
