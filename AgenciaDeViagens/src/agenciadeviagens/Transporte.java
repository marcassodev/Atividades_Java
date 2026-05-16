package agenciadeviagens;

public class Transporte {
    String tipo;
    double valorTransporte;
    
    public Transporte(String tipo, double valorTransporte) {
        this.tipo = tipo;
        this.valorTransporte = valorTransporte;
    }
    
     public String getTipo() {
        return tipo;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    public double getValorTransporte() {
        return valorTransporte;
    }
    public void setValorTransporte(double valorTransporte) {
        this.valorTransporte = valorTransporte;
    }
}
