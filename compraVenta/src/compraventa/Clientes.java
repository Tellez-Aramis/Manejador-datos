package compraventa;

public class Clientes {
    private String rfc;          
    private String nombre;      
    private String apePaterno;  
    private String apeMaterno;  
    private String calle;       
    private Integer num;       
    private String colonia;     
    private Integer cp;         
    private String alcaldia;   
    
    public Clientes() {
    }

    // Constructor con parámetros
    public Clientes(String rfc, String nombre, String apePaterno, String apeMaterno, 
                  String calle, Integer num, String colonia, Integer cp, String alcaldia) {
        this.rfc = rfc;
        this.nombre = nombre;
        this.apePaterno = apePaterno;
        this.apeMaterno = apeMaterno;
        this.calle = calle;
        this.num = num;
        this.colonia = colonia;
        this.cp = cp;
        this.alcaldia = alcaldia;
    }

    // Getters y Setters para cada campo
    public String getRFC() {return rfc;}
    public void setRFC(String rfc) {this.rfc=rfc;}
    public String getNombre() {return nombre;}
    public void setNombre(String nombre) {this.nombre=nombre;}
    public String getApellidoP() {return apePaterno;}
    public void setApellidoP(String apePaterno) {this.apePaterno=apePaterno;}
    public String getApellidoM() {return apeMaterno;}
    public void setApellidoM(String apeMaterno) {this.apeMaterno=apeMaterno;}
    public String getCalle() {return calle;}
    public void setCalle(String calle) {this.calle=calle;}
    public int getNumeroCalle() {return num;}
    public void setNumeroCalle(int num) {this.num=num;}
    public String getColonia() {return colonia;}
    public void setColonia(String colonia) {this.colonia=colonia;}
    public int getCP() {return cp;}
    public void setCP(int cp) {this.cp=cp;}
    public String getAlcaldia() {return alcaldia;}
    public void setAlcaldia(String alcaldia) {this.alcaldia=alcaldia;}
    
}