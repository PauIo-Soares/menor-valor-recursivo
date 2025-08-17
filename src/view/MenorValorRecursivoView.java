package view;

import controller.MenorValorRecursivoController;

public class MenorValorRecursivoView {

	public static void main(String[] args) {
		int[] vetor = { -11, 62, 32, -9, 27 };
		MenorValorRecursivoController menorValorRecursivo = new MenorValorRecursivoController();
		System.out.println(menorValorRecursivo.encontrarMenorValor(vetor, vetor.length - 1, vetor[vetor.length - 1]));
	}
}