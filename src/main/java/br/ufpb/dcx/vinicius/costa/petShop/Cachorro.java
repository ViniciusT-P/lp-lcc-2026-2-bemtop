package br.ufpb.dcx.vinicius.costa.petShop;
public class Cachorro extends Pet {

    private String porte;

    public Cachorro(String codigo, String nome, String dono, int idade, String porte) {
        super(codigo, nome, dono, idade);
        this.porte = porte;
    }

    public String getPorte() {
        return porte;
    }

    public void setPorte(String porte) {
        this.porte = porte;
    }

    @Override
    public String getTipo() {
        return "CACHORRO";
    }

    @Override
    public String getDadoEspecifico() {
        return porte;
    }
}
