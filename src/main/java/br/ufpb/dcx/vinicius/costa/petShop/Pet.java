package br.ufpb.dcx.vinicius.costa.petShop;
import java.util.Objects;



public abstract class Pet {

    private String codigo;
    private String nome;
    private String dono;
    private int idade;

    public Pet(String codigo, String nome, String dono, int idade) {
        // padroniza o codigo (sem espacos e em maiusculas) para a comparacao funcionar bem
        this.codigo = codigo.trim().toUpperCase();
        this.nome = nome;
        this.dono = dono;
        this.idade = idade;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDono() {
        return dono;
    }

    public void setDono(String dono) {
        this.dono = dono;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }


    public abstract String getTipo();


    public abstract String getDadoEspecifico();


    public String getDescricaoEspecifica() {
        return getDadoEspecifico();
    }


    public String toLinhaArquivo() {
        return getTipo() + ";" + codigo + ";" + nome + ";" + dono + ";" + idade + ";" + getDadoEspecifico();
    }



    @Override
    public int hashCode() {
        return Objects.hash(codigo);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (!(obj instanceof Pet))
            return false;
        Pet outro = (Pet) obj;
        return Objects.equals(codigo, outro.codigo);
    }

    @Override
    public String toString() {
        return "[" + codigo + "] " + getTipo() + " - " + nome + " | Dono: " + dono
                + " | Idade: " + idade + " ano(s) | " + getDescricaoEspecifica();
    }
}
