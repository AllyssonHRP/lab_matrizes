package org.Matriz.EstoqueLoja;

public class EstoqueLoja {

    private String nomeProduto;
    private int[][] quantidadesPorLote;

    public EstoqueLoja() {
        this.nomeProduto = "nomeProduto";
        this.quantidadesPorLote = new int[4][2];
    }

    public EstoqueLoja(String nomeProduto, int[][] quantidadesPorLote) {
        this.nomeProduto = nomeProduto;
        this.quantidadesPorLote = quantidadesPorLote;
    }

    public void imprimirEstoque() {
        System.out.println("Nome do Produto: " + this.nomeProduto);
        System.out.println("Quantidades disponíveis: " + this.quantidadesPorLote);
    }

    public boolean verificarLoteCritico(double valorLimite){
        for (int i = 0; i <quantidadesPorLote.length;i++){
            for (int j = 0; j <quantidadesPorLote[i].length;j++){
                if (quantidadesPorLote[i][j] < valorLimite) {
                    return false;
                }
            }
        }
        return true;
    }
}
