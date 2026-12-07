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
