import java.util.ArrayList;
import java.util.Scanner;
public class ControladorProcesos {
    private GestorProcesos gestor;
    private VistaConsola vista;
    private Scanner scanner;
    private boolean ejecutando;
    

    public ControladorProcesos(GestorProcesos gestor, VistaConsola vista) {
        this.gestor = gestor;
        this.vista = vista;
        this.scanner = new Scanner(System.in);
        this.ejecutando = false;
    }
    
    /**
     * Inicia el ciclo principal de la aplicación.
     */
    public void iniciar() {
        vista.mostrarEncabezado();
        ejecutando = true;
        
        int opcion;
        do {
            vista.mostrarMenu();
            opcion = leerEntero();
            
            if (validarOpcion(opcion, 0, 14)) {
                procesarOpcion(opcion);
            } else {
                vista.mostrarError("Opción inválida. Intente nuevamente.");
            }
            
            if (opcion != 0) {
                vista.pausar();
                scanner.nextLine(); 
            }
            
        } while (opcion != 0);
        
        ejecutando = false;
    }
    
    /**
     * Cierra recursos del controlador.
     */
    public void cerrar() {
        if (scanner != null) {
            scanner.close();
        }
    }
    

    private void procesarOpcion(int opcion) {
        switch (opcion) {
            case 1:
                crearProcesoCPU();
                break;
            case 2:
                crearProcesoIO();
                break;
            case 3:
                crearDaemon();
                break;
            case 4:
                crearProcesoInteractivo();
                break;
            case 5:
                crearProcesoSistema();
                break;
            case 6:
                crearProcesoBatch();
                break;
            case 7:
                crearProcesoZombie();
                break;
            case 8:
                listarProcesos();
                break;
            case 9:
                ejecutarProcesoPorPID();
                break;
            case 10:
                ejecutarTodosProcesos();
                break;
            case 11:
                buscarProceso();
                break;
            case 12:
                eliminarProceso();
                break;
            case 13:
                limpiarProcesosTerminados();
                break;
            case 14:
                mostrarEstadisticas();
                break;
            case 0:
                vista.mostrarMensaje("\nSaliendo del sistema...");
                break;
        }
    }
    
    /**
     * Crea un nuevo proceso de tipo CPU.
     */
    private void crearProcesoCPU() {
        vista.mostrarMensaje("\n--- Crear Proceso CPU ---");
        vista.mostrarMensaje("Ingrese el nombre del proceso:");
        String nombre = leerCadena();
        
        if (nombre.isEmpty()) {
            vista.mostrarError("El nombre no puede estar vacío.");
            return;
        }
        
        boolean exito = gestor.agregarProceso(nombre, TipoProceso.CPU);
        
        if (exito) {
            vista.mostrarMensaje("✓ Proceso CPU creado exitosamente.");
        } else {
            vista.mostrarError("No se pudo crear el proceso.");
        }
    }
    
    /**
     * Crea un nuevo proceso de tipo I/O.
     */
    private void crearProcesoIO() {
        vista.mostrarMensaje("\n--- Crear Proceso I/O ---");
        vista.mostrarMensaje("Ingrese el nombre del proceso:");
        String nombre = leerCadena();
        
        if (nombre.isEmpty()) {
            vista.mostrarError("El nombre no puede estar vacío.");
            return;
        }
        
        vista.mostrarMensaje("Ingrese el nombre del dispositivo (Disco/Red/Teclado):");
        String dispositivo = leerCadena();
        
        if (dispositivo.isEmpty()) {
            dispositivo = "Disco"; // Valor por defecto
        }
        
        int pid = gestor.generarPID();
        ProcesoIO proceso = new ProcesoIO(pid, nombre, dispositivo);
        boolean exito = gestor.agregarProceso(proceso);
        
        if (exito) {
            vista.mostrarMensaje("✓ Proceso I/O creado exitosamente.");
        } else {
            vista.mostrarError("No se pudo crear el proceso.");
        }
    }
    
    /**
     * Crea un nuevo proceso Daemon.
     */
    private void crearDaemon() {
        vista.mostrarMensaje("\n--- Crear Proceso Daemon ---");
        vista.mostrarMensaje("Ingrese el nombre del daemon:");
        String nombre = leerCadena();
        
        if (nombre.isEmpty()) {
            vista.mostrarError("El nombre no puede estar vacío.");
            return;
        }
        
        vista.mostrarMensaje("Ingrese el nombre del servicio:");
        String servicio = leerCadena();
        
        if (servicio.isEmpty()) {
            servicio = "Servicio General"; // Valor por defecto
        }
        
        int pid = gestor.generarPID();
        Daemon daemon = new Daemon(pid, nombre, servicio);
        boolean exito = gestor.agregarProceso(daemon);
        
        if (exito) {
            vista.mostrarMensaje("✓ Daemon creado exitosamente.");
        } else {
            vista.mostrarError("No se pudo crear el daemon.");
        }
    }
    
