public class ProcesoCPU extends Proceso {
    private int operacionesRealizadas;
    private double tiempoCPU;
    
    public ProcesoCPU(int pid, String nombre) {
        super(pid, nombre);
        this.operacionesRealizadas = 0;
        this.tiempoCPU = 0.0;
    }
    
    @Override
    public String ejecutar() {
        estado = EstadoProceso.EJECUTANDO;
        long inicio = System.currentTimeMillis();
        
        realizarCalculos();
        
        long fin = System.currentTimeMillis();
        tiempoCPU = (fin - inicio) / 1000.0;
        estado = EstadoProceso.TERMINADO;
        
        return generarLog("Proceso CPU completado. Operaciones: " + 
                         operacionesRealizadas + ", Tiempo CPU: " + 
                         String.format("%.2f", tiempoCPU) + "s");
    }
    
    /**
     * Simula cálculos intensivos de CPU.
     */
    private void realizarCalculos() {
        long resultado = 0;
        for (int i = 0; i < 1000000; i++) {
            resultado += (long) Math.sqrt(i) * Math.pow(i, 2);
            operacionesRealizadas++;
        }
    }
    
    public int getOperacionesRealizadas() {
        return operacionesRealizadas;
    }
    
    public double getTiempoCPU() {
        return tiempoCPU;
    }
    
    @Override
    public String toString() {
        return super.toString() + " | Tipo: CPU | Operaciones: " + operacionesRealizadas;
    }
}