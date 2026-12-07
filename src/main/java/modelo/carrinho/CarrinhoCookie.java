package modelo.carrinho;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import modelo.produto.Produto;

/**
 * Classe utilitária que mantém os itens do carrinho de compras em um cookie.
 *
 * O carrinho fica num cookie (e não na sessão) para sobreviver ao login: o
 * LoginServlet invalida a sessão anônima e cria uma nova, o que apagaria um
 * carrinho guardado em sessão. O cookie é serializado como JSON (Gson) e
 * codificado em Base64 apenas para transporte — não é criptografia, por isso o
 * preço/estoque são revalidados no banco na hora de efetivar a compra.
 */
public class CarrinhoCookie {

    private static final String COOKIE_NAME = "wheelerrawson.carrinho";
    private static final int COOKIE_AGE = 60 * 60 * 24 * 30;
    private static final Gson gson = new Gson();
    private static final Type TIPO_LISTA = new TypeToken<List<CarrinhoItem>>() {
    }.getType();

    private CarrinhoCookie() {
    }

    public static List<CarrinhoItem> obter(HttpServletRequest request) {
        Cookie[] cookies = request.getCookies();
        if (cookies == null) {
            return new ArrayList<>();
        }
        for (Cookie cookie : cookies) {
            if (COOKIE_NAME.equals(cookie.getName())) {
                try {
                    byte[] bytes = Base64.getUrlDecoder().decode(cookie.getValue());
                    String json = new String(bytes, StandardCharsets.UTF_8);
                    List<CarrinhoItem> itens = gson.fromJson(json, TIPO_LISTA);
                    if (itens == null) {
                        return new ArrayList<>();
                    }
                    // descarta itens malformados (cookie pode ser adulterado pelo navegador)
                    itens.removeIf(item -> item == null || item.getProduto() == null
                            || item.getProduto().getId() == null);
                    return itens;
                } catch (RuntimeException ex) {
                    return new ArrayList<>();
                }
            }
        }
        return new ArrayList<>();
    }

    public static void salvar(HttpServletResponse response, List<CarrinhoItem> itens) {
        String json = gson.toJson(itens);
        String valor = Base64.getUrlEncoder().withoutPadding()
                .encodeToString(json.getBytes(StandardCharsets.UTF_8));
        Cookie cookie = new Cookie(COOKIE_NAME, valor);
        cookie.setMaxAge(COOKIE_AGE);
        cookie.setPath("/");
        cookie.setHttpOnly(true);
        // setSecure fica desligado porque o projeto roda em http://localhost
        response.addCookie(cookie);
    }

    public static void adicionar(HttpServletRequest request, HttpServletResponse response, Produto produto, int quantidade) {
        if (produto == null || quantidade <= 0) {
            throw new IllegalArgumentException("Produto ou quantidade inválida");
        }
        List<CarrinhoItem> itens = obter(request);
        for (CarrinhoItem item : itens) {
            if (item.getProduto().getId().equals(produto.getId())) {
                item.setQuantidade(item.getQuantidade() + quantidade);
                salvar(response, itens);
                return;
            }
        }
        itens.add(new CarrinhoItem(produto, quantidade));
        salvar(response, itens);
    }

    public static void remover(HttpServletRequest request, HttpServletResponse response, int produtoId) {
        List<CarrinhoItem> itens = obter(request);
        itens.removeIf(item -> item.getProduto().getId() == produtoId);
        salvar(response, itens);
    }

    public static void alterarQuantidade(HttpServletRequest request, HttpServletResponse response, int produtoId, int quantidade) {
        if (quantidade < 0) {
            throw new IllegalArgumentException("Quantidade inválida");
        }
        List<CarrinhoItem> itens = obter(request);
        for (int i = 0; i < itens.size(); i++) {
            CarrinhoItem item = itens.get(i);
            if (item.getProduto().getId() == produtoId) {
                if (quantidade == 0) {
                    itens.remove(i);
                } else {
                    item.setQuantidade(quantidade);
                }
                break;
            }
        }
        salvar(response, itens);
    }

    /**
     * Soma das quantidades do carrinho, usada no contador do cabeçalho
     *
     * @param request
     * @return
     */
    public static int totalItens(HttpServletRequest request) {
        int total = 0;
        for (CarrinhoItem item : obter(request)) {
            total += item.getQuantidade();
        }
        return total;
    }

}
