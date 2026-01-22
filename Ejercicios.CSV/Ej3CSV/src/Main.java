//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    String ruta = "C:\\Users\\Ñemasuna\\IdeaProjects\\Ej3CSV\\src\\datos.csv";

    String datos= "nombre, edad, ciudad";
    EscribirCSV.escribir(ruta);
    String opcion = null;
    do {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime el nombre");
        String nombre = sc.nextLine();
        System.out.println("Dime la edad");
        String edad = sc.nextLine();
        System.out.println("Dime la cuidad");
        String cuidad = sc.nextLine();
        System.out.println("Quieres seguir ? S/N ");
        opcion = sc.nextLine();
        opcion = opcion.toLowerCase();
        datos = nombre + "," + edad + "," + cuidad + ",";
        EscribirCSV.escribir(ruta);
    }while (opcion.equals("s"));
}
