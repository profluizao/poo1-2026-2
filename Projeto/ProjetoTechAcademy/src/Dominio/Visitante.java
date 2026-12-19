package Dominio;

public class Visitante extends BasePrestador {
    private String motivoVisita;
    private int crachaNumero;
    private String setorVisita;

    public String getMotivoVisita() {
        return motivoVisita;
    }
    public void setMotivoVisita(String motivoVisita) {
        this.motivoVisita = motivoVisita;
    }
    public int getCrachaNumero() {
        return crachaNumero;
    }
    public void setCrachaNumero(int crachaNumero) {
        this.crachaNumero = crachaNumero;
    }
    public String getSetorVisita() {
        return setorVisita;
    }
    public void setSetorVisita(String setorVisita) {
        this.setorVisita = setorVisita;
    }
    @Override
    public void exibir() {
        String msg =  "Visitante [codigo=" + codigo + ", motivoVisita=" + motivoVisita + ", email=" + email + ", nome=" + nome
                + ", crachaNumero=" + crachaNumero + ", telefone=" + telefone + ", cpf=" + cpf + ", setorVisita="
                + setorVisita + ", endereco=" + endereco + "]";
        System.out.println(msg);
    }

    public Visitante(int codigo, String nome, String cpf, String email, String telefone, String endereco,
            String motivoVisita, int crachaNumero, String setorVisita) {
        super(codigo, nome, cpf, email, telefone, endereco);
        this.motivoVisita = motivoVisita;
        this.crachaNumero = crachaNumero;
        this.setorVisita = setorVisita;
    }
}
