// TRABAJO FINAL TEÓRICO
// GRUPO B2_E05
// Integrantes: Juan Antonio Martín de Almagro, Vadim Meketiuk Meketiuk
//              Hugo Piña Cabezas y Miguel Ángel Sánchez Camacho González Carrato

import java.io.*;
import java.util.Scanner;

public class Calificaciones {

    final static Scanner TECLADO = new Scanner(System.in);

    public static void main(String[] args) {
        // DEFINICIÓN DE VARIABLES
        String[] asignaturas, dnis;
        float[][] notas;

        asignaturas = cargarLista("asignaturas");
        dnis = cargarLista("alumnos");
        notas = pedirNotas(asignaturas, dnis);
        realizarTareas(asignaturas, dnis, notas);
        System.out.println("Fin del programa");
    }
    
    // Carga de datos a través de un fichero
    // Se pide un fichero y lo lee, si no tiene pide otro
    static String[] cargarLista(String tipo) {
        String[] lista;
        do {
            lista = leerLista(pedirFichero(tipo));
            if (lista.length == 0) {
                System.out.println("Error! El fichero no tiene datos, tienes que intentarlo denuevo");
            }
        } while (lista.length == 0);
        return lista;
    }

    // Pedir el nombre de un fichero hasta que exista y lo devuelve
    static File pedirFichero(String tipo) {
        File fichero = new File(leer_cadena("Tienes que introducir el nombre del fichero de " + tipo));
        while (!fichero.exists()) {
            System.out.println("Error! Ese fichero no existe, tienes que intentarlo denuevo");
            fichero = new File(leer_cadena("Introduce el nombre del fichero de " + tipo));
        }
        return fichero;
    }

    static String leer_cadena(String s) {
        System.out.println(s);
        String entrada = TECLADO.nextLine();
        return entrada;
    }

    // Lee un fichero con la cantidad de datos y devuelve un vector con los elementos
    static String[] leerLista(File f) {
        String[] lista = new String[0];
        try {
            Scanner LECTURA_FICHERO = new Scanner(f);
            int cantidad = LECTURA_FICHERO.nextInt();
            LECTURA_FICHERO.nextLine();
            lista = new String[cantidad];
            for (int i = 0; i < lista.length; i++) {
                lista[i] = LECTURA_FICHERO.nextLine();
            }
            LECTURA_FICHERO.close();
        } catch (FileNotFoundException fnfe) {
            System.out.println("Fichero no encontrado");
        }
        return lista;
    }

    // Pide la nota de los alumnos en todas las asignaturas
    static float[][] pedirNotas(String[] asignaturas, String[] dnis) {
        float[][] notas = new float[dnis.length][];
        for (int f = 0; f < dnis.length; f++) {
            notas[f] = pedirNotasAlumno(asignaturas, dnis[f]);
        }
        return notas;
    }

    // Pide las notas de un alumno por cada asignatura
    static float[] pedirNotasAlumno(String[] asignaturas, String dni) {
        float[] notasAlumno = new float[asignaturas.length];
        System.out.println("Alumno " + dni);
        for (int c = 0; c < asignaturas.length; c++) {
            System.out.println("Introduce la nota de " + asignaturas[c]);
            notasAlumno[c] = leerNotaValida();
        }
        return notasAlumno;
    }

    // MÉTODOS COMUNES DEL PROGRAMA

    // Lee notas hasta que esté entre 0-10
    static float leerNotaValida() {
        float nota = TECLADO.nextFloat();
        while (nota < 0 || nota > 10) {
            System.out.println("Error! La nota debe estar entre 0-10, tienes que intentarlo denuevo");
            nota = TECLADO.nextFloat();
        }
        return nota;
    }

    // Lee un entero entre desde y hasta
    static int leerEnteroValido(int desde, int hasta) {
        int numero = TECLADO.nextInt();
        while (numero < desde || numero > hasta) {
            System.out.println("El nº introducido es incorrecto, tiene que estrar entre " + desde + " y " + hasta);
            numero = TECLADO.nextInt();
        }
        TECLADO.nextLine();
        return numero;
    }

