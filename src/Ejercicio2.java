import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args){

        Scanner in = new Scanner(System.in);

        String confirmacion = "si";
        int hora = 0;
        int min = 0;
        String pais = "";
        int d_semana = 0;
        String dia = "";

        String ok = "no ok";

        do {
            System.out.println("Dime de que país eres (Espana o Japon)");

            while (ok.equals("no ok")){
                pais = in.nextLine();
                if (pais.equals("Espana") || pais.equals("Japon")) {
                    ok = "ok";
                } else {
                    System.out.println("Por favor, introduzca una de las opciones válidas");
                }
            }
            ok = "no ok";

            System.out.println("Dime la hora de tu país");

            while (ok.equals("no ok")){
                hora = in.nextInt();
                if (hora >= 0 && hora <= 23) {
                    ok = "ok";
                } else {
                    System.out.println("Por favor, introduzca una hora correcta");
                }
            }
            ok = "no ok";

            System.out.println("Dime los minutos de tu país");

            while (ok.equals("no ok")){
                min = in.nextInt();
                if (min >= 0 && min <= 59) {
                    ok = "ok";
                } else {
                    System.out.println("Por favor, introduzca minutos correctos");
                }
            }
            ok = "no ok";

            System.out.println("El día de la semana de tu país (Número)");

            while (ok.equals("no ok")){
                d_semana = in.nextInt();
                if (d_semana >= 1 && d_semana <= 7) {
                    ok = "ok";
                } else {
                    System.out.println("Por favor, introduzca un día correcto");
                }
            }
            ok = "no ok";

            switch (d_semana){
                case 1:
                    if (d_semana == 1) {
                        dia = "Lunes";
                        if (pais.equals("Espana")) {
                            hora = hora + 8;
                            if (hora > 24) {
                                hora = hora - 24;
                                dia = "Martes";
                            }
                        } else if (pais.equals("Japon")) {
                            hora = hora - 8;
                            if (hora < 0) {
                                hora = hora + 24;
                                dia = "Domingo";
                            }
                        }
                    }
                case 2:
                    if (d_semana == 2) {
                        dia = "Martes";
                        if (pais.equals("Espana")) {
                            hora = hora + 8;
                            if (hora > 24) {
                                hora = hora - 24;
                                dia = "Miércoles";
                            }
                        } else if (pais.equals("Japon")) {
                            hora = hora - 8;
                            if (hora < 0) {
                                hora = hora + 24;
                                dia = "Lunes";
                            }
                        }
                    }
                case 3:
                    if (d_semana == 3) {
                        dia = "Miércoles";
                        if (pais.equals("Espana")) {
                            hora = hora + 8;
                            if (hora > 24) {
                                hora = hora - 24;
                                dia = "Jueves";
                            }
                        } else if (pais.equals("Japon")) {
                            hora = hora - 8;
                            if (hora < 0) {
                                hora = hora + 24;
                                dia = "Martes";
                            }
                        }
                    }
                case 4:
                    if (d_semana == 4) {
                        dia = "Jueves";
                        if (pais.equals("Espana")) {
                            hora = hora + 8;
                            if (hora > 24) {
                                hora = hora - 24;
                                dia = "Viernes";
                            }
                        } else if (pais.equals("Japon")) {
                            hora = hora - 8;
                            if (hora < 0) {
                                hora = hora + 24;
                                dia = "Miércoles";
                            }
                        }
                    }
                case 5:
                    if (d_semana == 5) {
                        dia = "Viernes";
                        if (pais.equals("Espana")) {
                            hora = hora + 8;
                            if (hora > 24) {
                                hora = hora - 24;
                                dia = "Sábado";
                            }
                        } else if (pais.equals("Japon")) {
                            hora = hora - 8;
                            if (hora < 0) {
                                hora = hora + 24;
                                dia = "Jueves";
                            }
                        }
                    }
                case 6:
                    if (d_semana == 6) {
                        dia = "Sábado";
                        if (pais.equals("Espana")) {
                            hora = hora + 8;
                            if (hora > 24) {
                                hora = hora - 24;
                                dia = "Domingo";
                            }
                        } else if (pais.equals("Japon")) {
                            hora = hora - 8;
                            if (hora < 0) {
                                hora = hora + 24;
                                dia = "Viernes";
                            }
                        }
                    }
                case 7:
                    if (d_semana == 7) {
                        dia = "Domingo";
                        if (pais.equals("Espana")) {
                            hora = hora + 8;
                            if (hora > 24) {
                                hora = hora - 24;
                                dia = "Lunes";
                            }
                        } else if (pais.equals("Japon")) {
                            hora = hora - 8;
                            if (hora < 0) {
                                hora = hora + 24;
                                dia = "Sábado";
                            }
                        }
                    }
            }
            //Este if es para que no se vea solo un número en las horas o el los minutos (por ejemplo: 3:15 o 19:6)
            if (hora >= 10 && min >= 10){
                System.out.println("En el otro país serían las " + hora + ":" + min + " del " + dia);
            } else if (hora < 10 && min >= 10){
                System.out.println("En el otro país serían las 0" + hora + ":" + min + " del " + dia);
            } else if (hora >= 10 && min < 10) {
                System.out.println("En el otro país serían las " + hora + ":0" + min + " del " + dia);
            } else {
                System.out.println("En el otro país serían las 0" + hora + ":0" + min + " del " + dia);
            }

            System.out.println("Si desea continuar escriba 'si' ");
            confirmacion = in.next();
            ok = in.nextLine(); //Esta línea de aqui es para quitar lo de que el código lee el intro com /w o algo parecido (No se, no me acuerdo)
            ok = "no ok";

        } while (confirmacion.equals("si"));
    }
}
