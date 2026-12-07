# Wheeler, Rawson & Co. — E-commerce (Programação para Web I)

E-commerce inspirado no catálogo de Red Dead Redemption, feito com **Java (Servlets + JSP)**, **PostgreSQL** e **HTML/CSS/JavaScript**.

## Estrutura (MVC)

```
src/main/java/
  modelo/                 -> camada MODEL
    ConexaoBD.java          configuração única de acesso ao banco
    usuario/  Usuario, UsuarioDAO
    categoria/ Categoria, CategoriaDAO
    produto/  Produto, ProdutoDAO
    venda/    Venda, VendaProduto, VendaDAO
    carrinho/ CarrinhoItem, CarrinhoCookie (carrinho em cookie/JSON)
  controle/               -> camada CONTROLLER (servlets)
    acesso/    LoginServlet, LogoutServlet
    inicio/    InicioServlet (catálogo da página inicial)
    usuario/   InserirCliente, UsuarioForm, AtualizarUsuario, RemoverUsuario, ValidacaoUsuario
    produto/   ListarProdutos, ProdutoForm, ListarProdutoForm, SalvarProduto, ExcluirProduto, MostrarFotoProduto
    categoria/ ListarCategorias, CategoriaForm, ListarCategoriaForm, SalvarCategoria, ExcluirCategoria
    carrinho/  CarrinhoAdicionarItem, CarrinhoAlterarQuantidade, CarrinhoRemoverItem
    venda/     EfetivarCompra, MinhasCompras, ListarCompras, ExcluirCompra
    relatorio/ RelatorioProdutosFaltantes, RelatorioVendas (PDF)
  filtro/                 -> SegurancaFilter (/secure/*), AdministradorFilter (/admin/*)
  util/                   -> Html.java (escape/formatação) e RelatorioPdf.java (PDF)
src/main/webapp/          -> camada VIEW
  index.jsp  login.jsp  novoCliente.jsp  carrinho.jsp
  admin/    listarProduto.jsp  formProduto.jsp  listarCategoria.jsp  formCategoria.jsp  listarCompras.jsp
  secure/   principal.jsp  alterarUsuario.jsp  minhasCompras.jsp   (exigem sessão)
  cabecalho.jsp  rodape.jsp  css/estilo.css  js/validacao.js  js/catalogo.js
  WEB-INF/web.xml         -> mapeamento de servlets e filtros
sql/banco.sql             -> criação das tabelas + dados iniciais
integrantes.txt           -> nomes e matrículas da equipe
```

## O que a 3ª entrega cobre

| Requisito | Onde |
|---|---|
| **1.** Atualização da 2ª entrega | Tudo da entrega anterior continua funcionando: cadastro de cliente, login/logout, sessão, filtros de segurança |
| **2.** Interface exclusiva do administrador | Protegida por `filtro/AdministradorFilter` (bloqueia `/admin/*` para quem não está logado como administrador) |
| **2.1.** CRUD de **produtos** | `/admin/ListarProdutos` (consulta) · `/admin/ProdutoForm` + `/admin/SalvarProduto` (inserção/alteração) · `/admin/ExcluirProduto` (remoção). Inclui **upload de foto** do produto (opcional, com opção de remover a foto atual) |
| **2.2.** CRUD de **categorias** | `/admin/ListarCategorias` (consulta) · `/admin/CategoriaForm` + `/admin/SalvarCategoria` (inserção/alteração) · `/admin/ExcluirCategoria` (remoção — bloqueada se houver produtos vinculados) |
| **2.3.** Alteração dos dados pessoais e exclusão do próprio cadastro | `/secure/UsuarioForm` → `/secure/AtualizarUsuario` e `/secure/RemoverUsuario` (botão "Excluir Meu Cadastro" em `principal.jsp`, com confirmação) |
| **3.1.** Página inicial com os produtos em estoque, descrição e preço | `index.jsp` + `controle/inicio/InicioServlet` (lista apenas produtos com `quantidade > 0` agrupados por categoria, com destaque para a descrição e o preço) |
| **3.1.1.** Dados recuperados do banco | `ProdutoDAO.listarEmEstoque()` e `CategoriaDAO.listar()` (consultas ao PostgreSQL) |

