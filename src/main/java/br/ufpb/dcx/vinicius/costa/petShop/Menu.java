package br.ufpb.dcx.vinicius.costa.petShop;
import br.ufpb.dcx.vinicius.costa.petShop.PetshopArrayList;
import br.ufpb.dcx.vinicius.costa.petShop.PetshopOperacoes;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

/**
 * Req. 5: classe do programa principal, com o menu de texto.
 * Req. 3: aqui a PetshopException e tratada com try/catch.
 */
public class Menu {

    private static final String ARQUIVO = "pets.txt";

    private final PetshopOperacoes petshop = new PetshopArrayList(ARQUIVO);
    private final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        new Menu().executar();
    }

    private void executar() {
        // Req. 4: recupera os dados do arquivo logo no inicio
        try {
            petshop.carregar();
            System.out.println("Dados carregados de " + ARQUIVO + ".");
        } catch (IOException e) {
            System.out.println("Nao foi possivel ler o arquivo: " + e.getMessage());
        }

        int opcao = -1;
        while (opcao != 0) {
            mostrarMenu();
            opcao = lerInteiro("Escolha uma opcao: ");
            switch (opcao) {
                case 1:
                    cadastrarCachorro();
                    break;
                case 2:
                    cadastrarGato();
                    break;
                case 3:
                    pesquisarPorCodigo();
                    break;
                case 4:
                    pesquisarPorNome();
                    break;
                case 5:
                    listarTodos();
                    break;
                case 6:
                    removerPet();
                    break;
                case 7:
                    salvarDados();
                    break;
                case 0:
                    // Req. 4: salva ao sair
                    salvarDados();
                    System.out.println("Ate logo!");
                    break;
                default:
                    System.out.println("Opcao invalida.");
            }
        }
    }

    private void mostrarMenu() {
        System.out.println();
        System.out.println("===== PETSHOP =====");
        System.out.println("1 - Cadastrar cachorro");
        System.out.println("2 - Cadastrar gato");
        System.out.println("3 - Pesquisar pet por codigo");
        System.out.println("4 - Pesquisar pet por nome");
        System.out.println("5 - Listar todos os pets");
        System.out.println("6 - Remover pet");
        System.out.println("7 - Salvar dados");
        System.out.println("0 - Salvar e sair");
    }

    // ---------------- operacoes ----------------

    private void cadastrarCachorro() {
        String codigo = lerTexto("Codigo: ");
        String nome = lerTexto("Nome: ");
        String dono = lerTexto("Dono: ");
        int idade = lerInteiro("Idade: ");
        String porte = lerTexto("Porte (PEQUENO/MEDIO/GRANDE): ").toUpperCase();

        try {
            petshop.cadastrar(new Cachorro(codigo, nome, dono, idade, porte));
            System.out.println("Cachorro cadastrado com sucesso!");
        } catch (PetshopException e) {
            // Req. 3: tratamento da excecao (codigo repetido)
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void cadastrarGato() {
        String codigo = lerTexto("Codigo: ");
        String nome = lerTexto("Nome: ");
        String dono = lerTexto("Dono: ");
        int idade = lerInteiro("Idade: ");
        String resp = lerTexto("Castrado? (s/n): ");
        boolean castrado = resp.equalsIgnoreCase("s");

        try {
            petshop.cadastrar(new Gato(codigo, nome, dono, idade, castrado));
            System.out.println("Gato cadastrado com sucesso!");
        } catch (PetshopException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void pesquisarPorCodigo() {
        String codigo = lerTexto("Codigo do pet: ");
        try {
            Pet p = petshop.pesquisarPorCodigo(codigo);
            System.out.println(p);
        } catch (PetshopException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void pesquisarPorNome() {
        String nome = lerTexto("Nome (ou parte do nome): ");
        try {
            List<Pet> achados = petshop.pesquisarPorNome(nome);
            for (Pet p : achados) {
                System.out.println(p);
            }
        } catch (PetshopException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void listarTodos() {
        List<Pet> todos = petshop.listarTodos();
        if (todos.isEmpty()) {
            System.out.println("Nenhum pet cadastrado.");
            return;
        }
        for (Pet p : todos) {
            System.out.println(p);
        }
    }

    private void removerPet() {
        String codigo = lerTexto("Codigo do pet a remover: ");
        try {
            petshop.remover(codigo);
            System.out.println("Pet removido com sucesso!");
        } catch (PetshopException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void salvarDados() {
        try {
            petshop.salvar();
            System.out.println("Dados salvos em " + ARQUIVO + ".");
        } catch (IOException e) {
            System.out.println("Erro ao salvar o arquivo: " + e.getMessage());
        }
    }

    // ---------------- leitura segura do teclado ----------------

    /** Le um texto. Troca ';' por ',' para nao quebrar o formato do arquivo. */
    private String lerTexto(String mensagem) {
        System.out.print(mensagem);
        if (!scanner.hasNextLine()) { // entrada acabou (ex.: Ctrl+D): encerra com seguranca
            System.out.println();
            System.exit(0);
        }
        return scanner.nextLine().trim().replace(";", ",");
    }

    /** Le um inteiro e repete a pergunta enquanto o usuario digitar algo invalido. */
    private int lerInteiro(String mensagem) {
        while (true) {
            String texto = lerTexto(mensagem);
            try {
                return Integer.parseInt(texto);
            } catch (NumberFormatException e) {
                System.out.println("Digite um numero inteiro valido.");
            }
        }
    }
}
