public class Cliente extends Pessoa implements Autenticavel {
    private String senhaCliente;

    public Cliente(String nome, String cpf, String senha) {
        super(nome, cpf);
        this.senhaCliente = senha;
    }

    @Override
    public boolean login(String senha) {
        return this.senhaCliente.equals(senha);
    }
}

