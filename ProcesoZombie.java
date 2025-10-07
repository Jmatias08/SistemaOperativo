public class ProcesoZombie extends Proceso {
    private int procesoPadre;
    private int tiempoInactivo;
    
    public ProcesoZombie(int pid, String nombre, int procesoPadre) {
        super(pid, nombre);
        this.procesoPadre = procesoPadre;
        this.tiempoInactivo = 0;
        this.estado = EstadoProceso.TERMINADO; // Los zombies ya están terminados
    }
    
    @Override
    public String ejecutar() {
        StringBuilder log = new StringBuilder();
        
        log.append(generarLog("Proceso Zombie detectado")).append("\n");
        log.append(generarLog("Proceso padre PID: " + procesoPadre)).append("\n");
        log.append(generarLog("Estado: Terminado pero no liberado")).append("\n");
        
        tiempoInactivo += 5;
        
        log.append(generarLog("Tiempo inactivo: " + tiempoInactivo + "s"));
        
        return log.toString();
    }
    
    public int getProcesoPadre() {
        return procesoPadre;
    }
    
    public int getTiempoInactivo() {
        return tiempoInactivo;
    }
    
    @Override
    public String toString() {
        return super.toString() + " | Tipo: Zombie | Padre PID: " + procesoPadre;
    }
}