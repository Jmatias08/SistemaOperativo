public class ProcesoBatch extends Proceso {
    private int tareasEnCola;
    private int tareasCompletadas;
    
    public ProcesoBatch(int pid, String nombre, int tareasEnCola) {
        super(pid, nombre);
        this.tareasEnCola = tareasEnCola;
        this.tareasCompletadas = 0;
    }
    
    @Override
    public String ejecutar() {
        estado = EstadoProceso.EJECUTANDO;
        StringBuilder log = new StringBuilder();
        
        log.append(generarLog("Proceso Batch iniciado con " + tareasEnCola + 
                             " tareas en cola")).append("\n");
        
        for (int i = 0; i < tareasEnCola; i++) {
            procesarTarea(i + 1);
            log.append(generarLog("Tarea " + (i + 1) + "/" + tareasEnCola + 
                                 " completada")).append("\n");
        }
        
        estado = EstadoProceso.TERMINADO;
        log.append(generarLog("Proceso Batch finalizado. Tareas completadas: " + 
                             tareasCompletadas));
        
        return log.toString();
    }
    
    /**
     * Procesa una tarea individual del lote.
     */
    private void procesarTarea(int numeroTarea) {
        simularTrabajo(300); 
        tareasCompletadas++;
    }
    
    public int getTareasEnCola() {
        return tareasEnCola;
    }
    
    public int getTareasCompletadas() {
        return tareasCompletadas;
    }
    
    @Override
    public String toString() {
        return super.toString() + " | Tipo: Batch | Tareas: " + 
               tareasCompletadas + "/" + tareasEnCola;
    }
}