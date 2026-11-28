import java.math.BigDecimal;
import java.util.Objects;

public class Medicamento {
    private int idMedicamento;
    private String codigo;
    private String nombre;
    private String presentacion;
    private BigDecimal precioUnitario;
    private int stockActual;
    private int stockMinimo;
    private String posologiaEstandar;
    private boolean activo;

    public Medicamento() {
        this.precioUnitario = BigDecimal.ZERO;
        this.activo = true;
    }

    public Medicamento(int idMedicamento, String codigo, String nombre, String presentacion,
                       BigDecimal precioUnitario, int stockActual, int stockMinimo,
                       String posologiaEstandar, boolean activo) {
        this.idMedicamento = idMedicamento;
        this.codigo = validarTextoObligatorio(codigo, "El código del medicamento es obligatorio.");
        this.nombre = validarTextoObligatorio(nombre, "El nombre del medicamento es obligatorio.");
        this.presentacion = presentacion;
        this.precioUnitario = validarPrecioNoNegativo(precioUnitario);
        this.stockActual = validarCantidadNoNegativa(stockActual, "El stock inicial no puede ser negativo.");
        this.stockMinimo = validarCantidadNoNegativa(stockMinimo, "El stock mínimo no puede ser negativo.");
        this.posologiaEstandar = posologiaEstandar;
        this.activo = activo;
    }

    private String validarTextoObligatorio(String valor, String mensaje) {
        Objects.requireNonNull(valor, mensaje);
        if (valor.isBlank()) {
            throw new IllegalArgumentException(mensaje);
        }
        return valor.trim();
    }

    private BigDecimal validarPrecioNoNegativo(BigDecimal precio) {
        if (precio == null || precio.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("El precio unitario no puede ser negativo.");
        }
        return precio;
    }

    private int validarCantidadNoNegativa(int cantidad, String mensaje) {
        if (cantidad < 0) {
            throw new IllegalArgumentException(mensaje);
        }
        return cantidad;
    }

    public boolean verificarDisponibilidad(int cantidadSolicitada) {
        return activo && cantidadSolicitada > 0 && stockActual >= cantidadSolicitada;
    }

    public void descontarStock(int cantidad) {
        if (!verificarDisponibilidad(cantidad)) {
            throw new IllegalStateException(
                "Stock insuficiente o medicamento no disponible para '" + nombre + "'. Disponible: " + stockActual
            );
        }
        this.stockActual -= cantidad;
    }

    public void reponerStock(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad a reponer debe ser mayor a cero.");
        }
        this.stockActual += cantidad;
    }

    public boolean estaBajoStockMinimo() {
        return stockActual <= stockMinimo;
    }

    public String obtenerPosologiaBase() {
        if (posologiaEstandar != null && !posologiaEstandar.isBlank()) {
            return posologiaEstandar.trim();
        }
        return "Seguir la posología indicada en la consulta.";
    }

    public int getIdMedicamento() { return idMedicamento; }
    public void setIdMedicamento(int idMedicamento) { this.idMedicamento = idMedicamento; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) {
        this.codigo = validarTextoObligatorio(codigo, "El código del medicamento es obligatorio.");
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) {
        this.nombre = validarTextoObligatorio(nombre, "El nombre del medicamento es obligatorio.");
    }

    public String getPresentacion() { return presentacion; }
    public void setPresentacion(String presentacion) { this.presentacion = presentacion; }

    public BigDecimal getPrecioUnitario() { return precioUnitario; }
    public void setPrecioUnitario(BigDecimal precioUnitario) {
        this.precioUnitario = validarPrecioNoNegativo(precioUnitario);
    }

    public int getStockActual() { return stockActual; }
    public void setStockActual(int stockActual) {
        this.stockActual = validarCantidadNoNegativa(stockActual, "El stock actual no puede ser negativo.");
    }

    public int getStockMinimo() { return stockMinimo; }
    public void setStockMinimo(int stockMinimo) {
        this.stockMinimo = validarCantidadNoNegativa(stockMinimo, "El stock mínimo no puede ser negativo.");
    }

    public String getPosologiaEstandar() { return posologiaEstandar; }
    public void setPosologiaEstandar(String posologiaEstandar) { this.posologiaEstandar = posologiaEstandar; }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }
}
