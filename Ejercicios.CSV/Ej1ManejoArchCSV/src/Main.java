//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Scanner sc = new Scanner(System.in);

    System.out.println("Introduce el nombre: ");
    String nombre = sc.nextLine();

    System.out.println("Introduce la edad: ");
    int edad = sc.nextInt();
    sc.nextLine();

    System.out.println("Introduce la ciudad: ");
    String ciudad = sc.nextLine();

    EscribirEJ1.escribir("D:\\Programación\\ManejoArchivosCSV\\EjerciciosManejoArchivos CSV\\out\\production\\EjerciciosManejoArchivos CSV\\datos.csv", nombre + "," + edad +"," + ciudad + ".");
}
