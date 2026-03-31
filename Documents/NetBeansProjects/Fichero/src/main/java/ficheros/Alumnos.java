/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ficheros;

/**
 *
 * @author Joao Henrique
 */

//clase Alumnos
public class Alumnos {
    private String nombre;
    private String apellido;
    private int edad;
    private String curso;
    private String dni;

    public Alumnos(String nombre, String apellido, int edad, String curso, String dni) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.curso = curso;
        this.dni = dni;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public int getEdad() {
        return edad;
    }

    public String getCurso() {
        return curso;
    }

    public String getDni() {
        return dni;
    }

    public String toFileString() {
    return nombre + ";" + apellido + ";" + edad + ";" + curso + ";" + dni;
    }

    @Override
    public String toString() {
        return "Alumnos{nombre=" + nombre + ", apellido=" + apellido +
               ", edad=" + edad + ", curso=" + curso + ", dni=" + dni + "}";
    }
}
    

