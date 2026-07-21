import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Calculadora calculadora = new Calculadora();

        boolean continuar = true;

        while (continuar) {

            calculadora.menu();
            calculadora.numerosEscolhidos();
            System.out.println(calculadora.calcular());

            System.out.println("Deseja fazer outra operação (s/n)");
            String resposta = calculadora.getLer().next(); // chama o Scanner ler criado na classe e reutiliza ele
            continuar = resposta.equalsIgnoreCase("s"); // iqual um .equals("s") equalsIgnoreCase("s") ignora a diferença entre maiúscula/minúscula, então tanto "s" quanto "S" retornam true
        }
    }
}
