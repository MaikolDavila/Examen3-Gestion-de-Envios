public class main {
    public static void main(String[] args) {
        GestorEnvios gestor = new GestorEnvios(4);

        
        EnvioLocal envioLocal1 = new EnvioLocal("01", "juan", 10000, 50);
        EnvioLocal envioLocal2 = new EnvioLocal("02", "maría", 15000, 150);

        
        EnvioInternacional envioInternacional1 = new EnvioInternacional("03", "carlitos", 20000, 5000);
        EnvioInternacional envioInternacional2 = new EnvioInternacional("04", "camilo", 25000, 10000);

       
        gestor.agregarEnvio(envioLocal1);
        gestor.agregarEnvio(envioLocal2);
        gestor.agregarEnvio(envioInternacional1);
        gestor.agregarEnvio(envioInternacional2);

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
}