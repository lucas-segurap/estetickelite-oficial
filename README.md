# 🚘 ESTETICKELITE
### Sistema de Gerenciamento de Estética Automotiva

<p align="center">
  <strong>Organização, tecnologia e excelência no cuidado automotivo.</strong>
</p>

---

## 📌 Sobre o Projeto

O **EstetickElite** é um sistema web desenvolvido com o objetivo de informatizar e otimizar o gerenciamento de uma empresa de estética automotiva.

A aplicação foi projetada para centralizar informações de clientes, veículos, serviços e agendamentos em um único ambiente, facilitando o controle administrativo e a organização dos atendimentos.

O sistema possui uma interface intuitiva, uma área administrativa e funcionalidades voltadas tanto para os clientes quanto para os responsáveis pelo estabelecimento.

Este projeto faz parte do Trabalho de Conclusão de Curso (TCC) do curso Técnico em Desenvolvimento de Sistemas do SENAI Mairinque.

## 🎯 Objetivos

- Centralizar as informações dos clientes e seus veículos.
- Facilitar o gerenciamento dos agendamentos.
- Organizar os serviços oferecidos pela estética automotiva.
- Permitir o acompanhamento dos atendimentos.
- Disponibilizar uma área administrativa para gerenciamento do estabelecimento.
- Melhorar a organização e a eficiência dos processos internos.

## ⚙️ Funcionalidades

### 👤 Área do Cliente

- Cadastro de clientes.
- Login e autenticação.
- Cadastro e gerenciamento de veículos.
- Vinculação de veículos aos respectivos proprietários.
- Consulta dos serviços oferecidos.
- Realização de agendamentos.
- Seleção de veículos, serviços, datas e horários.
- Escolha da forma de pagamento.
- Consulta das informações relacionadas aos atendimentos.

### 🔐 Área Administrativa

- Acesso administrativo restrito.
- Gerenciamento de clientes.
- Gerenciamento de veículos.
- Gerenciamento de agendamentos.
- Acompanhamento dos atendimentos.
- Atualização do status dos agendamentos.
- Visualização de indicadores administrativos.
- Recebimento e consulta de mensagens enviadas pelo formulário de contato.

### 📅 Gerenciamento de Agendamentos

Os agendamentos são organizados por meio de informações como:

- Cliente responsável.
- Veículo selecionado.
- Serviço contratado.
- Data do atendimento.
- Horário escolhido.
- Forma de pagamento.
- Observações.
- Status do agendamento.

Os status utilizados no gerenciamento são:

- `AGENDADO`
- `EM_ANDAMENTO`
- `CONCLUIDO`
- `CANCELADO`

## 🛠️ Tecnologias Utilizadas

O desenvolvimento do EstetickElite utiliza tecnologias voltadas à construção de aplicações web, processamento de informações e armazenamento de dados.

### Back-End

- **Java 25** — Linguagem de programação utilizada na implementação da aplicação.
- **Spring Boot 4.1.1** — Framework utilizado na estruturação do sistema.
- **Spring Data JPA** — Responsável pela integração e persistência dos dados.
- **Hibernate** — Mapeamento objeto-relacional.
- **BCrypt** — Criptografia de senhas por meio de hash.

### Front-End

- **HTML5** — Estruturação das páginas.
- **CSS3** — Estilização e identidade visual.
- **JavaScript** — Interatividade e funcionalidades dinâmicas.
- **Bootstrap 5.3.8** — Componentes e recursos para construção de interfaces responsivas.
- **Thymeleaf** — Integração entre o Back-End e as páginas HTML.

### Banco de Dados

- **MySQL 8.0.46** — Sistema de gerenciamento de banco de dados relacional.
- **MySQL Workbench** — Ferramenta utilizada para administração e consulta do banco de dados.

### Ferramentas de Desenvolvimento

- IntelliJ IDEA
- Apache Maven
- Git
- GitHub

## 🏗️ Arquitetura do Sistema

O projeto utiliza uma organização baseada no padrão arquitetural **MVC (Model-View-Controller)**, complementada pela separação de responsabilidades entre os componentes da aplicação.

A estrutura permite organizar o código-fonte, facilitar a manutenção e melhorar a comunicação entre as diferentes camadas.

### Fluxo de funcionamento

```text
             USUÁRIO
                |
                v
          INTERFACE WEB
           HTML / CSS
            Thymeleaf
                |
                v
           CONTROLLER
                |
                v
             SERVICE
                |
                v
            REPOSITORY
                |
                v
              MYSQL
```

### Organização dos componentes

| Componente | Responsabilidade |
|---|---|
| Model | Representação das entidades e dos dados. |
| Controller | Recebimento e gerenciamento das requisições. |
| Service | Organização das regras de negócio. |
| Repository | Comunicação e persistência dos dados. |
| View | Apresentação das informações ao usuário. |

## 🗄️ Banco de Dados

O EstetickElite utiliza o MySQL para armazenar e organizar as informações necessárias ao funcionamento da aplicação.

O banco de dados utilizado pelo projeto possui o seguinte nome:

