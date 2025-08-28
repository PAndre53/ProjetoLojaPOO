import java.util.ArrayList;

public class Loja implements ICadastro {
    //ATRIBUTOS
    private ArrayList<Cliente> clientes;
    private ArrayList<Funcionario> funcionarios;
    private ArrayList<Venda> vendas;
    private Estoque estoque;
    //CONSTRUTOR
    public Loja(){
        this.clientes = new ArrayList<>();
        this.funcionarios = new ArrayList<>();
        this.vendas = new ArrayList<>();
        this.estoque = new Estoque();
    }

    @Override
    public void cadastrarCliente(String nome, String cpf, String rua, String numero, String bairro, String cidade, String estado, String cep) {
        //CRIAR O OBJETO ENDERECO
        Endereco endereco = new Endereco(rua, numero, bairro, cidade, estado, cep);
        //CRIAR O OBJETO CLIENTE
        Cliente cliente = new Cliente(nome, cpf, endereco);
        //ADICIONAR O CLIENTE NA LISTA DE CLIENTES
        clientes.add(cliente);
        //MENSAGEM
        System.out.println("Cliente "+nome+" cadastrado com sucesso.");
    }

    @Override
    public void cadastrarFuncionario(String nome, String cpf, String rua, String numero, String bairro, String cidade, String estado, String cep, String cargo, double salario) {
        //INSTANCIAR O ENDERECO
        Endereco endereco = new Endereco(rua, numero, bairro, cidade, estado, cep);
        //INSTANCIAR O FUNCIONÁRIO
        Funcionario funcionario = new Funcionario(nome, cpf, endereco, cargo, salario);
        //ADICIONAR O FUNCIONARIO NA LISTA FUNCIONARIOS
        funcionarios.add(funcionario);
        //MENSAGEM
        System.out.println("Funcionario "+nome+" cadastrado com sucesso.");
    }

    @Override
    public void cadastrarCamiseta(String nome, double preco, String tamanho, int quantidadeEstoque) {
        //INSTANCIAR A CAMISETA
        Camiseta camiseta = new Camiseta(nome, preco, tamanho, quantidadeEstoque);
        //CHAMAR O MÉTODO ADICIONAR CAMISETA QUE FICA DENTRO DO ESTOQUE
        estoque.adicionarCamiseta(camiseta);
    }

    @Override
    public void cadastrarCalca(String nome, double preco, String tamanho, int quantidadeEstoque) {
        //INSTANCIAR CALÇA
        Calca calca = new Calca(nome, preco, tamanho, quantidadeEstoque);
        //ADICIONAR A CALÇA NO ESTOQUE USANDO O METODO ADICIONARCALCA
        estoque.adicionarCalca(calca);
    }
    //MÉTODO REALIZAR VENDAS
    public void realizarVenda (Venda v){
        v.finalizarVenda(); //primeiro finalizamos a venda.
        
        //VERIFICAR SE A VENDA É VALIDA
        if(v.getTotal()>0){
            //Adicionar a venda ao histórico geral da loja
            this.vendas.add(v);
            //Conectamos a venda ao cliente.
            Cliente clienteDaVenda = v.getCliente(); //obtem o cliente da venda/compra.
            if(clienteDaVenda!=null){
                clienteDaVenda.adicionarCompra(v); //adicionando a venda ao historico do cliente.
            }
            System.out.println("Venda registrada com sucesso no historico da loja e do cliente.");
            System.out.println(v.exibirDetalhes());
        }
    }
    //MÉTODO PARA LISTAR CLIENTES
    public void listarClientes(){
        System.out.println("--- Lista de Clientes ---");
        if(clientes.isEmpty()){
            System.out.println("Nenhum cliente cadastrado.");
        }else{
            for(Cliente c : clientes){
                System.out.println(c.exibirDetalhes());
            }
        }
      }
    //MÉTODO PARA LISTAR FUNCIONÁRIOS
    public void listarFuncionarios(){
        System.out.println("--- Lista de Funcionarios ---");
        if(funcionarios.isEmpty()){
            System.out.println("Nenhum funcionario cadastrado.");
        }else{
            for(Funcionario f : funcionarios){
                System.out.println(f.exibirDetalhes());
            }
        }
    }
    //MÉTODO PARA LISTAR VENDAS
    public void listarVendas(){
        System.out.println("--- Historico de Vendas da Loja ---");
        if(funcionarios.isEmpty()){
            System.out.println("Nenhuma venda registrada.");
        }else{
            for(Venda v : vendas){
                System.out.println(v.exibirDetalhes());
            }
        }
    }
    //MÉTODO PARA BUSCAR CLIENTE POR CPF
    public Cliente buscarClientePorCpf(String cpf){
        for(Cliente c : clientes){
            if(c.getCpf().equals(cpf)){
                return c;
            }
        }
        return null;
    }
    //MÉTODO PARA BUSCAR FUNCIONÁRIO POR CPF
    public Funcionario buscarFuncionarioPorCpf(String cpf){
        for(Funcionario f : funcionarios){
            if(f.getCpf().equals(cpf)){
                return f;
            }
        }
        return null;
    }
    
    public Camiseta buscarCamisetaPorNome(String nome){
        return estoque.buscarCamisetaPorNome(nome);
    }
    
    public Calca buscarCalcaPorNome(String nome){
        return estoque.buscarCalcaPorNome(nome);
    }
    
    public void consultarEstoqueCamisetas(){
        estoque.consultarEstoqueCamisetas();
    }
    
    public void consultarEstoqueCalcas(){
        estoque.consultarEstoqueCalcas();
    }
    
    public void reporEstoqueCamiseta(String nome, int quantidade){
        estoque.reporEstoqueCamiseta(nome, quantidade);
    }
    
    public void reporEstoqueCalca(String nome, int quantidade){
        estoque.reporEstoqueCalca(nome, quantidade);
    }
}
