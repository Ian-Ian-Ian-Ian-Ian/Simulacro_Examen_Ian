import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args){

        Scanner in = new Scanner(System.in);
        String ok = "no ok"; //Variable para confirmar que los datos sean los que quiero
        String ejercicio = "";

        System.out.println("Menú");
        System.out.println("----------------------------------------");
        System.out.println("Escribe la opción que quiere realizar");
        System.out.println(); // Los print sin nada es para que en consola se vea más claro y bonito :)
        System.out.println("(a) Aprobados y suspendidos");
        System.out.println("(b) Billetes a Madrid");
        System.out.println("(c) Salir");

        while (ok.equals("no ok")) {
            ejercicio = in.nextLine();
            if (ejercicio.equals("a") || ejercicio.equals("b") || ejercicio.equals("c")){
                ok = "ok";
            } else {
                System.out.println("Por favor, seleccione una de las opciones válidas");
            }
        }

        switch (ejercicio) {
            case "a":

                if (ejercicio.equals("a")) {

                    int notas = 0;

                    double nota = 0;
                    int apro = 0;
                    int susp = 0;

                    ok = "no ok";

                    System.out.println("¿Cuantas notas vas a insertar?");
                    notas = in.nextInt();

                    System.out.println("Inserta las notas");
                    for (int repeticiones = notas; repeticiones > 0; repeticiones--) {

                        if (repeticiones > 1) {
                            System.out.println("Le quedan " + repeticiones + " notas");
                        } else {
                            System.out.println("Le queda " + repeticiones + " nota");
                        }

                        while (ok.equals("no ok")) {
                            nota = in.nextInt();

                            if (nota >= 5 && nota <= 10) {
                                apro++;
                                ok = "ok";
                            } else if (nota >= 0 && nota < 5) {
                                susp++;
                                ok = "ok";
                            } else {
                                System.out.println("Eso no es una nota válida, vuelve a insertar una nota");
                            }
                        }
                        ok = "no ok";
                    }
                    if (apro > susp) {
                        System.out.println();
                        System.out.println("Hay más gente aprobada que suspendida");
                    } else if (susp > apro) {
                        System.out.println();
                        System.out.println("Hay más gente suspendida que aprobada");
                    } else {
                        System.out.println();
                        System.out.println("Hay la misma cantidad de gente aprobada que suspendida");
                    }
                }
            case "b":
                if (ejercicio.equals("b")){

                    int familia = 0;
                    String nombre = "";
                    int edad = 0;
                    int miembro = 1;

                    double total = 0;
                    double billete = 32;

                    ok = "no ok";

                    System.out.println("¿Cuántas personas de la familia compraran un billete?");
                    familia = in.nextInt();

                    //He elegido el "do while" ya que en el apartado a ya he usado for y el while lo estoy usando para que se introduzcan datos correctos
                    do {
                        System.out.println("Miembro " + miembro);
                        System.out.println("-------------------");
                        System.out.println("Dime el nombre del miembro de la familia");
                        nombre = in.nextLine();
                        nombre = in.nextLine();

                        System.out.println("Ahora dime su edad");

                        while (ok.equals("no ok")) {
                            edad = in.nextInt();
                            if (edad >= 0 && edad <= 120) {
                                ok = "ok";
                            } else {
                                System.out.println("Eso no es una edad válida, por favor, vuelve a introducir una edad");
                            }
                        }
                        ok = "no ok";

                        if (edad >= 65) {
                            total = total + (billete - (billete * 10 / 100)); //32 * 10 = 320 / 100 = 3'2 y eso se lo resto a los 32
                            familia--;

                        } else if (edad >= 12 && edad <= 15) {
                            total = total + (billete - (billete * 8 / 100));
                            familia--;

                        } else if (edad >= 4 && edad <= 11) {
                            total = total + (billete - (billete * 35 / 100));
                            familia--;

                        } else if (edad < 4 && edad > 0) {
                            familia--;

                        } else {
                            total = total + billete;
                            familia--;
                        }
                        miembro++;

                    } while (familia > 0);

                    System.out.println("El total a pagar de los billetes es de " + total + " €");
                }
            case "c":
                if (ejercicio.equals("c")){
                    System.out.println("¡¡¡Adiós!!!");
                }
        }
    }
}
