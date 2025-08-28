package App;

import java.util.Scanner;

public class CalculadoraDeDespesas {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		double totalDespesas = 0;
		double valorDespesa = 1; //Inicializa com um valor diferente de 0
		int contador = 0;
		
		System.out.println("Bem-vindo(a) ao Gerenciador de Despesas Mensais!");
		System.out.println("Digite o valor de cada despesa.");
		System.out.println("Quando terminar, digite 0 para ver o total.");
		
		//O loop continua enquanto o valor digitado não for 0
		while (valorDespesa != 0) {
			System.out.println("Digite o valor da despesa (ou 0 para finalizar): R$ ");
			
			//Verifica se a entrada é um número
			if(scanner.hasNextDouble()) {
				valorDespesa = scanner.nextDouble();
				
				//Se o valor for maior que 0, adiciona ao total e conta
				if (valorDespesa > 0) {
					totalDespesas += valorDespesa;
					contador++;
				} else if (valorDespesa < 0) {
					System.out.println("entrada inválida. Por favor, digite um número.");
					scanner.next(); //Limpa o buffer do scanner para evitar loop infinito
				}
			}
			//Exibe o resumo somente se alguma despesa foi registrada
			System.out.println("\n----------------------------------");
			if (contador > 0) {
				System.out.printf("Você registrou %d despesa(s) no total.\n", contador);
				System.out.printf("O total de despesas é: R$ %.2f\n", totalDespesas);
			} else {
				System.out.println("Nenhuma despesa foi registrada.");
			}
			System.out.println("------------------------------------");
			
		}
		scanner.close();
	}	
}