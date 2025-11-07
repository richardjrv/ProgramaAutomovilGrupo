

package com.mycompany.programaautomovilgrupo;

import com.mycompany.programaautomovilgrupo.clase.Coche;
import com.mycompany.programaautomovilgrupo.enumeraciones.TipoCoche;
import com.mycompany.programaautomovilgrupo.enumeraciones.TipoColor;
import com.mycompany.programaautomovilgrupo.enumeraciones.TipoCombustible;


public class ProgramaAutomovilGrupo {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        // Se crea el obj automóvil y se coloca su velocidad actual en 100 km/h 
        Coche cocheUno = new Coche
        ("Chevrolet", 2023, 12.3, TipoCombustible.BIOETANOL, TipoCoche.FAMILIAR, TipoColor.AZUL, 4, 6, 150.0, 100.0);
        
        // Imprimir atributos 
        cocheUno.imprimirAtributos();
        cocheUno.acelerar(20);
        cocheUno.desacelerar(50);
        cocheUno.frenar();
       
        System.out.println(" ");
        cocheUno.tiempoEstimadoLlegada(120); 
        cocheUno.setvActual(70);
        cocheUno.imprimirAtributos();
    }
    }

