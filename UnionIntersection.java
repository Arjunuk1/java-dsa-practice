import java.util.TreeSet;

public class UnionIntersection {
    
    public static void main(String[] args) {
        
        int a[] = {1,2,3,4,5};
        int b[] = {3,4,5,6,7};

        TreeSet<Integer> firstValues = new TreeSet<>();
        TreeSet<Integer> union = new TreeSet<>();
        TreeSet<Integer> intersection = new TreeSet<>();
        
        for(int x : a){
            firstValues.add(x);
            union.add(x);
        }
        for(int x : b){
            if(firstValues.contains(x)){
                intersection.add(x);
            }
            union.add(x);
        }

        System.out.println("Union: " + union);
        System.out.println("Intersection: " + intersection);
    }
}
