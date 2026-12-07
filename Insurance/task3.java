//package java code Practice.Day13.Insurance;

 class task3
  {
    public static void main(String[] args) {
        System.out.println("=== TASK 3: Runtime polymorphism ===");

        Policy[] policies = new Policy[8];
        policies[0] = new MotorPolicy ("MOT-1001", "Arun",   PolicyStatus.ACTIVE,    800000, 22);
        policies[1] = new MotorPolicy ("MOT-1002", "Bala",   PolicyStatus.ACTIVE,   1200000, 40);
        policies[2] = new MotorPolicy ("MOT-1003", "Chitra", PolicyStatus.LAPSED,    500000, 35);
        policies[3] = new HealthPolicy("HLT-2001", "Divya",  PolicyStatus.ACTIVE,    30, false);
        policies[4] = new HealthPolicy("HLT-2002", "Elan",   PolicyStatus.DRAFT,     52, true);
        policies[5] = new HealthPolicy("HLT-2003", "Farah",  PolicyStatus.CANCELLED, 45, false);
        policies[6] = new TravelPolicy("TRV-3001", "Gokul",  PolicyStatus.ACTIVE,    10, true);
        policies[7] = new TravelPolicy("TRV-3002", "Hema",   PolicyStatus.ACTIVE,     5, false);

        // ONE loop - Java picks the right calculatePremium() at runtime
        for (Policy p : policies) {
            System.out.printf("%-10s %-13s %-8s %-10s Rs. %,10.2f%n",
                p.getPolicyNumber(), p.getType(), p.getHolderName(),
                p.getStatus(), p.calculatePremium());
        }
    }
}