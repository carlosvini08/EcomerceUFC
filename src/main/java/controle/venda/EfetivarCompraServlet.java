package controle.venda;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import modelo.carrinho.CarrinhoCookie;
import modelo.carrinho.CarrinhoItem;
import modelo.produto.Produto;
import modelo.produto.ProdutoDAO;
import modelo.usuario.Usuario;
import modelo.venda.VendaDAO;
import modelo.venda.VendaProduto;

/**
 * Classe de controle que efetiva a compra a partir do carrinho.
 *
 * Só pode ser acionada por um cliente com sessão válida (área /secure/*). O
 * preço de cada item é relido do banco na hora da compra — nunca se confia no
 * valor que veio do cookie — e o estoque é baixado de forma atômica no VendaDAO.
 */
@WebServlet("/secure/EfetivarCompra")
public class EfetivarCompraServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Usuario usuario = (Usuario) request.getSession().getAttribute("usuario");
        if (usuario == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        List<CarrinhoItem> itens = CarrinhoCookie.obter(request);
        if (itens.isEmpty()) {
            mensagem(request, response, "Seu carrinho está vazio", "erro", "/carrinho.jsp");
            return;
        }

        ProdutoDAO produtoDAO = new ProdutoDAO();
        List<VendaProduto> itensVenda = new ArrayList<>();
        for (CarrinhoItem item : itens) {
            Produto produto = produtoDAO.obter(item.getProduto().getId());
            if (produto == null || produto.getQuantidade() < item.getQuantidade()) {
                mensagem(request, response,
                        "Estoque insuficiente para: " + item.getProduto().getDescricao(), "erro", "/carrinho.jsp");
                return;
            }
            VendaProduto vendaProduto = new VendaProduto();
            vendaProduto.setProdutoId(produto.getId());
            vendaProduto.setPreco(produto.getPreco());
            vendaProduto.setQuantidade(item.getQuantidade());
            itensVenda.add(vendaProduto);
        }

        boolean sucesso = new VendaDAO().inserir(usuario.getId(), itensVenda);
        if (sucesso) {
            CarrinhoCookie.salvar(response, new ArrayList<>());
            mensagem(request, response, "Compra efetivada com sucesso!", "sucesso", "/secure/MinhasCompras");
        } else {
            mensagem(request, response, "Não foi possível efetivar a compra. Verifique o estoque.", "erro", "/carrinho.jsp");
        }
    }

    private void mensagem(HttpServletRequest request, HttpServletResponse response, String texto, String tipo, String destino) throws IOException {
        request.getSession().setAttribute("mensagem", texto);
        request.getSession().setAttribute("tipoMensagem", tipo);
        response.sendRedirect(request.getContextPath() + destino);
    }
}
