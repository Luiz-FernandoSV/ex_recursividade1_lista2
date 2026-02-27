package view;

import javax.swing.*;
import controller.*;

public class Main{
    public static void main(String[] args) {
        Controller controller = new Controller();

        int a = Integer.parseInt(JOptionPane.showInputDialog("Insira o primeiro valor: "));
        int b = Integer.parseInt(JOptionPane.showInputDialog("Insira o segundo valor: "));

        int res = controller.multiplicacaoRecursiva(a, b);
        System.out.println("Resultado: "+res);
    }
}