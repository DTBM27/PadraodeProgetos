public class Secretario extends Funcionario {

    public Secretario(String nome, double salarioBase) {
        super(nome, nome, salarioBase);
    }

    @Override
    public double calcSalario() {
        return this.salarioBase; 
    }
}