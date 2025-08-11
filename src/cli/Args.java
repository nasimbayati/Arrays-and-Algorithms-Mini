package src.cli;

import java.util.ArrayList;
import java.util.List;

public class Args {

    /** Try parse int, return Integer or null if invalid. */
    public static Integer tryParseInt(String s) {
        try { return Integer.valueOf(s); }
        catch (Exception e) { return null; }
    }

    /** Parse ints from args[start..] and SKIP any invalid tokens. */
    public static int[] parseIntListSkipBad(String[] args, int start) {
        List<Integer> out = new ArrayList<>();
        for (int i = start; i < args.length; i++) {
            Integer v = tryParseInt(args[i]);
            if (v != null) out.add(v);
            else System.out.println("Skipping invalid number: " + args[i]);
        }
        int[] arr = new int[out.size()];
        for (int i = 0; i < out.size(); i++) arr[i] = out.get(i);
        return arr;
    }
}
