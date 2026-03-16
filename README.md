# Atividade-JSF

Projeto de aplicação Java com Eclipse — Disciplina: Programação Web para Back-End.

## Estrutura do Repositório

```
Atividade1/          → Currículo Web (HTML5 + CSS3)
Atividade2/          → Formulário de Contato (JSF 2.3 + CSS)
CadastroUsuarios/    → Cadastro com ManagedBean + ArrayList (JSF 2.3)
```

## Tecnologias Utilizadas

- Java EE / JSF 2.3 (`javax.faces-2.3.0.jar`)
- HTML5 e CSS3
- Eclipse IDE
- WildFly 23.0 (servidor de aplicações)
- Git / GitHub

## Como Executar

1. Importe cada pasta como **Dynamic Web Project** no Eclipse
2. Adicione o arquivo `javax.faces-2.3.0.jar` na pasta `WEB-INF/lib`
3. Configure o servidor **WildFly 23.0** no Eclipse
4. Clique com botão direito no projeto → **Run As → Run on Server**
5. Acesse no navegador:
   - Atividade1: `http://localhost:8080/Atividade1/index.html`
   - Atividade2: `http://localhost:8080/Atividade2/faces/formulario.xhtml`
   - CadastroUsuarios: `http://localhost:8080/CadastroUsuarios/faces/cadastro.xhtml`

## Atividades

### Atividade 1 – Currículo Web
Currículo pessoal com HTML5 e CSS3, contendo seções de dados pessoais, formação, experiência profissional, cursos e trabalho voluntário. Foto alinhada à direita via Flexbox.

### Atividade 2 – Formulário de Contato (JSF)
Formulário de contato com os campos Nome, Sobrenome, Telefone, E-mail, Assunto e Mensagem, utilizando componentes JSF (`h:inputText`, `h:commandButton`) e estilização via `styleClass`.

### Atividade 3 – Cadastro de Usuários (ManagedBean)
Formulário JSF integrado a um ManagedBean (`@Named`, `@RequestScoped`) com ArrayList para exibir dinamicamente os nomes cadastrados na mesma página.

### Atividade 4 – Git e GitHub
Configuração do repositório remoto, upload do projeto, clone via Eclipse e primeiro commit/push pela IDE.
