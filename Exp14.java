import java.util.*;
 
public class Exp14 {
    static class Surgery {
        String name; int start, finish;
        Surgery(String n, int s, int f) { name = n; start = s; finish = f; }
        int duration() { return finish - start; }
        public String toString() { return name + "(" + start + "-" + finish + ")"; }
    }
 
    // Generic greedy selection: sort by the given rule, then pick every compatible task
    static List<Surgery> select(List<Surgery> input, Comparator<Surgery> rule, boolean verbose) {
        List<Surgery> list = new ArrayList<>(input);
        list.sort(rule);
        List<Surgery> chosen = new ArrayList<>();
        int lastFinish = Integer.MIN_VALUE;
        int step = 1;
        for (Surgery s : list) {
            boolean ok = chosen.isEmpty() || s.start >= lastFinish;
            if (verbose) {
                String reason = ok
                    ? (chosen.isEmpty() ? "first surgery" : "start " + s.start + " >= last finish " + lastFinish)
                    : "start " + s.start + " < last finish " + lastFinish + " (overlap)";
                System.out.printf("Step %2d: %-12s -> %s (%s)%n", step++, s, ok ? "SELECTED" : "REJECTED", reason);
            }
            if (ok) { chosen.add(s); lastFinish = s.finish; }
        }
        return chosen;
    }
 
    static List<Surgery> make(int[][] d) {
        List<Surgery> l = new ArrayList<>();
        for (int i = 0; i < d.length; i++) l.add(new Surgery("S" + (i + 1), d[i][0], d[i][1]));
        return l;
    }
 
    public static void main(String[] args) {
        int[][] data = {{1,4},{3,5},{0,6},{5,7},{3,9},{5,9},{6,10},{8,11},{8,12},{2,14},{12,16}};
        List<Surgery> surgeries = make(data);
 
        System.out.println("=== Greedy rule: earliest FINISH time first ===");
        List<Surgery> best = select(surgeries, Comparator.comparingInt(s -> s.finish), true);
        System.out.println("\nFinal schedule : " + best);
        System.out.println("Total surgeries: " + best.size());
 
        System.out.println("\n=== Comparison with other greedy rules (given data) ===");
        List<Surgery> byStart = select(surgeries, Comparator.comparingInt(s -> s.start), false);
        List<Surgery> byDur = select(surgeries, Comparator.comparingInt(Surgery::duration), false);
        System.out.println("Earliest start first : " + byStart.size() + " -> " + byStart);
        System.out.println("Shortest duration    : " + byDur.size() + " -> " + byDur);
        System.out.println("Earliest finish first: " + best.size() + " -> " + best);
 
        System.out.println("\n=== Counter-example for 'shortest duration first' ===");
        List<Surgery> ce = make(new int[][]{{0,5},{4,6},{5,10}});
        System.out.println("Surgeries: " + ce);
        System.out.println("Shortest duration    : " + select(ce, Comparator.comparingInt(Surgery::duration), false));
        System.out.println("Earliest finish first: " + select(ce, Comparator.comparingInt(s -> s.finish), false));
        System.out.println("\nTime complexity: O(n log n) for sorting + O(n) for the scan.");
    }
}
