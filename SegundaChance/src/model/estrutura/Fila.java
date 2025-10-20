package model.estrutura;
	
	public class Fila<T>{
		private No<T> inicio =null;
		
		public void enqueue(T item_novo){
			No<T> novo = new No<T>(item_novo);
			if(inicio == null){
				inicio = novo;
				inicio.referenciar(true);
			}else{
				No<T> buffer = inicio;
			while(buffer.getProximo() != null){	
				buffer = buffer.getProximo();
			}
			buffer.setProximo(novo);
			buffer = buffer.getProximo();
			buffer.referenciar(true);
			}
			
		}
		
		public void dequeue(){
			No<T> buffer = this.inicio;
			No<T> ultimo = this.inicio;
			
			if(inicio.getR() == true){
				inicio = buffer.getProximo();
				
			    while(ultimo.getProximo() != null){	
					ultimo = ultimo.getProximo();
				}
				
				ultimo.setProximo(buffer);
			    buffer.referenciar(false);
				buffer.setProximo(null);
			
			}else{
				inicio = inicio.getProximo();
				buffer.setValor(null);
				buffer.setProximo(null);
				
			}
			
			
		}
		
		
		
		@Override
		public String toString(){
		No<T> buffer = inicio;
		if(inicio == null){
			return "[]";	
		}
		
		StringBuilder builder = new StringBuilder("[");
		builder.append(buffer.getValor());
		while(buffer.getProximo()!= null){
			builder.append(", ");
			buffer = buffer.getProximo();
			builder.append(buffer.getValor());
		}
			builder.append("]");
			return builder.toString();
		}
		
		
	}