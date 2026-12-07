package controle.venda;

import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import modelo.venda.Venda;
import modelo.venda.VendaDAO;

/**
 * Classe de controle que lista as compras de todos os clientes (administrador)
 */
@WebServlet("/admin/ListarCompras")
public class ListarComprasServlet extends HttpServlet {

    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Venda> vendas = new VendaDAO().listar();
        request.setAttribute("vendas", vendas);
        request.getRequestDispatcher("/admin/listarCompras.jsp").forward(request, response);
    }
}
