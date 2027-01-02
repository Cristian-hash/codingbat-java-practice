package com.crhistian.codingbat.Array;

public class Array-3{

    public int maxSpan(int[] nums) {
    //PASO B ,analisis de cada elemento
        int tamanioNums = nums.length;
        // Cual es su mayor de cada uno
        int mayorRespuesta = 0;
        int valorIndividual =0;
        for( int j = 0 ; j < tamanioNums ; j++ ){
            valorIndividual = analisisIndividual(j,nums[j],nums );
            if( valorIndividual >= mayorRespuesta ){
                mayorRespuesta = valorIndividual;
            }else{
                mayorRespuesta = mayorRespuesta;
            }
        }
        return mayorRespuesta;
    }

    //Paso A ,comparar elemento y sacar el mayor
    public int analisisIndividual(int indiceNumero,int numero,int [] arreglo ){
        int tamanioArreglo = arreglo.length;
        int mayor = 0 ;
        int valor = 0;

        for( int i = 0 ; i < tamanioArreglo  ; i++ ){
            if (numero == arreglo[i]){
                valor = i-indiceNumero + 1;

                if(valor >= mayor){
                    mayor = valor;
                }else{
                    mayor = mayor;
                }

            }
        }
        return mayor;
    }

}