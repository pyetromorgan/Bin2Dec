# Bin2Dec - Conversor de Binário para Decimal

Uma implementação em Java focada em lógica pura e performance matemática, desenvolvida para solucionar um dos desafios práticos de programação.

---

### 📌 Origem do Desafio
Este projeto foi desenvolvido como um desafio de código focado no aprimoramento de lógica de programação. O escopo original pertence ao repositório [Florin Pop - App Ideas](https://github.com/florinpop17/app-ideas), um repositório voltado para desenvolvedores iniciantes e intermediários praticarem seus fundamentos.

* **Link direto para o enunciado do desafio:** [Bin2Dec-App.md](https://github.com/florinpop17/app-ideas/blob/master/Projects/1-Beginner/Bin2Dec-App.md)

---

## 📋 Descrição do Projeto

O **Bin2Dec** é uma aplicação que recebe sequências de até 8 dígitos binários (Base 2), compostos apenas por `0`s e `1`s, valida se a entrada está correta e calcula o seu valor numérico correspondente no sistema decimal (Base 10). 

## ⚙️ Restrições de Implementação

Para elevar o nível do desafio e exercitar a lógica de baixo nível, a solução foi construída respeitando rigorosamente as seguintes restrições:
1. **Proibido o uso de Arrays:** Nenhuma estrutura baseada em vetores, listas ou coleções dinâmicas (como `int[]`, `String[]` ou `ArrayList`) pôde ser usada para guardar ou processar as letras/números isolados da String informada pelo usuário.
2. **Função Matemática Pura:** A conversão de cada dígito para a base decimal teve que ser calculada de forma isolada por meio de uma única função de potenciação (`Math.pow`).

## 🎯 Histórias de Usuário Implementadas (User Stories)

* [x] O usuário pode digitar até 8 dígitos binários em um único campo de texto.
* [x] O sistema avisa o usuário caso qualquer caractere diferente de `0` ou `1` seja inserido na string.
* [x] O usuário visualiza o resultado final da conversão em formato decimal (Base 10) sem perdas numéricas.

## 🛠️ Lógica e Algoritmo Usados

A grande sacada do algoritmo foi realizar o cálculo "ao vivo" à medida que a string de entrada é percorrida por um único loop `for`. Para ler o binário da esquerda para a direita de forma que o dígito correto recebesse o peso adequado, a fórmula matemática do expoente foi adaptada para:

$$\text{expoente} = \text{tamanho da string} - 1 - i$$

Onde $i$ é a posição do índice atual. Assim, os caracteres de texto são dinamicamente transformados em decimais de forma limpa e otimizada, acumulando o valor em uma variável única e sem alocação desnecessária de memória.

## 🚀 Como clonar e rodar localmente

### Pré-requisitos
* Java JDK instalado (versão 11 ou superior recomendada).
* Git configurado.

### Executando no Terminal

1. Clone este repositório:
```bash
git clone https://github.com/pyetromorgan/Bin2Dec.git
