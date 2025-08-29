package view;

import controller.ThreadVetor;

public class Main {

	public static void main(String[] args) {
		
		int[] vetor = new int[100000];
		
		for(int i = 0; i < 100000; i++) {
			vetor[i] = (int) (Math.random() * 100) + 1;
		}
		
		
		ThreadVetor t1 = new ThreadVetor(1, vetor);
		ThreadVetor t2 = new ThreadVetor(2, vetor);
		
		t1.start();
		t2.start();
		
		
	}

}
