package com.chat;

public class BinaryToolkit {


    // cette methode convertire un nb decimale au binaire
    public static  String   decimalToBinary(int n){
        String binary = "";
        int res;
        if(n<0){
            throw new IllegalArgumentException("Le nombre doit être positif ou nul");
        }
        if(n==0){
            return  "0" ;
        }

        while (n!=0){
            res = n % 2;
            n=n/2;
            binary = res + binary ;
        }
        return binary;
    }


    // cette methode convertire une nb binaire au decimale
    public static  int  binaryToDecimal(String binary){



        if (binary==null || binary.isEmpty()){
            throw new IllegalArgumentException("il faut entre un nombre binaire");
        }

        int decimal = 0;
        int nbBit = binary.length() ;
         for(int i=0;i<nbBit;i++){
            int bit = binary.charAt(i) -'0';

            if(!(bit == 0) && !(bit == 1)){
                throw new IllegalArgumentException("nombre doit contient juste une combinisant des 1 et 0");

            }

            if (decimal > (Integer.MAX_VALUE-bit)/2){
                throw new IllegalArgumentException("overflow");
            }
            decimal = decimal * 2 + bit;





         }

        return decimal;

    }



    // cette methode convertir un nb binaire au decimale signee
    public static int signedDecode(String binary){

        int decimal = 0;
        if(binary==null || binary.isEmpty()){
            throw new IllegalArgumentException("il faut entre un nombre binaire");
        }
        if(!(binary.trim().length()==8)){
            throw new IllegalArgumentException("il faut entrere 8 bit ");
        }

       decimal = binaryToDecimal(binary);



        if (decimal > 127){

            return  (decimal - 256) ;
        }
        return decimal;
    }


    public static boolean  getBit(int n,int i){
        if (i < 0 || i >= Integer.SIZE) {
            throw new IllegalArgumentException("position invalide");
        }

        int mask = 1<<i;
        return (n&mask) != 0;
    }


    public static int setBit(int n,int i){
        if (i < 0 || i >= Integer.SIZE) {
            throw new IllegalArgumentException("position invalide");
        }
        int mask = 1<<i;
        return (n|mask);

    }

    public static int clearBit(int n,int i){
        if (i < 0 || i >= Integer.SIZE) {
            throw new IllegalArgumentException("position invalide");
        }
        int mask = 1<<i;
        return (n&(~mask));
    }

    public static int toggleBit(int n,int i){
        if (i < 0 || i >= Integer.SIZE) {
            throw new IllegalArgumentException("position invalide");
        }

        int mask = 1<<i;

        return (n ^ mask);
    }
}
