/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ficheros;

import java.io.*;
import java.util.Scanner;

/**
 *
 * @author Joao Henrique
 */

//Clase Registro
public class RegistroAlumnos {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n===== REGISTRO DE ALUMNOS =====");
            System.out.println("1. Agregar alumno");
            System.out.println("2. Mostrar alumnos");
            System.out.println("3. Eliminar alumno");
            System.out.println("4. Buscar Alumno por DNI");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = sc.nextInt();
            

            switch (opcion) {

                case 1:
                    agregarAlumno();
                    break;

                case 2:
                    mostrarAlumnos();
                    break;

                case 3:
                    eliminarAlumnoPorDNI();
                    break;

                case 4:
                    buscarAlumnoPorDni();
                    break;

                case 0:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opcion inválida.");
            }

        } while (opcion != 0);
        
        
    }

    private static void agregarAlumno() {
        try {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduzca el nombre del Alumno: ");
        String nombre = sc.nextLine();

        System.out.print("Introduzca el apellido del Alumno: ");
        String apellido = sc.nextLine();

        System.out.print("Introduzca la edad del Alumno: ");
        int edad = Integer.parseInt(sc.nextLine());

        System.out.print("Introduzca el curso del Alumno: ");
        String curso = sc.nextLine();

        System.out.print("Introduzca el DNI del Alumno: ");
        String dni = sc.nextLine();

        Alumnos alumno = new Alumnos(nombre, apellido, edad, curso, dni);

        File archivo = new File("registro.txt");

        if (!archivo.exists()) {
            archivo.createNewFile();
        }

        BufferedWriter bw = new BufferedWriter(new FileWriter(archivo, true));
        bw.write(alumno.toFileString());   // ESTA LÍNEA ES LA IMPORTANTE
        bw.newLine();
        bw.close();

        System.out.println("Alumno guardado correctamente.");

    } catch (IOException e) {
        System.out.println("Error: " + e.getMessage());
    } catch (NumberFormatException e) {
        System.out.println("La edad debe ser un numero.");
    }
        
    }

    private static void mostrarAlumnos() {

    try {

        File archivo = new File("registro.txt");

        if (!archivo.exists()) {
            System.out.println("No hay alumnos registrados.");
            return;
        }

        BufferedReader br = new BufferedReader(new FileReader(archivo));

        String linea;

        System.out.println("Lista de alumnos:");

        while ((linea = br.readLine()) != null) {

            if (linea.trim().isEmpty()) {
                continue;
            }

            String[] datos = linea.split(";");

            if (datos.length == 5) {
                System.out.println("Nombre: " + datos[0] +
                                   " | Apellido: " + datos[1] +
                                   " | Edad: " + datos[2] +
                                   " | Curso: " + datos[3] +
                                   " | DNI: " + datos[4]);
            } else {
                System.out.println("Linea incorrecta: " + linea);
            }
        }

        br.close();

    } catch (IOException e) {
        System.out.println("Error al leer el archivo: " + e.getMessage());
    }
}

public static void eliminarAlumnoPorDNI() {

    File archivo = new File("registro.txt");
    File archivoTemp = new File("Temp.txt");
    Scanner sc = new Scanner(System.in);

    try {

        if (!archivo.exists()) {
            System.out.println("No hay alumnos registrados.");
            return;
        }

        mostrarAlumnos();

        System.out.print("Introduzca el DNI del alumno que desea eliminar: ");
        String dniBuscado = sc.nextLine().trim();

        System.out.println("DNI introducido: [" + dniBuscado + "]");
        System.out.println("Ruta real del archivo: " + archivo.getAbsolutePath());

        if (dniBuscado.isEmpty()) {
            System.out.println("No se ha introducido ningún DNI.");
            return;
        }

        BufferedReader br = new BufferedReader(new FileReader(archivo));
        BufferedWriter bw = new BufferedWriter(new FileWriter(archivoTemp));

        String linea;
        boolean encontrado = false;

        while ((linea = br.readLine()) != null) {

            if (linea.trim().isEmpty()) {
                continue;
            }

            System.out.println("Linea leida: [" + linea + "]");

            String[] datos = linea.split(";");

            if (datos.length == 5) {
                String dni = datos[4].trim();

                System.out.println("DNI del archivo: [" + dni + "]");

                if (!dni.equalsIgnoreCase(dniBuscado)) {
                    bw.write(linea);
                    bw.newLine();
                } else {
                    System.out.println("COINCIDENCIA ENCONTRADA");
                    encontrado = true;
                }
            } else {
                System.out.println("Linea incorrecta: " + linea);
            }
        }

        br.close();
        bw.close();

        if (encontrado) {
            archivo.delete();
            archivoTemp.renameTo(archivo);
            System.out.println("Alumno eliminado correctamente.");
        } else {
            archivoTemp.delete();
            System.out.println("No se encontro ningun alumno con ese DNI.");
        }

    } catch (IOException e) {
        System.out.println("Error: " + e.getMessage());
    }
}

    public static void buscarAlumnoPorDni() {

    Scanner sc = new Scanner(System.in);

    System.out.print("Ingrese el DNI del alumno a buscar: ");
    String dniBuscado = sc.nextLine();

    try {

        File archivo = new File("registro.txt");

        if (!archivo.exists()) {
            System.out.println("El archivo no existe.");
            return;
        }

        BufferedReader br = new BufferedReader(new FileReader(archivo));

        String linea;
        boolean encontrado = false;

        while ((linea = br.readLine()) != null) {

            String[] datos = linea.split(";");

            String nombre = datos[0];
            String apellido = datos[1];
            String edad = datos[2];
            String curso = datos[3];
            String dni = datos[4];

            if (dni.equals(dniBuscado)) {

                System.out.println("\nAlumno encontrado:");
                System.out.println("Nombre: " + nombre);
                System.out.println("Apellido: " + apellido);
                System.out.println("Edad: " + edad);
                System.out.println("Curso: " + curso);
                System.out.println("DNI: " + dni);

                encontrado = true;
                break;
            }
        }

        br.close();

        if (!encontrado) {
            System.out.println("No se encontro ningun alumno con ese DNI.");
        }

    } catch (IOException e) {
        System.out.println("Error al leer el archivo: " + e.getMessage());
    }
}
    
}

