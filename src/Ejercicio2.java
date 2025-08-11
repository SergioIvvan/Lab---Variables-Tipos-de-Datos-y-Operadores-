import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.print("Ingrese su nombre: ");
        String nombreUsuario = scanner.nextLine();


        System.out.print("Ingrese su edad: ");
        int edadUsuario = scanner.nextInt();

        scanner.nextLine();

        System.out.print("Ingrese su nacionalidad: ");
        String nacionalidadUsuario = scanner.nextLine();

        System.out.print("Ingrese su ocupación: ");
        String ocupacionUsuario = scanner.nextLine();

        System.out.print("Ingrese su salario mensual: ");
        double salarioMensual = scanner.nextDouble();

        int añoActual = 2025;
        int añoNacimiento = añoActual - edadUsuario;

        System.out.println("  Perfil del Usuario   ");
        System.out.println("Nombre: " + nombreUsuario);
        System.out.println("Edad: " + edadUsuario);
        System.out.println("Nacionalidad: " + nacionalidadUsuario);
        System.out.println("Ocupación: " + ocupacionUsuario);
        System.out.println("Salario mensual: $" + salarioMensual);
        System.out.println("Año de nacimiento: " + añoNacimiento);

        scanner.close();
    }
}
