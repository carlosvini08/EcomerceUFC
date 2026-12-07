<%@page import="modelo.categoria.Categoria"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="../cabecalho.jsp" %>
<%    Usuario u = (Usuario) request.getAttribute("usuario");
       Categoria c = (Categoria) request.getAttribute("categoria");
%>
<h1 class="fs-3">Cadastro de Categoria</h1>
<form action="<%= request.getContextPath()%>/admin/SalvarCategoria" method="post" class="needs-validation" novalidate>
    <input type="hidden" name="id" value="<%= c != null ? c.getId() : "" %>" />
    <div class="form-floating mb-3">
        <input type="text" name="descricao" class="form-control" id="formControlDescricao" placeholder="Descrição" value="<%= c != null ? c.getDescricao(): "" %>" required/>
        <label for="formControlDescricao">Descrição</label>
        <div class="invalid-feedback">
            Entre com a descrição da categoria
        </div>
    </div>
    <button class="btn btn-primary" type="submit">
        <i class="bi bi-floppy"></i> Salvar
    </button>
    <br/>
    <%
        List<Categoria> categorias = (List<Categoria>) request.getAttribute("categorias");
        if (categorias != null && categorias.size() > 0) {
    %>
    <table class="table table-striped">
        <thead>
            <tr>
                <th scope="col">#</th>
                <th scope="col">Id</th>
                <th scope="col">Descrição</th>
                <th scope="col">Ações</th>
            </tr>
        </thead>
        <tbody>
        <% for (int i = 0; i < categorias.size(); i++) { %>
        <tr>
            <td><%= (i + 1) %></td>
            <td><%= categorias.get(i).getId() %></td>
            <td><%= categorias.get(i).getDescricao()%></td>
            <td>
                <a href="<%= request.getContextPath()%>/admin/CategoriaForm?id=<%= categorias.get(i).getId() %>" class="btn btn-secondary">Atualizar1</a>
                <button type="button" class="btn btn-danger">Remover</button>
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