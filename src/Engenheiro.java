public class Engenheiro extends Funcionario {

    public Engenheiro(String nome, double salarioBase) {
        super(nome, nome, salarioBase);
    }

    @Override
    public double calcSalario() {
        return this.salarioBase + comissao();
    }

    @Override
    public double comissao() {
        return this.salarioBase * 0.1;
    }
}