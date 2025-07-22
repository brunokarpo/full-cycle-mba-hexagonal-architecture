# 💻 Desafio de Programação — Sistema de Gestão de Pedidos de Reposição de Estoque

## 🧠 Cenário

Você está atuando como engenheiro de software responsável por desenvolver um sistema interno de uma rede de farmácias para **gerenciar pedidos automáticos de reposição de estoque de medicamentos** entre as filiais e o centro de distribuição (CD). A aplicação deve respeitar os princípios de **Domain Driven Design (DDD)** com separação clara entre **domínio, aplicação e infraestrutura**, e adotar **arquitetura hexagonal (Ports & Adapters)** para permitir flexibilidade nas integrações.

---

## ✅ Requisitos Funcionais

1. **Registrar um pedido de reposição**
    - Uma filial pode registrar um pedido de reposição para um medicamento.
    - O sistema deve validar:
        - A quantidade solicitada não pode ultrapassar **500 unidades por item**.
        - A filial precisa estar com status **ativa** para realizar pedidos.

2. **Notificar o Centro de Distribuição**
    - Ao registrar um pedido válido, o sistema deve:
        - Persistir o pedido em banco de dados.
        - Enviar um **evento via mensageria** ao sistema logístico do CD com os dados do pedido.

3. **Consultar disponibilidade no CD (integração síncrona)**
    - Antes de confirmar o pedido, o sistema deve:
        - Realizar uma chamada a uma **API externa (mockada)** do CD para consultar a disponibilidade do item.
        - Rejeitar o pedido caso não haja estoque suficiente.

---

## 🧩 Regras de Negócio

- Cada filial pode registrar no máximo **3 pedidos por dia**.
- Medicamentos com status **“controlado”** só podem ser solicitados se o **estoque local estiver abaixo de 20 unidades**.
- Não é permitido realizar pedidos de medicamentos **descontinuados**.

---

## 🛠️ Tecnologias Esperadas

- Banco de dados relacional (ex: PostgreSQL)
- Mensageria (ex: Kafka, RabbitMQ ou Amazon SQS)
- REST Client (para integração com API externa do CD)
- Testes automatizados (preferencialmente com Testcontainers ou mocks)
- Separação clara entre:
    - **Domínio**
    - **Aplicação**
    - **Infraestrutura**
    - **Exposição (Controllers REST)**

---

## 🔁 Integrações

- **Porta de entrada (driven port)**: API REST para recebimento de pedidos
- **Portas de saída (driving ports)**:
    - Mensageria para notificação ao CD
    - REST client para API de disponibilidade

---

## 📋 Atividades

### 1. Modelagem do Domínio
- Modele as entidades centrais: `Filial`, `PedidoReposicao`, `Medicamento`.
- Modele *Value Objects* e *Entidades* conforme as regras de negócio.
- Crie interfaces (`ports`) para repositório, mensageria e API externa.

### 2. Implementação das Regras de Negócio
- Implemente os casos de uso (serviços de aplicação) orquestrando as validações.
- As regras devem estar encapsuladas no **domínio**, nunca em adaptadores.

### 3. Adaptação de Infraestrutura
- Implemente adaptadores para:
    - Banco de dados (JPA/jOOQ)
    - Mensageria (ex: Kafka producer)
    - REST Client (ex: WebClient ou Feign)
- A infraestrutura deve implementar os ports definidos no domínio.

### 4. Exposição da API
- Crie endpoints REST para registrar pedidos.
- A camada de exposição deve ser desacoplada da lógica de domínio.

### 5. Testes
- Implemente testes unitários para o domínio e casos de uso.
- Implemente testes de integração com banco/mensageria, preferencialmente com Testcontainers.

---

## 📌 Regras do Exercício

- O domínio deve ser **totalmente independente de frameworks** (ex: sem anotações Spring).
- Os adaptadores devem ser **plugáveis e substituíveis**.
- O uso de anotações como `@Transactional` e `@Repository` deve estar **restrito à camada de infraestrutura**.
- O projeto deve ser modular e seguir **boas práticas de clean code**, com nomes significativos e organização clara.

---

## 🎯 Objetivos de Aprendizado

- Aplicar os conceitos de **Domain Driven Design** na prática.
- Implementar a **arquitetura hexagonal**, separando portas e adaptadores.
- Trabalhar com **integrações assíncronas e síncronas** em um sistema orientado ao domínio.
- Praticar **testes automatizados** com foco em cobertura de regras de negócio e isolamento das integrações.

---

