package pacote_corrida;
import java.util.Random;
public class Carros {
	Random rd=new Random();
	
	private String carro="#";
	private int distancia1=0,velocidade1;
	private int distancia2=0,velocidade2;
	
	/**
	 * inicia a corrida erepete até que algum dos carros vença a corrida
	 */
	public void iniciarCorrida() {
		while(distancia1 <40 && distancia2<40) {
		chao1();
		calcularDistancia1();
		chao2();
		calcularDistancia2();
		}
		
		if(distancia1>distancia2) {
			System.out.println(" carro 1 ganhou ");
		}else if(distancia2>distancia1) {
			System.out.println("carro 2 ganhou");
		}else {
			System.out.println("empate");
		}
	}
	/**
	 * faz com que o carro1 se "mova" pela pista 
	 */
	public  void chao1() {
		System.out.println("----------------------------------------");
		for(int i=0;i<distancia1;i++) {
			System.out.print(" ");
			}
		System.out.println(carro);
	}
	/**
	 * faz com que o carro2 se "mova" pela pista
	 */
	public  void chao2() {
		
		for(int i=0;i<distancia2;i++) {
			System.out.print(" ");
			}
		System.out.println(carro);
		System.out.print("----------------------------------------\n\n");	
	}
	/**
	 * verifica se o carro1 já não venceu a corrida se não  sorteia a nova velocidade,
	 * e atualiza a distancia
	 */
	public void calcularDistancia1() {
		if (distancia1<40) {
			velocidade1=rd.nextInt(1,4);
			distancia1+=velocidade1;
		}
			
	
		
	}
	/**
	 *  verifica se o carro2 já não venceu a corrida se não sorteia a nova velocidade,
	 *   e atualiza a distancia
	 */
	public void calcularDistancia2() {
		if (distancia2<40) {
			velocidade2=rd.nextInt(1,4);
			distancia2+=velocidade2;
		}
		
	}
}
