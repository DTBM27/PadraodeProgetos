// Gerente: É Pessoa, Funcionario, Autenticavel e tem Departamento
public class Gerente extends Funcionario implements Autenticavel, Departamento {
    
    private String senha;
    private String nomeDepartamento;

    public Gerente(String nome, String cpf, double salarioBase, String senha) {
        super(nome, cpf, salarioBase);
        this.senha = senha;
    }

    @Override
    public double calcSalario() {
        return this.salarioBase + 2000.0;
    }

    @Override
    public boolean login(String senha) {
        return this.senha.equals(senha);
    }

    @Override
    public String getNomeDepartamento() {
        return this.nomeDepartamento;
    }

    @Override
    public void setDepartamento(String nomeDepartamento) {
        this.nomeDepartamento = nomeDepartamento;
    }
}