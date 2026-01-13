package exemplo2;

public class TesteAnimal {
	public static void main(String[] args) {

		Animal cachorro = new Cachorro(" Cachorro - Zeus");
		cachorro.emitirSom(); /*Chamando de dentro do Cachorro*/
		cachorro.dormir(); /*Chamando de dentro do Animal*/
		
		
		System.out.println("-------------------------------------------");
		
		Animal gato = new Gato(" Gato -> Mingua");
		gato.emitirSom();
		gato.dormir();
		
		
		System.out.println("-------------------------------------------");
		
		Animal passaro = new Passarinho("Passáro -> canário");
		passaro.emitirSom();
		passaro.dormir();
		
	}

}
