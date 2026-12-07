package controle.produto;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import modelo.produto.Produto;
import modelo.produto.ProdutoDAO;

/**
 *
 * @author leonardo.moreira
 */
public class MostrarFotoProdutoServlet extends HttpServlet {

    protected void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        ProdutoDAO produtoDAO = new ProdutoDAO();
        Produto produto = produtoDAO.obterPorId(id);
        File foto = new File(produto.getFoto());
        String mimeType = getServletContext().getMimeType(foto.getName());
        response.setContentType(mimeType);
        response.setContentLengthLong(foto.length());
        try (FileInputStream fis = new FileInputStream(foto)) {
            OutputStream out = response.getOutputStream();
            byte[] buffer = new byte[4096];
            int bytesRead;
            while ((bytesRead = fis.read(buffer)) != -1) {
                out.write(buffer, 0, bytesRead);
            }
        }
    }

}
