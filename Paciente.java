import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Paciente{
    private int idPaciente;
    private String cedula;
    private String nombresApellidos;
    private LocalDate fechaNacimiento;
    private String telefono;
    private String antecedentes;
    private boolean consentimiento;

public Paciente(int idPaciente, String cedula,String nombresApellidos,
    LocalDate fechaNacimiento,String telefono, String antecedentes, boolean consentimiento){
        this.idPaciente = idPaciente;
        this.cedula = cedula;
        this.nombresApellidos = nombresApellidos;
        this.fechaNacimiento = fechaNacimiento;
        this.telefono = telefono;
        this.antecedentes = antecedentes;
        this.consentimiento = consentimiento;

}
public boolean insertar() {
    return false;
}
public boolean actualizar(){
    return false;
}
public List<Paciente> buscar(String criterio) {
    return new ArrayList<>();
}
public int getIdPaciente(){
    return idPaciente;
}
public void setIdPaciente(int idPaciente){
    this.idPaciente =idPaciente;
}
public String getCedula(){
    return cedula;
}
public void setCedula(String cedula){
    this.cedula = cedula;
}
public String getNombresApellidos(){
    return nombresApellidos;
}
public void setNombresApellidos(String nombresApellidos){
    this.nombresApellidos = nombresApellidos;
}
public LocalDate getFechaNacimiento(){
    return fechaNacimiento;
}
public void setFechaNacimiento(LocalDate fechaNacimiento){
    this.fechaNacimiento =fechaNacimiento;
}
public String getTelefono(){
    return telefono;
}
public void setTelefono(String telefono){
    this.telefono = telefono;
}
public String getAntecedentes(){
    return antecedentes;
}
public void setAntecedentes(String antecedentes){
    this.antecedentes = antecedentes;
}
public boolean getConsentimiento(){
    return consentimiento;
}
public void setConsentimiento(boolean consentimiento){
    this.consentimiento = consentimiento;
}
}
