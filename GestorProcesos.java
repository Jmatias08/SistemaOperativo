import java.util.ArrayList;


public class GestorProcesos {
    private ArrayList<Proceso> procesos;
    private int contadorPID;
    
    public GestorProcesos() {
        this.procesos = new ArrayList<>();
        this.contadorPID = 1000; 
    }
    

    public boolean agregarProceso(Proceso proceso) {
        if (proceso == null || !validarProceso(proceso)) {
            return false;
        }

        if (buscarPorPID(proceso.getPid()) != null) {
            return false;
        }
        
        return procesos.add(proceso);
    }

    public boolean agregarProceso(String nombre, TipoProceso tipo) {
        int pid = generarPID();
        return agregarProceso(pid, nombre, tipo);
    }

    public boolean agregarProceso(int pid, String nombre, TipoProceso tipo) {
        Proceso nuevoProceso = null;
        
        switch (tipo) {
            case CPU:
                nuevoProceso = new ProcesoCPU(pid, nombre);
                break;
            case IO:
                nuevoProceso = new ProcesoIO(pid, nombre, "Disco");
                break;
            case DAEMON:
                nuevoProceso = new Daemon(pid, nombre, "Servicio General");
                break;
            case INTERACTIVO:
                nuevoProceso = new ProcesoInteractivo(pid, nombre);
                break;
            case SISTEMA:
                nuevoProceso = new ProcesoSistema(pid, nombre, 5);
                break;
            case BATCH:
                nuevoProceso = new ProcesoBatch(pid, nombre, 3);
                break;
            case ZOMBIE:
                nuevoProceso = new ProcesoZombie(pid, nombre, 1);
                break;
        }
        
        return agregarProceso(nuevoProceso);
    }
    
    //Ejecuta un proceso específico por su PID.

    public String ejecutarProceso(int pid) {
        Proceso proceso = buscarPorPID(pid);
        if (proceso == null) {
            return null;
        }
        
        return proceso.ejecutar();
    }
    

    public ArrayList<String> ejecutarTodos() {
        ArrayList<String> resultados = new ArrayList<>();
        
        for (Proceso proceso : procesos) {
            String resultado = proceso.ejecutar();
            resultados.add(resultado);
        }
        
        return resultados;
    }
    
    // Retorna procesos
    public ArrayList<Proceso> listarProcesos() {
        return new ArrayList<>(procesos); // Retorna una copia
    }
    
    //Busca un proceso por su PID.
    public Proceso buscarPorPID(int pid) {
        for (Proceso proceso : procesos) {
            if (proceso.getPid() == pid) {
                return proceso;
            }
        }
        return null;
    }
    
    // Elimina el proceso
    public boolean eliminarProceso(int pid) {
        Proceso proceso = buscarPorPID(pid);
        if (proceso == null) {
            return false;
        }
        
        return procesos.remove(proceso);
    }
    
    // Retorna la cantidad total de procesos registrados.
     
    public int obtenerCantidadProcesos() {
        return procesos.size();
    }

   // Cuenta cuántos procesos hay de un tipo específico.

    public int obtenerCantidadPorTipo(TipoProceso tipo) {
        int cantidad = 0;
        
        for (Proceso proceso : procesos) {
            if (esDelTipo(proceso, tipo)) {
                cantidad++;
            }
        }
        
        return cantidad;
    }
    
    //Elimina todos los procesos que están en estado TERMINADO.

    public int limpiarProcesosTerminados() {
        int eliminados = 0;
        ArrayList<Proceso> aEliminar = new ArrayList<>();
        
        for (Proceso proceso : procesos) {
            if (proceso.getEstado() == EstadoProceso.TERMINADO) {
                aEliminar.add(proceso);
            }
        }
        
        for (Proceso proceso : aEliminar) {
            if (procesos.remove(proceso)) {
                eliminados++;
            }
        }
        
        return eliminados;
    }
    
   // Genera un nuevo PID único

    public int generarPID() {
        return contadorPID++;
    }

    private boolean validarProceso(Proceso proceso) {
        return proceso.getNombre() != null && !proceso.getNombre().trim().isEmpty();
    }
    

    private boolean esDelTipo(Proceso proceso, TipoProceso tipo) {
        switch (tipo) {
            case CPU:
                return proceso instanceof ProcesoCPU;
            case IO:
                return proceso instanceof ProcesoIO;
            case DAEMON:
                return proceso instanceof Daemon;
            case INTERACTIVO:
                return proceso instanceof ProcesoInteractivo;
            case SISTEMA:
                return proceso instanceof ProcesoSistema;
            case BATCH:
                return proceso instanceof ProcesoBatch;
            case ZOMBIE:
                return proceso instanceof ProcesoZombie;
            default:
                return false;
        }
    }
}