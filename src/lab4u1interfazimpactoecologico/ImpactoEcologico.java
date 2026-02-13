package lab4u1interfazimpactoecologico;

/**
 * Interfaz ImpactoEcologico
 * Define el comportamiento comun que deben tener objetos
 * capaces de calcular su impacto ecologico de carbono.
 * Emmanuel Ponce Humildad
 */
public interface ImpactoEcologico 
{
    /**
     * Calcula y regresa el impacto ecologico
     * del objeto en kg de CO2 equivalente.
     * @return impacto ecologico total 
     */
    double obtenerImpactoEcologico();
    
    /**
     * Regresa informacion adicional (propia de cada clase)
     * para mostrar un comportamiento unico en consola.
     * @return texto con informacion extra
     */
    String infoExtra(); 
}
