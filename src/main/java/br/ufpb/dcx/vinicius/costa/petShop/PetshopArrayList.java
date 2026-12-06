package br.ufpb.dcx.vinicius.costa.petShop;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class PetshopArrayList implements PetshopOperacoes {

    private final List<Pet> pets = new ArrayList<>();
    private final String nomeArquivo;

    public PetshopArrayList(String nomeArquivo) {
        this.nomeArquivo = nomeArquivo;
    }

    // ------------------------------------------------------------------
    // Operacoes do sistema (cadastro, pesquisa, remocao)
    // ------------------------------------------------------------------

    /**
     * Cadastro com excecao: se ja existe um pet com o mesmo codigo, lanca PetshopException.
     * O contains() usa o equals() da classe Pet (que compara pelo codigo) - Req. 1 em acao.
     */
    @Override
    public void cadastrar(Pet pet) throws PetshopException {
        if (pets.contains(pet)) {
            throw new PetshopException("Ja existe um pet cadastrado com o codigo " + pet.getCodigo() + ".");
        }
        pets.add(pet);
    }

    @Override
    public Pet pesquisarPorCodigo(String codigo) throws PetshopException {
        for (Pet p : pets) {
            if (p.getCodigo().equalsIgnoreCase(codigo.trim())) {
                return p;
            }
        }
        throw new PetshopException("Nenhum pet encontrado com o codigo " + codigo.trim().toUpperCase() + ".");
    }

    @Override
    public List<Pet> pesquisarPorNome(String nome) throws PetshopException {
        List<Pet> encontrados = new ArrayList<>();
        for (Pet p : pets) {
            if (p.getNome().toLowerCase().contains(nome.trim().toLowerCase())) {
                encontrados.add(p);
            }
        }
        if (encontrados.isEmpty()) {
            throw new PetshopException("Nenhum pet encontrado com o nome \"" + nome.trim() + "\".");
        }
        return encontrados;
    }

    @Override
    public void remover(String codigo) throws PetshopException {
        Pet p = pesquisarPorCodigo(codigo); // ja lanca excecao se nao existir
        pets.remove(p);
    }

    @Override
    public List<Pet> listarTodos() {
        // devolve uma copia para quem chama nao mexer direto na lista interna
        return new ArrayList<>(pets);
    }

    // ------------------------------------------------------------------
    // Req. 4: persistencia em arquivo texto
    // ------------------------------------------------------------------

    /** Grava todos os pets no arquivo, uma linha por pet (sobrescreve o arquivo anterior). */
    @Override
    public void salvar() throws IOException {
        try (BufferedWriter bw = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(nomeArquivo), StandardCharsets.UTF_8))) {
            for (Pet p : pets) {
                bw.write(p.toLinhaArquivo());
                bw.newLine();
            }
        }
    }

    /**
     * Le o arquivo linha por linha e recria os objetos.
     * Se o arquivo ainda nao existe (primeira execucao), simplesmente nao carrega nada.
     * Linhas em branco, mal formatadas ou duplicadas sao ignoradas (assim o arquivo pode
     * ser editado a mao sem derrubar o programa).
     */
    @Override
    public void carregar() throws IOException {
        File arquivo = new File(nomeArquivo);
        if (!arquivo.exists()) {
            return;
        }
        pets.clear();
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(arquivo), StandardCharsets.UTF_8))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                if (linha.trim().isEmpty()) {
                    continue;
                }
                try {
                    Pet pet = criarPetDaLinha(linha);
                    cadastrar(pet); // reaproveita a validacao de codigo repetido
                } catch (PetshopException | IllegalArgumentException e) {
                    System.out.println("Aviso: linha ignorada no arquivo (" + e.getMessage() + "): " + linha);
                }
            }
        }
    }

    /** Transforma uma linha do arquivo em um objeto Cachorro ou Gato. */
    private Pet criarPetDaLinha(String linha) {
        String[] campos = linha.split(";");
        if (campos.length != 6) {
            throw new IllegalArgumentException("numero de campos invalido");
        }
        String tipo = campos[0].trim().toUpperCase();
        String codigo = campos[1].trim();
        String nome = campos[2].trim();
        String dono = campos[3].trim();
        int idade = Integer.parseInt(campos[4].trim()); // NumberFormatException e um IllegalArgumentException
        String extra = campos[5].trim();

        if (tipo.equals("CACHORRO")) {
            return new Cachorro(codigo, nome, dono, idade, extra);
        } else if (tipo.equals("GATO")) {
            return new Gato(codigo, nome, dono, idade, Boolean.parseBoolean(extra));
        }
        throw new IllegalArgumentException("tipo desconhecido: " + tipo);
    }
}
