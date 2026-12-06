package com.crhistian.codingbat.String2;

public class String3 {
    public int countYZ(String str) {
        int tamanioCadena = str.length();
        int count = 0;
        for( int i = 0 ; i< tamanioCadena;i++){
            if( Character.toLowerCase(str.charAt(i)) == 'y' || Character.toLowerCase(str.charAt(i)) == 'z' ){
                if( i == tamanioCadena -1 || !Character.isLetter(str.charAt(i+1))  ){
                    count ++;
                }
            }
        }
        return count;
    }
    public String withoutString(String base, String remove) {
        int tamanioBase=base.length();
        int tamanioRemove=remove.length();
        int limiteImpresion=tamanioBase-tamanioRemove;
        String respuesta="";
        String respuestaFinal="";
        for(int i = 0 ;i<=limiteImpresion;i++){
            String cadena = base.substring(i,i+tamanioRemove) ;
            if( !(cadena.equalsIgnoreCase(remove))   ){
                respuesta = respuesta+base.substring(i,i+1);
            }else{
                respuesta = respuesta+"" ;
                i=i+tamanioRemove-1;
            }
        }

        respuestaFinal=respuesta+base.substring(limiteImpresion+1);
        return respuestaFinal;
    }

    public String withoutString(String base, String remove) {
        int tamanioBase=base.length();
        int tamanioRemove=remove.length();
        String respuesta="";
        int i = 0;
        while (i < tamanioBase ){
            if( i +tamanioRemove<=tamanioBase ){
                String cadena = base.substring(i,i+tamanioRemove) ;
                if( !(cadena.equalsIgnoreCase(remove))   ){
                    respuesta = respuesta+base.substring(i,i+1);
                    i++;
                }else{
                    respuesta = respuesta+"" ;
                    i=i+tamanioRemove;
                }
            }else{
                respuesta = respuesta + base.substring(i);
                break;
            }
        }

        return respuesta;
    }

    public boolean equalIsNot(String str) {
        int tamanioStr=str.length();
        int contadorIs=0;
        int contadorNot=0;
        boolean respuesta=false;
        //1 contador de is
        for ( int i = 0;  i < tamanioStr-1; i++ ){
            if( str.charAt(i)=='i'){
                if( str.charAt(i+1)=='s'){
                    contadorIs++;
                }
            }
        }
        //2 contador de not
        for ( int i = 0;  i < tamanioStr-2; i++ ){
            if( str.charAt(i)=='n'){
                if( str.charAt(i+1)=='o'){
                    if( str.charAt(i+2)=='t'){
                        contadorNot++;
                    }
                }
            }
        }

        if(contadorIs==contadorNot){
            respuesta = true;
        }
        return respuesta;
    }

    public boolean gHappy(String str) {
        int tamanioStr = str.length();
        boolean respuesta = true;

        for( int i = 0 ; i < tamanioStr ; i++  ){
            if( str.charAt(i) =='g' ){
                if( !(i>0 && str.charAt( i - 1 )=='g' ||  i<tamanioStr-1 && str.charAt( i + 1 )=='g')  ){
                    respuesta = false;
                }
            }
        }

        return respuesta;
    }

    public int countTriple(String str) {
        int tamanioPalabra = str.length();
        int contador=0;

        for( int i = 0 ; i < tamanioPalabra-2 ; i++) {
            char letra = str.charAt(i);
            if( str.charAt(i) == str.charAt(i+1) ){
                if( str.charAt(i+1) == str.charAt(i+2) ){
                    contador++;
                }
            }
        }
        return contador;
    }

    public int countTriple(String str) {
        int tamanioPalabra = str.length();
        int contador=0;

        for( int i = 0 ; i < tamanioPalabra-2 ; i++) {
            char letra = str.charAt(i);
            if( str.charAt(i) == str.charAt(i+1) ){
                if( str.charAt(i+1) == str.charAt(i+2) ){
                    contador++;
                }
            }
        }
        return contador;
    }
    public int sumDigits(String str) {
        int tamanioStr = str.length();
        int suma = 0;
        for( int i = 0 ; i < tamanioStr ; i++ ){
            if( Character.isDigit(str.charAt(i)) ){
                suma = suma + Integer.parseInt(str.substring(i,i+1));
            }
        }
        return suma;
    }

