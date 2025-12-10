package arrays;

public class arrays_basico_ejercicios {

    public static void main(String args[]){
        // 1. Dado un array de enteros, calcula la suma de todos sus elementos.
        int[] enteros= {1, 2, 3, 4, 5};
        int suma = 0;

        for(int i = 0; i < enteros.length; i++ ) {
            suma = suma + enteros[i];
        }
        System.out.println("Valor total suma de los números es: "+ suma);

        //================================================================//

        // 2. Dado un array de enteros, encuentra el valor máximo.
        //Reutilizo el array enteros
        int[] enteros_mayor= {1, 2, 3, 4, 5};
        int mayor = 0;
        for(int i = 0; i < enteros_mayor.length; i++){
            if(enteros_mayor[i] > mayor){
                mayor = enteros_mayor[i];
            }
        }
        System.out.println("El numero mayor del arreglo es: " + mayor);

        //================================================================//

        // 3. Dado un array de String, verificar si un nombre está en el arreglo

        String[] nombres = {"Juan", "Laura", "Fabio", "Cristina"};
        String nombre_buscar = "Fabioo";
        Boolean temporal = false;
        for (int i = 0; i < nombres.length; i++){
            if(nombres[i].equals(nombre_buscar)){
                temporal = true;
                break;
            }
        }
        if(temporal){
            System.out.println("Nombre existe");
        }else {
            System.out.println("Nombre no existe");
        }

        //================================================================//
        // 4. Crear array de 5 numeros enteros e imprimir los valores en posiciones pares (índices 0,2,4)
        int[] nums = {1,2,3,4,5};

        for(int i = 0; i < nums.length; i++){
            if( i % 2 == 0) {
                System.out.println("La posición "+ i +" es par y contiene el valor " + nums[i]);
            }
        }

        //================================================================//
        // 5. Dado un array de double con precios, calcular:
        //* El precio mas alto y el precio mas bajo
        double[] precios = {2.3, 2, 5.4, 8.1, 3.6};
        double min = precios[2];
        double max = 0;

        for (int i = 0; i < precios.length; i++){
            if(precios[i] > max){
                max = precios[i];
            }
            if(precios[i] < min){
                min = precios[i];
            }
        }
        System.out.println("El muero mas alto es:" + max);
        System.out.println("El muero mas bajo es:" + min);


    }
}
