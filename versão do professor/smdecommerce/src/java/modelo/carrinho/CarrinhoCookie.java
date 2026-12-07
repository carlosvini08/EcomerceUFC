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
 *
 * @author Leonardo Oliveira Moreira
 *
 * Classe que contém métodos estáticos para manipulação dos itens do carrinho de
 * compras
 */
public class CarrinhoCookie {

    private static final String COOKIE_NAME = "smdecommerce.carrinho";
    private static final int COOKIE_AGE = Integer.MAX_VALUE;
    private static final Gson gson = new Gson();

    /**
     * Método para obter a lista de itens existente no carrinho de compras
     *
     * @param request
     * @return
     */
    public static List<CarrinhoItem> obter(HttpServletRequest request) {
        if (request.getCookies() != null) {
            for (Cookie cookie : request.getCookies()) {
                if (COOKIE_NAME.equals(cookie.getName())) {
                    try {
                        byte[] bytes = Base64.getUrlDecoder().decode(cookie.getValue());
                        String json = new String(bytes, StandardCharsets.UTF_8);
                        Type tipo = new TypeToken<List<CarrinhoItem>>() {
                        }.getType();
                        List<CarrinhoItem> itens = gson.fromJson(json, tipo);
                        return itens != null ? itens : new ArrayList<>();
                    } catch (Exception ex) {
                        return new ArrayList<>();
                    }
                }
            }
        }
        return new ArrayList<>();
    }

    /**
     * Método para salvar os itens do carrinho de compras
     *
     * @param response
     * @param itens
     */
    public static void salvar(HttpServletResponse response, List<CarrinhoItem> itens) {
        String json = gson.toJson(itens);
        String valor = Base64.getUrlEncoder().withoutPadding().encodeToString(json.getBytes(StandardCharsets.UTF_8));
        Cookie cookie = new Cookie(COOKIE_NAME, valor);
        cookie.setMaxAge(COOKIE_AGE);
        cookie.setPath("/");
        cookie.setHttpOnly(true);
        cookie.setSecure(true);
        response.addCookie(cookie);
    }

    /**
     * Método para adicionar um item na lista do carrinho de compras
     *
     * @param request
     * @param response
     * @param produto
     * @param quantidade
     */
    public static void adicionar(HttpServletRequest request, HttpServletResponse response, Produto produto, int quantidade) {
        if (produto == null || quantidade <= 0) {
            throw new IllegalArgumentException("Produto ou quantidade inválida");
        }
        List<CarrinhoItem> itens = obter(request);
        for (CarrinhoItem item : itens) {
            if (item.getProduto().getId().intValue() == produto.getId().intValue()) {
                item.setQuantidade(Math.addExact(item.getQuantidade(), quantidade));
                salvar(response, itens);
                return;
            }
        }
        itens.add(new CarrinhoItem(produto, quantidade));
        salvar(response, itens);
    }

    /**
     * Método para remover um item no carrinho de compras
     *
     * @param request
     * @param response
     * @param produtoId
     */
    public static void remover(HttpServletRequest request, HttpServletResponse response, int produtoId) {
        List<CarrinhoItem> itens = obter(request);
        itens.removeIf(item -> item.getProduto().getId() == produtoId);
        salvar(response, itens);
    }

    /**
     * Método utilizado para alterar a quantidade de um item no carrinho de
     * compras
     *
     * @param request
     * @param response
     * @param produtoId
     * @param quantidade
     */
    public static void alterarQuantidade(HttpServletRequest request, HttpServletResponse response, int produtoId, int quantidade) {
        if (quantidade < 0) {
            throw new IllegalArgumentException("Quantidade inválida");
        }
        List<CarrinhoItem> itens = obter(request);
        for (CarrinhoItem item : itens) {
            if (item.getProduto().getId() == produtoId) {
                if (quantidade == 0) {
                    itens.remove(item);
                } else {
                    item.setQuantidade(quantidade);
                }
                break;
            }
        }
        salvar(response, itens);
    }

}