## O que a 4ª entrega acrescenta

| Requisito | Onde |
|---|---|
| **Carrinho de compras** | `/CarrinhoAdicionarItem` (adicionar) · `/CarrinhoAlterarQuantidade` (atualizar) · `/CarrinhoRemoverItem` (remover) — guardado num cookie (JSON/Gson), por isso sobrevive ao login |
| **Página inicial com "Encomendar"** | `index.jsp` envia o produto ao carrinho por um formulário |
| **Página do carrinho** | `carrinho.jsp` (alterar quantidade, remover itens, total e finalizar) |
| **Efetivação da compra** | `/secure/EfetivarCompra` (exige sessão válida; relê os preços do banco e baixa o estoque de forma atômica) |
| **Cliente: minhas compras** | `/secure/MinhasCompras` → `secure/minhasCompras.jsp` |
| **Administrador: compras de todos** | `/admin/ListarCompras` → `admin/listarCompras.jsp` (visualizar e excluir) |
| **Relatórios gerenciais (PDF)** | `/admin/RelatorioProdutosFaltantes` e `/admin/RelatorioVendas` |

### Bibliotecas adicionadas

Para a 4ª entrega foram adicionadas duas dependências, ambas já usadas no código de referência do professor:

- **Gson** (`com.google.code.gson:gson`) — serializa a lista de itens do carrinho em JSON para guardar no cookie. Sem ele seria preciso escrever uma serialização manual (propensa a erros) ou guardar o carrinho na sessão (que se perde ao logar, pois o `LoginServlet` invalida a sessão anônima).
- **Apache PDFBox** (`org.apache.pdfbox:pdfbox`) — gera os relatórios gerenciais em PDF, no mesmo formato do exemplo do professor.

O painel do administrador fica em **`/secure/principal.jsp`** (seção "Gabinete do Xerife"), com atalhos para Produtos, Categorias, Compras e Relatórios.

### Upload de imagens

As fotos enviadas no cadastro de produtos **não ficam no banco**: a coluna `produto.foto` guarda apenas o nome do arquivo, e a imagem em si é gravada na pasta

```
%USERPROFILE%\uploads_ecommerce      (Windows)
~/uploads_ecommerce                  (Linux/macOS)
```

do usuário que executa o servidor. Isso mantém as imagens mesmo após um `mvn clean`. O `MostrarFotoProduto` serve as imagens a partir dessa pasta.

## Como rodar

Pré-requisitos: **JDK 21+** e **PostgreSQL**. Não precisa instalar Maven (o projeto usa o Maven Wrapper `mvnw.cmd`).

1. **Criar o banco** (apaga e recria o banco `wheelerrawson`):

   ```bash
   psql -U postgres -f sql/banco.sql
   ```

2. **Subir o servidor** — no VS Code: `Ctrl+Shift+B` (tarefa *Rodar servidor (Jetty)*), que pede a senha do `postgres`. Ou no terminal (PowerShell):

   ```powershell
   $env:DB_SENHA = "sua_senha_do_postgres"; ./mvnw.cmd jetty:run
   ```

3. Abrir **http://localhost:8080**

Variáveis de conexão (opcionais): `DB_URL` (padrão `jdbc:postgresql://localhost:5432/wheelerrawson`), `DB_USUARIO` (padrão `postgres`), `DB_SENHA` (padrão `postgres`).

Para entregar/rodar em Tomcat 10.1+: `./mvnw.cmd clean package` gera `target/wheelerrawson.war`.

### Usuário administrador de teste

Criado pelo `sql/banco.sql` (o enunciado permite cadastrar o administrador direto no banco):
login `admin`, senha `admin123`.
