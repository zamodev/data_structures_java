package arrays;

public class arrays_basico {
    public static void main(String [] arg){
        //declarar un arreglo: [tipo de dato y nombre arreglo]
        int[] numeros;
        String[] nombres;
        double[] notas;

        //Ahora si se reserva el espacio con new
        numeros = new int [5]; // Array de 5 enteros
        nombres = new String [3]; // Array de 3 string

        //Ejemplo mas completo
        int[] datos = new int[4]; //posiciones: 0,1,2,3
        System.out.println(datos[0]);
        System.out.println(datos[1]);

        //Asignar y leer valores
            //Sintaxis: nombreArray[indice] = valor; -> Escribir
            // int x = nombreArray[indice]; -> Leer

        //Ejemplo Completo
        int [] numerales = new int[3]; //[0,0,0]

        numerales[0] = 10; // en el índice 0 se asigna el valor 10
        numerales[1] = 20;
        numerales[2] = 30;

        int a = numerales[0]; //10
        int b = numerales[1]; //20

        System.out.println("a =" + a);
        System.out.println("b =" + b);
        System.out.println("posición =" + numerales[2]);

        //RECORRER UN ARRAY CON FOR

        //se inicializan los datos del arreglo
        int [] arreglo = {1, 2, 3, 4, 5};

        //Se recorre e imprimen los elementos
        for( int i = 0; arreglo.length > i; i++){
            System.out.println("valores: " + arreglo[i] + "en posición: " + i + "lenght");
        }


        //Cuando solo queremos leer los elementos y no nos interesa el índice
        for(int numero: arreglo){
            System.out.println("valores " + numero);
        }
    }
}
