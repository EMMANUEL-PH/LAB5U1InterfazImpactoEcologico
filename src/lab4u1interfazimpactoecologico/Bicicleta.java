package lab4u1interfazimpactoecologico;

/**
 * Clase Bicicleta
 * Representa una bicicleta
 * Emmanuel Ponce Humildad
 */
public class Bicicleta implements ImpactoEcologico
{

    private double kmAnual; // Kilometros recorridos por año
    private int vidaUtilAnios; // Vida util de la bicicleta en años
    private double carbonoFabricacionKgCO2e; // Carbono de fabricacion (kg CO2e)
    private double mantenimientoAnual; // Emisiones por mantenimiento anual (kg CO2e)
    
    // Atributos unicos de bicicleta
    private String tipoBicicleta; // Montaña, Ruta, Urbana
    private String materialCuadro; // Aluminio, Acero, Carbono

    // Inicializa los datos de la bicicleta.
    public Bicicleta(double kmAnual, int vidaUtilAnios, 
            double carbonoFabricacionKgCO2e,
            double mantenimientoAnual,
            String tipoBicicleta, String materialCuadro) 
    {
        this.kmAnual = kmAnual;
        this.vidaUtilAnios = vidaUtilAnios;
        this.carbonoFabricacionKgCO2e = carbonoFabricacionKgCO2e;
        this.mantenimientoAnual = mantenimientoAnual;
        
        this.tipoBicicleta = tipoBicicleta;
        this.materialCuadro = materialCuadro;
    }
    
    // Método Único: calcula el mantenimiento total durante la vida util.
    public double mantenimientoTotalVidaUtil()
    {
        return mantenimientoAnual * vidaUtilAnios;
    }

    // Calcula el impacto ecologico total
    @Override
    public double obtenerImpactoEcologico() 
    {
        // Mantenimiento acumulado durante la vida util
        double mantenimientoTotal = mantenimientoAnual * vidaUtilAnios;

        // Impacto total
        return carbonoFabricacionKgCO2e + mantenimientoTotal;
    }
    
    // Identificacion del objeto para imprimir en consola.
    @Override
    public String toString() 
    {
        return "Bicicleta tipo " + tipoBicicleta + " de " + materialCuadro;
    }
    
    // Devuelve informacion extra de la bicicleta.
    @Override
    public String infoExtra()
    {
        return "Mantenimiento total vida util: " + mantenimientoTotalVidaUtil();
    }

}