    // Busca un texto en un vector, devolviendo la posición y si no está da -1
    static int buscar(String[] vector, String texto) {
        int posicion = -1;
        for (int i = 0; i < vector.length; i++) {
            if (vector[i].toLowerCase().equals(texto.toLowerCase())) {
                posicion = i;
            }
        }
        return posicion;
    }

    // Cálculo de la nota media de los alumnos
    static float mediaAlumno(float[][] notas, int alumno) {
        float suma = 0;
        for (int c = 0; c < notas[alumno].length; c++) {
            suma = suma + notas[alumno][c];
        }
        return suma / notas[alumno].length;
    }

    // Cálculo de las notas medias de una asignatura
    static float mediaAsignatura(float[][] notas, int asignatura) {
        float suma = 0;
        for (int f = 0; f < notas.length; f++) {
            suma = suma + notas[f][asignatura];
        }
        return suma / notas.length;
    }

    // MENÚ PRINCIPAL DE LAS OPCIONES DEL PROGRAMA

    // Muestra en consola el menú con las opciones hasta que se llega a la opción 5
    static void realizarTareas(String[] asignaturas, String[] dnis, float[][] notas) {
        int opcionElegida;
        do {
            mostrarMenu();
            opcionElegida = leerEnteroValido(1, 5);
            if (opcionElegida != 5) {
                procesar(opcionElegida, asignaturas, dnis, notas);
            }
        } while (opcionElegida != 5);
    }

    static void mostrarMenu() {
        System.out.println("\n1. Gestión por asignaturas\n2. Gestión por alumnos\n"
                + "3. Gestión mixta\n4. Mostrar la información completa\n5. Finalizar el programa");
        System.out.println("Introduce la opción que deseas elegir:");
    }

    // Llama al método correspondiente a la opción elegida
    static void procesar(int opcion, String[] asignaturas, String[] dnis, float[][] notas) {
        switch (opcion) {
            case 1:
                menuAsignaturas(asignaturas, dnis, notas);
                break;
            case 2:
                menuAlumnos(asignaturas, dnis, notas);
                break;
            case 3:
                menuMixto(asignaturas, dnis, notas);
                break;
            case 4:
                mostrarTodo(asignaturas, dnis, notas);
                break;
        }
    }

    // OPCIÓN 4, MOSTRAR INFORMACIÓN COMPLETA

    // Mostrar la tabla con las notas y medias
    static void mostrarTodo(String[] asignaturas, String[] dnis, float[][] notas) {
        System.out.println();
        mostrarCabecera(asignaturas);
        mostrarAlumnos(dnis, notas);
        mostrarMediasAsignaturas(notas);
    }

    // Mostrar los nombres de las asignaturas
    static void mostrarCabecera(String[] asignaturas) {
        System.out.print("DNI\t\t");
        for (int c = 0; c < asignaturas.length; c++) {
            System.out.print(asignaturas[c] + "\t");
        }
        System.out.println("MEDIA");
    }

    // Mostrar DNI, notas y media por alumno
    static void mostrarAlumnos(String[] dnis, float[][] notas) {
        for (int f = 0; f < notas.length; f++) {
            System.out.print(dnis[f] + "\t");
            for (int c = 0; c < notas[f].length; c++) {
                System.out.print(notas[f][c] + "\t");
            }
            System.out.printf("%.2f\n", mediaAlumno(notas, f));
        }
    }

    // Mostrar la media de cada asignatura
    static void mostrarMediasAsignaturas(float[][] notas) {
        System.out.print("MEDIA\t\t");
        for (int c = 0; c < notas[0].length; c++) {
            System.out.printf("%.2f\t", mediaAsignatura(notas, c));
        }
        System.out.println();
    }
}