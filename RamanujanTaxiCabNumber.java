import java.util.*;

public class RamanujanTaxiCabNumber {
    public static void main(String[] args) {
         
        Map<Integer, List<Pair>> map = new HashMap<>();

        for (int a = 1; a <= 1000; a++) {
            for (int b = a; b <= 1000; b++) {  
                int sum = a*a*a + b*b*b;
                map.putIfAbsent(sum, new ArrayList<>());
                map.get(sum).add(new Pair(a, b));
            }
        }

        System.out.println("Numbers a,b,c,d such that a^3 + b^3 = c^3 + d^3:");
        for (Map.Entry<Integer, List<Pair>> entry : map.entrySet()) {
            List<Pair> pairs = entry.getValue();
            if (pairs.size() > 1) {                 for (int i = 0; i < pairs.size(); i++) {
                    for (int j = i + 1; j < pairs.size(); j++) {
                        Pair p1 = pairs.get(i);
                        Pair p2 = pairs.get(j);
                        System.out.println(entry.getKey() + " = " 
                            + p1.a + "^3 + " + p1.b + "^3 = " 
                            + p2.a + "^3 + " + p2.b + "^3");
                    }
                }
            }
        }
    }

    static class Pair {
        int a, b;
        Pair(int a, int b) {
            this.a = a;
            this.b = b;
        }
    }
}
