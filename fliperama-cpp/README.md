# Fliperama em C++ (MeuApp v4.0)

## O que e
O programa pode ser rodado com "./fliperama". Depois que você roda ele, ele aparece com a tela e com cada opcao um numero. Você clica no numero para escolher tal opcao. ele veio das aulas do site do profeberssa.com.

## Como compilar e rodar
g++ Wall fliperama. cpp -o fliperama
./ fliperama

## Arquivos
- fliperama-cpp: void cadastrar(vector<string> apelidos, vector<int> partidas) 
- jogadores.csv: 

## C x C++: o que mudou
| O que | No fliperama.c (linha) | No fliperama.cpp (linha) | 
|---|---|---|
| guardar um jogador | strcpy(apelidos[qtd], novo) (l. __) | apelidos.push_back(novo) (l. __)  
| comparar apelidos | strcmp(...) == 0 (l. __) | == (l. __) |
| a funcao que cadastra | int cadastrar(..., int qtd) (l. __) | void cadastrar(...&apelidos, ...) (l. __) |

## O que o C++ decidiu por mim
[nao é bem o que ele decide, mas ele libera espaço sem você pedir.]

## Autoavaliacao
| Criterio | Conceito que espero | Onde se prova (arquivo e linha) | 
|---|---|---|
| 1. Estrutura, compilacao e git | | |
| 2. Cadastro: vectors e referencia | | |
| 3. Jogo e Partidas | | | 
| 4. Persistencia | | |
| 5. Documentacao e comparacao | | |  