<%@page import="modelo.produto.Produto"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="../cabecalho.jsp" %>
<%    Usuario u = (Usuario) request.getAttribute("usuario");
%>
<h1 class="fs-3">Cadastro de Produto</h1>
<form action="<%= request.getContextPath()%>/admin/ListarProdutos" method="post" class="needs-validation" novalidate>
    <div class="form-floating mb-3">
        <input type="text" name="descricao" class="form-control" id="formControlDescricao" placeholder="Descrição" />
        <label for="formControlDescricao">Descrição</label>
        <div class="invalid-feedback">
            Entre com a descrição do produto
        </div>
    </div>
    <button class="btn btn-primary mb-3" type="submit">
        <i class="bi bi-search"></i> Consultar
    </button>
    <br/>
    <a href="<%= request.getContextPath()%>/admin/ProdutoForm" role="button" class="btn btn-primary"><i class="bi bi-plus-lg"></i> Novo Produto</a><br/>
    <%
        List<Produto> produtos = (List<Produto>) request.getAttribute("produtos");
        if (produtos != null && produtos.size() > 0) {
    %>
    <table class="table table-striped mb-0 mt-2">
        <thead>
            <tr>
                <th scope="col">#</th>
                <th scope="col">Id</th>
                <th scope="col">Descrição</th>
                <th scope="col">Preço</th>
                <th scope="col">Quantidade</th>
                <th scope="col">Foto</th>
                <th scope="col">Categoria</th>
                <th scope="col" class="text-end">Ações</th>
            </tr>
        </thead>
        <tbody>
            <% for (int i = 0; i < produtos.size(); i++) {%>
            <tr>
                <td><%= (i + 1)%></td>
                <td><%= produtos.get(i).getId()%></td>
                <td><%= produtos.get(i).getDescricao()%></td>
                <td><%= produtos.get(i).getPreco()%></td>
                <td><%= produtos.get(i).getQuantidade()%></td>
                <td>
                    <% 
                       if (produtos.get(i).getFoto() == null || produtos.get(i).getFoto().trim().isEmpty()) { %>
                       &nbsp;
                    <% } else { %>
                    <img src="<%= request.getContextPath()%>/MostrarFotoProduto?id=<%= produtos.get(i).getId() %>" width="50" height="50" />
                    <%
                       } 
                    %>
                </td>
                <td><%= produtos.get(i).getCategoria().getDescricao() %></td>
                <td class="text-end">
                    <a href="<%= request.getContextPath()%>/admin/ProdutoForm?id=<%=produtos.get(i).getId()%>" class="btn btn-secondary"><i class="bi bi-pencil-square"></i> Atualizar</a>
                    <a href="<%= request.getContextPath()%>/admin/ExcluirProduto?id=<%=produtos.get(i).getId()%>" class="btn btn-danger"><i class="bi bi-trash"></i> Excluir</a>
                </td>
            </tr>
            <% } %>
        </tbody>
    </table>
    <%
        }
    %>
    <a href="<%= request.getContextPath()%>/secure/principal.jsp" role="button" class="btn btn-secondary mt-3"><i class="bi bi-cart3"></i> Página Principal</a>
</form>
<%@include file="../rodape.jsp" %>