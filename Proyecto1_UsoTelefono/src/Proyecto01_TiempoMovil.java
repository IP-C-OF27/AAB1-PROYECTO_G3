import java.util.Scanner;

/**
 * Proyecto 1: Control y análisis del tiempo de uso de dispositivos móviles.
 * Registra el uso académico y recreativo durante siete días.
 * @author Felipe, Valeria, Brithany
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

//**
/*run:
CONTROL DEL TIEMPO DE USO DEL CELULAR
Ingrese la meta recreativa diaria en horas: 4

DIA 1
Ingrese el tiempo total de uso: 8
Ingrese el tiempo academico: 4
Tiempo recreativo: 4,00 horas
Dentro de la meta

DIA 2
Ingrese el tiempo total de uso: 10
Ingrese el tiempo academico: 4
Tiempo recreativo: 6,00 horas
Meta superada

DIA 3
Ingrese el tiempo total de uso: 6,30
Ingrese el tiempo academico: 4
Tiempo recreativo: 2,30 horas
Dentro de la meta

DIA 4
Ingrese el tiempo total de uso: 4
Ingrese el tiempo academico: 1
Tiempo recreativo: 3,00 horas
Dentro de la meta

DIA 5
Ingrese el tiempo total de uso: 2
Ingrese el tiempo academico: 2
Tiempo recreativo: 0,00 horas
Dentro de la meta

DIA 6
Ingrese el tiempo total de uso: 3
Ingrese el tiempo academico: 2
Tiempo recreativo: 1,00 horas
Dentro de la meta

DIA 7
Ingrese el tiempo total de uso: 5
Ingrese el tiempo academico: 4
Tiempo recreativo: 1,00 horas
Dentro de la meta

--------- INFORME SEMANAL ---------
Tiempo total: 38,30 horas
Tiempo academico: 21,00 horas
Tiempo recreativo: 17,30 horas
Promedio diario: 5,47 horas
Dias que superaron la meta: 1
Dias dentro de la meta: 6
Porcentaje academico: 54,83%
Porcentaje recreativo: 45,17%
Valoracion: Meta cumplida en 6 de los 7 dias.
BUILD SUCCESSFUL (total time: 3 minutes 1 second)
*/