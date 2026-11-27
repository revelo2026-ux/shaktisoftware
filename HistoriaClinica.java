import java.time.LocalDateTime;

public class HistoriaClinica {
    private int idHistoria;
    private int idPaciente;
    private LocalDateTime fechaConsulta;
    private String motivoConsulta;
    private double pesoKg;
    private double estaturaM;
    private double imc;

public HistoriaClinica(int idHistoria,int idPaciente,LocalDateTime fechaConsulta,
    String motivoConsulta,double pesoKg,double estaturaM,double imc){
        this.idHistoria = idHistoria;
        this.idPaciente = idPaciente;
        this.fechaConsulta = fechaConsulta;
        this.motivoConsulta = motivoConsulta;
        this.pesoKg = pesoKg;
        this.estaturaM = estaturaM;
        this.imc =imc;
}

public void calcularParametros(){
    if (this.estaturaM > 0 && this.pesoKg > 0) {
        this.imc = this.pesoKg / (this.estaturaM * this.estaturaM);
    }else{
        this.imc = 0;
    }
}
public boolean guardarConsulta(){
    return false;
}
public int getIdHistoria(){
    return idHistoria;
}
public void setIdHistoria(int idHistoria){
    this.idHistoria = idHistoria;
}
public int getIdPaciente(){
    return idPaciente;
}
public void setIdPaciente(int idPaciente){
    this.idPaciente =idPaciente;
}
public LocalDateTime getFechaConsulta(){
    return fechaConsulta;
}
public void setFechaConsulta(LocalDateTime fechaConsulta){
    this.fechaConsulta = fechaConsulta;
}
public String getMotivoConsulta(){
    return motivoConsulta;
}
public void setMotivoConsulta(String motivoConsulta){
    this.motivoConsulta = motivoConsulta;
}
public double getPesoKg(){
    return pesoKg;
}
public void setPesoKg(double pesoKg){
    this.pesoKg = pesoKg;
}
public double getEstaturaM(){
    return estaturaM;
}
public void setEstaturaM(double estaturaM){
    this.estaturaM = estaturaM;
}
public double getImc(){
    return imc;
}
public void setImc(double imc){
    this.imc = imc;
}
}