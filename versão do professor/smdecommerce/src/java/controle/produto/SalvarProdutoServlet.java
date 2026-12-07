package controle.produto;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import java.io.File;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import modelo.produto.ProdutoDAO;

/**
 *
 * @author Leonardo Oliveira Moreira
 *
 * Classe de controle utilizada para inserir um novo produto ou atualizar um
 * produto existente
 */
public class SalvarProdutoServlet extends HttpServlet {
    
    private static final String UPLOAD_DIR = "C:\\Users\\leonardo.moreira\\Downloads\\upload\\";

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        ProdutoDAO produtoDAO = new ProdutoDAO();
        boolean sucesso = false;
        if (request.getParameter("id") == null || request.getParameter("id").trim().length() == 0) {
            // inserir
            String descricao = request.getParameter("descricao");
            double preco = Double.parseDouble(request.getParameter("preco"));
            int quantidade = Integer.parseInt(request.getParameter("quantidade"));
            int categoriaId = Integer.parseInt(request.getParameter("categoriaId"));
            Part foto = request.getPart("foto");
            sucesso = produtoDAO.inserir(descricao, preco, quantidade, foto, categoriaId);
        } else {
            // atualizar
            int id = Integer.parseInt(request.getParameter("id"));
            String descricao = request.getParameter("descricao");
            double preco = Double.parseDouble(request.getParameter("preco"));
            int quantidade = Integer.parseInt(request.getParameter("quantidade"));
            int categoriaId = Integer.parseInt(request.getParameter("categoriaId"));
            Part foto = request.getPart("foto");
            sucesso = produtoDAO.atualizar(descricao, preco, quantidade, foto, categoriaId, id);
        }
        if (sucesso) {
            request.setAttribute("mensagem", "Produto salvo com sucesso");
        } else {
            request.setAttribute("mensagem", "Não foi possível salvar o produto");
        }
        request.getRequestDispatcher("/admin/ListarProdutoForm").forward(request, response);
    }
}
