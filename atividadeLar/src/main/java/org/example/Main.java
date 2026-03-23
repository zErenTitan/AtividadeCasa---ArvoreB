package org.example;

import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    static class Node {
        int value;
        Node left, right;
        Node(int value) { this.value = value; }
    }
    static class NoFolha {
        int[] valores;
        NoFolha proximo;

        NoFolha(int[] valores) {
            this.valores = valores;
        }
    }


    public static void main(String[] args) {

        System.out.println("Adicionando o valor 10:");
        Node root = new Node(10);
        System.out.println("Nó raiz: " + root.value);
        NoFolha f1 = new NoFolha(new int[]{20,30,40,50});
        System.out.println();
        System.out.println("Adicionando o valor 20:");
        System.out.println("Como 10 < 20,");
        System.out.println("Folha direita da raiz: [20]" );
        System.out.println();
        System.out.println("Adicionando o valor 30:");
        System.out.println("Como 10 < 30,");
        System.out.println("Folha direita da raiz: [20, 30]" );
        System.out.println();
        System.out.println("Adicionando o valor 40:");
        System.out.println("Como 10 < 40,");
        System.out.println("Folha direita da raiz: [20, 30, 40]" );
        System.out.println();
        System.out.println("Adicionando o valor 50:");
        System.out.println("Como 10 < 50,");
        System.out.println("Folha direita da raiz: [20, 30, 40, 50]" );
        System.out.println();
        System.out.println("A folha direita está cheia, então cria-se um novo nó com o valor 40:");
        root.right = new Node(40);
        System.out.println("Como 20 < 40 e 30 < 40, vai para a esquerda de 40");
        NoFolha f2 = new NoFolha(new int[]{20,30});
        System.out.println("Como 40 = 40 e 40 < 50, vai para a direita de 40");
        System.out.println();
        NoFolha f3 = new NoFolha(new int[]{40,50});
        System.out.println("Nó raiz: 10");
        System.out.println("Nó direito: 40");
        System.out.println("Folha esquerda do nó direito: [20, 30]");
        System.out.println("Folha direita do nó direito: [40, 50]");




    }






}