import java.util.ArrayList;

public class VistaConsola {
    
    public void mostrarMenu() {
        mostrarSeparador();
        System.out.println("       SIMULADOR DE SISTEMA OPERATIVO");
        mostrarSeparador();
        System.out.println("1.  Crear proceso CPU");
        System.out.println("2.  Crear proceso I/O");
        System.out.println("3.  Crear proceso Daemon");
        System.out.println("4.  Crear proceso Interactivo");
        System.out.println("5.  Crear proceso del Sistema");
        System.out.println("6.  Crear proceso Batch");
        System.out.println("7.  Crear proceso Zombie");
        System.out.println("8.  Listar todos los procesos");
        System.out.println("9.  Ejecutar proceso por PID");
        System.out.println("10. Ejecutar todos los procesos");
        System.out.println("11. Buscar proceso por PID");
        System.out.println("12. Eliminar proceso");
        System.out.println("13. Limpiar procesos terminados");
        System.out.println("14. Mostrar estadísticas");
        System.out.println("0.  Salir");
        mostrarSeparador();
        System.out.print("Seleccione una opción: ");
    }
    

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
    

    public void mostrarError(String error) {
        System.out.println("ERROR: " + error);
    }
    

    public void mostrarProcesos(ArrayList<Proceso> procesos) {
        if (procesos == null || procesos.isEmpty()) {
            mostrarMensaje("No hay procesos registrados en el sistema.");
            return;
        }
        
        mostrarSeparador();
        System.out.printf("%-8s %-25s %-15s%n", "PID", "NOMBRE", "ESTADO");
        mostrarSeparador();
        
        for (Proceso proceso : procesos) {
            System.out.printf("%-8d %-25s %-15s%n", 
                            proceso.getPid(), 
                            proceso.getNombre(), 
                            proceso.getEstado());
        }
        
        mostrarSeparador();
        mostrarMensaje("Total de procesos: " + procesos.size());
    }
    

    public void mostrarProceso(Proceso proceso) {
        if (proceso == null) {
            mostrarError("Proceso no encontrado.");
            return;
        }
        
        mostrarSeparador();
        mostrarMensaje(proceso.toString());
        mostrarSeparador();
    }
    

    public void mostrarResultadosEjecucion(ArrayList<String> resultados) {
        if (resultados == null || resultados.isEmpty()) {
            mostrarMensaje("No hay resultados para mostrar.");
            return;
        }
        
        mostrarSeparador();
        mostrarMensaje("RESULTADOS DE EJECUCIÓN:");
        mostrarSeparador();
        
        for (String resultado : resultados) {
            System.out.println(resultado);
            System.out.println();
        }
        
        mostrarSeparador();
    }
    
    /**
     * Muestra un encabezado decorativo.
     */
    public void mostrarEncabezado() {
        System.out.println("\n");
        mostrarSeparador();
        System.out.println("       SISTEMA OPERATIVO - GESTOR DE PROCESOS");
        mostrarSeparador();
        System.out.println();
    }
    
    /**
     * Muestra una línea separadora.
     */
    public void mostrarSeparador() {
        System.out.println("============================================================");
    }
    
    /**
     * Solicita al usuario presionar Enter para continuar.
     */
    public void pausar() {
        System.out.print("\nPresione Enter para continuar...");
    }
}