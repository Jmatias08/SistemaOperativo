public abstract class Proceso {
    protected int pid;
    protected String nombre;
    protected EstadoProceso estado;

    public Proceso(int pid, String nombre) {
        this.pid = pid;
        this.nombre = nombre;
        this.estado = EstadoProceso.NUEVO;
    }

    public abstract String ejecutar();

    protected void simularTrabajo(int milisegundos) {
        try {
            Thread.sleep(milisegundos);
        } catch (InterruptedException e) {
        }
    }

    protected String generarLog(String mensaje) {
        return "[PID: " + pid + " - " + nombre + "] " + mensaje;
    }

    public int getPid() {
        return pid;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public EstadoProceso getEstado() {
        return estado;
    }
    
    public void setEstado(EstadoProceso estado) {
        this.estado = estado;
    }
    
    @Override
    public String toString() {
        return "PID: " + pid + " | Nombre: " + nombre + " | Estado: " + estado;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Proceso proceso = (Proceso) obj;
        return pid == proceso.pid;
    }
}