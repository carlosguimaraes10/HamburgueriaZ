# 🍔 HamburgueriaZ

Aplicativo Android desenvolvido em Java no Android Studio, que simula um sistema de pedidos para uma hamburgueria. O app permite que o usuário personalize seu pedido, calcule o valor total e envie o resumo por e-mail.

---

## 📱 Funcionalidades

* Inserção do nome do cliente
* Seleção de adicionais:

  * Bacon
  * Queijo
  * Onion Rings
* Controle de quantidade de hambúrgueres
* Cálculo automático do preço total
* Exibição de resumo do pedido
* Envio do pedido por e-mail utilizando Intent

---

## 🛠️ Tecnologias utilizadas

* Java
* Android Studio
* XML (para construção da interface)
* Android SDK

---

## 📸 Interface do Aplicativo

O aplicativo possui uma interface simples e intuitiva, contendo:

* Campo para nome do cliente
* Lista de adicionais com CheckBox
* Botões de incremento e decremento de quantidade
* Exibição do total do pedido
* Resumo detalhado
* Botão de envio

---

## ⚙️ Lógica do Sistema

O sistema realiza:

* Controle da quantidade de pedidos (sem permitir valores negativos)
* Cálculo do preço com base em:

  * Hambúrguer: R$ 20,00
  * Bacon: R$ 2,00
  * Queijo: R$ 2,00
  * Onion Rings: R$ 3,00
* Atualização dinâmica da interface
* Geração de resumo do pedido
* Integração com aplicativo de e-mail via Intent

---

## 📧 Envio de Pedido

Ao clicar no botão **"Enviar Pedido"**, o aplicativo:

1. Valida os dados do usuário
2. Gera um resumo do pedido
3. Abre o app de e-mail do dispositivo
4. Preenche automaticamente:

   * Assunto: `Pedido de [Nome do Cliente]`
   * Corpo: resumo completo do pedido

---

## 📂 Estrutura do Projeto

```
HamburgueriaZ/
├── app/
│   ├── java/com/example/hamburgueriaz/
│   │   └── MainActivity.java
│   ├── res/
│   │   ├── layout/
│   │   │   └── activity_main.xml
│   │   ├── values/
│   │   │   ├── colors.xml
│   │   │   └── themes.xml
│   │   └── drawable/
│   │       └── (imagens/logo)
```

---

## 🚀 Como executar o projeto

1. Clone o repositório:

```
git clone https://github.com/seu-usuario/hamburgueriaz.git
```

2. Abra o projeto no Android Studio

3. Aguarde a sincronização do Gradle

4. Execute em:

   * Emulador Android
     **ou**
   * Dispositivo físico

---

## 🎯 Objetivo do Projeto

Este projeto foi desenvolvido como atividade prática da disciplina de Desenvolvimento Mobile, com o objetivo de:

* Aprender a utilizar o Android Studio
* Construir interfaces com XML
* Implementar lógica em Java
* Trabalhar com eventos e componentes Android
* Utilizar Intents para integração entre aplicativos

---

## 📌 Status do Projeto

✅ Concluído (versão acadêmica)

---

## 👨‍💻 Autor

Desenvolvido por Carlos Guimarães

---

## 📄 Licença

Este projeto foi desenvolvido para fins educacionais.
