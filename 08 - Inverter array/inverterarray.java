import java.util.Arrays;

public class inverterarray {
    public static void main(String[] args) {
        int[] array = {1,2,3,4,5};
        int[] invertido = new int[array.length];
        int cont=0;

        for(int i=array.length-1; i>=0; i--) {
            invertido[cont] = array[i];
            cont++;
        }

        System.out.println(Arrays.toString(array));
        System.out.println(Arrays.toString(invertido));
    }
}
