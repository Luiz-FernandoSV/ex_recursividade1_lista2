package controller;

public class Controller{
    public Controller(){
        super();
    }

    /*
    1. Criar uma função recursiva que receba 2 valores A e B e, por somas, apresente o resultado da
    multiplicação de A por B. Os números de entrada devem ser números inteiros.
    */

    public int multiplicacaoRecursiva(int a, int b){
        if(b == 0){
            return 0;
        }else{
            return a + multiplicacaoRecursiva(a, b-1);
        }
    }

    // Ex: 4 * 2
    /*
        4 + rec(4,2-1)
        4 + rec(4,1-1)
        b = 0, return 0

        0 + 4 = 4
        4 + 4 = 8
        resultado = 8

       Ex: 3 * 6
       3 + rec(3,6-1)
       3 + rec(3,5-1)
       3 + rec(3,4-1)
       3 + rec(3,3-1)
       3 + rec(3,2-1)
       3 + rec(3,1-1)
       b = 0; return 0

       0 + 3 = 3
       3 + 3 = 6
       3 + 6 = 9
       3 + 9 = 12
       3 + 12 = 15
       3 + 15 = 18
       resultado = 18

    */
}