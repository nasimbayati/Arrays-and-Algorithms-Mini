package src;

import src.cli.Args;
import src.algorithms.ArrayOps;

public class App {
    public static void main(String[] args) {
        if (args.length == 0) { help(); return; }

        String cmd = args[0].toLowerCase();
        switch (cmd) {
            case "min":
            case "max":
            case "sum":
            case "sort":
                runUnary(cmd, args);
                break;
            case "search":
                runSearch(args);
                break;
            default:
                System.out.println("Unknown command: " + cmd);
                help();
        }
    }

    private static void help() {
        System.out.println("Usage: java -cp bin src.App <command> [numbers...]");
        System.out.println("Commands:");
        System.out.println("  min <nums...>      -> print minimum");
        System.out.println("  max <nums...>      -> print maximum");
        System.out.println("  sum <nums...>      -> print sum");
        System.out.println("  sort <nums...>     -> print sorted numbers");
        System.out.println("  search <t> <nums>  -> print index of t in nums (or -1)");
    }

    private static void runUnary(String cmd, String[] args) {
        if (args.length < 2) {
            System.out.println("Provide at least one integer.");
            return;
        }
        int[] nums = Args.parseIntListSkipBad(args, 1);
        if (nums.length == 0) {
            System.out.println("No valid integers provided.");
            return;
        }

        switch (cmd) {
            case "min":
                System.out.println(ArrayOps.min(nums));
                break;
            case "max":
                System.out.println(ArrayOps.max(nums));
                break;
            case "sum":
                System.out.println(ArrayOps.sum(nums));
                break;
            case "sort":
                System.out.println(ArrayOps.join(ArrayOps.bubbleSort(nums)));
                break;
        }
    }

    private static void runSearch(String[] args) {
        if (args.length < 3) {
            System.out.println("Usage: search <target> <nums...>");
            return;
        }
        Integer t = Args.tryParseInt(args[1]);
        if (t == null) {
            System.out.println("Target must be an integer: " + args[1]);
            return;
        }
        int[] nums = Args.parseIntListSkipBad(args, 2);
        if (nums.length == 0) {
            System.out.println("No valid integers to search.");
            return;
        }
        System.out.println(ArrayOps.linearSearch(nums, t));
    }
}
