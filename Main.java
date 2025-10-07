/** 
 * Ejercicio 5 - Polimorfismo vía herencia
 * Programación Orientada a Objetos
 * 
 * José David Matías Morales
 * 251170
 */
public class Main {
    
    public static void main(String[] args) {
        // Mensaje de bienvenida
        System.out.println("\n╔═══════════════════════════════════════════════════════════╗");
        System.out.println("║  SIMULADOR DE SISTEMA OPERATIVO - GESTOR DE PROCESOS      ║");
        System.out.println("║  Universidad del Valle de Guatemala                       ║");
        System.out.println("╚═══════════════════════════════════════════════════════════╝");
        System.out.println();
        
        try {
            // Crear instancia del Modelo (lógica de negocio)
            GestorProcesos gestor = new GestorProcesos();
            
            // Crear instancia de la Vista (interfaz de usuario)
            VistaConsola vista = new VistaConsola();
            
            // Crear instancia del Controlador (coordina Modelo y Vista)
            ControladorProcesos controlador = new ControladorProcesos(gestor, vista);
            
            // Iniciar el ciclo principal de la aplicación
            controlador.iniciar();
            
            // Cerrar recursos del controlador
            controlador.cerrar();
            
        } catch (Exception e) {
            // Manejo de excepciones generales
            System.err.println("\n¡ERROR CRÍTICO!");
            System.err.println("Ocurrió un error inesperado en el sistema: " + e.getMessage());
            System.err.println("\nDetalles técnicos:");
            e.printStackTrace();
        } finally {
            // Mensaje de despedida
            System.out.println("\n════════════════════════════════════════════════════════════");
            System.out.println("  ¡Gracias por usar el Simulador de Sistema Operativo!");
            System.out.println("════════════════════════════════════════════════════════════\n");
        }
    }
}