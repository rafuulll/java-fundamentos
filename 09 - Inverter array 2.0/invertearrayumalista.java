import java.util.Arrays;

public class invertearrayumalista {
    public static void main(String[] args) {
        int[] numeros = {1,2,3,4,5,6,7,8,9,10};
        int temp = 0;

        for(int i=0; i < numeros.length/2; i++) {
            temp = numeros[i];
            numeros[i] = numeros[numeros.length - i - 1];
            numeros[numeros.length - i - 1] = temp;
        }

        System.out.println(Arrays.toString(numeros));
    }
}
