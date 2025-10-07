public enum EstadoProceso {
    NUEVO,
    LISTO,
    EJECUTANDO,
    BLOQUEADO,
    TERMINADO;
    
    @Override
    public String toString() {
        switch(this) {
            case NUEVO: return "Nuevo";
            case LISTO: return "Listo";
            case EJECUTANDO: return "Ejecutando";
            case BLOQUEADO: return "Bloqueado";
            case TERMINADO: return "Terminado";
            default: return super.toString();
        }
    }
}