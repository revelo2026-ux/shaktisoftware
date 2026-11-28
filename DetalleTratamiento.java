import java.math.BigDecimal;
import java.math.RoundingMode;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class DetalleTratamiento {
    private int idDetalleTratamiento;
    private int idConsulta;
    private Terapia terapia;
    private Medicamento medicamento;
    private int cantidad;
    private String frecuencia;
    private String duracionTratamiento;
    private String parametrosCalculados;
    private String indicacionesEspecificas;
    private BigDecimal precioAplicado;
    private BigDecimal subtotal;

    public DetalleTratamiento() {
        this.precioAplicado = BigDecimal.ZERO;
        this.subtotal = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
    }

    public DetalleTratamiento(int idDetalleTratamiento, int idConsulta,
                              Terapia terapia, Medicamento medicamento,
                              int cantidad, String frecuencia, String duracionTratamiento,
                              String parametrosCalculados, String indicacionesEspecificas) {
        if (terapia == null && medicamento == null) {
            throw new IllegalArgumentException("Debe asignar una terapia o un medicamento al detalle.");
        }
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a cero.");
        }

        this.idDetalleTratamiento = idDetalleTratamiento;
        this.idConsulta = idConsulta;
        this.terapia = terapia;
        this.medicamento = medicamento;
        this.cantidad = cantidad;
        this.frecuencia = frecuencia;
        this.duracionTratamiento = duracionTratamiento;
        this.parametrosCalculados = parametrosCalculados;

        if (terapia != null) {
            this.precioAplicado = terapia.getCostoUnitario();
            this.indicacionesEspecificas = (indicacionesEspecificas != null && !indicacionesEspecificas.isBlank())
                ? indicacionesEspecificas.trim()
                : terapia.obtenerIndicacionBase();
        } else {
            this.precioAplicado = medicamento.getPrecioUnitario();
            this.indicacionesEspecificas = (indicacionesEspecificas != null && !indicacionesEspecificas.isBlank())
                ? indicacionesEspecificas.trim()
                : medicamento.obtenerPosologiaBase();
        }

        this.subtotal = calcularSubtotal();
    }

    public boolean esTerapia() {
        return terapia != null;
    }

    public boolean esMedicamento() {
        return medicamento != null;
    }

    public BigDecimal calcularSubtotal() {
        BigDecimal base = (precioAplicado != null) ? precioAplicado : BigDecimal.ZERO;
        this.subtotal = base.multiply(BigDecimal.valueOf(cantidad)).setScale(2, RoundingMode.HALF_UP);
        return this.subtotal;
    }

    public String generarLineaRecibo() {
        String concepto;
        if (esTerapia()) {
            concepto = "[Terapia] " + terapia.getNombre();
        } else {
            String pres = (medicamento.getPresentacion() != null && !medicamento.getPresentacion().isBlank())
                ? " (" + medicamento.getPresentacion().trim() + ")"
                : "";
            concepto = "[Med/Sup] " + medicamento.getNombre() + pres;
        }
        return String.format("%dx %s - $%.2f", cantidad, concepto, subtotal);
    }

    public String generarTextoIndicacion() {
        String nombreItem = esTerapia() ? terapia.getNombre() : medicamento.getNombre();
        StringBuilder sb = new StringBuilder();
        sb.append("- ").append(nombreItem);

        if (frecuencia != null && !frecuencia.isBlank()) {
            sb.append(" | Frecuencia: ").append(frecuencia.trim());
        }
        if (duracionTratamiento != null && !duracionTratamiento.isBlank()) {
            sb.append(" | Duración: ").append(duracionTratamiento.trim());
        }
        if (parametrosCalculados != null && !parametrosCalculados.isBlank()) {
            sb.append(" | Parámetro: ").append(parametrosCalculados.trim());
        }
        if (indicacionesEspecificas != null && !indicacionesEspecificas.isBlank()) {
            sb.append(" | Indicaciones: ").append(indicacionesEspecificas.trim());
        }
        return sb.toString();
    }

    public int getIdDetalleTratamiento() { return idDetalleTratamiento; }
    public void setIdDetalleTratamiento(int idDetalleTratamiento) {
        this.idDetalleTratamiento = idDetalleTratamiento;
    }

    public int getIdConsulta() { return idConsulta; }
    public void setIdConsulta(int idConsulta) { this.idConsulta = idConsulta; }

    public Terapia getTerapia() { return terapia; }
    public void setTerapia(Terapia terapia) { this.terapia = terapia; }

    public Medicamento getMedicamento() { return medicamento; }
    public void setMedicamento(Medicamento medicamento) { this.medicamento = medicamento; }

    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a cero.");
        }
        this.cantidad = cantidad;
        calcularSubtotal();
    }

    public String getFrecuencia() { return frecuencia; }
    public void setFrecuencia(String frecuencia) { this.frecuencia = frecuencia; }

    public String getDuracionTratamiento() { return duracionTratamiento; }
    public void setDuracionTratamiento(String duracionTratamiento) {
        this.duracionTratamiento = duracionTratamiento;
    }

    public String getParametrosCalculados() { return parametrosCalculados; }
    public void setParametrosCalculados(String parametrosCalculados) {
        this.parametrosCalculados = parametrosCalculados;
    }

    public String getIndicacionesEspecificas() { return indicacionesEspecificas; }
    public void setIndicacionesEspecificas(String indicacionesEspecificas) {
        this.indicacionesEspecificas = indicacionesEspecificas;
    }

    public BigDecimal getPrecioAplicado() { return precioAplicado; }
    public void setPrecioAplicado(BigDecimal precioAplicado) {
        if (precioAplicado == null || precioAplicado.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("El precio aplicado no puede ser negativo.");
        }
        this.precioAplicado = precioAplicado;
        calcularSubtotal();
    }

    public BigDecimal getSubtotal() { return subtotal; }
}
