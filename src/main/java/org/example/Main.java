package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Solicitar número de estudiantes y materias
        System.out.print("Ingrese el número de estudiantes: ");
        int numEstudiantes = scanner.nextInt();
        System.out.print("Ingrese el número de materias: ");
        int numMaterias = scanner.nextInt();

        double[][] notas = new double[numEstudiantes][numMaterias];

        // Llenar la matriz con las notas
        for (int i = 0; i < numEstudiantes; i++) {
            System.out.println("\nEstudiante " + (i + 1) + ":");
            for (int j = 0; j < numMaterias; j++) {
                System.out.print("  Nota de la materia " + (j + 1) + ": ");
                notas[i][j] = scanner.nextDouble();
            }
        }

        // Calcular y mostrar promedio por estudiante
        System.out.println("\nPromedio por estudiante:");
        for (int i = 0; i < numEstudiantes; i++) {
            double suma = 0;
            for (int j = 0; j < numMaterias; j++) {
                suma += notas[i][j];
            }
            double promedio = suma / numMaterias;
            System.out.printf("Estudiante %d: %.2f\n", (i + 1), promedio);
        }

        // Calcular y mostrar promedio por materia
        System.out.println("\nPromedio por materia:");
        for (int j = 0; j < numMaterias; j++) {
            double suma = 0;
            for (int i = 0; i < numEstudiantes; i++) {
                suma += notas[i][j];
            }
            double promedio = suma / numEstudiantes;
            System.out.printf("Materia %d: %.2f\n", (j + 1), promedio);
        }

        scanner.close();
    }
}