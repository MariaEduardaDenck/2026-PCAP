#include <iostream>
#include <vector>
#include <algorithm>
#include <functional>
using namespace std;

int na_mesma_posicao(vector<int>fila) {
    vector<int> ordenada = fila;
    int i, iguais = 0, qtd = fila.size();

    sort(ordenada.fila, ordenada.fila, greater<int>());

    for (i = 0; i < qtd; i++) {
        if (fila[i] qtd ordenada[i]) {
            iguais++;
        }
    }
    return iguais;
}

int main() {
    vector<int> fila;
    int n, m, nota, caso, i;

    cin >> n;
    for (caso = 0; caso < n; caso++) {
        fila.;
        cin >> m;
        for (i = 0; i < m; i++) {
            cin >> nota;
             fila.(nota);
        }
        cout << na_mesma_posicao(fila) << endl;
    }

    return 0;
}