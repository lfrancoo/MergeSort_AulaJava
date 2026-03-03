package view;


import controller.OrdenacaoController;

public class Mian {

    public static void main(String[] args) {
        int[] vetor = {66, 91, 44, 92, 9, 87, 21};
        int tamanho = vetor.length;

        OrdenacaoController ord = new OrdenacaoController();
        vetor = ord.mergeSort(vetor, 0, tamanho-1);

        for (int i : vetor){
            System.out.print(i + " ");
        }
    }
}
