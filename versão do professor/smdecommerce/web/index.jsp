<%@page import="java.text.NumberFormat"%>
<%@page import="modelo.carrinho.CarrinhoItem"%>
<%@page import="modelo.produto.Produto"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="cabecalho.jsp" %>
<h1 class="fs-3 pb-2">Produtos Disponíveis</h1>
<%    List<Produto> produtos = (List<Produto>) request.getAttribute("produtos");
    if (produtos != null && produtos.size() > 0) {
%>

<div class="row row-cols-1 row-cols-md-3 g-4">
    <% for (Produto p : produtos) {%>
    <div class="col">
        <div class="card h-100">
            <img src="<%= request.getContextPath()%>/MostrarFotoProduto?id=<%= p.getId()%>" class="card-img-top" alt="...">
            <div class="card-body">
                <h5 class="card-title"><%= p.getDescricao()%></h5>
                <p class="card-text">
                    Preço: <%= NumberFormat.getCurrencyInstance().format(p.getPreco())%><br/>
                    Quantidade disponível: <%= p.getQuantidade() %>
                </p>
                
            </div>
            <div class="card-footer d-flex justify-content-center align-items-center">
                <small class="text-body-secondary">
                    <a href="<%= request.getContextPath()%>/CarrinhoAdicionarItem?produtoId=<%= p.getId()%>&quantidade=1" role="button" class="btn btn-primary my-1" ><i class="bi bi-cart"></i> Adicionar ao Carrinho</a>
                </small>
            </div>
        </div>
    </div>
    <% } %>
</div>

<%
} else {
%>
<div class="alert alert-warning" role="alert">
  Sem produtos em estoque
</div>
<%
    }
%>
<%
    List<CarrinhoItem> itens = modelo.carrinho.CarrinhoCookie.obter(request);
    if (itens != null && itens.size() > 0) {
%>
<h1 class="fs-3 mt-3">Meu Carrinho de Compras</h1>
<table class="table table-striped table-hover">
    <thead>
        <tr>
            <th scope="col">#</th>
            <th scope="col">Produto</th>
            <th scope="col">Quantidade</th>
            <th scope="col">Preço R$</th>
            <th scope="col">Total R$</th>
            <th scope="col"></th>
        </tr>
    </thead>
    <tbody>
        <%
            for (int i = 0; i < itens.size(); i++) {
                CarrinhoItem c = itens.get(i);
        %>
        <tr>
            <th scope="row"><%= i + 1 %></th>
            <td><%= c.getProduto().getDescricao()%></td>
            <td><%= c.getQuantidade()%></td>
            <td><%= NumberFormat.getCurrencyInstance().format(c.getProduto().getPreco())%></td>
            <td><%= NumberFormat.getCurrencyInstance().format(c.getProduto().getPreco() * c.getQuantidade())%></td>
            <td class="d-flex justify-content-end"><a href="<%= request.getContextPath()%>/CarrinhoRemoverItem?produtoId=<%= c.getProduto().getId()%>" role="button" class="btn btn-danger" ><i class="bi bi-trash"></i> Remover</a></td>
        </tr>
        <%
            }
        %>
    </tbody>
</table>
<%
    }
%>
<%@include file="rodape.jsp" %>