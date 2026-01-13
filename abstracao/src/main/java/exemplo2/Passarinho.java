package exemplo2;

public class Passarinho extends Animal {

	public Passarinho(String nome) {
		super(nome);
	}

	@Override
	public void emitirSom() {
		System.out.println(" passarinho piuu");
	}
	
	@Override
	public void dormir() {
		System.out.println(" passáro está dormindo na arvore");
	}



}
