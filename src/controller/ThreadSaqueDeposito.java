package controller;

import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.Semaphore;

public class ThreadSaqueDeposito extends Thread {
	private int codigoConta;
	private double saldoConta;
	private double valorTransacao;
	
	private static Semaphore semSaqueDeposito = new Semaphore(2);
	private static Semaphore semSaque = new Semaphore(1);
	private static Semaphore semDeposito = new Semaphore(1);
	
	public static ArrayList<ThreadSaqueDeposito> tsd = new ArrayList<>();
	
	public ThreadSaqueDeposito(int codigoConta, double saldoConta, double valorTransacao) {
		this.codigoConta = codigoConta;
		this.saldoConta = saldoConta;
		this.valorTransacao = valorTransacao;
	}
	
	
	@Override
	public void run() {
		try {
			semSaqueDeposito.acquire();
			if(codigoConta % 2 == 0) {
				realizarSaqueEDeposito(true);
			} else {
				realizarSaqueEDeposito(false);
			}
			System.out.printf("A conta %d terminou suas operações.", codigoConta);
		}catch(Exception e) {
			String msg = e.getMessage();
			System.err.println(msg);
		}finally {
			semSaqueDeposito.release();
		}
	}


	private void realizarSaqueEDeposito(boolean saque) {
		try {
			String operacao = (saque) ? "saque" : "deposito";
			if(saque) {
				System.out.printf("A conta %d começou a fazer %s.",codigoConta,operacao);
				semSaque.acquire();
				realizarSaque();
				Thread.sleep(2000);
			}else {
				System.out.printf("A conta %d começou a fazer %s.",codigoConta,operacao);
				semDeposito.acquire();
				realizarDeposito();
				Thread.sleep(2000);
			}
		}catch(Exception e) {
			String msg = e.getMessage();
			System.err.println(msg);
		}finally {
			semSaque.release();
			semDeposito.release();
		}
	}


	private void realizarDeposito() {
		System.out.printf("A conta %d fez %s de %.2f%n do saldo de %.2f%n. R$ %.2f%n",codigoConta,"deposito",valorTransacao,saldoConta,(saldoConta+valorTransacao));
	}


	private void realizarSaque() {
		System.out.printf("A conta %d fez %s de %.2f%n do saldo de %.2f%n. R$ %.2f%n",codigoConta,"saque",valorTransacao,saldoConta,(saldoConta-valorTransacao));
	}
}
