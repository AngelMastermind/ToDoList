import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        

        ArrayList<String> pendientes = new ArrayList<>();
        ArrayList<String> completadas = new ArrayList<>();

        System.out.println("To Do List");

        while (true) {
            System.out.println("\n Pedientes:");
            if (pendientes.isEmpty()) {
                System.out.println("  (ninguna)");
            } else {
                for (int i = 0; i < pendientes.size(); i++) {
                    System.out.println("  " + (i+1) + ". " + pendientes.get(i));
                }
            }

            System.out.println("\nCOMPLETADAS:");
            if (completadas.isEmpty()) {
                System.out.println("  (ninguna)");
            } else {
                for (int i = 0; i < completadas.size(); i++) {
                    System.out.println("  " + completadas.get(i));
                }
            }

            System.out.println("\n1. Agregar tarea");
            System.out.println("2. Completar tarea");
            System.out.println("3. Cambiar orden (prioridad)");
            System.out.println("4. Salir");
            System.out.print("Elige: ");
            String op = sc.nextLine();

            if (op.equals("1")) {
                System.out.print("Escribe la tarea: ");
                String tarea = sc.nextLine();
                pendientes.add(tarea);  
                System.out.println("Tarea agregada!");
            }

            else if (op.equals("2")) {
                if (pendientes.isEmpty()) {
                    System.out.println("No hay tareas para completar");
                } else {
                    System.out.print("Número de tarea completada: ");
                    int num = Integer.parseInt(sc.nextLine()) - 1;
                    if (num >= 0 && num < pendientes.size()) {
                        String tarea = pendientes.remove(num);
                        completadas.add(tarea);
                        System.out.println("¡Completada!");
                    } else {
                        System.out.println("Número incorrecto");
                    }
                }
            }

            else if (op.equals("3")) {
                if (pendientes.size() < 2) {
                    System.out.println("Necesitas al menos 2 tareas");
                } else {
                    System.out.print("Número de tarea a mover: ");
                    int origen = Integer.parseInt(sc.nextLine()) - 1;
                    System.out.print("Nueva posición: ");
                    int destino = Integer.parseInt(sc.nextLine()) - 1;

                    if (origen >= 0 && origen < pendientes.size() && 
                        destino >= 0 && destino < pendientes.size()) {
                        
                        String tarea = pendientes.get(origen);
                        pendientes.remove(origen);
                        pendientes.add(destino, tarea);
                        System.out.println("¡Prioridad cambiada!");
                    } else {
                        System.out.println("Posición inválida");
                    }
                }
            }

            else if (op.equals("4")) {
                System.out.println("¡Chau! Que termines todo");
                break;
            }

            else {
                System.out.println("Elige 1, 2, 3 o 4");
            }
        }
        sc.close();
    }
}