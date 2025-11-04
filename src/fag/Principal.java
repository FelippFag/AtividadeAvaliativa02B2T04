package fag;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import fag.objetos.Carro;

public class Principal {
	
	static List<Carro> garagemCarros = new ArrayList<Carro>();
	static List<String> modeloCarros = new ArrayList<String>();
	static List<String> corCarros = new ArrayList<String>();
	static Scanner scan = new Scanner(System.in);

	public static void main(String[] args) {
		populandoListas();
		menu();
	}
	
	public static void populandoListas() {
		modeloCarros.add("Hatch");
		modeloCarros.add("Sedan");
		modeloCarros.add("SUV");
		modeloCarros.add("Picape");
		
		corCarros.add("Preto");
		corCarros.add("Azul");
		corCarros.add("Prata");
		corCarros.add("Chumbo");
		
		Carro carro1 = new Carro("Civic Lxs 2010", modeloCarros.get(1), corCarros.get(0), 2);
		Carro carro2 = new Carro("Ford Ka 2019", modeloCarros.get(1), corCarros.get(3), 1);
		Carro carro3 = new Carro("Corolla Cross 2021", modeloCarros.get(2), corCarros.get(2), 0);
		
		garagemCarros.add(carro1);
		garagemCarros.add(carro2);
		garagemCarros.add(carro3);
	}
	
	public static void menu() {
		int opcao = 0;
		
		do {
			System.out.println("\n--------------------Garagem de Carros--------------------");
			System.out.println("1 - Mostrar os carros estacionados");
			System.out.println("2 - Cadastrar carro na garagem");
			System.out.println("3 - Remover carro da garagem");
			System.out.println("4 - Filtrar carros por modelo");
			System.out.println("5 - Filtrar carros pela cor");
			opcao = scan.nextInt();
			scan.nextLine();
			validarOpcaoEscolhida(opcao);
		} while(opcao != 0);
	}
	
	public static void validarOpcaoEscolhida(int opcao) {
		switch(opcao) {
			case 0:
				System.out.println("Sistema encerrado! Obrigado por utilizar o sistema de gerenciamento de garagens");
			break;
			case 1:
				mostrarCarrosEstacionados();
			break;
			case 2:
				cadastrarCarroGaragem();
			break;
			case 3:
				removerCarroGaragem();
			break;
			case 4:
				filtrarCarrosPorModelo();
			break;
			case 5:
				filtrarCarrosPelaCor();
			break;
			default:
				System.out.println("Opção inválida! Selecione uma opção válida para executar a ação desejada.");
			break;
		}
	}
	
	public static void mostrarCarrosEstacionados() {
		System.out.println("");
		for(int i = 0; i < garagemCarros.size(); i++) {
			System.out.printf("\n%d - ", i + 1);
			garagemCarros.get(i).mostrarCarroEstacionado();
		}
		System.out.println("");
	}
	
	public static void cadastrarCarroGaragem() {
		Carro carro = cadastrarCarro();
		
		for(int i = 0; i < garagemCarros.size(); i++) {
			if(garagemCarros.get(i).getVaga() == carro.getVaga()) {
				System.out.println("Essa vaga está já sendo utilizada");
				return;
			}
		}
		
		garagemCarros.add(carro);
		System.out.println("Carro cadastrado com sucesso!");
	}
	
	public static Carro cadastrarCarro() {
		Carro carro = new Carro();
		
		System.out.println("Informe o nome do carro: ");
		carro.setNomeCarro(scan.nextLine());
		
		System.out.printf("\nQual é o modelo do carro?\n");
		for(int i = 0; i < modeloCarros.size(); i++) {
			System.out.printf("Modelo %d: %s\n", i + 1, modeloCarros.get(i));
		}
		
		int opcaoModeloCarrosCadastro = scan.nextInt();
		scan.nextLine();
		carro.setModeloCarro(modeloCarros.get(opcaoModeloCarrosCadastro - 1));
		
		System.out.printf("\nQual é a cor do carro?\n");
		for(int i = 0; i < corCarros.size(); i++) {
			System.out.printf("Cor %d: %s\n", i + 1, corCarros.get(i));
		}
		int opcaoCorCarrosCadastro = scan.nextInt();
		scan.nextLine();
		carro.setCorCarro(corCarros.get(opcaoCorCarrosCadastro - 1));
		
		System.out.println("Informe a vaga estacionada: ");
		carro.setVaga(scan.nextInt());
		scan.nextLine();
		
		return carro;
	}
	
	public static void removerCarroGaragem() {
		System.out.println("Selecione a vaga para remover o carro");
		int vagaEscolhida = scan.nextInt();
		boolean vagaInvalida = false;
		
		for(int i = 0; i < garagemCarros.size(); i++) {
			if(garagemCarros.get(i).getVaga() == vagaEscolhida) {
				garagemCarros.remove(i);
				System.out.printf("A vaga %d está disponível de agora em diante.", vagaEscolhida);
				vagaInvalida = true;
				break;
			}
		}
		
		if(vagaInvalida == false) {
			System.out.println("Essa vaga não está preenchida com nenhum carro!");
		}
	}
	
	public static void filtrarCarrosPorModelo() {
		System.out.println("Por qual modelo de carro você quer filtrar?");
		for(int i = 0; i < modeloCarros.size(); i++) {
			System.out.printf("Modelo %d: %s\n", i + 1, modeloCarros.get(i));
		}
		
		int opcaoModeloCarros = scan.nextInt();
		
		for(int i = 0; i < garagemCarros.size(); i++) {
			if(garagemCarros.get(i).getModeloCarro() == modeloCarros.get(opcaoModeloCarros - 1)) {
				System.out.printf("\n%d - ", i + 1);
				garagemCarros.get(i).mostrarCarroEstacionado();
			}
		}
	}
	
	public static void filtrarCarrosPelaCor() {
		System.out.println("Por qual cor de carro você quer filtrar?");
		for(int i = 0; i < corCarros.size(); i++) {
			System.out.printf("Cor %d: %s\n", i + 1, corCarros.get(i));
		}
		
		int opcaoCorCarros = scan.nextInt();
		
		for(int i = 0; i < garagemCarros.size(); i++) {
			if(garagemCarros.get(i).getCorCarro() == corCarros.get(opcaoCorCarros - 1)) {
				System.out.printf("\n%d - ", i + 1);
				garagemCarros.get(i).mostrarCarroEstacionado();
			}
		}
	}

}
