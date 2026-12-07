package com.crhistian.codingbat.Array;

public class Array-2{

    public int countEvens(int[] nums) {
        int tamanioNums = nums.length;
        int contador = 0;

        for ( int i = 0 ; i < tamanioNums ; i++   ){
            if(nums[i]%2==0){
                contador++;
            }
        }
        return contador;
    }

public int bigDiff(int[] nums) {
    int tamanioNums = nums.length;
    int mayor =0;
    int menor =nums[0];
    int resultado = 0;

    //buscando mayor
    for( int i = 0 ; i < tamanioNums ; i++ ){
        if(nums[i]>=mayor){
            mayor = nums[i];
        }else {
            mayor = mayor;
        }
    }

    //buscando menor
    for( int i = 0 ; i < tamanioNums ; i++ ){
        if(nums[i]<=menor){
            menor = nums[i];
        }else {
            menor = menor;
        }
    }

    resultado = mayor-menor;

    return resultado;
}

















}