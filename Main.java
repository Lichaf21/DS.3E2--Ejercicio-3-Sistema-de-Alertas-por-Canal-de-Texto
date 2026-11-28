// 1. Interfaz del Producto
interface CanalAlerta {
    void enviarAlerta(String mensaje);
}

// 2. Productos Concretos
class AlertaConsola implements CanalAlerta {
    @Override
    public void enviarAlerta(String mensaje) {
        System.out.println("[ALERTA CONSOLA] " + mensaje);
    }
}

class AlertaArchivo implements CanalAlerta {
    @Override
    public void enviarAlerta(String mensaje) {
        System.out.println("[ALERTA ARCHIVO - system_events.log] Escribiendo registro: " + mensaje);
    }
}

// 3. Creador Abstracto (Factory Method)
abstract class CreadorAlerta {
    // Método Fábrica Abstracto
    public abstract CanalAlerta crearCanal();

    // Lógica de negocio consumidora de la alerta
    public void notificar(String mensaje) {
        System.out.println("[MONITOR] Generando alerta de sistema...");
        CanalAlerta canal = crearCanal();
        canal.enviarAlerta(mensaje);
        System.out.println("[MONITOR] Alerta procesada correctamente.\n");
    }
}

// 4. Creadores Concretos
class CreadorAlertaConsola extends CreadorAlerta {
    @Override
    public CanalAlerta crearCanal() {
        return new AlertaConsola();
    }
}

class CreadorAlertaArchivo extends CreadorAlerta {
    @Override
    public CanalAlerta crearCanal() {
        return new AlertaArchivo();
    }
}

// 5. Clase Principal Ejecutable
public class Main {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println(" SISTEMA DE MONITOREO DE SERVIDORES - ALERTAS ");
        System.out.println("==================================================\n");

        CreadorAlerta creadorConsola = new CreadorAlertaConsola();
        CreadorAlerta creadorArchivo = new CreadorAlertaArchivo();

        System.out.println("--- Envío de alerta por Consola ---");
        creadorConsola.notificar("Uso de CPU superior al 90% en servidor WEB-01");

        System.out.println("--- Envío de alerta por Archivo de Registro ---");
        creadorArchivo.notificar("Fallo de conexión a la base de datos principal");
    }
}