public class ProcesoInteractivo extends Proceso {
    private boolean requiereInput;
    private int prioridad;
    
    public ProcesoInteractivo(int pid, String nombre) {
        super(pid, nombre);
        this.requiereInput = true;
        this.prioridad = 10; // Alta prioridad
    }
    
    @Override
    public String ejecutar() {
        estado = EstadoProceso.EJECUTANDO;
        StringBuilder log = new StringBuilder();
        
        log.append(generarLog("Proceso interactivo iniciado (Prioridad: " + 
                             prioridad + ")")).append("\n");
        
        // Simular espera de input del usuario
        log.append(solicitarInput()).append("\n");
        
        estado = EstadoProceso.TERMINADO;
        log.append(generarLog("Proceso interactivo completado"));
        
        return log.toString();
    }
    
    public String solicitarInput() {
        estado = EstadoProceso.BLOQUEADO;
        simularTrabajo(1000); 
        return generarLog("Input del usuario recibido");
    }
    
    public int getPrioridad() {
        return prioridad;
    }
    
    @Override
    public String toString() {
        return super.toString() + " | Tipo: Interactivo | Prioridad: " + prioridad;
    }
}