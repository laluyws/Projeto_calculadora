package com.mycompany.exercicio16;

import javax.swing.JOptionPane;

public class Exercicio16 {

    public static void main(String[] args) {

        double numero1 = Double.parseDouble(
                JOptionPane.showInputDialog("Digite o primeiro número: ")
        );

        double numero2 = Double.parseDouble(
                JOptionPane.showInputDialog("Digite o segundo número: ")
        );

        int controle;
        controle = Integer.parseInt(
                JOptionPane.showInputDialog("""
                                            Qual opera\u00e7\u00e3o voc\u00ea quer executar?
                                            1 - Adi\u00e7\u00e3o
                                            2 - Subtra\u00e7\u00e3o
                                            3 - Multiplica\u00e7\u00e3o
                                            4 - Divis\u00e3o""")
        );

        double resultado;

        switch (controle) {
            case 1 -> {
                resultado = numero1 + numero2;
                JOptionPane.showMessageDialog(null, "Resultado: " + resultado);
            }
            case 2 -> {
                resultado = numero1 - numero2;
                JOptionPane.showMessageDialog(null, "Resultado: " + resultado);
            }
            case 3 -> {
                resultado = numero1 * numero2;
                JOptionPane.showMessageDialog(null, "Resultado: " + resultado);
            }
            case 4 -> {
                if (numero2 == 0) {
                    JOptionPane.showMessageDialog(null, "Não dá pra dividir por zero :c");
                } else {
                    resultado = numero1 / numero2;
                    JOptionPane.showMessageDialog(null, "Resultado: " + resultado);
                }
            }
            default -> JOptionPane.showMessageDialog(null, "Opção inválida!");
        }
    }
}