package compraventa;
import java.util.Date;

public class Personal {
    private int numSS;
    private String nombre;
    private String apePaterno;
    private String apeMaterno;
    private Long telPersonal;
    private Long telCasa;
    private Date fechaContrato;
    private String frecuenciaPago;
    private double sueldoBase;

    // Constructor vacío
    public Personal() {
    }

    // Constructor con parámetros
    public Personal(int numSS, String nombre, String apePaterno, String apeMaterno,
                    Long telPersonal, Long telCasa, Date fechaContrato,
                    String frecuenciaPago, double sueldoBase) {
        this.numSS = numSS;
        this.nombre = nombre;
        this.apePaterno = apePaterno;
        this.apeMaterno = apeMaterno;
        this.telPersonal = telPersonal;
        this.telCasa = telCasa;
        this.fechaContrato = fechaContrato;
        this.frecuenciaPago = frecuenciaPago;
        this.sueldoBase = sueldoBase;
    }

    // Getters y Setters
    public int getNumSS() { return numSS; }
    public void setNumSS(int numSS) { this.numSS = numSS; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApePaterno() { return apePaterno; }
    public void setApePaterno(String apePaterno) { this.apePaterno = apePaterno; }

    public String getApeMaterno() { return apeMaterno; }
    public void setApeMaterno(String apeMaterno) { this.apeMaterno = apeMaterno; }

    public Long getTelPersonal() { return telPersonal; }
    public void setTelPersonal(Long telPersonal) { this.telPersonal = telPersonal; }

    public Long getTelCasa() { return telCasa; }
    public void setTelCasa(Long telCasa) { this.telCasa = telCasa; }

    public Date getFechaContrato() { return fechaContrato; }
    public void setFechaContrato(Date fechaContrato) { this.fechaContrato = fechaContrato; }

    public String getFrecuenciaPago() { return frecuenciaPago; }
    public void setFrecuenciaPago(String frecuenciaPago) { this.frecuenciaPago = frecuenciaPago; }

    public double getSueldoBase() { return sueldoBase; }
    public void setSueldoBase(double sueldoBase) { this.sueldoBase = sueldoBase; }

}
