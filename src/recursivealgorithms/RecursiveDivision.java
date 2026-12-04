 package recursivealgorithms;


 public class RecursiveDivision {

     //create an array with size of 1000 elements
     static String[] products = new String[1000];

     
     static final int THRESHOLD = 100;

     public static void main(String[] args) {
         for (int i = 0; i < products.length; i++) {
             products[i] = "Product" + i;
         }

         //create the recursive function to handle the data set recursively
         recursiveDivision(products, 0, products.length);
     }

     private static void recursiveDivision(String[] products, int left, int right) {
         System.out.println("the range of the sub array is : " + left + " " + right);

      
         if (right - left <= THRESHOLD) {
             System.out.println("   -> subconjunto de " + (right - left) + " elementos procesado ("
                     + products[left] + " ... " + products[right - 1] + ")");
             return;
         }

       
         int mid = (left + right) / 2;

         
         recursiveDivision(products, left, mid);
       
         recursiveDivision(products, mid, right);
     }
 }