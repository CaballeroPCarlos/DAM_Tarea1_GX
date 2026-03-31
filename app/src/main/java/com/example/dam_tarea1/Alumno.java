package com.example.dam_tarea1;

import java.io.Serializable;
public class Alumno implements Serializable {
    private String apellido;
    private String curso;
    private double nota1, nota2, nota3;

    public Alumno(String apellido, String curso, double nota1, double nota2, double nota3) {
        this.apellido = apellido;
        this.curso = curso;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.nota3 = nota3;
    }

    public String getApellido() {
        return apellido;
    }

    public String getCurso() {
        return curso;
    }

    public double getNota1() { return nota1; }
    public double getNota2() { return nota2; }
    public double getNota3() { return nota3; }

    public void setNotas(double n1, double n2, double n3) {
        this.nota1 = n1;
        this.nota2 = n2;
        this.nota3 = n3;
    }

    public double getPromedio() {
        return (nota1 + nota2 + nota3) / 3;
    }

    public String getEstado() {
        return getPromedio() >= 11 ? "Aprobado" : "Desaprobado";
    }
}
