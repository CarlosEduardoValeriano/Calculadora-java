import java.util.InputMismatchException;
import java.util.Scanner;

public class Calculadora {
    private Scanner ler = new Scanner(System.in);
    private double numero1;
    private double numero2;
    private int opcaoSelecionada;

    public void menu() {
        System.out.println("###################");
        System.out.println("[1]-Soma");
        System.out.println("[2]-Subtração");
        System.out.println("[3]-Divisão");
        System.out.println("[4]-Multiplicação");
        System.out.println("###################");
        System.out.println("Escolha uma opção: ");
        try {
            this.opcaoSelecionada = ler.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Opção Inválida, Digite um numero.");
            ler.next();
            this.opcaoSelecionada = -1;
        }

    }

    public void numerosEscolhidos() {
        System.out.println("Digite o primeiro numero");
        this.numero1 = lerNumero();
        System.out.println("Digite o segundo numero");
        this.numero2 = lerNumero();

    }

    private double lerNumero() {
        try {
            return ler.nextDouble();
        } catch (InputMismatchException e) {
            System.out.println("Valor invalido, considerado 0.");
            ler.next();
            return 0;
        }
    }

    public String calcular() {
        switch (this.opcaoSelecionada) {
            case 1:
                return "Resultado = " + (numero1 + numero2);
            case 2:
                return "Resultado = " + (numero1 - numero2);
            case 3:
                if (numero2 == 0) {
                    return "Impossivel Divisão por zero ";
                } else {
                    return "Resultado = " + (numero1 / numero2);
                }
            case 4:
                return "Resultado = " + (numero1 * numero2);
            default:
                return "Opção Invalida";
        }
    }

    // Reutiliza o Scanner criado na classe, ou seja, posso usar o ler lá no main só
    // chamando o Scanner ler da Classe calculadora
    public Scanner getLer() {
        return ler;
    }

    public void fecharScanner() {
        ler.close();
    }

}