    /**
     * Crea un nuevo proceso Interactivo.
     */
    private void crearProcesoInteractivo() {
        vista.mostrarMensaje("\n--- Crear Proceso Interactivo ---");
        vista.mostrarMensaje("Ingrese el nombre del proceso:");
        String nombre = leerCadena();
        
        if (nombre.isEmpty()) {
            vista.mostrarError("El nombre no puede estar vacío.");
            return;
        }
        
        boolean exito = gestor.agregarProceso(nombre, TipoProceso.INTERACTIVO);
        
        if (exito) {
            vista.mostrarMensaje("✓ Proceso Interactivo creado exitosamente.");
        } else {
            vista.mostrarError("No se pudo crear el proceso.");
        }
    }
    
    /**
     * Crea un nuevo proceso del Sistema.
     */
    private void crearProcesoSistema() {
        vista.mostrarMensaje("\n--- Crear Proceso del Sistema ---");
        vista.mostrarMensaje("Ingrese el nombre del proceso:");
        String nombre = leerCadena();
        
        if (nombre.isEmpty()) {
            vista.mostrarError("El nombre no puede estar vacío.");
            return;
        }
        
        vista.mostrarMensaje("Ingrese el nivel de criticidad (1-10):");
        int criticidad = leerEntero();
        
        if (criticidad < 1 || criticidad > 10) {
            vista.mostrarMensaje("Criticidad inválida. Usando valor por defecto: 5");
            criticidad = 5;
        }
        
        int pid = gestor.generarPID();
        ProcesoSistema proceso = new ProcesoSistema(pid, nombre, criticidad);
        boolean exito = gestor.agregarProceso(proceso);
        
        if (exito) {
            vista.mostrarMensaje("✓ Proceso del Sistema creado exitosamente.");
        } else {
            vista.mostrarError("No se pudo crear el proceso.");
        }
    }
    
    /**
     * Crea un nuevo proceso Batch.
     */
    private void crearProcesoBatch() {
        vista.mostrarMensaje("\n--- Crear Proceso Batch ---");
        vista.mostrarMensaje("Ingrese el nombre del proceso:");
        String nombre = leerCadena();
        
        if (nombre.isEmpty()) {
            vista.mostrarError("El nombre no puede estar vacío.");
            return;
        }
        
        vista.mostrarMensaje("Ingrese la cantidad de tareas en cola:");
        int tareas = leerEntero();
        
        if (tareas <= 0) {
            vista.mostrarMensaje("Cantidad inválida. Usando valor por defecto: 3");
            tareas = 3;
        }
        
        int pid = gestor.generarPID();
        ProcesoBatch proceso = new ProcesoBatch(pid, nombre, tareas);
        boolean exito = gestor.agregarProceso(proceso);
        
        if (exito) {
            vista.mostrarMensaje("✓ Proceso Batch creado exitosamente.");
        } else {
            vista.mostrarError("No se pudo crear el proceso.");
        }
    }
    
    /**
     * Crea un nuevo proceso Zombie.
     */
    private void crearProcesoZombie() {
        vista.mostrarMensaje("\n--- Crear Proceso Zombie ---");
        vista.mostrarMensaje("Ingrese el nombre del proceso zombie:");
        String nombre = leerCadena();
        
        if (nombre.isEmpty()) {
            vista.mostrarError("El nombre no puede estar vacío.");
            return;
        }
        
        vista.mostrarMensaje("Ingrese el PID del proceso padre:");
        int pidPadre = leerEntero();
        
        if (pidPadre <= 0) {
            vista.mostrarMensaje("PID inválido. Usando valor por defecto: 1");
            pidPadre = 1;
        }
        
        int pid = gestor.generarPID();
        ProcesoZombie proceso = new ProcesoZombie(pid, nombre, pidPadre);
        boolean exito = gestor.agregarProceso(proceso);
        
        if (exito) {
            vista.mostrarMensaje("✓ Proceso Zombie creado exitosamente.");
        } else {
            vista.mostrarError("No se pudo crear el proceso.");
        }
    }
    
    /**
     * Lista todos los procesos registrados.
     */
    private void listarProcesos() {
        vista.mostrarMensaje("\n--- Lista de Procesos ---");
        ArrayList<Proceso> procesos = gestor.listarProcesos();
        vista.mostrarProcesos(procesos);
    }
    
