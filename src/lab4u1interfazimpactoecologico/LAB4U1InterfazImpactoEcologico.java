package lab4u1interfazimpactoecologico;

import java.util.ArrayList;

/**
 * 
 * 
 * Emmanuel Ponce Humildad
 */
public class LAB4U1InterfazImpactoEcologico 
{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        // Lista polimorfica: guarda objetos diferentes mientras implementen ImpactoEcologico
        ArrayList<ImpactoEcologico> lista = new ArrayList<>();

        // Creacion de objetos
        Edificio edificio = new Edificio(1000, 50000, 10000, 50, 300000, "Comercial", 5);
        Auto auto = new Auto(15000, 0.08, 15, 8000, 2.3, "Toyota", "Gasolina");
        Bicicleta bici = new Bicicleta(3000, 10, 200, 10, "Montana", "Aluminio");

        lista.add(edificio);
        lista.add(auto);
        lista.add(bici);

        // Recorrido de la lista e invocacion polimorfica
        for (ImpactoEcologico objeto : lista) 
        {
            // Identificacion del objeto
            System.out.println(objeto.toString());
            
            // Calculo polimorfico del impacto ecologico
            System.out.println("Impacto ecologico: " + objeto.obtenerImpactoEcologico() + " kg CO2e");
            
            // Metodo extra polimorfico para mostrar comportamiento propio
            System.out.println(objeto.infoExtra());

            System.out.println("-------------------");
        }
    }
}// Fin del main
