<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="cabecalho.jsp" %>
<h1 class="fs-3">Cadastro de Novo Cliente</h1>
<form action="<%= request.getContextPath()%>/InserirCliente" method="post" class="needs-validation" novalidate>
    <div class="form-floating mb-3">
        <input type="text" name="nome" class="form-control" id="formControlNomea" placeholder="Nome" required/>
        <label for="formControlNome">Nome</label>
        <div class="invalid-feedback">
            Entre com o nome do usuário
        </div>
    </div>
    <div class="form-floating mb-3">
        <input type="text" name="endereco" class="form-control" id="formControlEndereco" placeholder="Endereço" required/>
        <label for="formControlEndereco">Endereço</label>
        <div class="invalid-feedback">
            Entre com o endereço do usuário
        </div>
    </div>
    <div class="form-floating mb-3">
        <input type="text" name="email" class="form-control" id="formControlEmail" placeholder="E-mail" required/>
        <label for="formControlEmail">E-mail</label>
        <div class="invalid-feedback">
            Entre com o e-mail do usuário
        </div>
    </div>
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
        <i class="bi bi-floppy"></i> Inserir
    </button>
    <br/>
    <a href="<%= request.getContextPath()%>/index.jsp" role="button" class="btn btn-secondary mt-3"><i class="bi bi-cart3"></i> Página Principal</a>
</form>
<%@include file="rodape.jsp" %>