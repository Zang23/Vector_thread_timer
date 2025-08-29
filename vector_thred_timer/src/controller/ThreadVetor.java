package controller;

import java.text.DecimalFormat;

public class ThreadVetor extends Thread{

	private int n;
	private int[] vetor;
	
	public ThreadVetor(int n, int[] vetor) {
		this.n = n;
		this.vetor = vetor;
	}
	
	public void run() {
		double tempo = percorreVetor(n, vetor);
		StringBuffer buffer = new StringBuffer();
		DecimalFormat df = new DecimalFormat("0.000000000");
		
		if(n % 2 == 0) {
			buffer.append("For: ").append(df.format(tempo)).append("s");
			System.out.println(buffer);
		}else {
			buffer.append("Foreach: ").append(df.format(tempo)).append("s");
			System.out.println(buffer);
		}
	}
	
	
	private double percorreVetor(int n, int[] vetor) {
		int soma = 0;
		
		if(n % 2 == 0) {
			int tamanho  = vetor.length;
			
			double tempoIni = System.nanoTime();
			for(int i = 0; i < tamanho; i++) {
				soma += vetor[i];
			}
			double tempoFinal = System.nanoTime();
			double tempoTotal = (tempoFinal - tempoIni) / Math.pow(10, 9);
			
			return tempoTotal;
		}else {
			double tempoIni = System.nanoTime();
			for(int i: vetor) {
				soma += i;
			}
			double tempoFinal = System.nanoTime();
			double tempoTotal = (tempoFinal - tempoIni) / Math.pow(10, 9);
			return tempoTotal;
		}
		
	}
}
