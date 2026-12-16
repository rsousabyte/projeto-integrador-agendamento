# 🚚 Sistema de Agendamento de Descarregamento para Centro de Distribuição

> Projeto Integrador — Análise e Desenvolvimento de Sistemas · Fatec Carapicuíba

Sistema em Java, executado pelo terminal, que organiza o agendamento de descarregamento de veículos em um Centro de Distribuição (CD), conectando **fornecedores**, **time de planejamento** e **time de operação** em um único fluxo.

---

## 📑 Sumário

- [Sobre o projeto](#-sobre-o-projeto)
- [O problema](#-o-problema)
- [A solução](#-a-solução)
- [Funcionalidades](#-funcionalidades)
- [Perfis de usuário](#-perfis-de-usuário)
- [Telas do sistema](#-telas-do-sistema)
- [Requisitos do sistema](#-requisitos-do-sistema)
- [Tecnologias](#-tecnologias)
- [Estrutura do projeto](#-estrutura-do-projeto)
- [Como executar](#-como-executar)
- [Como usar](#-como-usar)
- [Armazenamento de dados](#-armazenamento-de-dados)
- [Roadmap](#-roadmap)
- [Autores](#-autores)

---

## 📌 Sobre o projeto

Este projeto foi desenvolvido como **Projeto Integrador (PI)** do curso de Análise e Desenvolvimento de Sistemas da **Fatec Carapicuíba**. Ele nasceu de uma entrevista com um gerente de operações regional de transporte, que descreveu como o recebimento de cargas em um CD é controlado hoje.

Cenário real levantado na entrevista:

| Item | Situação atual |
|---|---|
| Docas | 6 |
| Equipes | 1 por doca |
| Turnos | 3 (06h–14h, 14h–22h, 22h–06h) |
| Recebimento simultâneo | 3 veículos no mesmo horário |
| Ferramenta de controle | Planilha Excel |
| Erro mais comum | Agendar uma demanda maior que a capacidade real |

## ⚠️ O problema

1. **Agendamento desconectado da capacidade real** do CD (docas, equipes e turnos).
2. **Tipo de carga ignorado**: cada carga leva um tempo diferente para ser descarregada.
3. **Ferramenta inadequada**: planilhas não oferecem visibilidade em tempo real nem integração entre as áreas.

## 💡 A solução

Um sistema único em que o fornecedor solicita o agendamento, o planejamento confirma e acompanha os caminhões, e a operação registra chegadas, saídas e equipes disponíveis. Todas as áreas enxergam a mesma informação, o que reduz agendamentos acima da capacidade.

## ✨ Funcionalidades

- 🔐 **Cadastro e login** com validação de nome (sem símbolos) e **senha forte** (mínimo de 8 caracteres, com letras, números e símbolos), incluindo confirmação de senha
- 👥 **Quatro perfis de acesso**, cada um com seu próprio menu
- 📅 **Solicitação de agendamento** pelo fornecedor, com quantidade de produtos, tipos de produtos e **uma placa para cada caminhão**
- ✅ **Confirmação de agendamentos** pelo time de planejamento
- 🚛 **Status do caminhão** (`A caminho`, `Atrasado`, `Não iniciou trajeto`) — RF009
- 🕒 **Registro e exibição de chegada e saída por caminhão (por placa)** — RF010
- 🧑‍🔧 **Registro da equipe disponível**: número de equipes, integrantes e doca designada, com tela de exibição para o planejamento — RF011
- 💾 **Persistência em arquivos de texto**: os dados continuam salvos após fechar o programa
- 🔁 **Sistema contínuo**: ao terminar, o usuário volta à tela inicial (login/cadastro) sem reiniciar o programa

## 👤 Perfis de usuário

| Perfil | O que faz |
|---|---|
| **Fornecedor** | Solicita o agendamento de entrega, informando quantidade e tipos de produtos e as placas dos caminhões |
| **Time de Planejamento** | Visualiza os registros dos fornecedores e do time de operação, confirma agendamentos e altera o status dos caminhões |
| **Time de Operação** | Registra chegada e saída dos caminhões e a equipe disponível por doca |
| **Administrador** | Perfil de gestão do sistema |

## 📸 Telas do sistema

Todas as telas abaixo foram capturadas com dados de teste.

### 1. Cadastro de usuário

O cadastro pede nome, e-mail e senha. Se a senha for fraca, o sistema pede outra (mínimo de 8 caracteres, com letras, números e símbolos). Depois pede a repetição da senha, o tipo de usuário e uma confirmação final.

<img src="imagens/tela-cadastro.png" alt="Tela de cadastro de usuário" width="600">

### 2. Login

Quem já tem cadastro informa e-mail e senha e confirma o e-mail digitado antes de entrar.

<img src="imagens/login.png" alt="Tela de login" width="600">

### 3. Perfil Fornecedor

**Cadastro de carga:** o fornecedor informa a quantidade de produtos, os tipos de produto e a quantidade de caminhões (de 1 a 3, o máximo que o CD recebe por horário). Cada caminhão tem a placa validada nos formatos `ABC1D23` ou `ABC1234`.

Em seguida, ele escolhe o dia do descarregamento.

<img src="imagens/fornecedor.png" alt="Fornecedor: cadastro de carga e escolha do dia" width="600">

**Escolha do horário e resumo:** os horários são separados por turno e mostram quantas vagas ainda estão livres. No final, o sistema exibe um resumo e pede a confirmação do agendamento.

<img src="imagens/fornecedor2.png" alt="Fornecedor: escolha do horário e resumo do agendamento" width="500">

### 4. Perfil Time de Operação

O time de operação registra o número de equipes (de 1 a 20), os integrantes de cada equipe e a doca designada para ela.

<img src="imagens/cadastro.png" alt="Time de Operação: registro de equipes" width="500">

### 5. Perfil Time de Planejamento

O time de planejamento visualiza os registros dos fornecedores, o registro das equipes do time de operação e os horários de chegada e saída.

<img src="imagens/time-planejamento.png" alt="Time de Planejamento: visualização dos registros" width="500">

---

## 📋 Requisitos do sistema

### Requisitos funcionais

- Agendamento de entrega
- Tabulação da quantidade de produtos
- Tabulação do horário de chegada e saída
- Registro de fornecedora
- Registro de manutenção dos caminhões
- Atualização de status do caminhão (RF009)
- Registro e exibição de chegada e saída (RF010)
- Registro da equipe disponível (RF011)

### Requisitos não funcionais

- Taxa de uso de cada doca
- Taxa de envio por fornecedora

## 🛠 Tecnologias

| Tecnologia | Uso |
|---|---|
| **Java 21** | Linguagem principal |
| **Terminal (CLI)** | Interface com o usuário |
| **Arquivos `.txt`** | Armazenamento dos dados |
| **Git e GitHub** | Controle de versão |
| **VS Code** | Ambiente de desenvolvimento |

## 🗂 Estrutura do projeto

```
Projeto-Integrador/
├── src/
│   ├── Main.java                 # Ponto de entrada e menu principal
│   ├── Cadastro/
│   │   ├── Cadastro.java         # Cadastro de novos usuários
│   │   ├── Login.java            # Autenticação por e-mail e senha
│   │   ├── Senhaforte.java       # Validação da força da senha
│   │   └── Dados.java            # Listas em memória + leitura/gravação dos arquivos
│   └── Usuarios/
│       ├── Administrador.java
│       ├── Fornecedor.java
│       ├── TimeOperacao.java
│       └── TimePlanejamento.java
├── bin/                          # Arquivos compilados (.class)
├── lib/
├── usuarios.txt                  # Gerado ao usar o sistema
├── agendamentos.txt              # Gerado ao usar o sistema
├── chegadas_saidas.txt           # Gerado ao usar o sistema
└── operacao.txt                  # Gerado ao usar o sistema
```

## 🚀 Como executar

### Pré-requisitos

- [JDK 21](https://adoptium.net/) instalado
- Git (opcional, para clonar o repositório)

Confira sua versão do Java:

```bash
java -version
```

### Passo a passo

**1. Clone o repositório**

```bash
git clone https://github.com/rsousabyte/projeto-integrador-agendamento.git
cd projeto-integrador-agendamento
```

**2. Compile o projeto**

```bash
javac -d bin src/Main.java src/Cadastro/*.java src/Usuarios/*.java
```

**3. Execute**

```bash
java -cp bin Main
```

> 💡 Execute sempre a partir da **pasta raiz** do projeto, assim os arquivos `.txt` são criados e lidos no lugar certo.

### Erro comum

Se aparecer `class file has wrong version 70.0, should be 65.0`, o código foi compilado com uma versão de Java mais nova (26) que a usada para executar (21). Confirme que `javac -version` e `java -version` mostram o **mesmo JDK 21** e recompile.

## 🖥 Como usar

1. Ao iniciar, o sistema pergunta se você **já tem cadastro**.
2. **Não** → faça o cadastro (nome, e-mail, senha forte e confirmação de senha).
3. **Sim** → faça o login com e-mail e senha.
4. Após o login, escolha o seu **tipo de usuário** e acesse o menu do perfil.
5. Ao sair, você volta à tela inicial e outro usuário pode entrar.

## 💾 Armazenamento de dados

Os dados são mantidos em listas (`ArrayList`) enquanto o programa roda e gravados em arquivos de texto para não se perderem.

| Arquivo | Conteúdo |
|---|---|
| `usuarios.txt` | Usuários cadastrados (`nome;email;senha;tipo`) |
| `agendamentos.txt` | Agendamentos solicitados pelos fornecedores |
| `chegadas_saidas.txt` | Horários de chegada e saída por placa |
| `operacao.txt` | Equipes disponíveis e docas designadas |

> ⚠️ **Aviso:** por ser um protótipo acadêmico, as senhas são gravadas em texto simples. Em um sistema real, use criptografia (hash) e um banco de dados.

## 🗺 Roadmap

- [x] Cadastro com validação de senha forte
- [x] Login e controle por perfil
- [x] Perfil Fornecedor
- [x] Perfil Time de Operação
- [x] Perfil Time de Planejamento
- [x] Persistência em arquivos de texto
- [ ] Validação do agendamento contra a capacidade real das docas e turnos
- [ ] Cálculo do tempo de descarregamento por tipo de carga
- [ ] Indicadores: taxa de uso por doca e taxa de envio por fornecedora
- [ ] Migração para banco de dados
- [ ] Interface gráfica ou web

## 👥 Autores

| Nome | Responsabilidade |
|---|---|
| **[Seu nome]** ([@rsousabyte](https://github.com/rsousabyte)) | Backend |

**Instituição:** Fatec Carapicuíba — Análise e Desenvolvimento de Sistemas

---

<p align="center">Feito como Projeto Integrador · Fatec Carapicuíba · 2026</p>
