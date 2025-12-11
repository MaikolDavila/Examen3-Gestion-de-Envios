public class GestorEnvios {
    
    private Envio[] envios;
    private int contador;

    public GestorEnvios(int capacidad) {
        envios = new Envio[capacidad];
        contador = 0;
    }

    public void agregarEnvio(Envio e) {
        if (contador < envios.length) {
            envios[contador] = e;
            contador++;
        } else {
            System.out.println("Capacidad máxima alcanzada");
        }
    }

    public Envio[] getEnvios() {
        return envios;
    }

    public int getContador() {
        return contador;
    }
}



























































/*public class Main {
    public static void main(String[] args) {
        GestorEnvios gestor = new GestorEnvios(4);

        // Crear 2 envíos locales
        EnvioLocal envioLocal1 = new EnvioLocal("L001", "Juan Pérez", 100.0, 10);
        EnvioLocal envioLocal2 = new EnvioLocal("L002", "María López", 150.0, 20);

        // Crear 2 envíos internacionales
        EnvioInternacional envioInternacional1 = new EnvioInternacional("I001", "Pedro Gómez", 200.0, 50.0);
        EnvioInternacional envioInternacional2 = new EnvioInternacional("I002", "Ana Torres", 250.0, 75.0);

        // Agregar envíos al gestor
        gestor.agregarEnvio(envioLocal1);
        gestor.agregarEnvio(envioLocal2);
        gestor.agregarEnvio(envioInternacional1);
        gestor.agregarEnvio(envioInternacional2);

        // Mostrar detalles y calcular costo total
        double costoTotal = 0.0;

        for (int i = 0; i < gestor.getContador(); i++) {
            Envio envio = gestor.getEnvios()[i];
            System.out.println(envio.obtenerDetalles());
            if (envio instanceof EnvioInternacional) {
                costoTotal += envio.getCostoBase() + ((EnvioInternacional) envio).impuestoAduana;
            } else {
                costoTotal += envio.getCostoBase();
            }
        }

        System.out.println("Costo total: " + costoTotal);
    }
}/* */