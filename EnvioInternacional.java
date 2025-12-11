public class EnvioInternacional extends Envio {
    double impuestoAduana;

    public EnvioInternacional(String codigo, String destinatario, double costoBase, double impuestoAduana) {
        super(codigo, destinatario, costoBase);
        this.impuestoAduana = impuestoAduana;
    }

    @Override
    public String obtenerDetalles() {
        return super.obtenerDetalles() + " Impuesto Aduana" + impuestoAduana;
    }
}


    

