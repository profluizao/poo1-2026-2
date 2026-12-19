package Dominio;

public class Estagiario extends BasePrestador{
    private Double valorBolsa;
    private int cargaHorariaSemanal;
    private String areaEstagio;

    public Double getValorBolsa() {
        return valorBolsa;
    }

    public void setValorBolsa(Double valorBolsa) {
        this.valorBolsa = valorBolsa;
    }

    public int getCargaHorariaSemanal() {
        return cargaHorariaSemanal;
    }

    public void setCargaHorariaSemanal(int cargaHorariaSemanal) {
        this.cargaHorariaSemanal = cargaHorariaSemanal;
    }

    public String getAreaEstagio() {
        return areaEstagio;
    }

    public void setAreaEstagio(String areaEstagio) {
        this.areaEstagio = areaEstagio;
    }

    @Override
    public void exibir() {
        String msg =  "Estagiario [codigo=" + codigo + ", valorBolsa=" + valorBolsa + ", email=" + email + ", nome=" + nome
                + ", cargaHorariaSemanal=" + cargaHorariaSemanal + ", telefone=" + telefone + ", cpf=" + cpf
                + ", areaEstagio=" + areaEstagio + ", endereco=" + endereco + "]";
        System.out.println(msg);
    }

    public Estagiario(){}

    public Estagiario(int codigo, String nome, String cpf, String email, String telefone, String endereco,
            Double valorBolsa, int cargaHorariaSemanal, String areaEstagio) {
        super(codigo, nome, cpf, email, telefone, endereco);
        this.valorBolsa = valorBolsa;
        this.cargaHorariaSemanal = cargaHorariaSemanal;
        this.areaEstagio = areaEstagio;
    }

    
    
    
    
}
