
public class Endereco {
    //ATRIBUTOS
    private String rua;
    private String numero;
    private String bairro;
    private String cidade;
    private String estado;
    private String cep;
    
    //CONSTRUTOR
    public Endereco(String rua, String numero, String bairro, String cidade, String estado, String cep){
        this.rua = rua;
        this.numero = numero;
        this.bairro = bairro;
        this.cidade = cidade;
        this.estado = estado;
        this.cep = cep;
    }
    
    //GETTERS E SETTERS
    String getRua(){return rua;}
    public void setRua(String rua){this.rua=rua;}
    String getNumero(){return numero;}
    public void setNumero(String numero){this.numero=numero;}
    String getBairro(){return bairro;}
    public void setBairro(String bairro){this.bairro=bairro;}
    String getCidade(){return cidade;}
    public void setCidade(String cidade){this.cidade=cidade;}
    String getEstado(){return estado;}
    public void setEstado(String estado){this.estado=estado;}
    String getCep(){return cep;}
    public void setCep(String cep){this.cep=cep;}
    
    //MÉTODO PARA EXIBIR INFORMAÇÕES
    public String exibirDetalhes(){
        return "Rua: "+rua+", No: "+numero+", Bairro: "+bairro+", Cidade: "+cidade+", Estado: "+estado+", CEP: "+cep;
    }
}
