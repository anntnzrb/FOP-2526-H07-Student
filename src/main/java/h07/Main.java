package h07;

/**
 * Main entry point in executing the program.
 */
public class Main {

    /**
     * Main entry point in executing the program.
     *
     * @param args program arguments, currently ignored
     */
    public static void main(String[] args) {
        // 1. Convert 0, 1, 42 iteratively and recursively to int
        System.out.println("=== H7.1.1/H7.1.2: asInt ===");
        System.out.println("0 recursive: " + PeanoNumber.fromInt(0).asIntRecursive());
        System.out.println("0 iterative: " + PeanoNumber.fromInt(0).asIntIterative());
        System.out.println("1 recursive: " + PeanoNumber.fromInt(1).asIntRecursive());
        System.out.println("1 iterative: " + PeanoNumber.fromInt(1).asIntIterative());
        System.out.println("42 recursive: " + PeanoNumber.fromInt(42).asIntRecursive());
        System.out.println("42 iterative: " + PeanoNumber.fromInt(42).asIntIterative());

        // 2. Add 6 + 7
        System.out.println("\n=== H7.1.3/H7.1.4: add 6 + 7 ===");
        var six = PeanoNumber.fromInt(6);
        var seven = PeanoNumber.fromInt(7);
        System.out.println("6+7 recursive: " + six.addRecursive(seven).asIntRecursive());
        System.out.println("6+7 iterative: " + six.addIterative(seven).asIntIterative());

        // 3. Multiply 5 * 4
        System.out.println("\n=== H7.1.5/H7.1.6: multiply 5 * 4 ===");
        var five = PeanoNumber.fromInt(5);
        var four = PeanoNumber.fromInt(4);
        System.out.println("5*4 recursive: " + five.multiplyRecursive(four).asIntRecursive());
        System.out.println("5*4 iterative: " + five.multiplyIterative(four).asIntIterative());

        // 4. Calculate 15 * (18 + 4 * 4) + 1
        System.out.println("\n=== Expression: 15 * (18 + 4 * 4) + 1 ===");
        var p15 = PeanoNumber.fromInt(15);
        var p18 = PeanoNumber.fromInt(18);
        var p4 = PeanoNumber.fromInt(4);
        var p1 = PeanoNumber.fromInt(1);
        var resultRec = p15.multiplyRecursive(p18.addRecursive(p4.multiplyRecursive(p4))).addRecursive(p1);
        var resultIter = p15.multiplyIterative(p18.addIterative(p4.multiplyIterative(p4))).addIterative(p1);
        System.out.println("Recursive: " + resultRec.asIntRecursive());
        System.out.println("Iterative: " + resultIter.asIntIterative());

        // 5-7. Palindrome tests
        System.out.println("\n=== H7.2: Palindromes ===");
        System.out.println("{1,2,3,4,3,2,1} rec: " + PalindromeChecker.isPalindromeRecursive(new int[]{1,2,3,4,3,2,1}));
        System.out.println("{1,2,3,4,3,2,1} iter: " + PalindromeChecker.isPalindromeIterative(new int[]{1,2,3,4,3,2,1}));
        System.out.println("{4,4} rec: " + PalindromeChecker.isPalindromeRecursive(new int[]{4,4}));
        System.out.println("{4,4} iter: " + PalindromeChecker.isPalindromeIterative(new int[]{4,4}));
        System.out.println("{1,2,3} rec: " + PalindromeChecker.isPalindromeRecursive(new int[]{1,2,3}));
        System.out.println("{1,2,3} iter: " + PalindromeChecker.isPalindromeIterative(new int[]{1,2,3}));
        System.out.println("{1,2,3,3,1} rec: " + PalindromeChecker.isPalindromeRecursive(new int[]{1,2,3,3,1}));
        System.out.println("{1,2,3,3,1} iter: " + PalindromeChecker.isPalindromeIterative(new int[]{1,2,3,3,1}));
        System.out.println("{0} rec: " + PalindromeChecker.isPalindromeRecursive(new int[]{0}));
        System.out.println("{0} iter: " + PalindromeChecker.isPalindromeIterative(new int[]{0}));
        System.out.println("{} rec: " + PalindromeChecker.isPalindromeRecursive(new int[]{}));
        System.out.println("{} iter: " + PalindromeChecker.isPalindromeIterative(new int[]{}));

        // 8. ((11+8)*9*8+1)*9 and check if palindrome
        System.out.println("\n=== Expression: (((11+8)*9*8)+1)*9 ===");
        var p11 = PeanoNumber.fromInt(11);
        var p8 = PeanoNumber.fromInt(8);
        var p9 = PeanoNumber.fromInt(9);
        var expr = p11.addRecursive(p8).multiplyRecursive(p9).multiplyRecursive(p8).addRecursive(p1).multiplyRecursive(p9);
        int val = expr.asIntRecursive();
        System.out.println("Value: " + val);
        int[] digits = PalindromeChecker.toDigits(val);
        System.out.println("Is palindrome rec: " + PalindromeChecker.isPalindromeRecursive(digits));
        System.out.println("Is palindrome iter: " + PalindromeChecker.isPalindromeIterative(digits));
    }
}
