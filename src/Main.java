import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner datos = new Scanner(System.in);
        PabellonCirugia[] pabellon = new PabellonCirugia[3];

        System.out.println("------ INGRESE LOS DATOS SOLICITADOS ------");
        for (int i=0; i<3; i++) {
            System.out.print("- Numero del Pabellon: ");
            int numero = datos.nextInt();

            System.out.print("- Especialidad: ");
            String especialidad = datos.nextLine();
            datos.nextLine();

            System.out.print("- Estado (OCUPADO, DISPONIBLE): ");
            Estado estado = Estado.valueOf(datos.nextLine().toUpperCase());
            System.out.println("---------------------------------------");

            pabellon[i] = new PabellonCirugia(numero, especialidad, estado);
        }

    }
}