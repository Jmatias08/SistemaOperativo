public class Daemon extends Proceso {
    private String servicio;
    private int ciclosEjecutados;
    
    public Daemon(int pid, String nombre, String servicio) {
        super(pid, nombre);
        this.servicio = servicio;
        this.ciclosEjecutados = 0;
    }
    
    @Override
    public String ejecutar() {
        estado = EstadoProceso.EJECUTANDO;
        StringBuilder log = new StringBuilder();
        
        log.append(generarLog("Daemon iniciado - Servicio: " + servicio)).append("\n");
        
        int totalCiclos = 5;
        for (int i = 0; i < totalCiclos; i++) {
            log.append(ejecutarCiclo(i + 1, totalCiclos)).append("\n");
            simularTrabajo(500); 
        }
        
        estado = EstadoProceso.TERMINADO;
        log.append(generarLog("Daemon finalizado. Total ciclos: " + ciclosEjecutados));
        
        return log.toString();
    }
    
    /**
     * Ejecuta un ciclo de trabajo del daemon.
     */
    private String ejecutarCiclo(int cicloActual, int totalCiclos) {
        ciclosEjecutados++;
        return generarLog("Ejecutando ciclo " + cicloActual + "/" + 
                         totalCiclos + " del servicio " + servicio);
    }
    
    public String getServicio() {
        return servicio;
    }
    
    public int getCiclosEjecutados() {
        return ciclosEjecutados;
    }
    
    @Override
    public String toString() {
        return super.toString() + " | Tipo: Daemon | Servicio: " + servicio;
    }
}