//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
  String ruta = "C:\\Users\\Ñemasuna\\IdeaProjects\\Ej4CSV\\src\\archivo.csv";

  Scanner sc = new Scanner(System.in);
  System.out.println("Dime tu nombre: ");
  String nombre = sc.nextLine();

  System.out.println("Dime tu edad: ");
  int edad = sc.nextInt();
  sc.nextLine();

  System.out.println("Dime tu ciudad: ");
  String ciudad = sc.nextLine();

  String datos = "nombre, edad, ciudad \n" + nombre + "," + edad + "," + ciudad;
  EscribirCSV.escribir(ruta, datos);
}
