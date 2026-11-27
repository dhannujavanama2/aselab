package patterns;

public class reverse_repeated_number_triangle
{
    public static void main(String[] args) {
        for(int i = 5; i >= 1; i--){
            for(int j = 1; j <= i; j++){
                System.out.print(i + " ");
            }
            System.out.println();
        }
    }
}
