package lanchonetes;

public class Main {

	public static void main(String[] args) {
		
		System.out.println("Increva - se no Canal: ");
		
		Item item1 = new Item("Passaporte de Carne de Boi", 12.99, 1);
		Item item2 = new Item("Passaporte de Frango", 12.99, 2);
		Item item3 = new Item("Coca-Cola", 5.99, 1);
		Item item4 = new Item("Guarana", 12.99, 1);
		
		Carrinho c = new Carrinho();
		c.adicionarItem(item2);
		c.adicionarItem(item1);
		c.adicionarItem(item3);
		c.adicionarItem(item4);
		
		c.calcularPreco();
	}

}
