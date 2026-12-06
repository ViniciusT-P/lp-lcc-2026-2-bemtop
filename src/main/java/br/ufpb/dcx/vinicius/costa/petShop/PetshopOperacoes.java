package br.ufpb.dcx.vinicius.costa.petShop;
import java.io.IOException;
import java.util.List;

/**
 * Req. 2: interface com as operacoes principais do sistema.
 * Req. 3: os metodos que podem dar erro declaram "throws PetshopException".
 */
public interface PetshopOperacoes {

    /** Cadastra um pet. Lanca excecao se ja existir um pet com o mesmo codigo. */
    void cadastrar(Pet pet) throws PetshopException;

    /** Busca um pet pelo codigo. Lanca excecao se nao encontrar. */
    Pet pesquisarPorCodigo(String codigo) throws PetshopException;

    /** Busca pets cujo nome contem o texto informado. Lanca excecao se nao achar nenhum. */
    List<Pet> pesquisarPorNome(String nome) throws PetshopException;

    /** Remove um pet pelo codigo. Lanca excecao se nao encontrar. */
    void remover(String codigo) throws PetshopException;

    /** Devolve todos os pets cadastrados. */
    List<Pet> listarTodos();

    /** Req. 4: grava os dados no arquivo texto. */
    void salvar() throws IOException;

    /** Req. 4: le os dados do arquivo texto (se ele existir). */
    void carregar() throws IOException;
}
