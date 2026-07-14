# 🎣 Sistema de Gerenciamento de Pescaria (Fishery Management System)

Uma solução completa de software desenvolvida em **Java** fundamentada nos princípios da **Programação Orientada a Objetos (POO)** e em padrões de projeto consolidados. O sistema simula o controle de atividades pesqueiras profissionais e esportivas, abrangendo o registro de pescadores, licenças, embarcações, captura de peixes com biometria, monitoramento de condições climáticas/hídricas e gestão avançada de inventário de equipamentos.

---

## 🎯 Arquitetura do Sistema e Design Patterns

O projeto foi projetado para ser modular, extensível e de fácil manutenção, aplicando padrões de projeto de software renomados:

### 1. Strategy Pattern (Cálculo de Pontuação)
Para determinar a pontuação de cada captura de forma dinâmica e flexível, foi aplicada a interface `ScoreStrategy`. Isso permite que o algoritmo de pontuação varie de acordo com regras de torneios ou critérios específicos sem alterar o código do cliente:
* `LengthScore`: Pontua com base no comprimento do peixe.
* `WeigthScore`: Pontua de acordo com o peso do exemplar.
* `RarityScore`: Considera o nível de raridade da espécie.
* `CompositeScoreStrategy`: Consolida múltiplas estratégias para um cálculo complexo composto.

### 2. Factory Method / Abstract Factory Pattern (Fabricação de Equipamentos)
A criação do inventário de pesca foi abstraída sob a interface `Equipments Factory`, delegando a responsabilidade de instanciação para fábricas especializadas de forma desacoplada:
* `Baiter` (Bait Factory): Instancia objetos da classe `Bait` (Iscas).
* `Rod Factory`: Instancia objetos do tipo `Rod` (Varas de pesca).
* `Reel Factory`: Instancia objetos do tipo `Reel` (Molinetes/Carretilhas).

---

## 📂 Principais Módulos e Estrutura de Classes

Baseado no diagrama de classes UML do sistema, a arquitetura está estruturada nos seguintes componentes centrais:

### 👤 Núcleo do Pescador e Recompensas
* **`Fisherman`**: Entidade central que possui dados como nome, e-mail e pontuação acumulada (`totalScore`). Realiza ações cruciais como iniciar uma pescaria (`startFishery`), registrar capturas (`registerCapture`) e verificar o ranking global (`viewRanking`).
* **`License`**: Representa a licença de pesca do pescador, controlando vigência (`validateDate`), autoridade emissora e categoria.
* **`Logbook`**: Diário de bordo individualizado no qual são armazenadas as entradas cronológicas e relatórios das atividades.
* **`Reward` (Medal e Trophy)**: Sistema de recompensas herdado por medalhas (com condições de desbloqueio) e troféus (caracterizados por material e tamanho) conquistados por performance.

### 🌊 Pescaria, Climatologia e Biometria
* **`Fishery`**: Classe agregadora que gerencia uma jornada de pesca. Associa uma embarcação (`Ship`), monitora o clima local via `Weather`, define objetivos (`goal`) e calcula a pontuação total do evento.
* **`Local`, `Water Condition` & `Weather`**: Módulos que analisam variáveis do ecossistema, como temperatura da água, pH, nível de oxigênio, velocidade do vento e probabilidade de chuva, validando se o local está acessível por barco.
* **`Capture`, `Fish` & `Biometry`**: Controlam os dados específicos de cada espécime fisgado, registrando peso, comprimento, se o peixe foi devolvido vivo ao habitat (`isReleased`) e avaliando sua saúde geral e IMC (`calculateBMI`).

### 📦 Estoque e Equipamentos
* **`Stock`**: Controla o inventário físico do pescador com restrição de capacidade máxima e localização.
* **`Equipment` (Classe Abstrata)**: Modelo base para os itens de pesca que exige rotinas de manutenção (`maintenance`) e possui atributos de valor e peso. Herdado por `Rod`, `Bait` e `Reel`.

---

## 🛠️ Tecnologias Utilizadas

* **Linguagem Principal:** Java (JDK 17 ou superior)
* **Paradigma:** Programação Orientada a Objetos (POO)
* **Modelagem de Software:** Diagramas de Classe UML (Padrões de Projeto Strategy e Factory)

---

## 🚀 Instruções de Compilação e Execução

### Pré-requisitos
* **Java JDK 17+** configurado nas variáveis de ambiente.

### Compilação Manual
Abra o seu terminal no diretório raiz do projeto e execute:
