package agenciadeviagens;

import java.util.Scanner;

public class AgenciaDeViagens {

    public static void main(String[] args) {
        
        Scanner entrada = new Scanner (System.in);
                
        System.out.println("Digite o tipo de transporte(aéreo, rodoviário, maritimo, etc): ");   
        String tipoTransporte = entrada.nextLine();
        System.out.println("Digite o valor do transporte em dólar: ");
        double valorTransporte = entrada.nextDouble();
        entrada.nextLine();
        
        
        Transporte transporte = new Transporte (tipoTransporte, valorTransporte);
         
        System.out.println ("Digite a descrição da hospedagem: ");
        String descricaoHospedagem = entrada.nextLine();
        System.out.println ("Informe o valor da diária em dólar: ");
        double valorDiaria = entrada.nextDouble();
        entrada.nextLine();
      
        
        Hospedagem hospedagem = new Hospedagem (descricaoHospedagem, valorDiaria);
        
        System.out.println ("Digite o destino da viagem: ");
        String destino = entrada.nextLine();
        System.out.println ("Digite a quantidade de dias: ");
        int quantidadeDias = entrada.nextInt();
        
        
        PacoteViagem pacote = new PacoteViagem (transporte, hospedagem, destino, (int) quantidadeDias);
        
        System.out.println ("Digite a margem do lucro (em %): ");
        double margemLucro = entrada.nextDouble();
        System.out.println ("Informe o valor da diária em dólar: ");
        double taxasAdicionais = entrada.nextDouble();
        entrada.nextLine();
        
        
        double totalHospedagem = pacote.calcularTotalHospedagem();
        double valorLucro = pacote.calcularValorLucro(margemLucro);
        double totalPacote = pacote.calcularTotalPacote(margemLucro, taxasAdicionais);
        
        System.out.println("\nInformaçoes do pacote:");
        System.out.println("Destino: " + pacote.getDestino());
        System.out.println("Transporte: " + pacote.getTransporte().getTipo());
        System.out.println("Valor do transporte: R$" + pacote.getTransporte().getValorTransporte());
        System.out.println("Hospedagem: " + pacote.getHospedagem().getDescricao());
        System.out.println("Valor diária: R$" + pacote.getHospedagem().getValorDiaria());
        System.out.println("Quantidade de dias: " + pacote.getQuantidadeDias());
        System.out.println("Total de hospedagem :" + totalHospedagem);
        System.out.println("Valor com lucro do transporte: R$" + valorLucro);
        System.out.println("Total do pacote: " + totalPacote);
        
        System.out.println("Digite o nome do cliente: ");
        String nomeCliente = entrada.nextLine();
        System.out.println("Digite a forma de pagamento: ");
        String formaPagamento = entrada.nextLine();
        Venda venda = new Venda (nomeCliente, formaPagamento, pacote);
        
        System.out.println("Digite a cotação do dólar: ");
        double cotacaoDolar = entrada.nextDouble();
        
        double totalPacoteEmReais = venda.calcularTotal(cotacaoDolar);
        
        System.out.println("Informações da venda: ");
        System.out.println("Cliente: " + venda.getNomeCliente());
        System.out.println("Forma de pagamento: " + venda.getFormaPagamento());
        System.out.println("Total pacote em dólar: $" + totalPacote);
        System.out.println("Total do pacote em reais: R$" + totalPacoteEmReais);
        
                
        
        entrada.close();
        
    }  
}
