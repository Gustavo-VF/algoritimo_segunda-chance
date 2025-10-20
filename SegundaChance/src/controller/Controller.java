package controller;

import model.estrutura.Fila;

public class Controller{
	public void teste(){
		Fila fila = new Fila();
		
		
		fila.enqueue("a");
		fila.enqueue("b");
		fila.enqueue("c");
		fila.enqueue("d");
		fila.enqueue("e");
		fila.enqueue("f");
		fila.enqueue("g");
		fila.enqueue("h");
		
		fila.dequeue();
		fila.dequeue();
		fila.dequeue();
		fila.dequeue();
		
		fila.dequeue();
		fila.dequeue();
		fila.dequeue();
		fila.dequeue();
		
		fila.dequeue();
		fila.dequeue();
		fila.dequeue();
		fila.dequeue();
		
		
		
		System.out.println(fila.toString());
		
	}




}