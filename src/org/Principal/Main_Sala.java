package org.Principal;

import org.Matriz.SaladeAula.SaladeAula;

public class Main_Sala {
    public static void main(String[] args) {

        int[][] notas = {
                {8, 9, 7},
                {7, 7, 7},
                {7, 8, 9}
        };

        SaladeAula salaDeAula = new SaladeAula("7° Ano B ", notas);

        salaDeAula.imprimirInformacoes();

        boolean resultado = salaDeAula.verificarNotasAcima(6);
        System.out.println("\n Todas as notas são maiores ou iguais a 6?" + resultado);

    }
}