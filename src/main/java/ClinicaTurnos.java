/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

import com.mycompany.clinicaturnos.Paciente;
import java.util.*;

public class ClinicaTurnos {
    public static void main(String[] args) {
    Scanner scanner = new Scanner (System.in);
    PriorityQueue<Paciente> cola = new PriorityQueue<>();
    HashSet<String> nombresRegistrados = new HashSet<>();
    
    while (true) {
        System.out.println("/n1. Agregar paciente");
        System.out.println("2. Ver proximo paciente");
        System.out.println("3. Atender proximo paciente");
        System.out.println("4. Ver todos los pacienes");
        System.out.println("5_ Salir");
        System.out.print("Seleccione una opción: ");
        int opcion = scanner.nextInt();
        scanner.nextLine(); // limpiar buffet
        
        switch (opcion) {
            case 1 -> {
                System.out.print("Nombre del paciente: ");
                String nombre = scanner.nextLine();
                if (nombresRegistrados.contains(nombre)) {
                    System.out.println("X Este paciente ya fue registrado.");
                    break;
                }
                System.out.print("Urgencia (1-5): ");
                int urgencia = scanner.nextInt();
                scanner.nextLine(); //Limpiar buffet
                cola.add(new Paciente(nombre, urgencia));
                nombresRegistrados.add(nombre);
                System.out.println(" Paciente agregado");
            }
            case 2 -> {
                Paciente siguiente = cola.peek();
                System.out.println(siguiente != null? " Proximo paciente: " + siguiente: "No hay pacientes en espera.");
            }
            case 3 -> {
                Paciente atendido= cola.poll();
                if (atendido != null) {
                    nombresRegistrados.remove(atendido.getNombre());
                    System.out.println(" Atendido a: " + atendido);
                } else {
                    System.out.println("No hay pacientes para atender.");
                    
                }
            }
            case 4 -> {
        if (cola.isEmpty()) {
        System.out.println(" lista vacia.");
    } else {
    System.out.println(" Pacientes pendientes:");
    for (Paciente p : cola) System.out.println("- " + p);
    }
    }
    case 5 -> {
    System.out.println(" Saliendo...");
    return;
    }
    default -> System.out.println(" Opcion inválida.");
    }
}
}
}