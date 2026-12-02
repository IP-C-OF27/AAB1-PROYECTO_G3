import java.util.Scanner;

/**
 * Proyecto 1: Control y análisis del tiempo de uso de dispositivos móviles.
 * Registra el uso académico y recreativo durante siete días.
 * @author Felipe
 * @version 1.0
 */
public class Proyecto01_TiempoMovil {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int dia = 1, diasSuperados = 0;
        double meta, tiempoTotal, tiempoAcademico, tiempoRecreativo;
        double sumaTotal = 0, sumaAcademica = 0, sumaRecreativa = 0;
        double promedio, porcentajeAcademico, porcentajeRecreativo;

        System.out.println("CONTROL DEL TIEMPO DE USO DEL CELULAR");
        System.out.print("Ingrese la meta recreativa diaria en horas: ");
        meta = tcl.nextDouble();

        while (!(meta >= 0 && meta <= 24)) {
            System.out.print("Meta incorrecta. Ingrese entre 0 y 24 horas: ");
            meta = tcl.nextDouble();
        }

        while (dia <= 7) {
            System.out.println("\nDIA " + dia);
            System.out.print("Ingrese el tiempo total de uso: ");
            tiempoTotal = tcl.nextDouble();

            while (!(tiempoTotal >= 0 && tiempoTotal <= 24)) {
                System.out.print("Tiempo incorrecto. Ingrese entre 0 y 24 horas: ");
                tiempoTotal = tcl.nextDouble();
            }

            System.out.print("Ingrese el tiempo academico: ");
            tiempoAcademico = tcl.nextDouble();

            while (!(tiempoAcademico >= 0 && tiempoAcademico <= tiempoTotal)) {
                System.out.print("Tiempo academico incorrecto. Ingrese nuevamente: ");
                tiempoAcademico = tcl.nextDouble();
            }

            tiempoRecreativo = tiempoTotal - tiempoAcademico;
            sumaTotal = sumaTotal + tiempoTotal;
            sumaAcademica = sumaAcademica + tiempoAcademico;
            sumaRecreativa = sumaRecreativa + tiempoRecreativo;

            System.out.printf("Tiempo recreativo: %.2f horas%n", tiempoRecreativo);

            if (tiempoRecreativo > meta) {
                diasSuperados++;
                System.out.println("Meta superada");
            } else {
                System.out.println("Dentro de la meta");
            }
            dia++;
        }

        promedio = sumaTotal / 7;

        if (sumaTotal > 0) {
            porcentajeAcademico = (sumaAcademica * 100) / sumaTotal;
            porcentajeRecreativo = (sumaRecreativa * 100) / sumaTotal;
        } else {
            porcentajeAcademico = 0;
            porcentajeRecreativo = 0;
        }

        System.out.println("\n--------- INFORME SEMANAL ---------");
        System.out.printf("Tiempo total: %.2f horas%n", sumaTotal);
        System.out.printf("Tiempo academico: %.2f horas%n", sumaAcademica);
        System.out.printf("Tiempo recreativo: %.2f horas%n", sumaRecreativa);
        System.out.printf("Promedio diario: %.2f horas%n", promedio);
        System.out.println("Dias que superaron la meta: " + diasSuperados);
        System.out.println("Dias dentro de la meta: " + (7 - diasSuperados));
        System.out.printf("Porcentaje academico: %.2f%%%n", porcentajeAcademico);
        System.out.printf("Porcentaje recreativo: %.2f%%%n", porcentajeRecreativo);

        if (diasSuperados == 0) {
            System.out.println("Valoracion: Meta cumplida toda la semana.");
        } else if (diasSuperados == 7) {
            System.out.println("Valoracion: No se cumplio la meta ningun dia.");
        } else {
            System.out.println("Valoracion: Meta cumplida en " + (7 - diasSuperados)
                    + " de los 7 dias.");
        }
    }
}
