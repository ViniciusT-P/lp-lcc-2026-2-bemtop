package br.ufpb.dcx.vinicius.costa.petShop;
import java.io.IOException;
import java.util.List;


 */
public interface PetshopOperacoes {

    void cadastrar(Pet pet) throws PetshopException;


    Pet pesquisarPorCodigo(String codigo) throws PetshopException;


    List<Pet> pesquisarPorNome(String nome) throws PetshopException;

    void remover(String codigo) throws PetshopException;

    List<Pet> listarTodos();


    void salvar() throws IOException;


    void carregar() throws IOException;
}
