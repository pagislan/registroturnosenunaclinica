package com.mycompany.clinicaturnos;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author señor CPU
 */
public class Paciente implements Comparable<Paciente> {
    private String nombre;
    private int urgencia;
    
    public Paciente(String nombre, int urgencia) {
        this.nombre = nombre;
        this.urgencia = urgencia;
    }
    public String getNombre(){
        return nombre;
    }
    public int getUrgencia() {
        return urgencia;
    }
    @Override
    public int compareTo(Paciente otro) {
        return Integer.compare(this.urgencia, otro.urgencia);
    } 
    @Override
    public String toString() {
        return nombre + " (Urgencia: " + urgencia + ")";
    }
}
    