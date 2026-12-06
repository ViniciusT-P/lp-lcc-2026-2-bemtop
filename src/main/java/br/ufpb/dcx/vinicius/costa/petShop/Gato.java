package br.ufpb.dcx.vinicius.costa.petShop;
public class Gato extends Pet {

    private boolean castrado;

    public Gato(String codigo, String nome, String dono, int idade, boolean castrado) {
        super(codigo, nome, dono, idade);
        this.castrado = castrado;
    }

    public boolean isCastrado() {
        return castrado;
    }

    public void setCastrado(boolean castrado) {
        this.castrado = castrado;
    }

    @Override
    public String getTipo() {
        return "GATO";
    }

    @Override
    public String getDadoEspecifico() {
        // gravado como "true" ou "false" no arquivo
        return String.valueOf(castrado);
    }

    @Override
    public String getDescricaoEspecifica() {
        return castrado ? "Castrado" : "Nao castrado";
    }
}