```sql
db_estetickelite
```

Entre as principais entidades estão:

- **Clientes:** armazenamento dos dados cadastrais e informações de acesso.
- **Veículos:** informações dos automóveis vinculados aos clientes.
- **Agendamentos:** registros dos atendimentos, datas, horários, serviços e respectivos status.
- **Mensagens de Contato:** armazenamento das mensagens enviadas pelos usuários.

Os relacionamentos entre as entidades contribuem para manter a integridade e a consistência das informações.

## 💻 Como Executar o Projeto

### 1. Pré-requisitos

Antes de executar a aplicação, é necessário possuir:

- Java JDK 25.
- MySQL Server 8.0 ou superior.
- IntelliJ IDEA ou outra IDE compatível com Java.
- Git.
- Maven.

### 2. Clonar o repositório

```bash
git clone https://github.com/SEU-USUARIO/estetickelite-oficial.git
```

### 3. Acessar a pasta do projeto

```bash
cd estetickelite-oficial
```

### 4. Criar o banco de dados

Acesse o MySQL Workbench e execute:

```sql
CREATE DATABASE db_estetickelite;
```

### 5. Configurar a conexão com o banco

No arquivo `application.properties`, configure as informações de conexão:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/db_estetickelite
spring.datasource.username=SEU_USUARIO
spring.datasource.password=SUA_SENHA

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

spring.thymeleaf.cache=false

server.port=80
```

**Importante:** substitua as credenciais pelos dados configurados no seu ambiente. Não publique senhas reais no GitHub.

### 6. Executar a aplicação

Pelo terminal, execute:

```bash
mvn spring-boot:run
```

Também é possível abrir o projeto no IntelliJ IDEA e executar a classe principal da aplicação.

### 7. Acessar o sistema

Após iniciar a aplicação, acesse pelo navegador:

```text
http://localhost
```

## 🎨 Identidade Visual

O EstetickElite possui uma identidade visual própria, desenvolvida com uma proposta moderna e elegante.

A interface utiliza uma combinação de cores que busca transmitir sofisticação e profissionalismo.

| Cor | Aplicação |
|---|---|
| Preto | Fundo principal |
| Cinza-escuro | Seções e componentes |
| Dourado | Destaques e elementos de identidade visual |
| Branco | Textos e informações |

A identidade visual é aplicada nas páginas públicas e nas funcionalidades administrativas.

## 🔒 Segurança

O sistema contempla mecanismos de proteção e controle de acesso, incluindo:

- Autenticação por login e senha.
- Armazenamento de senhas utilizando BCrypt.
- Separação entre acesso de clientes e administradores.
- Controle de acesso às funcionalidades administrativas.
- Relacionamento entre clientes e seus respectivos veículos.
- Validação das informações recebidas pelos formulários.

## 🚧 Limitações do Projeto

A versão atual possui um escopo definido para atender às necessidades principais de gerenciamento de uma estética automotiva.

Não fazem parte do escopo desta versão:

- Aplicativos móveis nativos para Android e iOS.
- Processamento real de pagamentos por cartão ou Pix.
- Integração automatizada com WhatsApp e redes sociais.
- Integração com sistemas ERP ou CRM.
- Notificações automáticas por e-mail ou SMS.
- Controle financeiro avançado.
- Controle automatizado de estoque.
- Emissão integrada de notas fiscais.

## 🚀 Possibilidades de Evolução

Como possibilidades de melhorias futuras, o projeto poderá receber:

- Aprimoramento do histórico de serviços dos veículos.
- Implementação de relatórios gerenciais.
- Recursos adicionais de acompanhamento dos atendimentos.
- Integração com serviços externos de comunicação.
- Melhorias na experiência de utilização.
- Novos recursos administrativos.

## 👨‍💻 Equipe de Desenvolvimento

Projeto desenvolvido por alunos do curso Técnico em Desenvolvimento de Sistemas do SENAI Mairinque.

| Integrante | Responsabilidade |
|---|---|
| Lucas Segura Pereira | Gerenciamento do projeto e desenvolvimento Back-End |
| David Lodigiani | Desenvolvimento Front-End e QA |
| Samantha Antonella Duarte Mendonça | Product Owner |
| Samuel Moysés dos Santos Gonçalves | DevOps e gerenciamento do GitHub |

## 🎓 Informações Acadêmicas

**Instituição:** SENAI Mairinque  
**Curso:** Técnico em Desenvolvimento de Sistemas  
**Turma:** Dev T2b  
**Disciplina:** Projetos de Software  
**Professor orientador:** Vanderlei Pereira de Moraes  
**Ano:** 2026

## 📄 Licença

Este projeto foi desenvolvido para fins acadêmicos, como parte do Trabalho de Conclusão de Curso do Técnico em Desenvolvimento de Sistemas.

---

<p align="center">
  <strong>ESTETICKELITE</strong>
  <br>
  Estética automotiva com qualidade e excelência.
  <br><br>
  Desenvolvido com dedicação pela equipe EstetickElite © 2026.
</p>
