# Sistema de Mídias - Programação Orientada a Objetos

Universidade do Estado de Minas Gerais (UEMG)

## Alunos 

- Caio Cezar Dias
- Isabely Toledo de Melo

---

## Descrição

Aplicação em Java que simula um sistema de gerenciamento de mídias. O programa permite cadastrar, listar, buscar e reproduzir três tipos de mídia: Música, Vídeo e Podcast, por meio de uma interface gráfica com `JOptionPane`.

---

## Estrutura de Classes

| Classe | Atributos extras | Método `reproduzir()` |
|---|---|---|
| Midia | `titulo`, `ano` | *(abstrato)* |
| Musica | `artista`, `album` | Tocando música: [título] de [artista] |
| Video | `diretor`, `duracao` | Reproduzindo vídeo: [título] dirigido por [diretor] |
| Podcast | `anfitriao`, `episodio` | Tocando podcast: Episódio [ep] de [título] com [anfitrião] |

---

## Como Compilar e Executar

```bash
javac Main.java
java Main
```

---