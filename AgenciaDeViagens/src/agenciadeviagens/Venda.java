package agenciadeviagens;

public class Venda {
    String nomeCliente;
    String formaPagamento;
    PacoteViagem PacoteViagem;
    
    public Venda (String nomeCliente, String formaPagamento, PacoteViagem PacoteViagem){
        this.nomeCliente = nomeCliente;
        this.formaPagamento = formaPagamento;
        this.PacoteViagem = PacoteViagem;
    }
    public double calcularTotal (double cotacaoDolar){
        return PacoteViagem.calcularTotalPacote(0, 0) * cotacaoDolar;
    }
    
    public String getNomeCliente (){
        return nomeCliente;
    }
    public void setNomeCliente (String nomeCliente){
        this.nomeCliente = nomeCliente;
    }
    public String getFormaPagamento (){
        return nomeCliente;
    }
    public void setFormaPagamento (String formaPagamento){
        this.formaPagamento = formaPagamento;
    }
    public PacoteViagem getPacoteViagem (){
        return PacoteViagem;
    }
    public void setPacoteViagem (PacoteViagem PacoteViagem){
        this.PacoteViagem = PacoteViagem;
    }
}
