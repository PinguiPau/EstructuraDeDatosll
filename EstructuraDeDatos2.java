package estructuradedatos2;

import java.util.Scanner;

public class EstructuraDeDatos2 {
    
    //Se crea un arreglo de tipo global para almacenar los numeros calculados de la secuencia
    public static long[] FibonacciMemo;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Ingrese el numero del cual quiere conocer su secuencia Fibonacci");
        int Num = sc.nextInt();
        
        FibonacciMemo = new long[Num + 1];
        
        System.out.println("Numero resultante de la secuencia Fibonacci: " +FibonacciDP(Num));
        
        //recorre los numeros de la secuencia fibonacci y los imprime
        for(int i = 0; i <= Num; i++){
            System.out.print(" " + FibonacciDP(i)+ " ");
        }
        
        
    }
    
    public static long FibonacciDP(int num){
        //Caso base
        if (num <= 1) return num;
        
        //Esto indica que se van a ir guardando los valores capturados de la secuencia, y evalua que no se hayan capturado antes, de lo contrario devuelve el valor guardado
        if (FibonacciMemo[num] != 0) return FibonacciMemo[num];
        
        //Se guarda en una variable la operacion/formula para la secuencia
        long FibonacciNumber = FibonacciDP(num -1 ) + FibonacciDP(num -2);
        
        //Se guarda el resultado en el arreglo
        FibonacciMemo[num] = FibonacciNumber;
        
        //y retorna el resultado
        return FibonacciNumber;
    }
    
}
