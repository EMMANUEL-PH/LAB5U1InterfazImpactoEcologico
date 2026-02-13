package lab4u1interfazimpactoecologico;

/**
 * Clase Edificio
 * Representa un edificio
 * Emmanuel Ponce Humildad
 */
public class Edificio implements ImpactoEcologico
{
    private double areaM2; // Area total del edificio en metros cuadrados
    private double kwhAnual; // Consumo anual de electricidad en kWh
    private double gasAnual; // Consumo anual de gas (equivalente en kWh)
    private int vidaUtilAnios; // Vida util del edificio en años
    private double carbonoIncorporadoKgCO2e; // Carbono incorporado del edificio (kg CO2e)
    
    // Factores de emision (kg CO2e por unidad)
    private double FE_elec;
    private double FE_gas;
    
    // Atributos unicos del edificio
    private String tipoEdificio; // Residencial, Comercial, Industrial
    private int numeroPisos;

    // Inicializa todos los valores del edificio
    public Edificio(double areaM2, double kwhAnual, double gasAnual, 
            int vidaUtilAnios, double carbonoIncorporadoKgCO2e,
            String tipoEdificio, int numeroPisos) 
    {
        // Asignacion de variables principales
        this.areaM2 = areaM2;
        this.kwhAnual = kwhAnual;
        this.gasAnual = gasAnual;
        this.vidaUtilAnios = vidaUtilAnios;
        this.carbonoIncorporadoKgCO2e = carbonoIncorporadoKgCO2e;
        
        // Asignacion de atributos unicos
        this.tipoEdificio = tipoEdificio;
        this.numeroPisos = numeroPisos;
        
        // Valores tipicos de factores de emision
        FE_elec = 0.45;
        FE_gas = 0.20;
    }
    
    // Metodo unico: calcula el consumo energetico anual por metro cuadrado.
    public double consumoEnergeticoPorM2()
    {
        // Consumo total anual dividido entre el area
        return (kwhAnual + gasAnual) / areaM2;
    }    
    
    //Calcula el impacto ecologico total del edificio
    @Override
    public double obtenerImpactoEcologico() 
    {
       // Emisiones operacionales por año (electricidad + gas)
       double carbonoOperacionalAnual = (kwhAnual * FE_elec) + (gasAnual * FE_gas);
       
       // Emisiones operacionales acumuladas en la vida util
       double carbonoOperacionalTotal = carbonoOperacionalAnual * vidaUtilAnios;
       
       // Impacto total: carbono incorporado + carbono operacional total
       return carbonoIncorporadoKgCO2e + carbonoOperacionalTotal;
    }
    
    
    //Identificacion del objeto para imprimir en consola. 
    @Override
    public String toString() 
    {
        return "Edificio tipo " + tipoEdificio + " con " + numeroPisos + " pisos";
    }
    
    // Devuelve informacion extra del edificio.
    @Override
    public String infoExtra()
    {
        return "Consumo energetico por m2: " + consumoEnergeticoPorM2();
    }
}
