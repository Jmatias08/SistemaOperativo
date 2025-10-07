public enum TipoProceso {
    CPU,
    IO,
    DAEMON,
    INTERACTIVO,
    SISTEMA,
    BATCH,
    ZOMBIE;
    
    @Override
    public String toString() {
        switch(this) {
            case CPU: return "CPU";
            case IO: return "I/O";
            case DAEMON: return "Daemon";
            case INTERACTIVO: return "Interactivo";
            case SISTEMA: return "Sistema";
            case BATCH: return "Batch";
            case ZOMBIE: return "Zombie";
            default: return super.toString();
        }
    }
}