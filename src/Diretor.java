public class Diretor extends Funcionario implements Autenticavel {
    public Diretor(String nome, double salarioBase) {
        super(nome, nome, salarioBase);
    }    
    @Override
    public double calcSalario() {
        return this.salarioBase * 3; 
    }

    @Override
    public boolean login(String senha) {
        return "1234".equals(senha); 
    }
}