# 🇧🇷 Brazil API - Projeto Java

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![API](https://img.shields.io/badge/API-REST-green?style=for-the-badge)
![HTTP](https://img.shields.io/badge/HTTP-Requests-blue?style=for-the-badge)
![JSON](https://img.shields.io/badge/JSON-Data-orange?style=for-the-badge)

---

# 🚀 Sobre o Projeto

Este projeto foi desenvolvido em **Java** com o objetivo de **consumir uma API com dados do Brasil**, utilizando requisições HTTP e manipulando as respostas em **JSON**.

A aplicação permite buscar informações como:

🇧🇷 Estados do Brasil  
🏙 Cidades  
📍 Informações geográficas  
📊 Dados retornados por API  

Tudo isso utilizando **Java puro para consumir APIs externas**.

---

# 🎯 Objetivo

O objetivo do projeto é praticar:

✔ Consumo de **API em Java**  
✔ Uso de **requisições HTTP**  
✔ Manipulação de **JSON**  
✔ Organização de código em projetos Java  

---

# 🧠 Conceitos Utilizados

Durante o desenvolvimento foram utilizados conceitos como:

📡 **HTTP Requests**  
📦 **APIs REST**  
📄 **JSON Parsing**  
☕ **Programação Orientada a Objetos**

---

# 🏗 Estrutura do Projeto

```
src
│
├── Main.java
│
├── service
│   └── ApiService.java
│
├── model
│   └── Estado.java
│
└── util
    └── JsonParser.java
```

---

# 📂 Explicação das Partes

## ▶️ Main.java

Classe principal do projeto.

Responsável por **executar a aplicação** e chamar os métodos que fazem as requisições para a API.

Exemplo:

```java
ApiService api = new ApiService();
api.buscarEstados();
```

---

# 🌐 ApiService

Classe responsável por **fazer requisições para a API**.

Ela:

✔ conecta na API  
✔ envia requisição HTTP  
✔ recebe resposta em JSON  
✔ retorna os dados para o sistema  

---

# 🧩 Model

Contém as **classes que representam os dados da API**.

Exemplo:

### Estado

Representa um **estado brasileiro**, podendo conter informações como:

- nome
- sigla
- região
- código do estado

---

# 🔧 Util

Contém classes auxiliares.

### JsonParser

Responsável por **converter dados JSON em objetos Java**.

---

# 📡 Exemplo de Funcionamento

Quando o programa é executado:

1️⃣ O sistema faz uma **requisição HTTP para a API**  
2️⃣ A API retorna dados em **JSON**  
3️⃣ O programa **interpreta o JSON**  
4️⃣ As informações são exibidas no **console**

Exemplo de saída:

```
Estados do Brasil:

SP - São Paulo
SC - Santa Catarina
RJ - Rio de Janeiro
MG - Minas Gerais
```

---

# 🛠 Tecnologias Utilizadas

- ☕ **Java**
- 🌐 **HTTP Requests**
- 📄 **JSON**
- 🧠 **Programação Orientada a Objetos**

---

# 💻 Como Executar o Projeto

### 1️⃣ Clone o repositório

```bash
git clone https://github.com/seu-repositorio/brazil-api.git
```

---

### 2️⃣ Abra na sua IDE

Pode utilizar:

💻 **IntelliJ IDEA**  
💻 **VS Code**  
💻 **Eclipse**

---

### 3️⃣ Execute o arquivo

```
Main.java
```

---

# 🔥 Possíveis Melhorias

Algumas melhorias que podem ser adicionadas ao projeto:

✨ Buscar cidades por estado  
✨ Mostrar população das cidades  
✨ Criar interface gráfica  
✨ Criar API própria baseada nesses dados  

---

# 👨‍💻 Autor

Projeto desenvolvido por:

**Leandro Mogador ++ 🚀**

---

# ⭐ Conclusão

Este projeto demonstra como utilizar **Java para consumir APIs externas**, interpretar dados em **JSON** e organizar a aplicação utilizando **boas práticas de programação**.

Aprender a trabalhar com APIs é essencial para **desenvolvimento moderno**, pois grande parte das aplicações hoje depende de **integrações com serviços externos**.

---

⭐ Se gostou do projeto, considere dar um **star no repositório!**