    public String sameEnds(String str) {

        int tamanioStr = string.length();
        int mitad = (int)Math.ceil(tamanioStr /2.0);

        for(int i = 0 ;i<mitad ; i++){
            char letra = str.charAt(i);
            char letraFinal = str.charAt(i+mitad);
        }
    }
    public String sameEnds(String str) {

        int tamanioStr = str.length();
        int mitad = (int)Math.floor(tamanioStr /2.0);
        String respuesta ="";

        for( int i = mitad ; i>=0 ; i--){
            String fragInicial = str.substring(0,i);
            String fragFinal   = str.substring(tamanioStr-i);

            if( fragInicial.equals(fragFinal) ){
                respuesta = respuesta+fragInicial;

                break;
            }

        }
        return respuesta;
    }

    public String mirrorEnds(String str) {
        int tamanioStr = str.length();
        String respuesta = "";

        int i = 0;
        while( i < tamanioStr ){
            char letraIzq = str.charAt(i);
            char letraDer = str.charAt(tamanioStr-i-1);
            if( letraIzq==letraDer ){
                respuesta = respuesta + letraIzq;
            }else{
                break;
            }
            i++;
        }
        return respuesta;
    }

    public int maxBlock(String str) {
        int tamanioStr = str.length();
        int maximo = 0;
        int count  = 1;

        for ( int i = 0 ; i < tamanioStr-1 ; i++ ){
            char letraIzq = str.charAt(i);
            char letraDer = str.charAt(i+1);

            if( letraIzq == letraDer ){
                count++;
            }else{

                if(maximo>=count){
                    maximo=maximo;
                }else{
                    maximo=count;
                }
                count=1;
            }
        }

        if(tamanioStr==0 || maximo>=count){
            maximo=maximo;
        }else{
            maximo=count;
        }

        return maximo;
    }

    public int sumNumbers(String str) {
        int tamanioStr = str.length();
        int numero;

        String numerosEnLetras="";
        int suma = 0;
        for( int i = 0 ; i < tamanioStr ; i++ ){

            if( Character.isDigit(str.charAt(i)) ){
                numerosEnLetras = numerosEnLetras + str.charAt(i);
            }else{

                numero = Integer.parseInt(numerosEnLetras);
                suma = suma+numero;
                numerosEnLetras="";
            }
        }

        return suma;
    }

    public int sumNumbers(String str) {
        int tamanioStr = str.length();
        int numero;

        String numerosEnLetras="";
        int suma = 0;

        for( int i = 0 ; i < tamanioStr ; i++ ){
            if( Character.isDigit(str.charAt(i)) ){
                numerosEnLetras = numerosEnLetras + str.charAt(i);
            }else{
                if( !numerosEnLetras.isEmpty() ){
                    numero = Integer.parseInt( numerosEnLetras );
                    suma = suma+numero;
                    numerosEnLetras="";
                }
            }
        }

        if( !numerosEnLetras.isEmpty() ){
            numero = Integer.parseInt( numerosEnLetras );
            suma = suma+numero;
        }
        return suma;
    }

    public String notReplace(String str) {
        int tamanioStr = str.length();
        String respuesta="";


        for(int i = 0 ; i < tamanioStr ; i++ ){
            char primerCaracter = str.charAt(i);


            if(
                    primerCaracter =='i'
                            && ( i + 1 < tamanioStr && str.charAt(i+1) == 's')
                            && ( i == 0                || !Character.isLetter(str.charAt(i - 1)) )
                            && ( i + 2 == str.length() || !Character.isLetter(str.charAt(i + 2)) )
            ){
                respuesta = respuesta +"is not";
                i++;
            }else{
                respuesta = respuesta + str.charAt(i);
            }
        }
        return respuesta;
    }

}