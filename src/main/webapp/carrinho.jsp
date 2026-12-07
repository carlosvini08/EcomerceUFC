<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="modelo.carrinho.CarrinhoCookie"%>
<%@page import="modelo.carrinho.CarrinhoItem"%>
<% String titulo = "Carrinho de Compras"; %>
<%@include file="cabecalho.jsp" %>
<%
    List<CarrinhoItem> itens = CarrinhoCookie.obter(request);
    double totalGeral = 0;
    for (CarrinhoItem item : itens) {
        totalGeral += item.getSubtotal();
    }
%>
<h2 class="section-title">Carrinho de Compras</h2>
<div class="form-box largo">
    <h2>Sua Encomenda</h2>
    <% if (itens.isEmpty()) { %>
        <p class="dica">Seu carrinho está vazio.</p>
        <a href="<%= contexto %>/Inicio" class="back-link">← Retornar ao Catálogo</a>
    <% } else { %>
        <table class="tabela">
            <thead>
                <tr>
                    <th>Produto</th>
                    <th>Preço</th>
                    <th style="text-align:center;">Quantidade</th>
                    <th>Subtotal</th>
                    <th style="text-align:center;">Ações</th>
                </tr>
            </thead>
            <tbody>
            <% for (CarrinhoItem item : itens) { %>
                <tr>
                    <td><strong><%= Html.escapar(item.getProduto().getDescricao()) %></strong></td>
                    <td><%= Html.preco(item.getProduto().getPreco()) %></td>
                    <td style="text-align:center;">
                        <form action="<%= contexto %>/CarrinhoAlterarQuantidade" method="post" class="qtd-form">
                            <input type="hidden" name="produtoId" value="<%= item.getProduto().getId() %>">
                            <input type="number" name="quantidade" value="<%= item.getQuantidade() %>" min="1" class="qtd-input" aria-label="Quantidade">
                            <button type="submit" class="nav-btn qtd-btn">Atualizar</button>
                        </form>
                    </td>
                    <td><%= Html.preco(item.getSubtotal()) %></td>
                    <td style="text-align:center;">
                        <a href="<%= contexto %>/CarrinhoRemoverItem?produtoId=<%= item.getProduto().getId() %>" class="remover-link" onclick="return confirm('Remover este item do carrinho?');">Remover</a>
                    </td>
                </tr>
            <% } %>
            </tbody>
        </table>

        <div class="carrinho-total">
            Total: <%= Html.preco(totalGeral) %>
        </div>

        <% if (usuario == null) { %>
            <p class="dica">Para efetivar a compra, <a href="<%= contexto %>/login.jsp">identifique-se</a>.</p>
        <% } else { %>
            <form action="<%= contexto %>/secure/EfetivarCompra" method="post" class="finalizar-compra">
                <button type="submit" class="login-btn">Efetivar Compra</button>
            </form>
        <% } %>
        <a href="<%= contexto %>/Inicio" class="back-link">← Continuar Comprando</a>
    <% } %>
</div>
<%@include file="rodape.jsp" %>
