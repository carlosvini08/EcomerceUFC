<%@page import="modelo.categoria.Categoria"%>
<%@page import="modelo.produto.Produto"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="../cabecalho.jsp" %>
<%    Usuario u = (Usuario) request.getAttribute("usuario");
    Produto p = (Produto) request.getAttribute("produto");
    List<Categoria> categorias = (List<Categoria>) request.getAttribute("categorias");
%>
<h1 class="fs-3">Cadastro de Produto</h1>
<form action="<%= request.getContextPath()%>/admin/SalvarProduto" method="post" enctype="multipart/form-data" class="needs-validation" novalidate>
    <input type="hidden" name="id" value="<%= p != null ? p.getId() : ""%>" />
    <div class="form-floating mb-3">
        <input type="text" name="descricao" class="form-control" id="formControlDescricao" placeholder="Descrição" value="<%= p != null ? p.getDescricao() : ""%>" required/>
        <label for="formControlDescricao">Descrição</label>
        <div class="invalid-feedback">
            Entre com a descrição do produto
        </div>
    </div>
    <div class="form-floating mb-3">
        <input type="text" name="preco" class="form-control" id="formControlPreco" placeholder="Preço" value="<%= p != null ? p.getPreco() : ""%>" required/>
        <label for="formControlPreco">Preço</label>
        <div class="invalid-feedback">
            Entre com o preço do produto
        </div>
    </div>
    <div class="form-floating mb-3">
        <input type="text" name="quantidade" class="form-control" id="formControlQuantidade" placeholder="Quantidade" value="<%= p != null ? p.getQuantidade() : ""%>" required/>
        <label for="formControlQuantidade">Quantidade</label>
        <div class="invalid-feedback">
            Entre com a quantidade do produto
        </div>
    </div>
    <div class="form-floating mb-3">
        <input type="file" name="foto" class="form-control" id="formControlFoto" placeholder="Foto" />
        <label for="formControlFoto">Foto</label>
    </div>    
    <div class="form-floating mb-3">
        <select name="categoriaId" class="form-control" id="formControlCategoria" required>
            <option value="">Selecione...</option>
            <%
                for (Categoria c : categorias) {
                    String selected = "";
                    if (p != null && p.getCategoria() != null && c.getId() == p.getCategoria().getId()) {
                        selected = " selected";
                    }
            %>
            <option value="<%= c.getId() %>"<%= selected %>><%= c.getDescricao() %></option>
            <% } %>
        </select>
        <label for="formControlCategoriaId">Categoria</label>
        <div class="invalid-feedback">
            Entre com a categoria do produto
        </div>
    </div>
    <button class="btn btn-primary" type="submit">
        <i class="bi bi-floppy"></i> Salvar
    </button>
    <br/>
    <%
        List<Produto> produtos = (List<Produto>) request.getAttribute("produtos");
        if (produtos != null && produtos.size() > 0) {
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
            <% for (int i = 0; i < produtos.size(); i++) {%>
            <tr>
                <td><%= (i + 1)%></td>
                <td><%= produtos.get(i).getId()%></td>
                <td><%= produtos.get(i).getDescricao()%></td>
                <td>
                    <a href="<%= request.getContextPath()%>/admin/ProdutoForm?id=<%= produtos.get(i).getId()%>" class="btn btn-secondary">Atualizar1</a>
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