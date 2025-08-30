import java.util.Scanner;

public class CalcularSalarioLiquido {
    public static void main(String[] args) {
        // Crear un objeto Scanner para leer datos del usuario
        Scanner scanner = new Scanner(System.in);

        // Solicitar al usuario el salario bruto
        System.out.print("Ingrese el salario bruto: ");
        double salarioBruto = scanner.nextDouble();

        // Calcular los descuentos
        double descuentoIGSS = salarioBruto * 0.0483;  // IGSS es 4.83%
        double descuentoIRTRA = salarioBruto * 0.01;   // IRTRA es 1.0%

        // Calcular el salario líquido
        double salarioLiquido = salarioBruto - descuentoIGSS - descuentoIRTRA;

        // Mostrar el resultado
        System.out.println("Salario bruto: " + salarioBruto);
        System.out.println("Descuento IGSS (4.83%): " + descuentoIGSS);
        System.out.println("Descuento IRTRA (1.0%): " + descuentoIRTRA);
        System.out.println("Salario líquido: " + salarioLiquido);

        // Cerrar el scanner
        scanner.close();
    }
}

