package controller;

public class MenorValorRecursivoController {

	public MenorValorRecursivoController() {
		super();
	}

	public int encontrarMenorValor(int[] vetor, int posicaoAtual, int menorValorAtual) {
		if (posicaoAtual < 0) {// verifica se percorreu o vetor inteiro
			return menorValorAtual;// retorna o menor valor encontra no vetor
		} else { // recursão, se não percorreu o vetor inteiro, continua decrementando e testando
					// o menor valor
			if (vetor[posicaoAtual] < menorValorAtual) {
				menorValorAtual = vetor[posicaoAtual];
			}
			return encontrarMenorValor(vetor, posicaoAtual - 1, menorValorAtual);
		}
	}
}