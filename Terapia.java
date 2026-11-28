import java.math.BigDecimal;
import java.util.Objects;

public class Terapia {
    private int idTerapia;
    private String codigo;
    private String nombre;
    private String descripcion;
    private BigDecimal costoUnitario;
    private int duracionMinutos;
    private boolean requiereCalculoParametros;
    private String indicacionesGenerales;
    private boolean activo;

    public Terapia() {
        this.costoUnitario = BigDecimal.ZERO;
        this.activo = true;
    }

    public Terapia(int idTerapia, String codigo, String nombre, String descripcion,
                   BigDecimal costoUnitario, int duracionMinutos,
                   boolean requiereCalculoParametros, String indicacionesGenerales, boolean activo) {
        this.idTerapia = idTerapia;
        this.codigo = validarTextoObligatorio(codigo, "El código de la terapia es obligatorio.");
        this.nombre = validarTextoObligatorio(nombre, "El nombre de la terapia es obligatorio.");
        this.descripcion = descripcion;
        this.costoUnitario = validarMontoNoNegativo(costoUnitario, "El costo unitario no puede ser negativo.");
        this.duracionMinutos = validarDuracionNoNegativa(duracionMinutos);
        this.requiereCalculoParametros = requiereCalculoParametros;
        this.indicacionesGenerales = indicacionesGenerales;
        this.activo = activo;
    }

    private String validarTextoObligatorio(String valor, String mensaje) {
        Objects.requireNonNull(valor, mensaje);
        if (valor.isBlank()) {
            throw new IllegalArgumentException(mensaje);
        }
        return valor.trim();
    }

    private BigDecimal validarMontoNoNegativo(BigDecimal valor, String mensaje) {
        if (valor == null || valor.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(mensaje);
        }
        return valor;
    }

    private int validarDuracionNoNegativa(int minutos) {
        if (minutos < 0) {
            throw new IllegalArgumentException("La duración en minutos no puede ser negativa.");
        }
        return minutos;
    }

    public boolean estaDisponibleParaAsignar() {
        return activo && costoUnitario != null && costoUnitario.compareTo(BigDecimal.ZERO) >= 0;
    }

    public String obtenerIndicacionBase() {
        if (indicacionesGenerales != null && !indicacionesGenerales.isBlank()) {
            return indicacionesGenerales.trim();
        }
        return "Seguir las recomendaciones indicadas por el terapeuta.";
    }

    public void activar() {
        this.activo = true;
    }

    public void desactivar() {
        this.activo = false;
    }

    public int getIdTerapia() { return idTerapia; }
    public void setIdTerapia(int idTerapia) { this.idTerapia = idTerapia; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) {
        this.codigo = validarTextoObligatorio(codigo, "El código de la terapia es obligatorio.");
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) {
        this.nombre = validarTextoObligatorio(nombre, "El nombre de la terapia es obligatorio.");
    }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public BigDecimal getCostoUnitario() { return costoUnitario; }
    public void setCostoUnitario(BigDecimal costoUnitario) {
        this.costoUnitario = validarMontoNoNegativo(costoUnitario, "El costo unitario no puede ser negativo.");
    }

    public int getDuracionMinutos() { return duracionMinutos; }
    public void setDuracionMinutos(int duracionMinutos) {
        this.duracionMinutos = validarDuracionNoNegativa(duracionMinutos);
    }

    public boolean isRequiereCalculoParametros() { return requiereCalculoParametros; }
    public void setRequiereCalculoParametros(boolean requiereCalculoParametros) {
        this.requiereCalculoParametros = requiereCalculoParametros;
    }

    public String getIndicacionesGenerales() { return indicacionesGenerales; }
    public void setIndicacionesGenerales(String indicacionesGenerales) {
        this.indicacionesGenerales = indicacionesGenerales;
    }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }
}