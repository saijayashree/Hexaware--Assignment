 class HomePolicy extends Policy {
    private double propertyValue;
    private boolean floodZone;

    public HomePolicy(String no, String holder, PolicyStatus st, double propertyValue, boolean floodZone) {
        super(no, holder, st);
        this.propertyValue = propertyValue;
        this.floodZone = floodZone;
    }

    @Override
    public double calculatePremium() {
        double premium = propertyValue * 0.002;   // 0.2% of property value
        if (floodZone) premium += 3000;           // flood zone surcharge
        return premium;
    }
}

 class task5 {

    // This method is NOT changed when Home is added - it only knows about Policy
    static void printPremiums(Policy[] policies) {
        for (Policy p : policies) {
            System.out.printf("%-10s %-13s %-8s %-10s Rs. %,10.2f%n",
                p.getPolicyNumber(), p.getType(), p.getHolderName(),
                p.getStatus(), p.calculatePremium());
        }
    }

    public static void main(String[] args) {
        System.out.println("=== TASK 5: Adding HomePolicy ===");

        Policy[] policies = {
            new MotorPolicy ("MOT-1001", "Arun", PolicyStatus.ACTIVE, 800000, 22),
            new HealthPolicy("HLT-2001", "Divya", PolicyStatus.ACTIVE, 30, false),
            new HomePolicy  ("HOM-4001", "Ivan", PolicyStatus.ACTIVE, 5000000, true),
            new HomePolicy  ("HOM-4002", "Jaya", PolicyStatus.DRAFT,  3000000, false)
        };

        printPremiums(policies);
    }
}