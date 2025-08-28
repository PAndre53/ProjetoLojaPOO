
public interface ICadastro {
    //QUATRO CONTRATOS
    //CADASTRAR CLIENTE
    void cadastrarCliente(String nome, String cpf, String rua, String numero, String bairro, String cidade, String estado, String cep);
    //CADASTRAR FUNCIONÁRIO
    void cadastrarFuncionario(String nome, String cpf, String rua, String numero, String bairro, String cidade, String estado, String cep, String cargo, double salario);
    //CADASTRAR CAMISETA
    void cadastrarCamiseta(String nome, double preco, String tamanho, int quantidadeEstoque);
    //CADASTRAR CALÇA
    void cadastrarCalca(String nome, double preco, String tamanho, int quantidadeEstoque);
}
