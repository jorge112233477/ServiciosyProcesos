 package recursivealgorithms;


 public class RecursiveDivision {

     //create an array with size of 1000 elements
     static String[] products = new String[1000];

     //tamaño máximo de cada subconjunto: por debajo de este tamaño ya no se divide más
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

         //caso base: el subconjunto ya tiene un tamaño adecuado, se procesa y se para la recursión
         if (right - left <= THRESHOLD) {
             System.out.println("   -> subconjunto de " + (right - left) + " elementos procesado ("
                     + products[left] + " ... " + products[right - 1] + ")");
             return;
         }

         //punto medio para dividir el array en dos mitades
         int mid = (left + right) / 2;

         //recursively process the left part of the rest of the array with range specified with "left" and "right" index
         recursiveDivision(products, left, mid);
         //recursively process the right half part of the rest of the array with range specified with "left" and "right" index
         recursiveDivision(products, mid, right);
     }
 }