public class Main {
    public static void main(String[] args) {
        Funcionario f1 = new Desenvolvedor(3000.00);
        Funcionario f2 = new Suporte(2500.00);

        System.out.println("Salário final do Desenvolvedor: R$ " + f1.calcularSalarioFinal());
        System.out.println("Salário final do Suporte: R$ " + f2.calcularSalarioFinal());
    }
}
