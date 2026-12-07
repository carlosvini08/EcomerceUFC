<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="java.time.format.DateTimeFormatter"%>
<%@page import="modelo.venda.Venda"%>
<%@page import="modelo.venda.VendaProduto"%>
<% String titulo = "Minhas Compras"; %>
<%@include file="../cabecalho.jsp" %>

<div class="form-box largo">
    <h2>Minhas Compras</h2>

    <% List<Venda> vendas = (List<Venda>) request.getAttribute("vendas");
       if (vendas == null || vendas.isEmpty()) { %>
        <p class="dica">Você ainda não efetivou nenhuma compra.</p>
    <% } else { %>
        <table class="tabela">
            <thead>
                <tr>
                    <th>#</th>
                    <th>Data</th>
                    <th>Itens</th>
                    <th>Total</th>
                </tr>
            </thead>
            <tbody>
            <% DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
               for (Venda venda : vendas) { %>
                <tr>
                    <td><%= venda.getId() %></td>
                    <td><%= venda.getDataHora().format(formato) %></td>
                    <td>
                        <% for (VendaProduto item : venda.getItens()) { %>
                            <%= item.getQuantidade() %>x <%= Html.escapar(item.getProdutoDescricao()) %><br>
                        <% } %>
                    </td>
                    <td><%= Html.preco(venda.getTotal()) %></td>
                </tr>
            <% } %>
            </tbody>
        </table>
    <% } %>

    <div class="acoes" style="margin-top: 20px;">
        <a class="nav-btn" href="<%= contexto %>/index.jsp">Ver Catálogo</a>
        <a class="nav-btn" href="<%= contexto %>/secure/principal.jsp">Voltar</a>
    </div>
</div>

<%@include file="../rodape.jsp" %>
