# 🎣 Sistema de Pescaria (Fishery Management System)

Uma aplicação robusta desenvolvida em **Java** utilizando os conceitos de **Programação Orientada a Objetos (POO)**. O projeto simula o gerenciamento de uma atividade de pescaria, controlando desde o cadastro de pescadores até o registro de peixes capturados e equipamentos utilizados.

---

## 💻 Sobre o Projeto

Este sistema foi desenvolvido como um projeto acadêmico para consolidar os pilares da Programação Orientada a Objetos. A aplicação gerencia as regras de negócio de um clube ou campeonato de pesca, permitindo o controle de licenças, pesagens e inventário.

### 🎯 Principais Funcionalidades
* **Cadastro de Pescadores:** Registro de dados pessoais e controle de licença de pesca ativa.
* **Registro de Capturas:** Registro detalhado dos peixes fisgados (espécie, peso, tamanho e horário).
* **Controle de Equipamentos:** Inventário de varas, molinetes e iscas utilizadas.
* **Relatórios e Estatísticas:** Exibição do maior peixe capturado, peso total pescado e ranking de pescadores.

---

## 🛠️ Conceitos de POO Aplicados

O projeto foi estruturado focando nas boas práticas de desenvolvimento de software e nos pilares de POO:

* **Abstração:** Criação de classes que representam entidades do mundo real (`Pescador`, `Peixe`, `Equipamento`, `Pescaria`).
* **Encapsulamento:** Proteção dos dados sensíveis do sistema utilizando modificadores de acesso (`private`) e métodos assessores (`getters` e `setters`).
* **Herança / Polimorfismo:** (Exemplo: Especialização de tipos de peixes ou tipos de iscas com comportamentos específicos).
* **Associação e Composição:** Um objeto `Pescaria` possui uma lista de `Peixe` capturados e está associado a um `Pescador`.

---

## 📁 Estrutura do Projeto

Abaixo está a representação da arquitetura de pacotes do projeto:

```text
├── src/
│   ├── model/             # Classes de modelo (entidades)
│   │   ├── Pescador.java
│   │   ├── Peixe.java
│   │   └── Equipamento.java
│   ├── service/           # Regras de negócio e gerenciamento
│   │   └── GerenciadorPescaria.java
│   └── main/              # Ponto de entrada do sistema
│       └── Main.java
└── README.md
