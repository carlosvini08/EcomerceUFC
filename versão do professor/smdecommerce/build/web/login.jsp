<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="cabecalho.jsp" %>
<h1 class="fs-3">Identificação do Usuário</h1>
<form action="<%= request.getContextPath() %>/Login" method="post" class="needs-validation" novalidate>
    <div class="form-floating mb-3">
        <input type="text" name="login" class="form-control" id="formControlLogin" placeholder="Login" required/>
        <label for="formControlLogin">Login</label>
        <div class="invalid-feedback">
            Entre com o login de usuário
        </div>
    </div>
    <div class="form-floating mb-3">
        <input type="password" name="senha" class="form-control" id="formControlSenha" placeholder="Senha" required/>
        <label for="formControlSenha">Senha</label>
        <div class="invalid-feedback">
            Entre com a senha de usuário
        </div>
    </div>
    <button class="btn btn-primary" type="submit">
        <i class="bi bi-key"></i> Entrar
    </button>
    <br/>
    <a href="<%= request.getContextPath() %>/novoCliente.jsp" role="button" class="btn btn-secondary mt-3"><i class="bi bi-person-plus"></i> Novo Cliente</a>
</form>
<%@include file="rodape.jsp" %>