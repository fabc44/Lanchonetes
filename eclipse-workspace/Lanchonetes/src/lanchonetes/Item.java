package lanchonetes;

public class Item {
	
	private int codigo;
	private String nome;
	private double preço;
	
	public Item(String nome, double preço, int codigo) {
		this.nome = nome;
		this.preço = preço;
		this.codigo = codigo;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public double getPreço() {
		return preço;
	}

	public void setPreço(double preço) {
		this.preço = preço;
	}
	
	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}

	public void apresentar() {
		System.out.println("Nome do Item; "+nome+", Preço: R$ "+preço+", Codigo do Item");
	}
}
