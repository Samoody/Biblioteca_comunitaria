# 📚 Biblioteca Comunitária (Java)

Sistema de biblioteca comunitária em **Java**, desenvolvido para praticar **Programação Orientada a Objetos**. O programa cadastra três livros, controla empréstimos e devoluções e informa a disponibilidade de cada título pelo terminal.

## ✨ Funcionalidades

- Cadastro de três livros com título, autor, ano e quantidade de exemplares.
- Menu interativo no terminal.
- Empréstimo de exemplares com validação de quantidade.
- Devolução de exemplares.
- Consulta de disponibilidade por livro.
- Alerta quando o estoque está baixo.
- Exibição do acervo e do total de exemplares.

## 🧩 Classes

| Classe | Responsabilidade |
| --- | --- |
| `Livro` | Guarda os dados do livro e controla empréstimo, devolução e disponibilidade. |
| `Biblioteca` | Faz o cadastro, exibe o menu e coordena as operações. |
| `Main` | Cria a biblioteca e inicia a execução. |

## 🛠️ Tecnologias

- Java (JDK 17 ou superior)
- `java.util.Scanner` para entrada no terminal

## ▶️ Como compilar e executar

```bash
git clone https://github.com/Samoody/Biblioteca_comunitaria.git
cd Biblioteca_comunitaria

javac *.java
java Main
```

## 📁 Estrutura

```text
Biblioteca_comunitaria/
├── Livro.java       # Modelo do livro e regras de empréstimo
├── Biblioteca.java  # Cadastro, menu e operações
├── Main.java        # Ponto de entrada
└── README.md
```

## 🧠 Conceitos praticados

- Classes e objetos
- Atributos e métodos
- Encapsulamento de regras de negócio
- Composição entre objetos
- Entrada de dados com `Scanner`
- Menus e estruturas de repetição

## 👤 Autor

Desenvolvido por **Samuel Moody** como atividade acadêmica de POO.

- GitHub: [@Samoody](https://github.com/Samoody)
