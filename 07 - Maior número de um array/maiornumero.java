public class maiornumero {
    public static void main(String[] args) {
        int[] numeros = {1, 24, 52, 12, 24};
        int maior = 0;

        for(int i=0; i< numeros.length; i++) {
            if(i==0) {
                maior = numeros[i];        
            } else if(numeros[i] > maior){
                maior = numeros[i];
            }
        }

        System.out.println("O maior número é: " + maior);
    }
}
