public class Envio {
    private String codigo;
    private String destinatario;
    private double costoBase;

    public Envio(String codigo, String destinatario, double costoBase) {
        this.codigo = codigo;
        this.destinatario = destinatario;
        this.costoBase = costoBase;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDestinatario() {
        return destinatario;
    }

    public double getCostoBase() {
        return costoBase;
    }

    public void setDestinatario(String destinatario) {
        this.destinatario = destinatario;
    }

    public void setCostoBase(double costoBase) {
        this.costoBase = costoBase;
    }
    /* 
     Polimorfismo
     En la clase base Envio, define el método:
     public String obtenerDetalles()
     Debe retornar:
     Código: X - Destinatario: X - Costo Base: X
     /* */
     public String obtenerDetalles() {
        return "Código: " + codigo + " Destinatario: " + destinatario + " Costo Base: " + costoBase;
    }
    
}

    

    


    








