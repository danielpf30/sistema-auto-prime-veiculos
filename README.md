[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/wFzJJ8EL)


#  Auto Prime - Sistema de Gestão de Concessionária (ERP)

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Swing](https://img.shields.io/badge/Java_Swing-GUI-blue?style=for-the-badge)
![Architecture](https://img.shields.io/badge/Architecture-MVC-green?style=for-the-badge)

> **Sistema Integrado de Gestão Empresarial (ERP)** desenvolvido para automação de processos de uma concessionária de veículos, abrangendo controle de estoque, gestão de RH e fluxo de vendas.

---

## Arquitetura do Sistema

O projeto foi construído seguindo rigorosamente o padrão arquitetural **MVC (Model-View-Controller)**, com uma camada adicional de **Service** para isolamento das Regras de Negócio. A estrutura visa o desacoplamento entre a interface gráfica e a lógica de dados, facilitando a manutenção e escalabilidade.

### Camadas da Aplicação

1. **View (Camada de Apresentação):**
    - Implementada com **Java Swing (AWT)**.
    - Responsável apenas pela renderização das telas e captura de eventos do usuário.
    - Não contém lógica de negócio.  
      *Ex: `MenuVeiculo.java`, `MenuVendas.java`.*

2. **Controller (Camada de Controle):**
    - Atua como intermediário. Recebe os dados da View (DTOs ou tipos primitivos), converte para Objetos de Domínio e delega para o Service.  
      *Ex: `VeiculoController.java`, `VendaController.java`.*

3. **Service (Camada de Regra de Negócio):**
    - O "Cérebro" do sistema. É onde ocorrem as validações críticas (ex: verificar duplicidade de placa, validar CPF, impedir venda de carro indisponível).
    - Garante a integridade dos dados antes de chegarem ao banco.  
      *Ex: `VeiculoService.java`, `FuncionarioService.java`.*

4. **Model (Camada de Domínio):**
    - Classes POJO (*Plain Old Java Objects*) que representam as entidades do negócio.
    - Utilização de **Encapsulamento** e **UUID** para identificação única.  
      *Ex: `Veiculo`, `Venda`, `Funcionario`.*

5. **DAO (Data Access Object - Persistência):**
    - Responsável pelas operações de CRUD (*Create, Read, Update, Delete*) e manipulação direta dos arquivos de dados.

---

## 💾 Persistência de Dados (Data Storage)

O sistema utiliza persistência local baseada em **Serialização de Objetos Java (`java.io.Serializable`)**.

* **Mecanismo:** Os objetos são convertidos em *streams* de bytes e armazenados em arquivos binários (`.bin`).
* **Integridade:** O sistema carrega os dados para a memória (HashMap/ArrayList) na inicialização e reescreve o arquivo binário a cada operação de `save/update`, garantindo que os dados não sejam perdidos ao fechar a aplicação.
* **Vantagem:** Não requer instalação de SGBDs externos (como MySQL/PostgreSQL), tornando a aplicação portátil (*Portable Application*).

---

##  Funcionalidades e Regras de Negócio

### 1. Módulo de Veículos
- [x] **Gestão de Frota:** CRUD completo de veículos.
- [x] **Controle de Disponibilidade:** Sistema de "Flag" (`isDisponivel`). Ao realizar uma venda, o status do veículo é alterado automaticamente, impedindo venda duplicada.
- [x] **Busca Inteligente:** Filtragem de veículos por placa e listagem segregada (Disponíveis vs. Vendidos).

### 2. Módulo de Vendas (PDV)
- [x] **Integração Total:** A venda só é efetivada se houver a validação tripla:
    1. Veículo existe e está **Disponível**.
    2. Cliente possui CPF cadastrado.
    3. Vendedor possui CPF cadastrado e ativo.
- [x] **Baixa Automática:** O registro da venda dispara um gatilho no `VeiculoService` que remove o item do estoque disponível.
- [x] **Histórico Financeiro:** Geração de relatórios com data, valor e responsáveis pela transação.

### 3. Módulo de Recursos Humanos (RH)
- [x] **Cálculo Salarial Dinâmico:** O sistema utiliza um mapa de cargos para definir salários base, permitindo atualizações de valores sem alterar o código dos funcionários cadastrados.
- [x] **Controle de Acesso (Login):** Implementação de autenticação simples. Ações críticas (Deletar/Editar) exigem credenciais de um funcionário válido.

---

##  Tecnologias e Ferramentas

* **Linguagem:** Java JDK 17+
* **Interface Gráfica:** Java Swing & AWT
* **IDE Recomendada:** IntelliJ IDEA / Eclipse
* **Controle de Versão:** Git & GitHub

---

##  Estrutura de Diretórios

```
src/
├── controller/       # Controladores (Pontes entre View e Service)
├── dao/              # Acesso a Dados (Leitura/Escrita de Arquivos)
├── model/            # Entidades (Veiculo, Cliente, Venda, etc.)
├── service/          # Regras de Negócio e Validações
├── view/             # Telas e Interface Gráfica (JFrames)
└── Main.java         # Ponto de Entrada da Aplicação
```
## ⚙️ Como Executar o Projeto

### Pré-requisitos
* Java Development Kit (JDK) 8 ou superior instalado.

### Passos

1. Clone o repositório:
   ```bash
   git clone [https://github.com/SEU-USUARIO/nome-do-repo.git](https://github.com/SEU-USUARIO/nome-do-repo.git)

2. Importe o projeto na sua IDE favorita.

3. Execute a classe `src/Main.java`.

> **Nota:** Na primeira execução, o sistema criará automaticamente a pasta de dados e os arquivos `.bin` necessários.

---

## Autores

* **Daniel Parnaiba** - *Backend & Arquitetura MVC*
* **Cristiano Carvalho** - *Frontend Swing & Documentaçao*
* **Fra° Ricardo Soares** - *Frontend & Testes*
* **Fra° Guilherme Florencio** - *Backend & Testes*

---

*Projeto desenvolvido para a disciplina de Programação Orientada a Objetos - **IFPB Cajazeiras**.*