    /**
     * Ejecuta un proceso específico por su PID.
     */
    private void ejecutarProcesoPorPID() {
        vista.mostrarMensaje("\n--- Ejecutar Proceso ---");
        vista.mostrarMensaje("Ingrese el PID del proceso a ejecutar:");
        int pid = leerEntero();
        
        String resultado = gestor.ejecutarProceso(pid);
        
        if (resultado != null) {
            vista.mostrarSeparador();
            vista.mostrarMensaje("RESULTADO DE EJECUCIÓN:");
            vista.mostrarSeparador();
            vista.mostrarMensaje(resultado);
            vista.mostrarSeparador();
        } else {
            vista.mostrarError("No se encontró un proceso con PID: " + pid);
        }
    }
    
    /**
     Ejecuta todos los procesos registrados de manera polimórfica.
     Este método demuestra el uso de polimorfismo ya que ejecuta
     procesos de diferentes tipos sin conocer su clase específica.
     */
    private void ejecutarTodosProcesos() {
        vista.mostrarMensaje("\n--- Ejecutar Todos los Procesos ---");
        
        ArrayList<Proceso> procesos = gestor.listarProcesos();
        
        if (procesos.isEmpty()) {
            vista.mostrarError("No hay procesos para ejecutar.");
            return;
        }
        
        vista.mostrarMensaje("Ejecutando " + procesos.size() + " proceso(s)...\n");

        ArrayList<String> resultados = gestor.ejecutarTodos();
        vista.mostrarResultadosEjecucion(resultados);
    }

    private void buscarProceso() {
        vista.mostrarMensaje("\n--- Buscar Proceso ---");
        vista.mostrarMensaje("Ingrese el PID del proceso:");
        int pid = leerEntero();
        
        Proceso proceso = gestor.buscarPorPID(pid);
        vista.mostrarProceso(proceso);
    }
    

    private void eliminarProceso() {
        vista.mostrarMensaje("\n--- Eliminar Proceso ---");
        vista.mostrarMensaje("Ingrese el PID del proceso a eliminar:");
        int pid = leerEntero();
        
        boolean eliminado = gestor.eliminarProceso(pid);
        
        if (eliminado) {
            vista.mostrarMensaje("✓ Proceso eliminado exitosamente.");
        } else {
            vista.mostrarError("No se encontró un proceso con PID: " + pid);
        }
    }
    

    private void limpiarProcesosTerminados() {
        vista.mostrarMensaje("\n--- Limpiar Procesos Terminados ---");
        
        int eliminados = gestor.limpiarProcesosTerminados();
        
        if (eliminados > 0) {
            vista.mostrarMensaje("✓ Se eliminaron " + eliminados + " proceso(s) terminado(s).");
        } else {
            vista.mostrarMensaje("No hay procesos terminados para limpiar.");
        }
    }
    

    private void mostrarEstadisticas() {
        vista.mostrarMensaje("\n--- Estadísticas del Sistema ---");
        vista.mostrarSeparador();
        
        int total = gestor.obtenerCantidadProcesos();
        vista.mostrarMensaje("Total de procesos: " + total);
        
        if (total > 0) {
            vista.mostrarMensaje("\nProcesos por tipo:");
            vista.mostrarMensaje("  - CPU:         " + gestor.obtenerCantidadPorTipo(TipoProceso.CPU));
            vista.mostrarMensaje("  - I/O:         " + gestor.obtenerCantidadPorTipo(TipoProceso.IO));
            vista.mostrarMensaje("  - Daemon:      " + gestor.obtenerCantidadPorTipo(TipoProceso.DAEMON));
            vista.mostrarMensaje("  - Interactivo: " + gestor.obtenerCantidadPorTipo(TipoProceso.INTERACTIVO));
            vista.mostrarMensaje("  - Sistema:     " + gestor.obtenerCantidadPorTipo(TipoProceso.SISTEMA));
            vista.mostrarMensaje("  - Batch:       " + gestor.obtenerCantidadPorTipo(TipoProceso.BATCH));
            vista.mostrarMensaje("  - Zombie:      " + gestor.obtenerCantidadPorTipo(TipoProceso.ZOMBIE));
        }
        
        vista.mostrarSeparador();
    }
    

    private int leerEntero() {
        int numero = -1;
        boolean valido = false;
        
        while (!valido) {
            try {
                if (scanner.hasNextInt()) {
                    numero = scanner.nextInt();
                    scanner.nextLine(); 
                    valido = true;
                } else {
                    scanner.nextLine(); 
                    vista.mostrarError("Debe ingresar un número entero.");
                    System.out.print("Intente nuevamente: ");
                }
            } catch (Exception e) {
                scanner.nextLine(); 
                vista.mostrarError("Error al leer el número.");
                System.out.print("Intente nuevamente: ");
            }
        }
        
        return numero;
    }
    private String leerCadena() {
        return scanner.nextLine().trim();
    }
    private boolean validarOpcion(int opcion, int min, int max) {
        return opcion >= min && opcion <= max;
    }
}