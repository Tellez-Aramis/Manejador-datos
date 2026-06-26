package compraventa;

public class Proveedores {
    private String rfc;
    private String nomEmpresa;
    private String nombreRepresentante;
    private String apeP_Representante;
    private long telContacto;
    private String diaPedido;
    private String diaEntrega;
    private String tipoPago;
    
    public Proveedores() {
    }
    
    public Proveedores(String rfc, String nomEmpresa, String nombreRepresentante, 
                      String apeP_Representante, long telContacto, String diaPedido, 
                      String diaEntrega, String tipoPago) {
        this.rfc = rfc;
        this.nomEmpresa = nomEmpresa;
        this.nombreRepresentante = nombreRepresentante;
        this.apeP_Representante = apeP_Representante;
        this.telContacto = telContacto;
        this.diaPedido = diaPedido;
        this.diaEntrega = diaEntrega;
        this.tipoPago = tipoPago;
    }

    // Getters y Setters 
    public String getRfc() { return rfc; }
    public void setRfc(String rfc) { this.rfc = rfc; }

    public String getNomEmpresa() { return nomEmpresa; }
    public void setNomEmpresa(String nomEmpresa) { this.nomEmpresa = nomEmpresa; }

    public String getNombreRepresentante() { return nombreRepresentante; }
    public void setNombreRepresentante(String nombreRepresentante) { this.nombreRepresentante = nombreRepresentante; }

    public String getApeP_Representante() { return apeP_Representante; }
    public void setApeP_Representante(String apeP_Representante) { this.apeP_Representante = apeP_Representante; }

    public long getTelContacto() { return telContacto; }
    public void setTelContacto(long telContacto) { this.telContacto = telContacto; }

    public String getDiaPedido() { return diaPedido; }
    public void setDiaPedido(String diaPedido) { this.diaPedido = diaPedido; }

    public String getDiaEntrega() { return diaEntrega; }
    public void setDiaEntrega(String diaEntrega) { this.diaEntrega = diaEntrega; }

    public String getTipoPago() { return tipoPago; }
    public void setTipoPago(String tipoPago) { this.tipoPago = tipoPago; }
}