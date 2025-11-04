package org.Matriz.SaladeAula;

import java.sql.Array;

public class SaladeAula {
    private String nometurma;
    private int[][] notasAlunos;

    public SaladeAula() {
        this.nometurma = "Turma Desconhecida";
        this.notasAlunos = new int[5][3];
    }

    public SaladeAula(String nometurma, int[][] notasAlunos) {
        this.nometurma = nometurma;
        this.notasAlunos = notasAlunos;
    }

    public void imprimirInformacoes() {
        System.out.println("Nome da Turma: " + this.nometurma);
        System.out.println("Notas dos Alunos:" + this.notasAlunos);

        for (int i = 0; i < notasAlunos.length; i++) {
            System.out.print("Aluno " + (i + 1) + ": ");
            for (int j = 0; j < notasAlunos[i].length; j++) {
                System.out.print(notasAlunos[i][j] + " ");
            }
            System.out.println();
        }
    }

    public boolean verificarNotasAcima(int media) {
        for (int i = 0; i < notasAlunos.length; i++) {
            for (int j = 0; j < notasAlunos[i].length; j++){
                if (notasAlunos[i][j] < media){
                    return false;

                }
            }
        }
        return true;
    }
}
