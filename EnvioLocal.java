public class EnvioLocal extends Envio {
    private int distanciaKm;

    public EnvioLocal(String codigo, String destinatario, double costoBase, int distanciaKm) {
        super(codigo, destinatario, costoBase);
        this.distanciaKm = distanciaKm;
    }
/*En EnvioLocal, sobrescribe el método:
o Llama a super.obtenerDetalles().
o Agrega al final: " - Distancia: X km" */

    @Override
    public String obtenerDetalles() {
        return super.obtenerDetalles() + " Distancia: " + distanciaKm + " km";
    }
}