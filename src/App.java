public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Teste 1: Produto com preço negativo");
        Produto produto2 = new Produto("Tênis", -500.00);
        System.out.println("Produto: " + produto2.getNome());
        System.out.println("Preço: R$ " + produto2.getPreco());
    }
}
