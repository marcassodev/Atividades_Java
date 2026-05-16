package agenciadeviagens;

public class PacoteViagem {
    Transporte transporte;
    Hospedagem hospedagem;
    String destino;
    int quantidadeDias;
    
    public PacoteViagem(Transporte transporte, Hospedagem hospedagem, String destino, int quantidadeDias) {
        this.transporte = transporte;
        this.hospedagem = hospedagem;
        this.destino = destino;
        this.quantidadeDias = quantidadeDias;
    }
    public double calcularTotalHospedagem () {
        return hospedagem.getValorDiaria() * quantidadeDias;
    }
    public double calcularValorLucro(double margem) {
        return transporte.getValorTransporte() * (1 + margem / 100);
    }
    public double calcularTotalPacote(double margem, double taxasAdicionais) {
        double totalHospedagem = calcularTotalHospedagem();
        double totalTransporteComLucro = calcularValorLucro(margem);
        return totalHospedagem + totalTransporteComLucro + taxasAdicionais;
    }
    public double converterParaReais(double cotacao) {
        return calcularTotalPacote(0, 0) * cotacao;
    }
    public Transporte getTransporte() {
        return transporte;
    }

    public void setTransporte(Transporte transporte) {
        this.transporte = transporte;
    }

    public Hospedagem getHospedagem() {
        return hospedagem;
    }

    public void setHospedagem(Hospedagem hospedagem) {
        this.hospedagem = hospedagem;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public int getQuantidadeDias() {
        return quantidadeDias;
    }

    public void setQuantidadeDias(int quantidadeDias) {
        this.quantidadeDias = quantidadeDias;
    }
}
