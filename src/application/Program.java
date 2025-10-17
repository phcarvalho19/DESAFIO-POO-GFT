package application;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import model.entities.Apartamento;
import model.entities.Casa;
import model.entities.Imovel;
import model.entities.Proprietário;

public class Program {

    private static Scanner sc = new Scanner(System.in);
    private static List<Imovel> imoveis = new ArrayList<>();

    public static void main(String[] args) {
        int opcao = 1; 
        do {
            exibirMenu();
            try {
                opcao = sc.nextInt();
                sc.nextLine(); 

                switch (opcao) {
                    case 1:
                        cadastrarImovel();
                        break;
                    case 2:
                        listarImoveis();
                        break;
                    case 3:
                        alterarStatusAluguel();
                        break;
                    case 4:
                        calcularValorTotalAluguel();
                        break;
                    case 5:
                        deletarImovel();
                        break;
                  
                    case 6:
                        listarImoveisAlugados();
                        break;
                    case 0:
                        System.out.println("Saindo do sistema...");
                        break;
                    default:
                        System.out.println("Opção inválida. Tente novamente.");
                }
            } catch (InputMismatchException e) {
                System.out.print(" Entrada inválida. Por favor, digite apenas o número da opção.");
                sc.nextLine(); 
                opcao = 1; 
            }

        } while (opcao != 0);

        sc.close();
    }

    public static void exibirMenu() {
        System.out.println("\n-- SISTEMA DE ALUGUEL DE IMÓVEIS --");
        System.out.println("1. Cadastrar Imóvel");
        System.out.println("2. Listar Todos os Imóveis"); 
        System.out.println("3. Alugar Imóvel");
        System.out.println("4. Calcular Valor do Aluguel");
        System.out.println("5. Deletar Imóvel");
        System.out.println("6. Listar Apenas Imóveis Alugados"); 
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }

    public static void cadastrarImovel() {
        try {
            System.out.print("Tipo de imóvel (1 - Casa, 2 - Apartamento): ");
            int tipo = sc.nextInt();
            sc.nextLine();

            if (tipo != 1 && tipo != 2) {
                System.out.println("Tipo de imóvel inválido. Operação cancelada.");
                return;
            }

            System.out.print("Endereço: ");
            String endereco = sc.nextLine();
            System.out.print("Número do endereço: ");
            String numero = sc.nextLine();
            System.out.print("Valor do aluguel mensal: ");
            double valorAluguel = sc.nextDouble();
            sc.nextLine();
            
            if (valorAluguel <= 0) {
               
                throw new IllegalArgumentException("O valor do aluguel deve ser um número positivo.");
            }

            System.out.println("-- Dados do Proprietário --");
            System.out.print("Nome: ");
            String nomeProp = sc.nextLine();
            System.out.print("Telefone: ");
            String telProp = sc.nextLine();
            System.out.print("CPF: ");
            String cpfProp = sc.nextLine();

            Proprietário prop = new Proprietário(nomeProp, telProp, cpfProp);

            if (tipo == 1) {
                Casa casa = new Casa(endereco, numero, valorAluguel, prop);
                imoveis.add(casa);
            } else {
                System.out.print("Número do Apartamento: ");
                int numApto = sc.nextInt();
                sc.nextLine();
                Apartamento apto = new Apartamento(endereco, numero, numApto, valorAluguel, prop);
                imoveis.add(apto);
            }
            System.out.println("Imóvel cadastrado com sucesso!");

        } catch (InputMismatchException e) {
            System.out.print(" Tipo de dado incorreto.");
            sc.nextLine(); 
        } catch (IllegalArgumentException e) {
            System.out.print(" Parâmetros inválidos.");
        }
    }

