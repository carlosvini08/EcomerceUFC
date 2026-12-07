package modelo.produto;

import jakarta.servlet.http.Part;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import modelo.categoria.CategoriaDAO;

/**
 *
 * @author Leonardo Oliveira Moreira
 *
 * Classe que implementa o padrão DAO para a entidade Produto
 */
public class ProdutoDAO {

    private static final String JDBC_DRIVER = "org.postgresql.Driver";
    private static final String JDBC_URL = "jdbc:postgresql://localhost:5432/smdecommerce";
    private static final String JDBC_USUARIO = "smdecommerce";
    private static final String JDBC_SENHA = "ufc123";

    private static final String UPLOAD_DIR = "C:\\Users\\leonardo.moreira\\Downloads\\upload\\";

    /**
     * Método utilizado para listar todos os produtos
     *
     * @return
     */
    public List<Produto> listar() {
        CategoriaDAO categoriaDAO = new CategoriaDAO();
        List<Produto> resultado = new ArrayList<>();
        try {
            Class.forName(JDBC_DRIVER);
            Connection connection = DriverManager.getConnection(JDBC_URL, JDBC_USUARIO, JDBC_SENHA);
            PreparedStatement preparedStatement = connection.prepareStatement("SELECT id, descricao, preco, quantidade, foto, categoria_id FROM produto");
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Produto produto = new Produto();
                produto.setId(resultSet.getInt("id"));
                produto.setDescricao(resultSet.getString("descricao"));
                produto.setPreco(resultSet.getDouble("preco"));
                produto.setQuantidade(resultSet.getInt("quantidade"));
                String foto = resultSet.getString("foto");
                if (foto != null && foto.trim().length() > 0) {
                    produto.setFoto(foto);
                }
                int categoriaId = resultSet.getInt("categoria_id");
                produto.setCategoria(categoriaDAO.obterPorId(categoriaId));
                resultado.add(produto);
            }
            resultSet.close();
            preparedStatement.close();
            connection.close();
        } catch (ClassNotFoundException | SQLException ex) {
            return resultado;
        }
        return resultado;
    }

    /**
     * Método utilizado para listar todos os produtos que não estão no estoque
     *
     * @return
     */
    public List<Produto> listarFaltantes() {
        CategoriaDAO categoriaDAO = new CategoriaDAO();
        List<Produto> resultado = new ArrayList<>();
        try {
            Class.forName(JDBC_DRIVER);
            Connection connection = DriverManager.getConnection(JDBC_URL, JDBC_USUARIO, JDBC_SENHA);
            PreparedStatement preparedStatement = connection.prepareStatement("SELECT id, descricao, preco, quantidade, foto, categoria_id FROM produto WHERE quantidade = 0");
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Produto produto = new Produto();
                produto.setId(resultSet.getInt("id"));
                produto.setDescricao(resultSet.getString("descricao"));
                produto.setPreco(resultSet.getDouble("preco"));
                produto.setQuantidade(resultSet.getInt("quantidade"));
                String foto = resultSet.getString("foto");
                if (foto != null && foto.trim().length() > 0) {
                    produto.setFoto(foto);
                }
                int categoriaId = resultSet.getInt("categoria_id");
                produto.setCategoria(categoriaDAO.obterPorId(categoriaId));
                resultado.add(produto);
            }
            resultSet.close();
            preparedStatement.close();
            connection.close();
        } catch (ClassNotFoundException | SQLException ex) {
            return resultado;
        }
        return resultado;
    }

    /**
     * Método utilizado para listar todos os produtos em estoque
     *
     * @return
     */
    public List<Produto> listarEmEstoque() {
        CategoriaDAO categoriaDAO = new CategoriaDAO();
        List<Produto> resultado = new ArrayList<>();
        try {
            Class.forName(JDBC_DRIVER);
            Connection connection = DriverManager.getConnection(JDBC_URL, JDBC_USUARIO, JDBC_SENHA);
            PreparedStatement preparedStatement = connection.prepareStatement("SELECT id, descricao, preco, quantidade, foto, categoria_id FROM produto WHERE quantidade > 0");
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Produto produto = new Produto();
                produto.setId(resultSet.getInt("id"));
                produto.setDescricao(resultSet.getString("descricao"));
                produto.setPreco(resultSet.getDouble("preco"));
                produto.setQuantidade(resultSet.getInt("quantidade"));
                String foto = resultSet.getString("foto");
                if (foto != null && foto.trim().length() > 0) {
                    produto.setFoto(foto);
                }
                int categoriaId = resultSet.getInt("categoria_id");
                produto.setCategoria(categoriaDAO.obterPorId(categoriaId));
                resultado.add(produto);
            }
            resultSet.close();
            preparedStatement.close();
            connection.close();
        } catch (ClassNotFoundException | SQLException ex) {
            return resultado;
        }
        return resultado;
    }

    /**
     * Método utilizado para listar todos os produtos pela descrição
     *
     * @param descricao
     * @return
     */
    public List<Produto> listar(String descricao) {
        CategoriaDAO categoriaDAO = new CategoriaDAO();
        if (descricao == null || descricao.trim().length() == 0) {
            descricao = "%";
        } else {
            descricao = "%" + descricao + "%";
        }
        List<Produto> resultado = new ArrayList<>();
        try {
            Class.forName(JDBC_DRIVER);
            Connection connection = DriverManager.getConnection(JDBC_URL, JDBC_USUARIO, JDBC_SENHA);
            PreparedStatement preparedStatement = connection.prepareStatement("SELECT id, descricao, preco, quantidade, foto, categoria_id FROM produto WHERE UPPER(descricao) LIKE UPPER(?)");
            preparedStatement.setString(1, descricao);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Produto produto = new Produto();
                produto.setId(resultSet.getInt("id"));
                produto.setDescricao(resultSet.getString("descricao"));
                produto.setPreco(resultSet.getDouble("preco"));
                produto.setQuantidade(resultSet.getInt("quantidade"));
                String foto = resultSet.getString("foto");
                if (foto != null && foto.trim().length() > 0) {
                    produto.setFoto(foto);
                }
                int categoriaId = resultSet.getInt("categoria_id");
                produto.setCategoria(categoriaDAO.obterPorId(categoriaId));
                resultado.add(produto);
            }
            resultSet.close();
            preparedStatement.close();
            connection.close();
        } catch (ClassNotFoundException | SQLException ex) {
            return resultado;
        }
        return resultado;
    }

    /**
     * Método utilizado para obter um produto existente pelo id
     *
     * @param id
     * @return
     */
    public Produto obterPorId(int id) {
        CategoriaDAO categoriaDAO = new CategoriaDAO();
        Produto produto = null;
        try {
            Class.forName(JDBC_DRIVER);
            Connection connection = DriverManager.getConnection(JDBC_URL, JDBC_USUARIO, JDBC_SENHA);
            PreparedStatement preparedStatement = connection.prepareStatement("SELECT id, descricao, preco, quantidade, foto, categoria_id FROM produto WHERE id = ?");
            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                produto = new Produto();
                produto.setId(resultSet.getInt("id"));
                produto.setDescricao(resultSet.getString("descricao"));
                produto.setPreco(resultSet.getDouble("preco"));
                produto.setQuantidade(resultSet.getInt("quantidade"));
                String foto = resultSet.getString("foto");
                if (foto != null && foto.trim().length() > 0) {
                    produto.setFoto(foto);
                }
                int categoriaId = resultSet.getInt("categoria_id");
                produto.setCategoria(categoriaDAO.obterPorId(categoriaId));
            }
            resultSet.close();
            preparedStatement.close();
            connection.close();
        } catch (ClassNotFoundException | SQLException ex) {
            return null;
        }
        return produto;
    }

    /**
     * Método utilizado para inserir um novo produto
     *
     * @param descricao
     * @param preco
     * @param quantidade
     * @param foto
     * @param categoriaId
     * @return
     */
    public boolean inserir(String descricao, double preco, int quantidade, Part foto, int categoriaId) {
        int id = -1;
        try {
            Class.forName(JDBC_DRIVER);
            try (Connection connection = DriverManager.getConnection(JDBC_URL, JDBC_USUARIO, JDBC_SENHA); PreparedStatement preparedStatement = connection.prepareStatement("INSERT INTO produto (descricao, preco, quantidade, foto, categoria_id) VALUES (?, ?, ?, ?, ?) RETURNING id")) {
                preparedStatement.setString(1, descricao);
                preparedStatement.setDouble(2, preco);
                preparedStatement.setInt(3, quantidade);
                preparedStatement.setNull(4, java.sql.Types.VARCHAR);
                preparedStatement.setInt(5, categoriaId);
                try (ResultSet resultSet = preparedStatement.executeQuery()) {
                    if (resultSet.next()) {
                        id = resultSet.getInt("id");
                    }
                }
            }
        } catch (ClassNotFoundException | SQLException ex) {
            return false;
        }
        if (id != -1 && foto != null) {
            atualizar(descricao, preco, quantidade, foto, categoriaId, id);
        }
        return id != -1;
    }

    /**
     * Método utilizado para atualizar um produto existente
     *
     * @param descricao
     * @param preco
     * @param quantidade
     * @param foto
     * @param categoriaId
     * @param id
     * @return
     */
    public boolean atualizar(String descricao, double preco, int quantidade, Part foto, int categoriaId, int id) {
        boolean sucesso = false;
        try {
            Class.forName(JDBC_DRIVER);
            Connection connection = DriverManager.getConnection(JDBC_URL, JDBC_USUARIO, JDBC_SENHA);
            PreparedStatement preparedStatement = connection.prepareStatement("UPDATE produto SET descricao = ?, preco = ?, quantidade = ?, foto = ?, categoria_id = ? WHERE id = ?");
            preparedStatement.setString(1, descricao);
            preparedStatement.setDouble(2, preco);
            preparedStatement.setInt(3, quantidade);
            boolean saveFoto = false;
            if (foto != null && foto.getSize() > 0) {
                String submittedFileName = foto.getSubmittedFileName();
                int pos = submittedFileName.lastIndexOf(".");
                String fileName = String.valueOf(id);
                String fileExtension = pos >= 0
                        ? submittedFileName.substring(pos).toLowerCase()
                        : "";
                File uploadDir = new File(UPLOAD_DIR);
                File file = new File(uploadDir, fileName + fileExtension);
                try {
                    try (InputStream input = foto.getInputStream()) {
                        Files.copy(input, file.toPath(), StandardCopyOption.REPLACE_EXISTING);
                        saveFoto = true;
                    }
                } catch (IOException ex) {
                    saveFoto = false;
                }
                if (!saveFoto) {
                    preparedStatement.setNull(4, java.sql.Types.VARCHAR);
                } else {
                    preparedStatement.setString(4, file.getPath());
                }
            }
            preparedStatement.setInt(5, categoriaId);
            preparedStatement.setInt(6, id);
            sucesso = (preparedStatement.executeUpdate() == 1);
            preparedStatement.close();
            connection.close();
        } catch (ClassNotFoundException | SQLException ex) {
            return false;
        }
        return sucesso;
    }

    /**
     * Método utilizado para excluir um produto existente
     *
     * @param id
     * @return
     */
    public boolean excluir(int id) {
        boolean sucesso = false;
        try {
            Class.forName(JDBC_DRIVER);
            Connection connection = DriverManager.getConnection(JDBC_URL, JDBC_USUARIO, JDBC_SENHA);
            PreparedStatement preparedStatement = connection.prepareStatement("DELETE FROM produto WHERE id = ?");
            preparedStatement.setInt(1, id);
            sucesso = (preparedStatement.executeUpdate() == 1);
            preparedStatement.close();
            connection.close();
        } catch (ClassNotFoundException | SQLException ex) {
            return false;
        }
        return sucesso;
    }

    public static void main(String[] args) {
        ProdutoDAO dao = new ProdutoDAO();
        dao.excluir(3);
        for (Produto p : dao.listar()) {
            System.out.println(p.getDescricao());
        }
    }

}
