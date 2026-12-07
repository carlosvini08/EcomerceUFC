<%@page import="modelo.categoria.Categoria"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="../cabecalho.jsp" %>
<%    Usuario u = (Usuario) request.getAttribute("usuario");
%>
<h1 class="fs-3">Cadastro de Categoria</h1>
<form action="<%= request.getContextPath()%>/admin/ListarCategorias" method="post" class="needs-validation" novalidate>
    <div class="form-floating mb-3">
        <input type="text" name="descricao" class="form-control" id="formControlDescricao" placeholder="Descrição" />
        <label for="formControlDescricao">Descrição</label>
        <div class="invalid-feedback">
            Entre com a descrição da categoria
        </div>
    </div>
    <button class="btn btn-primary mb-3" type="submit">
        <i class="bi bi-search"></i> Consultar
    </button>
    <br/>
    <a href="<%= request.getContextPath()%>/admin/CategoriaForm" role="button" class="btn btn-primary"><i class="bi bi-plus-lg"></i> Nova Categoria</a><br/>
    <%
        List<Categoria> categorias = (List<Categoria>) request.getAttribute("categorias");
        if (categorias != null && categorias.size() > 0) {
    %>
    <table class="table table-striped mb-0 mt-2">
        <thead>
            <tr>
                <th scope="col">#</th>
                <th scope="col">Id</th>
                <th scope="col">Descrição</th>
                <th scope="col" class="text-end">Ações</th>
            </tr>
        </thead>
        <tbody>
            <% for (int i = 0; i < categorias.size(); i++) {%>
            <tr>
                <td><%= (i + 1)%></td>
                <td><%= categorias.get(i).getId()%></td>
                <td><%= categorias.get(i).getDescricao()%></td>
                <td class="text-end">
                    <a href="<%= request.getContextPath()%>/admin/CategoriaForm?id=<%=categorias.get(i).getId()%>" class="btn btn-secondary"><i class="bi bi-pencil-square"></i> Atualizar</a>
                    <a href="<%= request.getContextPath()%>/admin/ExcluirCategoria?id=<%=categorias.get(i).getId()%>" class="btn btn-danger"><i class="bi bi-trash"></i> Excluir</a>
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