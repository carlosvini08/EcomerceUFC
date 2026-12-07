<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="java.time.format.DateTimeFormatter"%>
<%@page import="modelo.venda.Venda"%>
<%@page import="modelo.venda.VendaProduto"%>
<% String titulo = "Gerenciar Compras"; %>
<%@include file="../cabecalho.jsp" %>

<div class="form-box largo">
    <div class="selo">Gabinete do Xerife</div>
    <h2>Compras dos Clientes</h2>

    <div class="acoes" style="margin-bottom: 25px;">
        <a class="nav-btn" href="<%= contexto %>/secure/principal.jsp">Voltar ao Gabinete</a>
    </div>

    <% List<Venda> vendas = (List<Venda>) request.getAttribute("vendas");
       if (vendas == null || vendas.isEmpty()) { %>
        <p class="dica">Nenhuma compra registrada.</p>
    <% } else { %>
        <table class="tabela">
            <thead>
                <tr>
                    <th>#</th>
                    <th>Data</th>
                    <th>Cliente</th>
                    <th>Itens</th>
                    <th>Total</th>
                    <th style="text-align:center;">Ações</th>
                </tr>
            </thead>
            <tbody>
            <% DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
               for (Venda venda : vendas) { %>
                <tr>
                    <td><%= venda.getId() %></td>
                    <td><%= venda.getDataHora().format(formato) %></td>
                    <td><%= Html.escapar(venda.getUsuarioNome()) %></td>
                    <td>
                        <% for (VendaProduto item : venda.getItens()) { %>
                            <%= item.getQuantidade() %>x <%= Html.escapar(item.getProdutoDescricao()) %><br>
                        <% } %>
                    </td>
                    <td><%= Html.preco(venda.getTotal()) %></td>
                    <td style="text-align:center;">
                        <a href="<%= contexto %>/admin/ExcluirCompra?id=<%= venda.getId() %>" onclick="return confirm('Excluir esta compra?');">Excluir</a>
                    </td>
                </tr>
            <% } %>
            </tbody>
        </table>
    <% } %>
</div>

<%@include file="../rodape.jsp" %>
