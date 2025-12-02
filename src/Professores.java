import java.sql.SQLData;
import java.time.LocalDate;

public class Professores {
    private int id;
    private String nome;
    private String cpf;
    private String estado;
    private String cidade;
    private String estado_civil;
    private double salario;

    public Professores(String nome, String cpf, String estado, String cidade, String estado_civil, double salario) {
        this.nome = nome;
        this.cpf = cpf;
        this.estado = estado;
        this.cidade = cidade;
        this.estado_civil = estado_civil;
        this.salario = salario;
    }

    public Professores(int id, String nome, String cpf, String estado, String cidade, String estado_civil, double salario) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.estado = estado;
        this.cidade = cidade;
        this.estado_civil = estado_civil;
        this.salario = salario;
    }

    public int getId() {
        return id;
    }
    public String getNome() {
        return nome;
    }
    public String getCpf() {
        return cpf;
    }
    public String getEstado() {
        return estado;
    }
    public String getCidade() {
        return cidade;
    }
    public String getEstado_civil() {
        return estado_civil;
    }
    public double getSalario() {
        return salario;
    }


    public void setId(int id) {
        this.id = id;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
    public void setCidade(String cidade) {
        this.cidade = cidade;
    }
    public void setEstado(String estado) {
        this.estado = estado;
    }
    public void setEstado_civil(String estado_civil) {
        this.estado_civil = estado_civil;
    }
    public void setSalario(double salario) {
        this.salario = salario;
    }

}

