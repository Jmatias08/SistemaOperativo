public class ProcesoSistema extends Proceso {
    private int nivelCriticidad;
    private boolean protegido;
    
    public ProcesoSistema(int pid, String nombre, int nivelCriticidad) {
        super(pid, nombre);
        this.nivelCriticidad = nivelCriticidad;
        this.protegido = nivelCriticidad >= 8;
    }
    
    @Override
    public String ejecutar() {
        if (!verificarPermisos()) {
            return generarLog("ERROR: Permisos insuficientes para ejecutar proceso del sistema");
        }
        
        estado = EstadoProceso.EJECUTANDO;
        StringBuilder log = new StringBuilder();
        
        log.append(generarLog("Proceso del sistema iniciado (Criticidad: " + 
                             nivelCriticidad + ", Protegido: " + protegido + ")")).append("\n");
        
        simularTrabajo(1500);
        
        estado = EstadoProceso.TERMINADO;
        log.append(generarLog("Proceso del sistema completado exitosamente"));
        
        return log.toString();
    }
    
    /**
     * Verifica si se tienen permisos para ejecutar este proceso del sistema.
     */
    private boolean verificarPermisos() {
        return true;
    }
    
    public boolean isProtegido() {
        return protegido;
    }
    
    public int getNivelCriticidad() {
        return nivelCriticidad;
    }
    
    @Override
    public String toString() {
        return super.toString() + " | Tipo: Sistema | Criticidad: " + 
               nivelCriticidad + " | Protegido: " + (protegido ? "Sí" : "No");
    }
}