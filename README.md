# Processador de Pedidos (Java)

> Projeto de portfólio/demonstração. Dados de exemplo são fictícios.

## Problema
Em integrações de e-commerce/ERP, o pedido precisa ser validado e precificado com regras claras antes de seguir para faturamento: desconto por faixa, frete e status.

## Funcionalidades
- Modelo orientado a objetos: `Pedido` e `ItemPedido` com validações no construtor
- Desconto progressivo (5% ≥ R$ 500, 10% ≥ R$ 1.000) e frete grátis ≥ R$ 300
- Aprovação bloqueada para pedido sem itens
- Resumo formatado do pedido e testes sem framework externo

## Como rodar
Requer JDK 17+:
```bash
cd src
javac *.java
java Main          # demonstração
java TestePedido   # testes
```

## Tecnologias
Java (POO, enums, exceções, coleções) — sem dependências externas

## Estrutura
- `src/Pedido.java` — regras de negócio
- `src/ItemPedido.java` — item validado
- `src/Main.java` — demonstração
- `src/TestePedido.java` — testes

## O que demonstra
Orientação a objetos aplicada a regra de negócio real de integração: encapsulamento, validação na borda e código testável.
