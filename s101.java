@FunctionalInterface
interface Cube {
    int calculate(int x);
}

public class s101{
    public static void main(String[] args) {
        Cube c = (n) -> n * n * n;  
        System.out.println(c.calculate(3)); 
    }
}
