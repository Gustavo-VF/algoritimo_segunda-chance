package model.estrutura;

public class No<T>{
	private T valor;
	private boolean R;
	private No<T> proximo;
	
	public No(T valor){
		this.valor = valor;
		this.proximo = null;
		this.R = false;
	}
	
	public void setValor(T valor){
		this.valor= valor;
	}
	
	public T getValor(){
		return valor;
	}
	
	public void referenciar(boolean R){
		this.R= R;
	}
	
	public boolean getR(){
		return R;
	}
	
	public void setProximo(No<T> proximo){
		this.proximo = proximo;
	}
	
	public No<T> getProximo(){
		return proximo;
	}
	
	@Override
    public String toString(){
		return valor.toString();
	}		
}