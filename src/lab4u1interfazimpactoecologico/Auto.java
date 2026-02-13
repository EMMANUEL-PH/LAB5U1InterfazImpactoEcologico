package lab4u1interfazimpactoecologico;

/**
 * Clase Auto
 * Representa un vehiculo
 * Emmanuel Ponce Humildad
 */
public class Auto implements ImpactoEcologico
{
    private double kmAnual; // Kilometros recorridos por año
    private double consumoPorKm; // Consumo por kilometro (L/km o kWh/km)
    private int vidaUtilAnios; // Vida util del vehiculo en años
    private double carbonoFabricacionKgCO2e; // Carbono por fabricacion (kg CO2e)
    private double FE_combustible; // Factor de emision (kg CO2e por L o kWh)
    
    // Atributos unicos del auto
    private String marca;
    private String tipoCombustible; // Gasolina / Eléctrico

    //Inicializa los datos del auto
    public Auto(double kmAnual, double consumoPorKm,
                int vidaUtilAnios, double carbonoFabricacionKgCO2e,
                double FE_combustible, String marca, String tipoCombustible) 
    {
        this.kmAnual = kmAnual;
        this.consumoPorKm = consumoPorKm;
        this.vidaUtilAnios = vidaUtilAnios;
        this.carbonoFabricacionKgCO2e = carbonoFabricacionKgCO2e;
        this.FE_combustible = FE_combustible;
        
        this.marca = marca;
        this.tipoCombustible = tipoCombustible;
    }
    
    // Metodo unico: calcula el consumo total anual (litros o kWh).
    public double consumoTotalAnual()
    {
        return kmAnual * consumoPorKm;
    }


    // Calcula el impacto ecologico total del auto:
    @Override
    public double obtenerImpactoEcologico() 
    {
        // Emisiones por uso en un año
        double emisionesAnuales = kmAnual * consumoPorKm * FE_combustible;

        // Emisiones acumuladas por uso en su vida util
        double emisionesTotales = emisionesAnuales * vidaUtilAnios;

        // Impacto total: fabricacion + uso
        return carbonoFabricacionKgCO2e + emisionesTotales;
    }
    
    // Identificacion del objeto para imprimir en consola.
    @Override
    public String toString() 
    {
        return "Auto marca " + marca + " (" + tipoCombustible + ")";
    }
    
    // Devuelve informacion extra del auto.
    @Override
    public String infoExtra()
    {
        return "Consumo total anual: " + consumoTotalAnual();
    }
}
