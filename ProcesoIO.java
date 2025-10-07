
public class ProcesoIO extends Proceso {
    private String dispositivo;
    private int tiempoEspera;
    
    public ProcesoIO(int pid, String nombre, String dispositivo) {
        super(pid, nombre);
        this.dispositivo = dispositivo;
        this.tiempoEspera = 2000; 
    }
    
    @Override
    public String ejecutar() {
        estado = EstadoProceso.EJECUTANDO;
        
        String resultado = generarLog("Iniciando operación I/O en dispositivo: " + dispositivo);
        
        esperarDispositivo();
        
        estado = EstadoProceso.TERMINADO;
        resultado += "\n" + generarLog("Operación I/O completada en " + 
                                       dispositivo + " después de " + 
                                       (tiempoEspera/1000.0) + "s");
        
        return resultado;
    }
    
    /**
     * Simula la espera de una operación de I/O bloqueando el proceso.
     */
    private void esperarDispositivo() {
        estado = EstadoProceso.BLOQUEADO;
        simularTrabajo(tiempoEspera);
    }
    
    public String getDispositivo() {
        return dispositivo;
    }
    
    public int getTiempoEspera() {
        return tiempoEspera;
    }
    
    @Override
    public String toString() {
        return super.toString() + " | Tipo: I/O | Dispositivo: " + dispositivo;
    }
}