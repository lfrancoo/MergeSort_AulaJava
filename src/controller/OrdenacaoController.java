package controller;

public class OrdenacaoController {

    public OrdenacaoController(){
        super();
    }

    public int [] mergeSort(int[] vetor, int inicio, int fim){
        if (inicio < fim){
            int meio = (inicio + fim)/2;
            mergeSort(vetor, inicio, meio);
            mergeSort(vetor, meio+1, fim);
            intercala(vetor, inicio, meio, fim);
        }
        return vetor;
    }

    private void intercala(int[] vetor, int inicio, int meio,
                           int fim){
        int tamanho = vetor.length;
        int[] auxiliar = new int[tamanho];

        for(int i = inicio; i<= fim; i++){
            auxiliar[i] = vetor[i];
        }

        int esquerda = inicio;
        int direita = meio+1;

        for (int cont = inicio; cont <= fim; cont ++){
            if (esquerda > meio) {
                vetor[cont] = auxiliar[direita];
                direita++;
            }else if (direita>fim){
                vetor[cont] = auxiliar[esquerda];
                esquerda++;
            } else if (auxiliar[esquerda] < auxiliar[direita]) {
                vetor[cont] = auxiliar[esquerda];
                esquerda++;
            } else  {
                vetor[cont] = auxiliar[direita];
                direita++;
            }
        }
    }
}
