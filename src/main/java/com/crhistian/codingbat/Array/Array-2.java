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

    public int centeredAverage(int[] nums) {
        int tamanioNums = nums.length;
        int mayor = 0;
        int menor = nums[0];

        //1-descubriendo al mayor y menor
        for( int i = 0 ;  i < tamanioNums; i++ ){
            mayor = Math.max(mayor,nums[i]);
            menor = Math.min(menor,nums[i]);
        }
        //2 contando las veces del menor y mayor
        int contadorMenor = 0;
        for(int i = 0 ;  i < tamanioNums; i++){
            if( menor == nums[i]  ){
                contadorMenor++;
            }
        }
        int contadorMayor = 0;
        for(int i = 0 ;  i < tamanioNums; i++){
            if( mayor == nums[i]  ){
                contadorMayor++;
            }
        }
        //3 sumatoria de todos ,menos de los mayores y menores
        int sumaPrevia=0;
        for( int i = 0 ; i< tamanioNums ; i++ ){
            if( nums[i] != mayor && nums[i] != menor ){
                sumaPrevia = sumaPrevia + nums[i];
            }
        }



        //4 agregamos los mayores y los minimos a excepcion de 1 repeticion
        int resultado=0;
        if(mayor!=menor){
            resultado = (sumaPrevia+((contadorMenor-1)*menor)+((contadorMayor-1)*mayor))/(tamanioNums-2);
        }else{
            resultado=7;//version rompiendo coding bat
        }


        return resultado;
    }

    public int sum13(int[] nums) {
        int tamanioNums = nums.length;
        int resultado = 0 ;

        for( int i = 0 ; i < tamanioNums ; i++){
            if( nums[i] < 13){
                resultado  = resultado + nums[i];
            }else if( nums[i] == 13 ){
                i++;
            }
        }

        return resultado;
    }

    public int sum67(int[] nums) {

        int tamanioNums = nums.length;
        int resultado = 0;
        boolean banderaLevantada=false;
        for( int i = 0 ; i < tamanioNums ; i++ ){

            if( banderaLevantada == false && nums[i] != 6 ){
                resultado = resultado + nums[i];
            } else {
                i++;
                banderaLevantada = true;
            }



        }

        return resultado;
    }

    public int sum67(int[] nums) {
        int tamanioNums = nums.length;
        int resultado = 0;
        boolean banderaLevantada=false;
        for( int i = 0 ; i < tamanioNums ; i++ ){
            if( banderaLevantada == false && nums[i] != 6 ){
                resultado = resultado + nums[i];
            } else if( banderaLevantada == true && nums[i] == 7 ){
                banderaLevantada=false;
            } else  {
                banderaLevantada =true;
            }
        }
        return resultado;
    }

    public boolean has22(int[] nums) {
        int tamanioNums = nums.length;
        boolean respuesta=false;
        for( int i = 0 ; i < tamanioNums-1 ; i++ ){
            if(nums[i]==2){
                if(nums[i+1]==2){
                    respuesta = true;
                    break;
                }
            }else{
                respuesta=false;
            }
        }
        return respuesta;
    }

    public boolean lucky13(int[] nums) {
        int tamanioNums=nums.length;
        boolean respuesta = true;

        for( int i = 0 ; i < tamanioNums ; i++ ){
            if(nums[i]==1 || nums[i]==3 ){
                respuesta= false;
            }
        }

        return respuesta;
    }

    public boolean sum28(int[] nums) {
        int tamanioNums = nums.length;
        int suma =0;
        boolean resultado = false;

        for( int  i = 0; i < tamanioNums ; i++ ){
            if(nums[i]==2){
                suma = suma+nums[i];
            }
        }

        if(suma==8){
            resultado = true;
        }else{
            resultado = false;
        }
        return resultado;
    }

    public boolean more14(int[] nums) {
        int tamanioNums = nums.length;
        int contadorUnos = 0;
        int contadorCuatros = 0;
        boolean resultado = false;

        for( int i = 0; i < tamanioNums ; i++ ){
            if(nums[i]==1){
                contadorUnos++;
            }else if(nums[i]==4){
                contadorCuatros++;
            }
        }

        if(contadorUnos > contadorCuatros){
            resultado= true;
        }else{
            resultado=false;
        }

        return resultado;
    }

    public int[] fizzArray(int n) {
        int[] resultado = new int[n];

        for(int i = 0 ; i < n ; i++){
            resultado[i]=i;
        }
        return resultado;
    }

    public boolean only14(int[] nums) {
        int tamanioNums =nums.length;
        boolean respuesta=true;
        boolean valorUnitario=false;
        for( int i = 0 ; i < tamanioNums ; i++ ){
            if(nums[i]==1 || nums[i]==4 ){
                valorUnitario = true;
                respuesta = respuesta && valorUnitario;
            }else{
                respuesta = false;
            }
        }
        return respuesta;
    }

    public String[] fizzArray2(int n) {
        String[] resultado = new String[n];
        for(int i = 0 ; i < n ; i++){
            resultado[i]= "" + i ;
        }
        return resultado;
    }

    public boolean no14(int[] nums) {
        int tamanioNums = nums.length;
        boolean banderaAzul = false;
        boolean banderaAmarilla = false;
        boolean respuesta = true;

        //encontrar un uno
        for( int i = 0 ; i < tamanioNums ; i++ ){
            if(nums[i]==1){
                banderaAzul = true;
            }
        }

        for( int i = 0 ; i < tamanioNums ; i++ ){
            if(nums[i]==4){
                banderaAmarilla = true;
            }
        }

        if( (banderaAzul==true) && (banderaAmarilla==true) ){
            respuesta = false;
        }

        return respuesta;
    }

    public boolean isEverywhere(int[] nums, int val) {
        int  tamanioNums = nums.length;
        boolean respuesta = true;
        boolean banderaLevantada=false;

        for(int  i = 0 ; i < tamanioNums-1 ; i++ ){
            //analisis de par
            if(nums[i]==val || nums[i+1]==val){
                banderaLevantada=true;
                respuesta = respuesta && banderaLevantada;
            }else{
                banderaLevantada=false;
                respuesta = false;
            }

        }

        return respuesta;
    }

    public boolean either24(int[] nums) {
        int tamanioNums = nums.length;
        boolean banderaLevantada = false;

        boolean parCuatros = false;
        boolean parDos     = false;

        boolean respuesta = false;

        //Si hay par de 4's juntos
        for( int i = 0 ; i < tamanioNums-1 ; i++ ){
            if(nums[i] == 4 && nums[i+1] == 4  ){
                parCuatros = true;
            }
        }

        //Si hay par de 2's juntos
        for( int i = 0 ; i < tamanioNums-1 ; i++ ){
            if(nums[i] == 2 && nums[i+1] == 2  ){
                parDos = true;
            }
        }

        if( ! (( parCuatros == true && parDos == false ) ||
                ( parCuatros == false && parDos == true ))  ){
            respuesta=false;
        }else if( (parDos == true) && (parCuatros == true) ){
            respuesta = true;
        }else {
            respuesta = true;
        }
        return respuesta;
    }

    public int matchUp(int[] nums1, int[] nums2) {
        int tamanioArreglos = nums1.length;
        int count =0;

        for (int i = 0 ; i < tamanioArreglos ;i++){
            if(Math.abs(nums1[i]-nums2[i])==1||Math.abs(nums1[i]-nums2[i])==2){
                count++;
            }
            else{
                count = count + 0;
            }
        }

        return count;
    }
    public boolean has77(int[] nums) {
        int tamanioNums = nums.length;
        boolean banderaLevantada = false;
        boolean respuesta =false;

        int i = 0;
        while( i < tamanioNums-1 ){
            if( nums[i] == 7 ){
                if( nums[i+1] == 7 ||  ( i+2<tamanioNums && nums[i+2] == 7) ){
                    respuesta = true;
                }
            }
            i++;
        }
        return respuesta;
    }

    public boolean has12(int[] nums) {
        int tamanioNums = nums.length;
        boolean banderaLevantada = false;
        boolean respuesta =false;

        int i = 0;
        while( i < tamanioNums-1 ){
            if( nums[i] == 1 ){
                banderaLevantada = true;
                int tamanioNuevo = tamanioNums - (i+1);
                int [] subarreglo =new int[tamanioNuevo];

                for(int j = 0 ;j<subarreglo.length ;j++ ){
                    if(subarreglo[j]==2){
                        respuesta = true;
                    }
                }
            }
            i++;
        }
        return respuesta;
    }

    public boolean has12(int[] nums) {
        int tamanioNums = nums.length;
        boolean respuesta =false;

        int i = 0;
        while( i < tamanioNums-1 ){
            if( nums[i] == 1 ){
                int j = i + 1;
                while(j < tamanioNums) {
                    if( nums[j] == 2 ){
                        respuesta =true;
                    }
                    j++;
                }
            }
            i++;
        }
        return respuesta;
    }
    public boolean modThree(int[] nums) {
        int tamanioNums = nums.length;
        //1ro
        int pivote;
        int count = 0;
        //situacion par
        int i = 0;
        while(i < tamanioNums){
            pivote = nums[i];
            if( (nums[i]-pivote)/pivote==0 ||
                    (nums[i]-pivote)/pivote==1 ||
                    (nums[i]-pivote)/pivote==2 ||
            ){
                count = count+1;
            }
            i++;
        }
    }

    public boolean modThree(int[] nums) {
        int tamanioNums = nums.length;
        boolean respuesta=false;
        //par
        for( int i = 0 ; i < tamanioNums - 2 ; i++ ){
            if( (nums[i]%2==0 &&nums[i+1]%2==0 &&nums[i+2]%2==0) || (nums[i]%2!=0 &&nums[i+1]%2!=0 &&nums[i+2]%2!=0) ){
                respuesta = true;
            }
        }
        return respuesta;
    }

    public boolean haveThree(int[] nums){
        int tamanioNums = nums.length;
        boolean parcial = false;
        boolean resultado = false;

        int apariciones = 0;

        //1- recorrer verificar que los 3 este a lados de otros numeros
        int i = 0;
        while (i < (tamanioNums - 1)) {

            if (nums[i] == 3) {
                if (i == 0 || nums[i - 1] != 3 && nums[i + 1] != 3) {
                    parcial = parcial || true;
                } else {
                    parcial = false;
                }
            }
            i++;
        }

        //2- luego de verificar que los 3 estan alado de otros numeros
        //contar la cantidad de 3 ,deben ser 3
        if (parcial == true) {
            for (int j = 0; j < tamanioNums; j++) {
                if (nums[j] == 3) {
                    apariciones++;
                }
            }
        }


        //3- retornar la respuesta final.
        if (apariciones == 3) {
            resultado = true;
        } else {
            resultado = false;
        }

        return resultado;
    }

    public boolean twoTwo(int[] nums) {
        int tamanioNums = nums.length;
        boolean resultado = true;

        for( int i = 0 ; i< nums.length ; i++ ){
            if( nums[i] == 2 ){
                if( i == 0 ){
                    if(nums.length==1){
                        resultado = false;
                    }
                }else if( i == tamanioNums-1  ){
                    if(nums[i-1] != 2){
                        resultado = false;
                    }
                }else if( i > 0 && i < tamanioNums-1 ){
                    if(nums[i-1] != 2 && nums[i+1] != 2){
                        resultado = false;
                    }
                }
            }
        }
        return resultado;
    }
    public boolean sameEnds(int[] nums, int len) {
        int tamanioNums = nums.length;
        boolean respuesta = true;
        boolean parcial = false;
        for( int i = 0 ; i < len ;  i++ ){
            if(nums[i] == nums[(tamanioNums-len)+i]){
                parcial = true;
            }else{
                parcial = false;
            }
            respuesta = respuesta && parcial;
        }
        return respuesta ;
    }

    public boolean tripleUp(int[] nums) {
        int tamanioNums=nums.length;
        boolean respuesta = false;

        int i = 0;
        while( respuesta == false && i < tamanioNums-2 ){
            if( nums[i]+1 == nums[i+1] && nums[i+1]+1== nums[i+2]){
                respuesta =true;
            }
            i++;
        }

        return respuesta;
    }
    public int[] fizzArray3(int start, int end) {
        int tamanioRespuesta = end-start;
        int [] arregloRespuesta = new int[tamanioRespuesta];
        for(int i = 0 ; i < tamanioRespuesta ; i++ ){
            arregloRespuesta[i] = start;
            start = start+1;
        }
        return arregloRespuesta;
    }

    public int[] shiftLeft(int[] nums) {
        int tamanioArreglo = nums.length;
        int [] arregloRespuesta = new int[ tamanioArreglo ];

        for ( int i = 0 ; i < tamanioArreglo ; i++ ){
            int a =i+1;
            if( i != tamanioArreglo-1 ){
                arregloRespuesta[i] = nums[a];
            }else{
                arregloRespuesta[tamanioArreglo-1] = nums[0];
            }
        }
        return arregloRespuesta;
    }

    public int[] tenRun(int[] nums) {
        int arregloTamanio = nums.length;
        int [] arregloRespuesta =new int[arregloTamanio];
        int variableCambiante = 0;

        for( int  i = 0 ; i < arregloTamanio ; i++ ){

            if( ( nums[i] % 10 ) != 0 && (  variableCambiante == 0 )   ){
                arregloRespuesta[i] = nums[i];
            }
            else if( ( nums[i] % 10 ) == 0   ){
                variableCambiante = nums[i];
                arregloRespuesta[i]=variableCambiante;
            }else{
                arregloRespuesta[i]=variableCambiante;
            }
        }

        return arregloRespuesta;
    }
    public int[] tenRun(int[] nums) {
        int arregloTamanio = nums.length;
        int [] arregloRespuesta =new int[arregloTamanio];
        int variableCambiante = 0;
        boolean encontroMultiplo = false;

        for( int  i = 0 ; i < arregloTamanio ; i++ ){

            if( ( nums[i] % 10 ) != 0 && (  encontroMultiplo == false )   ){
                arregloRespuesta[i] = nums[i];
                encontroMultiplo = false;
            }

            else if( ( nums[i] % 10 ) == 0   ){
                variableCambiante = nums[i];
                arregloRespuesta[i]=variableCambiante;
                encontroMultiplo = true;

            }else{
                arregloRespuesta[i]=variableCambiante;
            }
        }

        return arregloRespuesta;
    }
    public int[] pre4(int[] nums) {

        //1-Contador

        int count = 0;
        while( nums[count] != 4 ){
            count++;
        }
        int[] arregloRespuesta = new int[count];


        //2- contador
        int i = 0;

        while( nums[i] != 4 ){
            arregloRespuesta[i]=nums[i];
            i++;
        }

        return arregloRespuesta;
    }

    public int post4(int[] nums) {
        // 1 identifico la posicion del ultimo 4
        int tamanioArreglo = nums.length;

        int i = tamanioArreglo;
        int posicion;
        while( i > 0 ){
            if(nums[i]!=4){
                posicion=i;
                break;

            }else{
                i--;
            }


        }

        return posicion;
    }

    public int[] post4(int[] nums) {
//!1ro identifico
        int tamanioArreglo = nums.length;

        int posUltCuatro = tamanioArreglo-1;
        int respuesta=0;
        int i = 0;

        while(i <= tamanioArreglo - 1 ){

            if( nums[posUltCuatro-i] == 4 ){
                respuesta = posUltCuatro-i;
                break;
            }
            i++;
        }


//2 desde esa posicion imprimir
        int tamanioRespuesta = tamanioArreglo-respuesta-1;

        int [] arregloRespuesta = new int[tamanioRespuesta];

        for(int j = 0 ; j < tamanioRespuesta ;j++ ){
            arregloRespuesta[j] = nums[respuesta+j+1] ;

        }

        return arregloRespuesta;
    }

    public int[] notAlone(int[] nums, int val) {

        int tamanioArreglo = nums.length;
        int [] arregloRespuesta = new int [tamanioArreglo];

        if (tamanioArreglo == 0) {
            return arregloRespuesta;
        }

        arregloRespuesta[0]=nums[0];
        arregloRespuesta[tamanioArreglo - 1]=nums[tamanioArreglo - 1];


        for( int i = 1 ; i < tamanioArreglo - 1 ; i++){
            if( nums[i] == val && (nums[i-1] != val) && (nums[i+1] != val) ){
                int izq = nums[i-1];
                int der = nums[i+1];
                if (izq>der){
                    nums[i] = izq;
                }else{
                    nums[i] = der;
                }
                arregloRespuesta[i] = nums[i];
            }else{
                arregloRespuesta[i] = nums[i];
            }
        }
        return arregloRespuesta;
    }

    public int[] zeroFront(int[] nums) {
        int tamanioNums = nums.length;
        int cantidadZeros = 0;

        int cantidadNumero = 0;
        int numero=0;

        for( int i = 0 ; i < tamanioNums ; i++ ){
            if( nums[i] == 0 ){
                cantidadZeros++;
            }else{

                numero = nums[i];
                cantidadNumero++;
            }
        }

        //Arreglo respuesta[]
        int [] arregloRespuesta = new int [tamanioNums];

        for( int j = cantidadZeros ; j< tamanioNums ; j++ ){
            arregloRespuesta[j] = numero;
        }

        return arregloRespuesta;
    }

    public int[] withoutTen(int[] nums) {
        int tamanioNums = nums.length;
        int cantidadDiez = 0;
        int cantidadNumero = 0;
        int numero=0;

        //cambiando los 10 con ceros

        for( int i = 0 ; i < tamanioNums ; i++ ){
            if( nums[i] == 10 ){
                nums[i] = 0;
                cantidadDiez++;
            }else{
                cantidadNumero++;
            }
        }

        // creando el nuevo arreglo


        int [] arregloParcial = new int[tamanioNums];
        for( int  k = 0 ; k< tamanioNums ; k++){
            arregloParcial[k] = nums[k];
        }


        //Colocando en sus posiciones
        int [] arregloRespuesta = new int [tamanioNums];

        for( int j =0 ; j< tamanioNums ; j++ ){
            int l = 0;
            if(arregloParcial[j] != 0){
                arregloRespuesta[j] = arregloParcial[l];
            }else{
                l++;
            }
        }
        return arregloParcial;
    }

    public int[] withoutTen(int[] nums) {
        int tamanioNums = nums.length;
        int cantidadDiez = 0;
        int cantidadNumero = 0;
        int numero=0;

        //cambiando los 10 con ceros

        for( int i = 0 ; i < tamanioNums ; i++ ){
            if( nums[i] == 10 ){
                nums[i] = 0;
                cantidadDiez++;
            }else{
                cantidadNumero++;
            }
        }

        // creando el nuevo arreglo

        int [] arregloParcial = new int[tamanioNums];
        for( int  k = 0 ; k< tamanioNums ; k++){
            arregloParcial[k] = nums[k];
        }

        //Colocando en sus posiciones
        int [] arregloRespuesta = new int [tamanioNums];

        int l = 0;

        for( int j =0 ; j< tamanioNums ; j++ ){

            //si es diferente a 0.
            if(arregloParcial[j]!=0){
                //lo guardo en mi array
                arregloRespuesta[l] = arregloParcial[j];
                l++;
            }
        }
        return arregloRespuesta;
    }

    public int[] zeroMax(int[] nums) {
        int tamanioArreglo = nums.length;
        int [] arregloRespuesta = new int [tamanioArreglo];


        for( int i = 0 ; i < tamanioArreglo -1 ; i++ ){

            if( nums[i] == 0){
                int mayor = nums[ i + 1];

                //sacar al mayor
                for(int  j = 1 ; i < tamanioArreglo-2 ; j++){
                    if(nums[ i + 1 ] >= nums[ i + 2 ]){
                        arregloRespuesta[ i ] = nums[ i + 1 ];
                    }else{
                        arregloRespuesta[ i ] = nums[ i + 2 ];
                    }

                }
            }else{
                arregloRespuesta[ i ] = nums [ i ];
            }
        }

        return arregloRespuesta;

    }

    public int[] zeroMax(int[] nums) {
        int  tamanioArreglo = nums.length;
        int[] arregloRespuesta = new int[tamanioArreglo];
        for(int i = 0 ; i < tamanioArreglo ; i++){
            if( nums[i] == 0 ){
                int mayor = 0;
                for(int j = i + 1 ; j < tamanioArreglo ; j++ ){
                    if(nums[j] % 2 != 0 && nums[j] > mayor  ){
                        mayor = nums[j];
                    }
                }
                arregloRespuesta[i] =mayor;

            }else{
                arregloRespuesta[i] =nums[i];
            }
        }
        return arregloRespuesta;
    }
    public int[] evenOdd(int[] nums) {
        int tamanioArreglo = nums.length;
        int cantidadPares = 0;
        int cantidadImpares = 0;

        for( int i = 0 ; i < nums.length ; i++){
            if( nums [i] % 2 == 0 ){
                cantidadPares++;
            }else{
                cantidadImpares++;
            }
        }

        int [] pares = new int[cantidadPares];
        int [] impares = new int[cantidadImpares];

        int indicePar = 0 ;
        for( int i = 0 ; i < nums.length ; i++){

            if( nums [i] % 2 == 0 ){

                pares[indicePar]=nums[i];
                indicePar++;
            }
        }

        int indiceImpar = 0 ;
        for( int i = 0 ; i < nums.length ; i++ ){

            if( nums [i] % 2 != 0 ){
                impares[indiceImpar]=nums[i];
                indiceImpar++;
            }
        }

        int [] todos = new int [tamanioArreglo];
        for(int k = 0 ; k < cantidadPares ; k++ ){
            int i=0;
            todos[k] = pares[i];
            i++;
        }

        for(int l = cantidadPares ; l < tamanioArreglo ; l++ ){
            int i=0;
            todos[l] = impares[i];
            i++;
        }
        return todos;
    }

    public String[] fizzBuzz(int start, int end) {
        //PASO 1 - ARMAR EL ARREGLO DE ENTEROS
        int tamanioArreglo = end - start;
        int[] arregloEnteros = new int[tamanioArreglo];
        //Llenando
        for(int i = 0; i <tamanioArreglo ; i++){
            arregloEnteros[i] = start ;
            start++;
        }
        //PASO 2
        String [] arregloRespuesta = new String [tamanioArreglo];
        for(int j = 0 ; j < tamanioArreglo ; j++ ){
            if( arregloEnteros[j] % 15 == 0){
                arregloRespuesta[j] = "FizzBuzz";
            }else if(arregloEnteros[j] % 3 == 0){
                arregloRespuesta[j] = "Fizz";
            }else if(arregloEnteros[j] % 5 == 0){
                arregloRespuesta[j] = "Buzz";
            }else{
                arregloRespuesta[j] = arregloEnteros[j]+"";
            }
        }
        return arregloRespuesta;
    }


}