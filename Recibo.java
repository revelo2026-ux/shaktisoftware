import java.time.LocalDateTime;

public class Recibo {
    private int idRecibo;
    private int idHistoria;
    private LocalDateTime fechaEmision;
    private double totalPagar;
    private String indicacionesResumen;

public Recibo(int idRecibo, int idHistoria, LocalDateTime fechaEmision,
    double totalPagar,String indicacionesResumen){
        this.idRecibo = idRecibo;
        this.idHistoria = idHistoria;
        this.fechaEmision = fechaEmision;
        this.totalPagar = totalPagar;
        this.indicacionesResumen = indicacionesResumen;
}
public double calcularTotal(){
    return this.totalPagar;
}
public void exportarPDF(){

}
public void imprimirRecibo(){

}
public int getRecibo(){
    return idRecibo;
}
public void setRecibo(int idRecibo){
    this.idRecibo = idRecibo;
}
public int getIdHistoria(){
    return idHistoria;
}
public void setIdHistoria(int idHistoria){
    this.idHistoria = idHistoria;
}
public LocalDateTime getFechaEmision(){
    return fechaEmision;
}
public void setFechaEmision(LocalDateTime fechaEmision){
    this.fechaEmision = fechaEmision;
}
public String getIndicacionesResumen(){
    return indicacionesResumen;
}
public void setIndicacionesResumen(String indicacionesResumen){
    this.indicacionesResumen = indicacionesResumen;
}
}
