//package java code Practice.Day13.Insurance;

 class task4 {
    public static void main(String[] args) {
        String[] regions = {"North", "South", "East"};

        // ---------- 2D array: 3 regions x 4 months (rectangular) ----------
        System.out.println("=== TASK 4a: 2D array ===");
        double[][] monthly = {
            {120000, 135000, 128000, 142000},   // North
            {150000, 160000, 155000, 170000},   // South
            { 90000,  95000, 100000, 105000}    // East
        };

        double grandTotal = 0;
        double[] monthTotals = new double[4];

        for (int r = 0; r < monthly.length; r++) {
            double regionTotal = 0;
            for (int m = 0; m < monthly[r].length; m++) {
                regionTotal += monthly[r][m];
                monthTotals[m] += monthly[r][m];
            }
            System.out.printf("%-6s total = %,12.2f%n", regions[r], regionTotal);
            grandTotal += regionTotal;
        }
        for (int m = 0; m < monthTotals.length; m++) {
            System.out.printf("Month %d total = %,12.2f%n", m + 1, monthTotals[m]);
        }
        System.out.printf("GRAND TOTAL    = %,12.2f%n", grandTotal);

        // ---------- Jagged array: different branches per region ----------
        System.out.println("\n=== TASK 4b: Jagged array ===");
        double[][] branches = new double[3][];           // only rows created, columns not yet
        branches[0] = new double[]{40000, 35000, 45000};                 // North: 3 branches
        branches[1] = new double[]{30000, 50000};                        // South: 2 branches
        branches[2] = new double[]{20000, 25000, 15000, 30000, 10000};   // East: 5 branches

        double jaggedGrand = 0;
        for (int r = 0; r < branches.length; r++) {
            double sum = 0;
            for (double v : branches[r]) {
                sum += v;
            }
            System.out.printf("%-6s (%d branches) total = %,10.2f%n",
                regions[r], branches[r].length, sum);
            jaggedGrand += sum;
        }
        System.out.printf("GRAND TOTAL = %,10.2f%n", jaggedGrand);
    }
}