<%@page import="modelo.usuario.Usuario"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
    response.setHeader("Pragma", "no-cache");
    response.setDateHeader("Expires", 0);
    Usuario usuario = (Usuario) session.getAttribute("usuario");
    String paginaAtual = request.getServletPath().substring(request.getServletPath().lastIndexOf("/") + 1);
%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>SMD e-commerce</title>
        <meta charset="utf-8">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <meta http-equiv="Cache-Control" content="no-cache, no-store, must-revalidate">
        <meta http-equiv="Pragma" content="no-cache">
        <meta http-equiv="Expires" content="0">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.6/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-4Q6Gf2aSP4eDXB8Miphtr37CMZZQ5oXLH2yaXMJ2w8e2ZtHTl7GptT4jmndRuHDT" crossorigin="anonymous">
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.13.1/font/bootstrap-icons.min.css">
        <link rel="stylesheet" href="<%= request.getContextPath()%>/css/principal.css">
        <link rel="icon" type="image/svg+xml" href="<%= request.getContextPath()%>/icones/cart3.svg">
        <link rel="alternate icon" href="<%= request.getContextPath()%>/icons/cart3.ico">
    </head>
    <body>
        <header>
            <nav class="navbar navbar-expand-lg bg-secondary p-2 bg-opacity-25" data-bs-theme="light">
                <div class="container">
                    <%
                        if (usuario != null) {
                    %>
                    <a class="navbar-brand" href="<%= request.getContextPath()%>/secure/principal.jsp"><i class="bi bi-cart3"></i> SMD e-commerce</a>
                    <% } else {%>
                    <a class="navbar-brand" href="<%= request.getContextPath()%>/Inicio"><i class="bi bi-cart3"></i> SMD e-commerce</a>
                    <% } %>
                    <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarSupportedContent" aria-controls="navbarSupportedContent" aria-expanded="false" aria-label="Toggle navigation">
                        <span class="navbar-toggler-icon"></span>
                    </button>
                    <div class="collapse navbar-collapse" id="navbarSupportedContent">
                        <ul class="navbar-nav me-auto mb-2 mb-lg-0">
                            <%
                                if (usuario != null) {
                            %>
                            <li class="nav-item">
                                <a class="nav-link<%= (paginaAtual.equals("principal.jsp") ? " active" : "")%>" aria-current="page" href="<%= request.getContextPath()%>/secure/principal.jsp"><i class="bi bi-house"></i> Início</a>
                            </li>
                            <li class="nav-item">
                                <a class="nav-link" href="<%= request.getContextPath()%>/secure/UsuarioForm?id=<%= usuario.getId()%>"><i class="bi bi-person-circle"></i> Alterar Dados Pessoais</a>
                            </li>
                            <li class="nav-item">
                                <a class="nav-link" href="<%= request.getContextPath()%>/secure/RemoverUsuario?id=<%= usuario.getId()%>"><i class="bi bi-trash"></i> Remover Conta</a>
                            </li>
                            <% } else {%>
                            <li class="nav-item">
                                <a class="nav-link<%= (paginaAtual.equals("index.jsp") ? " active" : "")%>" aria-current="page" href="<%= request.getContextPath()%>/Inicio"><i class="bi bi-house"></i> Início</a>
                            </li>
                            <li class="nav-item">
                                <a class="nav-link" href="<%= request.getContextPath()%>/login.jsp"><i class="bi bi-key"></i> Entrar</a>
                            </li>                            
                            <% } %>
                            <% if (usuario != null && usuario.getAdministrador()) {%>
                            <li class="nav-item dropdown">
                                <a class="nav-link dropdown-toggle" href="#" role="button" data-bs-toggle="dropdown" aria-expanded="false">
                                    <i class="bi bi-clipboard-data"></i> Cadastros
                                </a>
                                <ul class="dropdown-menu">
                                    <li><a class="dropdown-item" href="<%= request.getContextPath()%>/admin/ListarCategoriaForm"><i class="bi bi-grid"></i> Categorias</a></li>
                                    <li><a class="dropdown-item" href="<%= request.getContextPath()%>/admin/ListarProdutoForm"><i class="bi bi-box-seam"></i> Produtos</a></li>
                                </ul>
                            </li>
                            <li class="nav-item dropdown">
                                <a class="nav-link dropdown-toggle" href="#" role="button" data-bs-toggle="dropdown" aria-expanded="false">
                                    <i class="bi bi-file-earmark-pdf"></i> Relatórios
                                </a>
                                <ul class="dropdown-menu">
                                    <li><a class="dropdown-item" href="<%= request.getContextPath()%>/admin/RelatorioProdutosFaltantes"><i class="bi bi-file-earmark-pdf"></i> Produtos Faltantes</a></li>
                                </ul>
                            </li>
                            <% }%>
                            <li class="nav-item">
                                <a class="nav-link" href="<%= request.getContextPath()%>/Logout"><i class="bi bi-door-open"></i> Sair</a>
                            </li>                            
                        </ul>
                    </div>
                </div>
            </nav>
        </header>
        <main role="main" class="container py-3 text-start">
            <%
                String mensagem = (String) request.getAttribute("mensagem");
                if (mensagem == null) {
                    mensagem = (String) session.getAttribute("mensagem");
                }
                session.removeAttribute("mensagem");
                if (mensagem != null && mensagem.trim().length() > 0) {
            %>
            <div class="alert alert-info alert-dismissible fade show mb-1" role="alert">
                <strong><%= mensagem%></strong>
                <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
            </div>
            <%
                }
            %>
