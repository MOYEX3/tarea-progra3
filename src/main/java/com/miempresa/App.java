package com.miempresa;
import java.util.Arrays;
import java.util.ArrayList;
/**
 * Hello world!
 *
 */
public class App 
{
	
    public static void main( String[] args )
    {
    	
    	
        System.out.println( "Hola mundo desde java!" );
        int a = 5;
        int b = 7;
        int resultado = a*b;
        
        System.out.println ("respuesta " + resultado);
        
        /*Un arreglo (array) en Java es un objeto que contiene un número fijo de valores de un solo tipo. 
         * Para usarlo, primero debes declararlo (decirle a Java que existe) y luego inicializarlo (asignarle memoria o valores).*/
        //declaracion con tamaño fijo (usando new)//
        
        int [] calificaciones = new int[5]; //cra un arreglo para guardar 5 numeros enteros (indices del 0 al 4)
        // asignacion manual de valores posicion por posicion 
        calificaciones [0] = 85;
        calificaciones [1] = 90;
        calificaciones [4]  = 100;
        calificaciones [2] = 50;
        calificaciones [3] = 70;
        System.out.println("\narreglo num 1:");
        System.out.println("forma 1 (indice 0): " + calificaciones[0]);
        System.out.println("forma 1 (indice 4): " + calificaciones[4]);
        
        // forma 2: declaracion literal (cuando ya sabes los datos )//
        System.out.println("\narreglo num 2:");
        String[] frutas = { "manzana", "pera", "uva","piña"};
        System.out.println("\nforma 2 (elemnto 1): " + frutas[3]);
        System.out.println("la lista tiene " + frutas.length + " frutas.");
        
        // arrays
        // 1. Arrays.toString()
        //convierte el arreglo en texto legible "85,90....
        System.out.println("\nArrays num 1");
        System.out.println("original: " + Arrays.toString(calificaciones));
        
        // 2. Arrays.sort()
        // ordena el arreglo de menor a mayor (ascendente)
        System.out.println("\nArrays num 2");
        Arrays.sort(calificaciones);
        System.out.println("ordenado: "+ Arrays.toString (calificaciones));
        
        //3. Arrays.binaryserch()
        // busca un valor, devuelve la posicion si lo encuentra o negativo si no 
        System.out.println("\nArrays num 3");
        int indice = Arrays.binarySearch(calificaciones, 50);
        System.out.println("el 50 esta en la posicion: "+ indice);
        
        //4. Arrays.copyOf()
        //crea una copia nueva con un tamaño diferente (mas grande o chico)
        System.out.println("\nArrays num 4");
        int[] masCalificaciones = Arrays.copyOf(calificaciones, 7);
        System.out.println("copia mas grande: "+ Arrays.toString(masCalificaciones));
        //los espacios nuevos se rellenan con 0
        
        //5. Arrays.fill()
        // rellena todo un arreglo o una parte con un mismo valor 
        System.out.println("\nArrays num 5");
        int[]relleno = new int[5];
        Arrays.fill(relleno, 99);
        System.out.println("rellono: "+ Arrays.toString(relleno));
        System.out.println("\ncomo se recorren los arreglos en java:");
        System.out.println("Forma tradicional con indice ===");
     // USO: Cuando necesitas saber la posición (el índice 'i') o modificar el arreglo.
     // Estructura: (Inicio; Condición; Incremento)
        for (int i = 0; i < calificaciones.length; i++) {
        	//podemos acceder al valor usando calificaciones[i]
        	System.out.println("posicion "+ i +":" + calificaciones[i]);
        	
        }
        
        System.out.println("\n2. FOR-EACH (bucle mejorado)===");
     // USO: La forma más limpia para SOLO LEER datos.
     // Se lee: "Para cada 'precio' dentro de 'precios'..."
     // No tienes acceso al índice 'i', solo al valor.
        for (int calificacion : calificaciones) {
        System.out.println("calificacion: "+ calificacion);
        }
        
        System.out.println("\n3 STREAMS (java 8+)===");
     // USO: Programación funcional. Muy potente para filtrar o transformar datos en una línea.
     // Requiere: import java.util.Arrays;
        Arrays.stream(calificaciones).forEach(calificacion ->{
        	System.out.println("Stream dice: "+ calificacion);
        });
        System.out.println("=== 1. EL ARREGLO (Estático) ===");
     // Declaración: Tamaño fijo de 3.
     String[] arregloFijo = new String[3]; 

     arregloFijo[0] = "Elemento A";
     arregloFijo[1] = "Elemento B";
     // arregloFijo[2] = ... (Si no lo llenas, queda null)

     // Problema: Si queremos agregar un 4to elemento, DA ERROR.
     // arregloFijo[3] = "Elemento D"; // <-- ¡Esto lanzaría una excepción!

     // Tamaño: Es una propiedad (.length sin paréntesis)
     System.out.println("Tamaño del arreglo: " + arregloFijo.length); 
     System.out.println("Valor en índice 1: " + arregloFijo[1]);


     System.out.println("\n=== 2. EL ARRAYLIST (Dinámico) ===");
     // Declaración: No necesita tamaño inicial.
     // Nota: Usamos <String> para decir qué tipo de datos guardará.
     ArrayList<String> listaDinamica = new ArrayList<>(); 

     // Agregar elementos (Método .add)
     listaDinamica.add("Elemento A");
     listaDinamica.add("Elemento B");
     listaDinamica.add("Elemento C");
     listaDinamica.add("Elemento D"); // ¡Podemos seguir agregando infinitamente!

     // Eliminar elementos (Método .remove)
     // En un arreglo normal, esto requeriría mover todos los elementos manualmente.
     listaDinamica.remove("Elemento B"); // Borra "Elemento B" y reacomoda la lista.

     // Tamaño: Es un método (.size() con paréntesis)
     System.out.println("Tamaño de la lista: " + listaDinamica.size()); 
     System.out.println("Valor en índice 1 (ahora es C): " + listaDinamica.get(1));
    }
    
}
