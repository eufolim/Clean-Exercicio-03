import java.util.HashMap;

public class Pedido {
    private double valorTotal;
    private String tipoCliente; // Pode ser "COMUM", "VIP" ou "FUNCIONARIO"

    public Pedido(double valorTotal, String tipoCliente) {
        this.valorTotal = valorTotal;
        this.tipoCliente = tipoCliente;
    }

    public double calcularDesconto() {
        double desconto = 0.0;

        HashMap<String,Double> tipoDesconto = new HashMap<>();
        tipoDesconto.put("COMUM", 0.05);
        tipoDesconto.put("VIP", 0.10);
        tipoDesconto.put("FUNCIONARIO", 0.20);
        
        desconto = tipoDesconto.get(tipoCliente);

        return valorTotal * (1 - desconto);
    }

    // Método para exibir o resumo do pedido
    public void exibirResumo() {
        System.out.println("Tipo de Cliente: " + tipoCliente);
        System.out.println("Valor Original: R$" + valorTotal);
        System.out.println("Valor com Desconto: R$" + calcularDesconto());
    }
    public static void main(String[] args) {
        Pedido pedido1 = new Pedido(100.0, "VIP");
        pedido1.exibirResumo();
    }

}