    public static void listarImoveis() {
        if (imoveis.isEmpty()) {
            System.out.println("Nenhum imóvel cadastrado.");
            return;
        }
        System.out.println("--- LISTA DE TODOS OS IMÓVEIS ---");
        for (int i = 0; i < imoveis.size(); i++) {
            Imovel imovel = imoveis.get(i);
            String tipo = (imovel instanceof Casa) ? "Casa" : "Apartamento";
            System.out.println("Índice: " + i);
            System.out.println("Tipo: " + tipo);
            System.out.println("Endereço: " + imovel.getEndereco() + ", " + imovel.getNumero());
            System.out.println("Proprietário: " + imovel.getProprietário().getNome() + " | Contato: " + imovel.contatoProprietario());
            System.out.println("Status: " + imovel.getStatus());
            System.out.println("-------------------------");
        }
    }
    public static void listarImoveisAlugados() {
        List<Imovel> imoveisAlugados = new ArrayList<>();
        
        for (Imovel imovel : imoveis) {
            if (imovel.estaAlugado()) {
                imoveisAlugados.add(imovel);
            }
        }    
        if (imoveisAlugados.isEmpty()) {
            System.out.println("Nenhum imóvel alugado.");
            return;
        }
        
        System.out.println(" ---LISTA DE IMÓVEIS ALUGADOS--- ");
        for (Imovel imovel : imoveisAlugados) {
            int indiceOriginal = imoveis.indexOf(imovel); 
            String tipo = (imovel instanceof Casa) ? "Casa" : "Apartamento";

            System.out.println("Índice no sistema: " + indiceOriginal);
            System.out.println("Tipo: " + tipo);
            System.out.println("Endereço: " + imovel.getEndereco() + ", " + imovel.getNumero());
            System.out.println("Proprietário: " + imovel.getProprietário().getNome() + " | Contato: " + imovel.contatoProprietario());
            System.out.println("Status: " + imovel.getStatus());
            System.out.println("-------------------------");
        }
    }
    public static void alterarStatusAluguel() {
        listarImoveis();
        if (imoveis.isEmpty()) return;
        
        try {
            System.out.print("Digite o índice do imóvel para alugar: ");
            int indice = sc.nextInt();
            sc.nextLine();

            Imovel imovel = imoveis.get(indice);

            if (imovel.estaAlugado()) {
                imovel.desocupar();
                System.out.println("Imóvel agora está disponível.");
            } else {
                imovel.alugar();
                System.out.println("Imóvel foi alugado.");
            }
        } catch (InputMismatchException e) {
            System.out.print(" O índice deve ser um número inteiro.");
            sc.nextLine(); 
        } catch (IndexOutOfBoundsException e) {
            System.out.print(" Índice inválido.");
        }
    }

    public static void calcularValorTotalAluguel() {
        listarImoveis();
        if (imoveis.isEmpty()) return;

        try {
            System.out.print("Digite o índice do imóvel: ");
            int indice = sc.nextInt();
            
            Imovel imovel = imoveis.get(indice);
            
            System.out.print("Digite a quantidade de meses: ");
            int meses = sc.nextInt();
            sc.nextLine();
            
            if (meses <= 0) {
                throw new IllegalArgumentException("A quantidade de meses deve ser maior que zero.");
            }
            double valorTotal = imovel.calcularAluguel(meses);
            System.out.printf("O valor total do aluguel para "+meses +" meses é: R$ %.2f", valorTotal);

        } catch (InputMismatchException e) {
            System.out.print(" Entrada inválida.");
            sc.nextLine(); 
        } catch (IndexOutOfBoundsException e) {
            System.out.print(" Índice inválido.");
        } catch (IllegalArgumentException e) {
            System.out.print(" Parâmetros inválidos.");
        }
    }
    public static void deletarImovel() {
        listarImoveis();
        if (imoveis.isEmpty()) return;

        try {
            System.out.print("Digite o índice do imóvel que deseja deletar: ");
            int indice = sc.nextInt();
            sc.nextLine();
            imoveis.remove(indice);
            System.out.println("Imóvel deletado com sucesso.");
            
        } catch (InputMismatchException e) {
            System.out.print(" O índice deve ser um número inteiro.");
            sc.nextLine(); 
        } catch (IndexOutOfBoundsException e) {
            System.out.print(" Índice inválido.");
        }
    }
} 
    