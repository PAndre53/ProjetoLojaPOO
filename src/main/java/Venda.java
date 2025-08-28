import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

 class Venda {
    //ATRIBUTOS
     private Cliente cliente;
     private Funcionario funcionario;
     private ArrayList<Camiseta> camisetas;
     private ArrayList<Calca> calcas;
     private LocalDateTime data;
     private double total;
     //CONSTRUTOR
     public Venda (Cliente cliente, Funcionario funcionario){
         this.cliente = cliente;
         this.funcionario = funcionario;
         this.camisetas = new ArrayList<>();
         this.calcas = new ArrayList<>();
         this.data = LocalDateTime.now();
         this.total = 0.0;
     }
     //MÉTODOS GETTER PARA TOTAL CLIENTE E FUNCIONÁRIO
     public double getTotal(){return this.total;}
     public Cliente getCliente(){return this.cliente;}
     public Funcionario getFuncionario(){return this.funcionario;}
     //CRIAR DEPOIS MÉTODOS PARA ADICIONAR PRODUTOS
     public void adicionarCamiseta(Camiseta c, int quant){
         if(c.diminuirEstoque(quant)){
             for(int i=0; i<quant; i++){
                 this.camisetas.add(c);
             }
             this.total+=c.getPreco()*quant;
             System.out.println(quant+"x "+c.getNome()+" adicionada a venda.");
         }else{
             System.out.println("Erro: não tem estoque para "+c.getNome()+". Disponivel: "+c.getQuantidadeEstoque());
         }
     }
     public void adicionarCalca(Calca c, int quant){
         if(c.diminuirEstoque(quant)){
             for(int i=0; i<quant; i++){
                 this.calcas.add(c);
             }
             this.total+=c.getPreco()*quant;
             System.out.println(quant+"x "+c.getNome()+" adicionada a venda.");
         }else{
             System.out.println("Erro: não tem estoque para "+c.getNome()+". Disponivel: "+c.getQuantidadeEstoque());
         }
     }
     //MÉTODO PARA FINALIZAR A VENDA
     public void finalizarVenda(){
         if(this.total>0){
             System.out.println("Venda finalizada! Total: R$"+String.format("%.2f", total));
         }else{
             System.out.println("Venda cancelada pois nenhum item foi adicionado.");
         }
     }
     
     //MÉTODO EXIBIR DETALHES
     public String exibirDetalhes(){
         //FORMATA A DATA PARA O PADRÃO BRASILEIRO
         String dataFormatada = data.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
         //CABEÇALHO DO RECIBO
         String recibo = "==== RECIBO DE VENDA ====\n";
         recibo+="Data: "+dataFormatada+"\n";
         recibo+="Cliente: "+cliente.getNome()+"\n";
         recibo+="Funcionario: "+funcionario.getNome()+"\n";
         recibo+="--------------------------------\n";
         recibo+="Itens:\n";
         
         //VERIFICAR SE TEM ALGUM ITEM
         if(camisetas.isEmpty() && calcas.isEmpty()){
             recibo+=" Sem itens na venda.\n";
         }else{
             //ADICIONAR CADA CAMISETA NO RECIBO
             for(Camiseta camiseta : camisetas){
                 recibo+=" - Camiseta: "+camiseta.getNome()+" - R$"+String.format("%.2f", camiseta.getPreco())+"\n";
             }
             //ADICIONAR CADA CALÇA NO RECIBO
             for(Calca calca : calcas){
                 recibo+=" - Calca: "+calca.getNome()+" - R$"+String.format("%.2f", calca.getPreco())+"\n";
             }
         }
         //ADICIONAR O TOTAL NO RODAPÉ
         recibo+="-------------------------------------------------\n";
         recibo+="TOTAL: R$"+String.format("%.2f",total)+"\n";
         recibo+="-------------------------------------------------\n";
         
         return recibo;
     }
}
