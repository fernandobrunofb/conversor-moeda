# Conversor de Moedas

Projeto desenvolvido em Java como parte dos meus estudos na Alura. O programa realiza conversão entre moedas em tempo real utilizando a [ExchangeRate API](https://www.exchangerate-api.com/).

## Tecnologias utilizadas

- Java 17
- Spring Boot
- Gson
- ExchangeRate API

## Como executar

1. Clone o repositório:
   ```bash
   git clone https://github.com/fernandobrunofb/conversor-moeda.git
   ```

2. Crie uma conta gratuita em [exchangerate-api.com](https://www.exchangerate-api.com/) e obtenha sua API Key.

3. Crie uma variável de ambiente chamada `EXCHANGEAPIKEY` com o valor da sua chave.

4. Execute o projeto pela sua IDE ou via terminal:
   ```bash
   ./mvnw spring-boot:run
   ```

## Funcionalidades

- Conversão entre pares de moedas mais utilizados (USD, BRL, EUR, ARS)
- Opção para converter qualquer par de moedas digitando os códigos manualmente
- Taxa de conversão consultada em tempo real

## O que aprendi

- Consumo de API REST com `HttpClient` nativo do Java
- Desserialização de JSON com a biblioteca Gson
- Uso de variáveis de ambiente para proteger dados sensíveis
- Organização de projeto em camadas (model, service, principal)